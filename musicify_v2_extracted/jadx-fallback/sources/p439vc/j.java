package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f77635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f77636b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77637a = null;

        static {
                vc.l[] r0 = p439vc.l.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vc.l r1 = p439vc.l.Grid     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                vc.l r1 = p439vc.l.ScrollingList     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                vc.j.a.f77637a = r0
                return
        }
    }

    public j(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f77635a = r1
            r0.f77636b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r6 = r6 & 3
            r0 = 2
            if (r6 != r0) goto L19
            boolean r6 = r5.j()
            if (r6 != 0) goto L14
            goto L19
        L14:
            r5.I()
            goto La9
        L19:
            java.lang.String r6 = r4.f77635a
            if (r6 != 0) goto La9
            vc.l$a r6 = p439vc.l.Companion
            r6.getClass()
            r6 = 1207984481(0x48006161, float:131461.52)
            r5.P(r6)
            z0.E1 r6 = X2.j.f25516a
            java.lang.Object r1 = r5.y(r6)
            O1.h r1 = (O1.h) r1
            long r1 = r1.f14399a
            float r1 = O1.h.c(r1)
            java.lang.Object r6 = r5.y(r6)
            O1.h r6 = (O1.h) r6
            long r2 = r6.f14399a
            float r6 = O1.h.b(r2)
            float r2 = p302oc.b.f67338g
            int r2 = O1.f.a(r1, r2)
            if (r2 < 0) goto L55
            float r2 = p302oc.b.f67339h
            int r2 = O1.f.a(r6, r2)
            if (r2 < 0) goto L55
            vc.l r6 = p439vc.l.ScrollingList
            goto L6e
        L55:
            float r2 = p439vc.l.e()
            int r1 = O1.f.a(r1, r2)
            if (r1 < 0) goto L6c
            float r1 = p439vc.l.a()
            int r6 = O1.f.a(r6, r1)
            if (r6 < 0) goto L6c
            vc.l r6 = p439vc.l.ScrollingList
            goto L6e
        L6c:
            vc.l r6 = p439vc.l.ScrollingList
        L6e:
            r5.J()
            int[] r1 = vc.j.a.f77637a
            int r6 = r6.ordinal()
            r6 = r1[r6]
            java.util.ArrayList r4 = r4.f77636b
            r1 = 1
            r2 = 0
            if (r6 == r1) goto L9d
            if (r6 != r0) goto L8e
            r6 = -1525393388(0xffffffffa5145814, float:-1.2866796E-16)
            r5.P(r6)
            p439vc.k.c(r4, r5, r2)
            r5.J()
            goto La9
        L8e:
            r4 = -1525398551(0xffffffffa51443e9, float:-1.2859963E-16)
            r5.P(r4)
            r5.J()
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L9d:
            r6 = -1525396309(0xffffffffa5144cab, float:-1.286293E-16)
            r5.P(r6)
            p439vc.k.a(r4, r5, r2)
            r5.J()
        La9:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
