package com.apple.android.music.commerce.fragments;

import android.view.View;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f40233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f40234b;

    public b0(View view, c0 c0Var) {
        this.f40233a = view;
        this.f40234b = c0Var;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f40233a.removeOnLayoutChangeListener(this.f40234b);
        return Unit.f62964a;
    }
}
