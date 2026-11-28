package G1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f4533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f4534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f4535d;

    public a() {
            r2 = this;
            r0 = 0
            r2.f4532a = r0
            r2.<init>()
            H1.n r0 = new H1.n
            r1 = 0
            r0.<init>(r1)
            r2.f4535d = r0
            return
    }

    public a(java.lang.String r2) {
            r1 = this;
            r0 = 1
            r1.f4532a = r0
            r1.<init>()
            O.A0 r0 = new O.A0
            r0.<init>()
            r1.f4534c = r0
            r1.f4535d = r0
            r1.f4533b = r2
            return
    }

    public G1.c a() {
            r7 = this;
            android.os.LocaleList r0 = android.os.LocaleList.getDefault()
            java.lang.Object r1 = r7.f4535d
            H1.n r1 = (H1.n) r1
            monitor-enter(r1)
            java.lang.Object r2 = r7.f4534c     // Catch: java.lang.Throwable -> L32
            G1.c r2 = (G1.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L17
            java.lang.Object r3 = r7.f4533b     // Catch: java.lang.Throwable -> L32
            android.os.LocaleList r3 = (android.os.LocaleList) r3     // Catch: java.lang.Throwable -> L32
            if (r0 != r3) goto L17
            monitor-exit(r1)
            return r2
        L17:
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L32
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L32
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L32
            r4 = 0
        L21:
            if (r4 >= r2) goto L34
            G1.b r5 = new G1.b     // Catch: java.lang.Throwable -> L32
            java.util.Locale r6 = r0.get(r4)     // Catch: java.lang.Throwable -> L32
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r3.add(r5)     // Catch: java.lang.Throwable -> L32
            int r4 = r4 + 1
            goto L21
        L32:
            r7 = move-exception
            goto L3f
        L34:
            G1.c r2 = new G1.c     // Catch: java.lang.Throwable -> L32
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L32
            r7.f4533b = r0     // Catch: java.lang.Throwable -> L32
            r7.f4534c = r2     // Catch: java.lang.Throwable -> L32
            monitor-exit(r1)
            return r2
        L3f:
            monitor-exit(r1)
            throw r7
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.f4532a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r4 = super.toString()
            return r4
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            java.lang.Object r1 = r4.f4533b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            java.lang.Object r4 = r4.f4534c
            O.A0 r4 = (O.A0) r4
            java.lang.Object r4 = r4.f13693b
            O.A0 r4 = (O.A0) r4
            java.lang.String r1 = ""
        L27:
            if (r4 == 0) goto L57
            java.lang.Object r2 = r4.f13692a
            r0.append(r1)
            if (r2 == 0) goto L4d
            java.lang.Class r1 = r2.getClass()
            boolean r1 = r1.isArray()
            if (r1 == 0) goto L4d
            java.lang.Object[] r1 = new java.lang.Object[]{r2}
            java.lang.String r1 = java.util.Arrays.deepToString(r1)
            int r2 = r1.length()
            int r2 = r2 + (-1)
            r3 = 1
            r0.append(r1, r3, r2)
            goto L50
        L4d:
            r0.append(r2)
        L50:
            java.lang.Object r4 = r4.f13693b
            O.A0 r4 = (O.A0) r4
            java.lang.String r1 = ", "
            goto L27
        L57:
            r4 = 125(0x7d, float:1.75E-43)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
