package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3495v implements Dh.e<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f41786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f41787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f41788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.r f41789d;

    public C3495v(com.apple.android.music.common.r r1, com.apple.android.music.model.CollectionItemView r2, androidx.fragment.app.ActivityC2871t r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f41789d = r1
            r0.f41786a = r2
            r0.f41787b = r3
            r0.f41788c = r4
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Boolean r8) throws java.lang.Throwable {
            r7 = this;
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto Ld
            com.apple.android.music.model.CollectionItemView r0 = r7.f41786a
            boolean r8 = r8.booleanValue()
            r0.setFollowing(r8)
        Ld:
            com.apple.android.music.common.r r1 = r7.f41789d
            com.apple.android.music.model.CollectionItemView r3 = r7.f41786a
            r6 = 0
            androidx.fragment.app.t r2 = r7.f41787b
            r4 = 0
            int r5 = r7.f41788c
            r1.q0(r2, r3, r4, r5, r6)
            return
    }
}
