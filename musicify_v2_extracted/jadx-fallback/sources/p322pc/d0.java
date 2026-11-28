package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68484a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f68484a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p135g3.z r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                g3.z r8 = (p135g3.z) r8
                r4 = r9
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r10 = (java.lang.Number) r10
                r10.intValue()
                java.lang.String r9 = "$this$Row"
                kotlin.jvm.internal.l.g(r8, r9)
                l3.f r8 = p302oc.c.f67357b
                z0.E1 r9 = X2.j.f25520e
                java.lang.Object r9 = r4.y(r9)
                f3.a r9 = (p114f3.a) r9
                m3.a r9 = r9.f57861r
                r10 = 4
                l3.f r2 = p302oc.c.a(r8, r9, r4, r10)
                X2.s$a r8 = X2.s.a.f25535a
                X2.s r1 = p135g3.B.g(r8)
                java.lang.String r7 = r7.f68484a
                if (r7 != 0) goto L2c
                java.lang.String r7 = ""
            L2c:
                r0 = r7
                r3 = 1
                r5 = 3072(0xc00, float:4.305E-42)
                r6 = 0
                p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public static final void a(java.lang.String r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = -1206719806(0xffffffffb812eac2, float:-3.5027748E-5)
            z0.q r5 = r9.i(r0)
            boolean r9 = r5.O(r8)
            r0 = 4
            r1 = 2
            if (r9 == 0) goto L11
            r9 = r0
            goto L12
        L11:
            r9 = r1
        L12:
            r9 = r9 | r10
            r9 = r9 & 3
            if (r9 != r1) goto L22
            boolean r9 = r5.j()
            if (r9 != 0) goto L1e
            goto L22
        L1e:
            r5.I()
            goto L5a
        L22:
            X2.s$a r9 = X2.s.a.f25535a
            float r2 = p302oc.b.f67341j
            float r1 = (float) r1
            float r1 = r1 * r2
            r3 = 6
            float r3 = (float) r3
            float r1 = r1 + r3
            float r3 = p302oc.b.f67350t
            z0.E1 r4 = X2.j.f25517b
            java.lang.Object r4 = r5.y(r4)
            android.content.Context r4 = (android.content.Context) r4
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            float r4 = r4.fontScale
            float r3 = r3 / r4
            float r0 = (float) r0
            X2.s r1 = p135g3.t.c(r9, r2, r3, r1, r0)
            pc.d0$a r9 = new pc.d0$a
            r9.<init>(r8)
            r0 = -1830533666(0xffffffff92e445de, float:-1.44060465E-27)
            r2 = 1
            H0.h r4 = H0.i.c(r0, r2, r9, r5)
            r2 = 0
            r3 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 6
            p135g3.y.a(r1, r2, r3, r4, r5, r6, r7)
        L5a:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L68
            com.apple.android.music.profiles.A r0 = new com.apple.android.music.profiles.A
            r1 = 2
            r0.<init>(r10, r1, r8)
            r9.f85921d = r0
        L68:
            return
    }
}
