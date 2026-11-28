package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3916l implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46802a;

    public ViewOnClickListenerC3916l(com.apple.android.music.player.fragment.AbstractC3918m r1) {
            r0 = this;
            r0.<init>()
            r0.f46802a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.apple.android.music.player.fragment.m r2 = r2.f46802a
            com.apple.android.music.player.e1 r3 = r2.f46816a
            android.content.Context r2 = r2.getContext()
            r3.getClass()
            boolean r3 = r2 instanceof p212k.d
            if (r3 == 0) goto L3c
            k.d r2 = (p212k.d) r2
            androidx.fragment.app.H r2 = r2.M()
            r2.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r2)
            java.lang.String r0 = "SharePlaySessionManagerFragment"
            androidx.fragment.app.o r2 = r2.E(r0)
            Wa.d r2 = (Wa.d) r2
            if (r2 != 0) goto L36
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            Wa.d r1 = new Wa.d
            r1.<init>()
            r1.setArguments(r2)
            r2 = r1
            goto L39
        L36:
            com.apple.android.music.utils.ExtensionsKt.w(r2)
        L39:
            r2.show(r3, r0)
        L3c:
            return
    }
}
