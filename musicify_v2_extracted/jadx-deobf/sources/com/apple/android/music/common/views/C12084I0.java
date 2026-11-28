package com.apple.android.music.common.views;

import android.animation.ArgbEvaluator;
import p338Q2.AbstractC4721b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12084I0 implements AbstractC4721b.j {

    /* JADX INFO: renamed from: a */
    public final ArgbEvaluator f43543a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b */
    public final int[] f43544b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VocalAttenuationControl f43545c;

    public C12084I0(VocalAttenuationControl vocalAttenuationControl) {
        this.f43545c = vocalAttenuationControl;
        int i10 = VocalAttenuationControl.f43685T;
        this.f43544b = vocalAttenuationControl.m16188n(false);
    }

    @Override // p338Q2.AbstractC4721b.j
    /* JADX INFO: renamed from: a */
    public final void mo7017a(AbstractC4721b<?> abstractC4721b, float f10, float f11) {
        Object objEvaluate = this.f43543a.evaluate(f10, -1, Integer.valueOf(VocalAttenuationControl.f43685T));
        if (objEvaluate instanceof Integer) {
            int[] iArr = this.f43544b;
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
            this.f43545c.f43709f.setColors(iArr);
        }
    }
}
