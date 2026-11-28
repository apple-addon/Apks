package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52476b;

    public abstract String a();

    public final String b() {
        int i10 = this.f52475a;
        if (i10 == 0) {
            return "root";
        }
        if (i10 != 1) {
            return i10 != 2 ? "?" : "Object";
        }
        return "Array";
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i10 = this.f52475a;
        if (i10 != 0) {
            if (i10 != 1) {
                sb2.append('{');
                String strA = a();
                if (strA != null) {
                    sb2.append('\"');
                    int[] iArr = p205jd.a.f61095d;
                    int length = iArr.length;
                    int length2 = strA.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        char cCharAt = strA.charAt(i11);
                        if (cCharAt >= length || iArr[cCharAt] == 0) {
                            sb2.append(cCharAt);
                        } else {
                            sb2.append('\\');
                            int i12 = iArr[cCharAt];
                            if (i12 < 0) {
                                sb2.append("u00");
                                char[] cArr = p205jd.a.f61092a;
                                sb2.append(cArr[cCharAt >> 4]);
                                sb2.append(cArr[cCharAt & 15]);
                            } else {
                                sb2.append((char) i12);
                            }
                        }
                    }
                    sb2.append('\"');
                } else {
                    sb2.append('?');
                }
                sb2.append('}');
            } else {
                sb2.append('[');
                int i13 = this.f52476b;
                sb2.append(i13 >= 0 ? i13 : 0);
                sb2.append(']');
            }
        } else {
            sb2.append("/");
        }
        return sb2.toString();
    }
}
