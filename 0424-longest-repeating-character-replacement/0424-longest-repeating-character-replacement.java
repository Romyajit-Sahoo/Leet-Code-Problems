class Solution {
  public int characterReplacement(String s, int k) {
    int high = 0, low = 0, resul = 0, diff, len, maxfreq = 0;
    int[] freq = new int[128];
    while (high < s.length()) {
      freq[s.charAt(high)]++;
      if (freq[s.charAt(high)] > maxfreq) {
        maxfreq = freq[s.charAt(high)];

      }
      len = high - low + 1;
      diff = len - maxfreq;
      while (diff > k) {
        freq[s.charAt(low)]--;
        low++;
        if (freq[s.charAt(high)] > maxfreq) {
          maxfreq = freq[s.charAt(high)];

        }
        len = high - low + 1;
        diff = len - maxfreq;

      }
      if (len > resul) {
        resul = len;
      }

      high++;

    }
    return resul;
  }
}