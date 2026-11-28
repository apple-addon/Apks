package com.fasterxml.jackson.core;

import p715jd.C19497a;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16306j {

    /* JADX INFO: renamed from: a */
    public int f53891a;

    /* JADX INFO: renamed from: b */
    public int f53892b;

    /* JADX INFO: renamed from: a */
    public abstract String mo648a();

    /* JADX INFO: renamed from: b */
    public final String m20145b() {
        int i10 = this.f53891a;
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
        int i10 = this.f53891a;
        if (i10 != 0) {
            if (i10 != 1) {
                sb2.append('{');
                String strMo648a = mo648a();
                if (strMo648a != null) {
                    sb2.append('\"');
                    int[] iArr = C19497a.f62684d;
                    int length = iArr.length;
                    int length2 = strMo648a.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        char cCharAt = strMo648a.charAt(i11);
                        if (cCharAt >= length || iArr[cCharAt] == 0) {
                            sb2.append(cCharAt);
                        } else {
                            sb2.append('\\');
                            int i12 = iArr[cCharAt];
                            if (i12 < 0) {
                                sb2.append("u00");
                                char[] cArr = C19497a.f62681a;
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
                int i13 = this.f53892b;
                sb2.append(i13 >= 0 ? i13 : 0);
                sb2.append(']');
            }
        } else {
            sb2.append("/");
        }
        return sb2.toString();
    }
}
