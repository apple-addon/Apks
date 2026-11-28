package K;

/* JADX INFO: renamed from: K.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1524b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9579b;

    public /* synthetic */ C1524b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9578a = r2
            r0.f9579b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f9579b
            int r4 = r4.f9578a
            switch(r4) {
                case 0: goto L98;
                case 1: goto L8a;
                case 2: goto L83;
                case 3: goto L70;
                case 4: goto L59;
                case 5: goto L51;
                default: goto L7;
            }
        L7:
            x0.v r0 = (p466x0.C6752v) r0
            x0.V r4 = r0.e()
            z0.C0 r1 = r0.f82715g
            java.lang.Object r1 = r1.getValue()
            float r4 = r4.c(r1)
            x0.V r1 = r0.e()
            z0.M r2 = r0.f82717i
            java.lang.Object r2 = r2.getValue()
            float r1 = r1.c(r2)
            float r1 = r1 - r4
            float r2 = java.lang.Math.abs(r1)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L4a
            r3 = 897988541(0x358637bd, float:1.0E-6)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L4a
            float r0 = r0.g()
            float r0 = r0 - r4
            float r0 = r0 / r1
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 >= 0) goto L43
            r0 = 0
            goto L4c
        L43:
            r4 = 1065353199(0x3f7fffef, float:0.999999)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L4c
        L4a:
            r0 = 1065353216(0x3f800000, float:1.0)
        L4c:
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            return r4
        L51:
            q0.E0 r0 = (p331q0.E0) r0
            r0.b()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L59:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r4 = r0.getValue()
            la.d r4 = (p242la.C5328d) r4
            bi.d r4 = r4.f63903m
            r0 = 2131364296(0x7f0a09c8, float:1.8348425E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.invoke(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L70:
            fk.b0 r0 = (fk.C4958b0) r0
            java.lang.Object r4 = r0.f58307k
            java.lang.Object r4 = r4.getValue()
            dk.e[] r4 = (p088dk.e[]) r4
            int r4 = O2.j.h(r0, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L83:
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            byte[] r4 = com.apple.mediaservices.amskit.network.HTTPResponse.c(r0)
            return r4
        L8a:
            int r4 = com.apple.android.music.room.IdRoomFragment.f48575h
            com.apple.android.music.room.IdRoomFragment$a r4 = new com.apple.android.music.room.IdRoomFragment$a
            com.apple.android.music.room.IdRoomFragment r0 = (com.apple.android.music.room.IdRoomFragment) r0
            android.os.Bundle r0 = r0.getArguments()
            r4.<init>(r0)
            return r4
        L98:
            K.c r0 = (K.AbstractC1526c) r0
            oi.a<kotlin.Unit> r4 = r0.f9589Y
            r4.invoke()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
    }
}
