package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 implements p015ad.g<android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f46457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p338q8.Xf f46458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f46459c;

    public I0(kotlin.jvm.internal.B r1, p338q8.Xf r2, p308oi.a<kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.f46457a = r1
            r0.f46458b = r2
            r0.f46459c = r3
            return
    }

    @Override // p015ad.g
    public final void c(java.lang.Object r3, java.lang.Object r4, Ic.a r5, boolean r6) {
            r2 = this;
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            java.lang.String r0 = "model"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            r3.getWidth()
            r3.getHeight()
            r4.toString()
            if (r6 == 0) goto L34
            r5 = 0
            q8.Xf r6 = r2.f46458b
            if (r6 == 0) goto L21
            android.view.TextureView r0 = r6.f71592b0
            goto L22
        L21:
            r0 = r5
        L22:
            if (r6 == 0) goto L27
            android.view.View r1 = r6.f71588X
            goto L28
        L27:
            r1 = r5
        L28:
            if (r6 == 0) goto L2c
            android.view.View r5 = r6.f71589Y
        L2c:
            com.apple.android.music.player.g1.a(r0, r1, r5, r3)
            oi.a<kotlin.Unit> r3 = r2.f46459c
            r3.invoke()
        L34:
            boolean r3 = r4 instanceof V8.e
            r3 = r3 ^ 1
            kotlin.jvm.internal.B r2 = r2.f46457a
            r2.f62965a = r3
            return
    }

    @Override // p015ad.g
    public final void j(Kc.q r1, java.lang.Object r2, p037bd.i r3) {
            r0 = this;
            java.lang.String r1 = "target"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.util.Objects.toString(r2)
            kotlin.jvm.internal.B r0 = r0.f46457a
            r1 = 1
            r0.f62965a = r1
            return
    }
}
