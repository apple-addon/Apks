package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22569o9;

/* JADX INFO: renamed from: com.apple.android.music.player.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13599I implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13583A f47227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC22569o9 f47228b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f47229c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f47230d;

    public ViewOnLayoutChangeListenerC13599I(C13583A c13583a, AbstractC22569o9 abstractC22569o9, boolean z10, int i10) {
        this.f47227a = c13583a;
        this.f47228b = abstractC22569o9;
        this.f47229c = z10;
        this.f47230d = i10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AbstractC22569o9 abstractC22569o9 = this.f47228b;
        FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC22569o9.f74837Y;
        C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
        boolean z10 = this.f47229c;
        C13583A c13583a = this.f47227a;
        C13583A.m17151U(c13583a, karaokeLineFlexbox, z10);
        C13583A.m17150T(c13583a, this.f47230d, abstractC22569o9);
    }
}
