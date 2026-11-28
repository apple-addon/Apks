package com.apple.android.music.profiles;

import kotlin.jvm.internal.C19981l;
import p037Bf.C0384f;
import p037Bf.C0391m;

/* JADX INFO: renamed from: com.apple.android.music.profiles.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14080b extends C0384f {

    /* JADX INFO: renamed from: a */
    public float f48987a;

    @Override // p037Bf.C0384f
    /* JADX INFO: renamed from: a */
    public final void mo655a(float f10, float f11, float f12, C0391m shapePath) {
        C19981l.m26525g(shapePath, "shapePath");
        float f13 = this.f48987a;
        if (f13 >= 0.0f) {
            f11 = f13;
        }
        float f14 = 0.0f * f12;
        shapePath.m697e(f11 - f14, 0.0f);
        float f15 = (-0.0f) * f12;
        shapePath.m697e(f11 - 3.0f, f15);
        shapePath.m697e(3 + f11, f15);
        shapePath.m697e(f14 + f11, 0.0f);
        shapePath.m697e(f10, 0.0f);
    }
}
