package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52476b;

    public abstract java.lang.String a();

    public final java.lang.String b() {
            r1 = this;
            int r1 = r1.f52475a
            if (r1 == 0) goto L13
            r0 = 1
            if (r1 == r0) goto L10
            r0 = 2
            if (r1 == r0) goto Ld
            java.lang.String r1 = "?"
            return r1
        Ld:
            java.lang.String r1 = "Object"
            return r1
        L10:
            java.lang.String r1 = "Array"
            return r1
        L13:
            java.lang.String r1 = "root"
            return r1
    }

    public final java.lang.String toString() {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 64
            r0.<init>(r1)
            int r1 = r9.f52475a
            if (r1 == 0) goto L80
            r2 = 1
            r3 = 0
            if (r1 == r2) goto L6c
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            java.lang.String r9 = r9.a()
            if (r9 == 0) goto L61
            r1 = 34
            r0.append(r1)
            int[] r2 = p205jd.a.f61095d
            int r4 = r2.length
            int r5 = r9.length()
        L26:
            if (r3 >= r5) goto L5d
            char r6 = r9.charAt(r3)
            if (r6 >= r4) goto L57
            r7 = r2[r6]
            if (r7 != 0) goto L33
            goto L57
        L33:
            r7 = 92
            r0.append(r7)
            r7 = r2[r6]
            if (r7 >= 0) goto L52
            java.lang.String r7 = "u00"
            r0.append(r7)
            int r7 = r6 >> 4
            char[] r8 = p205jd.a.f61092a
            char r7 = r8[r7]
            r0.append(r7)
            r6 = r6 & 15
            char r6 = r8[r6]
            r0.append(r6)
            goto L5a
        L52:
            char r6 = (char) r7
            r0.append(r6)
            goto L5a
        L57:
            r0.append(r6)
        L5a:
            int r3 = r3 + 1
            goto L26
        L5d:
            r0.append(r1)
            goto L66
        L61:
            r9 = 63
            r0.append(r9)
        L66:
            r9 = 125(0x7d, float:1.75E-43)
            r0.append(r9)
            goto L85
        L6c:
            r1 = 91
            r0.append(r1)
            int r9 = r9.f52476b
            if (r9 >= 0) goto L76
            goto L77
        L76:
            r3 = r9
        L77:
            r0.append(r3)
            r9 = 93
            r0.append(r9)
            goto L85
        L80:
            java.lang.String r9 = "/"
            r0.append(r9)
        L85:
            java.lang.String r9 = r0.toString()
            return r9
    }
}
