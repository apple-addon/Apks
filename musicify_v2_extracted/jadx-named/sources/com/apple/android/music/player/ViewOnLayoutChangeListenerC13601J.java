package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22569o9;

/* JADX INFO: renamed from: com.apple.android.music.player.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13601J implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13583A f47231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC22569o9 f47232b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f47233c;

    public ViewOnLayoutChangeListenerC13601J(C13583A c13583a, AbstractC22569o9 abstractC22569o9, boolean z10, boolean z11) {
        this.f47231a = c13583a;
        this.f47232b = abstractC22569o9;
        this.f47233c = z10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = this.f47232b.f74836X;
        C19981l.m26524f(bgLineFlexbox, "bgLineFlexbox");
        C13583A.m17151U(this.f47231a, bgLineFlexbox, this.f47233c);
    }
}
