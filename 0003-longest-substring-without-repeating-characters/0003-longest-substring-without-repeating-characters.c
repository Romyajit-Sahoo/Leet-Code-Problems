#include <limits.h>
int lengthOfLongestSubstring(char *s)
{
    int low = 0, high = 0, len, lngsub = INT_MIN, freq[128] = {0}, count = 0;
    while (s[high] != '\0')
    {
        freq[s[high]]++;
        while (freq[s[high]] > 1)
        {
            freq[s[low]]--;
            low++;
        }
        len = high - low +1;
        if (len > lngsub)
        {
            lngsub = len;
        }
        high++;
    }
    return (lngsub ==INT_MIN)?0:lngsub;
}