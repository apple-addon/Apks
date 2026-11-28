package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G0 implements p308oi.a<java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44340a;

    public G0(Q7.e r1) {
            r0 = this;
            r0.<init>()
            r0.f44340a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Float invoke() {
            r1 = this;
            Q7.e r1 = r1.f44340a
            java.lang.Float r1 = r1.f15703f
            if (r1 == 0) goto Lb
            float r1 = r1.floatValue()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
    }
}
