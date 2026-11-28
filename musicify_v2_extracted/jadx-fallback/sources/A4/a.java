package A4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f266f;

    public a(int r1, int r2, int r3, int r4, int r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f261a = r1
            r0.f262b = r2
            r0.f263c = r3
            r0.f264d = r4
            r0.f265e = r5
            r0.f266f = r6
            return
    }

    public static A4.a a(java.lang.String r11) {
            r0 = 1
            java.lang.String r1 = "Format:"
            boolean r1 = r11.startsWith(r1)
            F3.m.n(r1)
            r1 = 7
            java.lang.String r11 = r11.substring(r1)
            java.lang.String r1 = ","
            java.lang.String[] r11 = android.text.TextUtils.split(r11, r1)
            r1 = -1
            r2 = 0
            r5 = r1
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r3 = r2
        L1d:
            int r4 = r11.length
            if (r3 >= r4) goto L7b
            r4 = r11[r3]
            java.lang.String r4 = r4.trim()
            java.lang.String r4 = Fi.i.l(r4)
            r4.getClass()
            int r10 = r4.hashCode()
            switch(r10) {
                case 100571: goto L62;
                case 3556653: goto L57;
                case 102749521: goto L4c;
                case 109757538: goto L41;
                case 109780401: goto L36;
                default: goto L34;
            }
        L34:
            r4 = r1
            goto L6c
        L36:
            java.lang.String r10 = "style"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L3f
            goto L34
        L3f:
            r4 = 4
            goto L6c
        L41:
            java.lang.String r10 = "start"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L4a
            goto L34
        L4a:
            r4 = 3
            goto L6c
        L4c:
            java.lang.String r10 = "layer"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L55
            goto L34
        L55:
            r4 = 2
            goto L6c
        L57:
            java.lang.String r10 = "text"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L60
            goto L34
        L60:
            r4 = r0
            goto L6c
        L62:
            java.lang.String r10 = "end"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L6b
            goto L34
        L6b:
            r4 = r2
        L6c:
            switch(r4) {
                case 0: goto L78;
                case 1: goto L76;
                case 2: goto L74;
                case 3: goto L72;
                case 4: goto L70;
                default: goto L6f;
            }
        L6f:
            goto L79
        L70:
            r8 = r3
            goto L79
        L72:
            r6 = r3
            goto L79
        L74:
            r5 = r3
            goto L79
        L76:
            r9 = r3
            goto L79
        L78:
            r7 = r3
        L79:
            int r3 = r3 + r0
            goto L1d
        L7b:
            if (r6 == r1) goto L88
            if (r7 == r1) goto L88
            if (r9 == r1) goto L88
            A4.a r4 = new A4.a
            int r10 = r11.length
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        L88:
            r11 = 0
            return r11
    }
}
