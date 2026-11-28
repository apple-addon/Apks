package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import p338q8.AbstractC6045o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f45962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC6045o9 f45963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45965d;

    public I(A a10, AbstractC6045o9 abstractC6045o9, boolean z10, int i10) {
        this.f45962a = a10;
        this.f45963b = abstractC6045o9;
        this.f45964c = z10;
        this.f45965d = i10;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AbstractC6045o9 abstractC6045o9 = this.f45963b;
        FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC6045o9.f73129Y;
        kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
        boolean z10 = this.f45964c;
        A a10 = this.f45962a;
        A.U(a10, karaokeLineFlexbox, z10);
        A.T(a10, this.f45965d, abstractC6045o9);
    }
}
