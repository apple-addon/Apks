package com.apple.android.music.common.views;

import android.animation.ArgbEvaluator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 implements Q2.b.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArgbEvaluator f42352a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f42353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VocalAttenuationControl f42354c;

    public K0(VocalAttenuationControl vocalAttenuationControl) {
        this.f42354c = vocalAttenuationControl;
        int i10 = VocalAttenuationControl.f42483T;
        this.f42353b = vocalAttenuationControl.n(false);
    }

    @Override // Q2.b.j
    public final void a(Q2.b<?> bVar, float f10, float f11) {
        Object objEvaluate = this.f42352a.evaluate(f10, Integer.valueOf(VocalAttenuationControl.f42483T), -1);
        if (objEvaluate instanceof Integer) {
            int[] iArr = this.f42353b;
            int length = iArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                if (iArr[i10] != VocalAttenuationControl.f42484U) {
                    iArr[i11] = ((Number) objEvaluate).intValue();
                }
                i10++;
                i11 = i12;
            }
            this.f42354c.f42507f.setColors(iArr);
        }
    }
}
