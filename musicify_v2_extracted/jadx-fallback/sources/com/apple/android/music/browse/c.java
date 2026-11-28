package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p244lc.c f38365c;

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r2) {
            r1 = this;
            r0 = 1112(0x458, float:1.558E-42)
            if (r0 != r2) goto L8
            r1 = 2131560288(0x7f0d0760, float:1.8745944E38)
            return r1
        L8:
            r0 = 1113(0x459, float:1.56E-42)
            if (r0 != r2) goto L10
            r1 = 2131559368(0x7f0d03c8, float:1.8744078E38)
            return r1
        L10:
            r0 = 1111(0x457, float:1.557E-42)
            if (r0 != r2) goto L18
            r1 = 2131559341(0x7f0d03ad, float:1.8744023E38)
            return r1
        L18:
            r0 = 12
            if (r0 != r2) goto L20
            r1 = 2131559318(0x7f0d0396, float:1.8743977E38)
            return r1
        L20:
            r0 = 30
            if (r0 == r2) goto L33
            r0 = 33
            if (r0 == r2) goto L33
            r0 = 2
            if (r0 != r2) goto L2c
            goto L33
        L2c:
            lc.c r1 = r1.f38365c
            int r1 = r1.b(r2)
            return r1
        L33:
            r1 = 2131560239(0x7f0d072f, float:1.8745845E38)
            return r1
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            boolean r0 = r3 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto Lb
            lc.c r1 = r1.f38365c
            int r1 = r1.d(r2, r3)
            return r1
        Lb:
            com.apple.android.music.L1 r1 = r1.f42693b
            if (r1 == 0) goto L14
            int r1 = r1.f(r2)
            return r1
        L14:
            r1 = 0
            return r1
    }
}
