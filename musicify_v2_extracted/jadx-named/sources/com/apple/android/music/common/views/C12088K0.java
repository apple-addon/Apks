package com.apple.android.music.common.views;

import android.animation.ArgbEvaluator;
import p338Q2.AbstractC4721b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12088K0 implements AbstractC4721b.j {

    /* JADX INFO: renamed from: a */
    public final ArgbEvaluator f43550a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b */
    public final int[] f43551b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VocalAttenuationControl f43552c;

    public C12088K0(VocalAttenuationControl vocalAttenuationControl) {
        this.f43552c = vocalAttenuationControl;
        int i10 = VocalAttenuationControl.f43685T;
        this.f43551b = vocalAttenuationControl.m16188n(false);
    }

    @Override // p338Q2.AbstractC4721b.j
    /* JADX INFO: renamed from: a */
    public final void mo7017a(AbstractC4721b<?> abstractC4721b, float f10, float f11) {
        Object objEvaluate = this.f43550a.evaluate(f10, Integer.valueOf(VocalAttenuationControl.f43685T), -1);
        if (objEvaluate instanceof Integer) {
            int[] iArr = this.f43551b;
            int length = iArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                if (iArr[i10] != VocalAttenuationControl.f43686U) {
                    iArr[i11] = ((Number) objEvaluate).intValue();
                }
                i10++;
                i11 = i12;
            }
            this.f43552c.f43709f.setColors(iArr);
        }
    }
}
