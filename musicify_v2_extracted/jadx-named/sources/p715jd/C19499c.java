package p715jd;

/* JADX INFO: renamed from: jd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19499c {

    /* JADX INFO: renamed from: a */
    public static final String f62691a;

    static {
        String.valueOf(Long.MIN_VALUE).substring(1);
        f62691a = String.valueOf(Long.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX INFO: renamed from: a */
    public static long m25858a(String str) {
        int i10;
        if (str.length() > 9) {
            return Long.parseLong(str);
        }
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i11 = 1;
        boolean z10 = cCharAt == '-';
        if (z10) {
            if (length == 1 || length > 10) {
                i10 = Integer.parseInt(str);
            } else {
                cCharAt = str.charAt(1);
                i11 = 2;
                if (cCharAt <= '9' || cCharAt < '0') {
                    i10 = Integer.parseInt(str);
                } else {
                    int i12 = cCharAt - '0';
                    if (i11 < length) {
                        int i13 = i11 + 1;
                        char cCharAt2 = str.charAt(i11);
                        if (cCharAt2 > '9' || cCharAt2 < '0') {
                            i10 = Integer.parseInt(str);
                        } else {
                            int i14 = (cCharAt2 - '0') + (i12 * 10);
                            if (i13 < length) {
                                int i15 = i11 + 2;
                                char cCharAt3 = str.charAt(i13);
                                if (cCharAt3 > '9' || cCharAt3 < '0') {
                                    i10 = Integer.parseInt(str);
                                } else {
                                    i12 = (cCharAt3 - '0') + (i14 * 10);
                                    if (i15 < length) {
                                        while (true) {
                                            int i16 = i15 + 1;
                                            char cCharAt4 = str.charAt(i15);
                                            if (cCharAt4 > '9' || cCharAt4 < '0') {
                                                i10 = Integer.parseInt(str);
                                            } else {
                                                i12 = (i12 * 10) + (cCharAt4 - '0');
                                                if (i16 >= length) {
                                                    break;
                                                }
                                                i15 = i16;
                                            }
                                        }
                                    }
                                    i10 = i12;
                                    if (z10) {
                                        i10 = -i10;
                                    }
                                }
                            } else {
                                i10 = i14;
                                if (z10) {
                                    i10 = -i10;
                                }
                            }
                        }
                    } else {
                        i10 = i12;
                        if (z10) {
                            i10 = -i10;
                        }
                    }
                }
            }
        } else if (length > 9) {
            i10 = Integer.parseInt(str);
        } else if (cCharAt <= '9') {
            i10 = Integer.parseInt(str);
        } else {
            i10 = Integer.parseInt(str);
        }
        return i10;
    }
}
