package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import p338q8.AbstractC6045o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f45966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC6045o9 f45967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45968c;

    public J(A a10, AbstractC6045o9 abstractC6045o9, boolean z10, boolean z11) {
        this.f45966a = a10;
        this.f45967b = abstractC6045o9;
        this.f45968c = z10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = this.f45967b.f73128X;
        kotlin.jvm.internal.l.f(bgLineFlexbox, "bgLineFlexbox");
        A.U(this.f45966a, bgLineFlexbox, this.f45968c);
    }
}
