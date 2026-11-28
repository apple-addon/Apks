package p270n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f65650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f65652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f65653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p270n0.b f65654h;

    public d(int r2, java.lang.String r3, java.lang.String r4, long r5, long r7, long r9, boolean r11, int r12) {
            r1 = this;
            r0 = r12 & 32
            if (r0 == 0) goto L8
            long r9 = java.lang.System.currentTimeMillis()
        L8:
            r12 = r12 & 64
            if (r12 == 0) goto Ld
            r11 = 1
        Ld:
            r1.<init>()
            r1.f65647a = r2
            r1.f65648b = r3
            r1.f65649c = r4
            r1.f65650d = r5
            r1.f65651e = r7
            r1.f65652f = r9
            r1.f65653g = r11
            int r2 = r3.length()
            if (r2 != 0) goto L33
            int r2 = r4.length()
            if (r2 == 0) goto L2b
            goto L33
        L2b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Either pre or post text must not be empty"
            r1.<init>(r2)
            throw r1
        L33:
            int r2 = r3.length()
            if (r2 != 0) goto L42
            int r2 = r4.length()
            if (r2 <= 0) goto L42
            n0.b r2 = p270n0.b.Insert
            goto L53
        L42:
            int r2 = r3.length()
            if (r2 <= 0) goto L51
            int r2 = r4.length()
            if (r2 != 0) goto L51
            n0.b r2 = p270n0.b.Delete
            goto L53
        L51:
            n0.b r2 = p270n0.b.Replace
        L53:
            r1.f65654h = r2
            return
    }

    public final p270n0.a a() {
            r8 = this;
            n0.b r0 = r8.f65654h
            n0.b r1 = p270n0.b.Delete
            if (r0 == r1) goto L9
            n0.a r8 = p270n0.a.NotByUser
            return r8
        L9:
            long r0 = r8.f65651e
            boolean r2 = p507z1.W.d(r0)
            if (r2 != 0) goto L14
            n0.a r8 = p270n0.a.NotByUser
            return r8
        L14:
            long r2 = r8.f65650d
            boolean r4 = p507z1.W.d(r2)
            r5 = 32
            if (r4 == 0) goto L2a
            long r2 = r2 >> r5
            int r8 = (int) r2
            long r0 = r0 >> r5
            int r0 = (int) r0
            if (r8 <= r0) goto L27
            n0.a r8 = p270n0.a.Start
            return r8
        L27:
            n0.a r8 = p270n0.a.End
            return r8
        L2a:
            long r6 = r2 >> r5
            int r4 = (int) r6
            long r0 = r0 >> r5
            int r0 = (int) r0
            if (r4 != r0) goto L3b
            long r0 = r2 >> r5
            int r0 = (int) r0
            int r8 = r8.f65647a
            if (r0 != r8) goto L3b
            n0.a r8 = p270n0.a.Inner
            return r8
        L3b:
            n0.a r8 = p270n0.a.NotByUser
            return r8
    }
}
