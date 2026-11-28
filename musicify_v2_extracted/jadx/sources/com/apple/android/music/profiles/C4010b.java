package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4010b extends Bf.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f47699a;

    @Override // Bf.f
    public final void a(float f10, float f11, float f12, Bf.m shapePath) {
        kotlin.jvm.internal.l.g(shapePath, "shapePath");
        float f13 = this.f47699a;
        if (f13 >= 0.0f) {
            f11 = f13;
        }
        float f14 = 0.0f * f12;
        shapePath.e(f11 - f14, 0.0f);
        float f15 = (-0.0f) * f12;
        shapePath.e(f11 - 3.0f, f15);
        shapePath.e(3 + f11, f15);
        shapePath.e(f14 + f11, 0.0f);
        shapePath.e(f10, 0.0f);
    }
}
