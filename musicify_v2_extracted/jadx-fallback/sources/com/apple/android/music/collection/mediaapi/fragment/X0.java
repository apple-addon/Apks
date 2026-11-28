package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39052b;

    public /* synthetic */ X0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f39051a = r2
            r0.f39052b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            z0.t0 r0 = r1.f39052b
            int r1 = r1.f39051a
            switch(r1) {
                case 0: goto L25;
                default: goto L7;
            }
        L7:
            w1.L r2 = (p447w1.L) r2
            java.lang.Object r1 = r0.getValue()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = Gj.A.Q(r1)
            if (r1 != 0) goto L22
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            vi.l<java.lang.Object>[] r0 = p447w1.H.f80111a
            w1.K<java.lang.String> r0 = p447w1.D.f80061L
            r2.d(r0, r1)
        L22:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L25:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r0.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
