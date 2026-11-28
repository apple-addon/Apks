package J3;

/* JADX INFO: renamed from: J3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1338g implements C3.C1004w.a, J4.BinderC1495z1.a, androidx.car.app.utils.RemoteUtils.a, androidx.fragment.app.M, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7965b;

    public /* synthetic */ C1338g(J3.InterfaceC1328b.a r1, p509z3.D r2) {
            r0 = this;
            r1 = 0
            r0.f7964a = r1
            r0.<init>()
            r0.f7965b = r2
            return
    }

    public /* synthetic */ C1338g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7964a = r2
            r0.f7965b = r1
            r0.<init>()
            return
    }

    @Override // androidx.car.app.utils.RemoteUtils.a
    public java.lang.Object a() {
            r0 = this;
            androidx.car.app.utils.j.a()
            androidx.car.app.utils.j.a()
            r0 = 0
            throw r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            int r0 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Object r4 = r4.f7965b
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            r4.getClass()
            if (r5 == 0) goto L48
            int r0 = r5.getItemCount()
            if (r0 <= 0) goto L48
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r5.getItemAtIndex(r0)
            r1 = 100000000(0x5f5e100, double:4.94065646E-316)
            java.lang.String r1 = android.text.format.Formatter.formatFileSize(r4, r1)
            com.apple.android.music.commerce.fragments.b$c r2 = new com.apple.android.music.commerce.fragments.b$c
            r2.<init>()
            r3 = 2132019110(0x7f1407a6, float:1.9676546E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = r4.getString(r3, r1)
            r2.f40223a = r1
            java.lang.String r0 = r0.getTitle()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132019109(0x7f1407a5, float:1.9676544E38)
            java.lang.String r0 = r4.getString(r1, r0)
            r2.f40224b = r0
            r4.l0(r2)
            r5.release()
        L48:
            return
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.Object r1 = r1.f7965b
            oi.p r1 = (p308oi.p) r1
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.invoke(r2, r3)
            return
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r15) {
            r14 = this;
            boolean r0 = r15.k()
            if (r0 != 0) goto L8
            goto Lab
        L8:
            z3.F$a r0 = r15.f8519y
            java.lang.Object r14 = r14.f7965b
            z3.F$a r14 = (z3.F.a) r14
            boolean r0 = java.util.Objects.equals(r0, r14)
            if (r0 == 0) goto L16
            goto Lab
        L16:
            r15.f8519y = r14
            z3.F$a r0 = r15.f8520z
            z3.F$a r1 = r15.f8518x
            z3.F$a r14 = r15.e(r1, r14)
            r15.f8520z = r14
            boolean r14 = r14.equals(r0)
            r0 = 0
            r1 = 1
            if (r14 != 0) goto L6b
            Uf.l0 r14 = r15.f8516u
            Uf.l0 r2 = r15.f8517v
            Uf.E<J4.f> r3 = r15.f8515t
            Uf.E<J4.f> r4 = r15.f8514s
            J4.s4 r5 = r15.w
            z3.F$a r6 = r15.f8520z
            android.os.Bundle r7 = r15.f8496I
            Uf.l0 r8 = J4.C1391e1.L0(r3, r4, r5, r6, r7)
            r15.f8516u = r8
            Uf.E<J4.f> r9 = r15.f8514s
            android.os.Bundle r10 = r15.f8496I
            J4.s4 r11 = r15.w
            z3.F$a r12 = r15.f8520z
            int r13 = r15.x0()
            Uf.l0 r3 = J4.C1391e1.K0(r8, r9, r10, r11, r12, r13)
            r15.f8517v = r3
            Uf.l0 r3 = r15.f8516u
            boolean r14 = r3.equals(r14)
            r14 = r14 ^ r1
            Uf.l0 r3 = r15.f8517v
            boolean r2 = r3.equals(r2)
            r2 = r2 ^ r1
            J4.L r3 = new J4.L
            r3.<init>(r15)
            C3.w<z3.F$c> r4 = r15.f8505i
            r5 = 13
            r4.f(r5, r3)
            goto L6d
        L6b:
            r14 = r0
            r2 = r14
        L6d:
            if (r2 == 0) goto L8d
            J4.B r2 = r15.t0()
            r2.getClass()
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Handler r4 = r2.f7998e
            android.os.Looper r4 = r4.getLooper()
            if (r3 != r4) goto L84
            r3 = r1
            goto L85
        L84:
            r3 = r0
        L85:
            F3.m.y(r3)
            J4.B$a r2 = r2.f7997d
            r2.getClass()
        L8d:
            if (r14 == 0) goto Lab
            J4.B r14 = r15.t0()
            r14.getClass()
            android.os.Looper r15 = android.os.Looper.myLooper()
            android.os.Handler r2 = r14.f7998e
            android.os.Looper r2 = r2.getLooper()
            if (r15 != r2) goto La3
            r0 = r1
        La3:
            F3.m.y(r0)
            J4.B$a r14 = r14.f7997d
            r14.j()
        Lab:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7964a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f7965b
            J4.m4 r1 = (J4.m4) r1
            z3.y r1 = r1.f8808m
            r2.onPlaylistMetadataChanged(r1)
            return
        L11:
            J3.b r2 = (J3.InterfaceC1328b) r2
            java.lang.Object r1 = r1.f7965b
            z3.D r1 = (p509z3.D) r1
            r2.onPlayerError(r1)
            return
    }
}
