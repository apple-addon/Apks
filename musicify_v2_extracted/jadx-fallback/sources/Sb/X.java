package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19933c;

    public /* synthetic */ X(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19931a = r2
            r0.f19932b = r1
            r0.f19933c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f19931a
            switch(r0) {
                case 0: goto L7a;
                case 1: goto L40;
                case 2: goto L30;
                case 3: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f19933c
            z0.p0 r0 = (p506z0.C6993p0) r0
            z0.n0<java.lang.Object> r1 = r0.f86111a
            java.lang.Object r3 = r3.f19932b
            z0.q r3 = (p506z0.C6994q) r3
            z0.J0 r2 = r0.f86117g
            java.lang.Object r0 = r0.f86112b
            r3.j0(r1, r2, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L19:
            java.lang.Object r0 = r3.f19932b
            la.M1 r0 = (p242la.M1) r0
            la.S r0 = r0.f63647d
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            java.lang.Object r3 = r3.f19933c
            java.util.List r3 = (java.util.List) r3
            r0.invoke(r1, r3, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L30:
            java.lang.Object r0 = r3.f19932b
            la.d r0 = (p242la.C5328d) r0
            U5.V r0 = r0.f63897f
            java.lang.Object r3 = r3.f19933c
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            r0.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L40:
            java.lang.Object r0 = r3.f19932b
            com.apple.android.music.ui.modal.Y0 r0 = (com.apple.android.music.ui.modal.Y0) r0
            xh.Q<com.apple.android.music.ui.modal.u0> r0 = r0.f50829a
            xh.o<T> r0 = r0.f83967a
            z0.M r0 = r0.f84073h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.ui.modal.u0 r0 = (com.apple.android.music.ui.modal.EnumC4126u0) r0
            int[] r1 = com.apple.android.music.collection.mediaapi.fragment.C3290i1.a.f39187a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            java.lang.Object r3 = r3.f19933c
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            if (r0 == r1) goto L72
            r1 = 2
            if (r0 == r1) goto L6c
            r3 = 3
            if (r0 != r3) goto L66
            goto L77
        L66:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L6c:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38862f
            com.apple.android.music.metrics.c.i(r3, r0)
            goto L77
        L72:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.metrics.c.i(r3, r0)
        L77:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L7a:
            java.lang.Object r0 = r3.f19933c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            java.lang.Object r3 = r3.f19932b
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
