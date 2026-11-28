package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4010b extends Bf.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f47699a;

    @Override // Bf.f
    public final void a(float r4, float r5, float r6, Bf.m r7) {
            r3 = this;
            java.lang.String r0 = "shapePath"
            kotlin.jvm.internal.l.g(r7, r0)
            float r3 = r3.f47699a
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto Ld
            goto Le
        Ld:
            r5 = r3
        Le:
            float r3 = r0 * r6
            float r1 = r5 - r3
            r7.e(r1, r0)
            r1 = 1077936128(0x40400000, float:3.0)
            float r1 = r5 - r1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            float r2 = r2 * r6
            r7.e(r1, r2)
            r6 = 3
            float r6 = (float) r6
            float r6 = r6 + r5
            r7.e(r6, r2)
            float r3 = r3 + r5
            r7.e(r3, r0)
            r7.e(r4, r0)
            return
    }
}
