package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements J4.C1391e1.c, C3.C1004w.a, J4.BinderC1495z1.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8219b;

    public /* synthetic */ P(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8218a = r1
            r0.f8219b = r2
            r0.<init>()
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.f8218a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            java.lang.Object r1 = r1.f8219b
            android.view.Surface r1 = (android.view.Surface) r1
            r2.V(r0, r3, r1)
            return
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r12) {
            r11 = this;
            boolean r0 = r12.k()
            if (r0 != 0) goto L8
            goto Le1
        L8:
            z3.F$a r0 = r12.f8518x
            java.lang.Object r1 = r11.f8219b
            z3.F$a r1 = (z3.F.a) r1
            boolean r0 = java.util.Objects.equals(r0, r1)
            J4.s4 r2 = r12.w
            java.lang.Object r11 = r11.f8218a
            r6 = r11
            J4.s4 r6 = (J4.s4) r6
            boolean r11 = java.util.Objects.equals(r2, r6)
            if (r0 == 0) goto L23
            if (r11 == 0) goto L23
            goto Le1
        L23:
            r12.w = r6
            r2 = 0
            r9 = 1
            if (r0 != 0) goto L3b
            r12.f8518x = r1
            z3.F$a r0 = r12.f8520z
            z3.F$a r3 = r12.f8519y
            z3.F$a r1 = r12.e(r1, r3)
            r12.f8520z = r1
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ r9
            goto L3c
        L3b:
            r0 = r2
        L3c:
            if (r11 == 0) goto L44
            if (r0 == 0) goto L41
            goto L44
        L41:
            r1 = r2
            r3 = r1
            goto L74
        L44:
            Uf.l0 r1 = r12.f8516u
            Uf.l0 r10 = r12.f8517v
            Uf.E<J4.f> r3 = r12.f8515t
            Uf.E<J4.f> r4 = r12.f8514s
            z3.F$a r5 = r12.f8520z
            android.os.Bundle r7 = r12.f8496I
            Uf.l0 r3 = J4.C1391e1.L0(r3, r4, r6, r5, r7)
            r12.f8516u = r3
            Uf.E<J4.f> r4 = r12.f8514s
            android.os.Bundle r5 = r12.f8496I
            z3.F$a r7 = r12.f8520z
            int r8 = r12.x0()
            Uf.l0 r3 = J4.C1391e1.K0(r3, r4, r5, r6, r7, r8)
            r12.f8517v = r3
            Uf.l0 r3 = r12.f8516u
            boolean r1 = r3.equals(r1)
            r1 = r1 ^ r9
            Uf.l0 r3 = r12.f8517v
            boolean r3 = r3.equals(r10)
            r3 = r3 ^ r9
        L74:
            if (r0 == 0) goto L83
            J4.K r0 = new J4.K
            r4 = 0
            r0.<init>(r12, r4)
            C3.w<z3.F$c> r4 = r12.f8505i
            r5 = 13
            r4.f(r5, r0)
        L83:
            if (r11 != 0) goto La3
            J4.B r11 = r12.t0()
            r11.getClass()
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r4 = r11.f7998e
            android.os.Looper r4 = r4.getLooper()
            if (r0 != r4) goto L9a
            r0 = r9
            goto L9b
        L9a:
            r0 = r2
        L9b:
            F3.m.y(r0)
            J4.B$a r11 = r11.f7997d
            r11.y()
        La3:
            if (r3 == 0) goto Lc3
            J4.B r11 = r12.t0()
            r11.getClass()
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r3 = r11.f7998e
            android.os.Looper r3 = r3.getLooper()
            if (r0 != r3) goto Lba
            r0 = r9
            goto Lbb
        Lba:
            r0 = r2
        Lbb:
            F3.m.y(r0)
            J4.B$a r11 = r11.f7997d
            r11.getClass()
        Lc3:
            if (r1 == 0) goto Le1
            J4.B r11 = r12.t0()
            r11.getClass()
            android.os.Looper r12 = android.os.Looper.myLooper()
            android.os.Handler r0 = r11.f7998e
            android.os.Looper r0 = r0.getLooper()
            if (r12 != r0) goto Ld9
            r2 = r9
        Ld9:
            F3.m.y(r2)
            J4.B$a r11 = r11.f7997d
            r11.j()
        Le1:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r3) {
            r2 = this;
            z3.F$c r3 = (z3.F.c) r3
            java.lang.Object r0 = r2.f8218a
            J4.m4 r0 = (J4.m4) r0
            java.lang.Object r2 = r2.f8219b
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            z3.F$d r1 = r0.f8800d
            z3.F$d r0 = r0.f8801e
            r3.onPositionDiscontinuity(r1, r0, r2)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.v0 r2 = (com.apple.android.music.C4189v0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8218a
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r0
            java.lang.Object r1 = r1.f8219b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.f(r0, r1, r2, r3, r4)
            return
    }
}
