package com.apple.android.music.common.views;

import android.animation.ArgbEvaluator;
import p338Q2.AbstractC4721b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12086J0 implements AbstractC4721b.j {

    /* JADX INFO: renamed from: a */
    public final ArgbEvaluator f43547a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f43548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VocalAttenuationControl f43549c;

    public C12086J0(VocalAttenuationControl vocalAttenuationControl, boolean z10) {
        this.f43548b = z10;
        this.f43549c = vocalAttenuationControl;
    }

    @Override // p338Q2.AbstractC4721b.j
    /* JADX INFO: renamed from: a */
    public final void mo7017a(AbstractC4721b<?> abstractC4721b, float f10, float f11) {
        boolean z10 = this.f43548b;
        Object objEvaluate = this.f43547a.evaluate(f10, Integer.valueOf(z10 ? VocalAttenuationControl.f43686U : 0), Integer.valueOf(z10 ? 0 : VocalAttenuationControl.f43686U));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            this.f43549c.f43708e.f73979Y.setBackgroundColor(num.intValue());
        }
    }
}
