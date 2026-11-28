package com.apple.android.music.common.views;

import android.animation.ArgbEvaluator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 implements Q2.b.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArgbEvaluator f42349a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f42350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VocalAttenuationControl f42351c;

    public J0(VocalAttenuationControl vocalAttenuationControl, boolean z10) {
        this.f42350b = z10;
        this.f42351c = vocalAttenuationControl;
    }

    @Override // Q2.b.j
    public final void a(Q2.b<?> bVar, float f10, float f11) {
        boolean z10 = this.f42350b;
        Object objEvaluate = this.f42349a.evaluate(f10, Integer.valueOf(z10 ? VocalAttenuationControl.f42484U : 0), Integer.valueOf(z10 ? 0 : VocalAttenuationControl.f42484U));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            this.f42351c.f42506e.f72271Y.setBackgroundColor(num.intValue());
        }
    }
}
