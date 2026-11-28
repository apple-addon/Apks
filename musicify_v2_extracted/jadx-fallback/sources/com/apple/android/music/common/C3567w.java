package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3567w implements Dh.e<com.apple.android.music.model.BaseResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Xa.c.b f42686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f42687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.r f42689d;

    public C3567w(com.apple.android.music.common.r r1, Xa.c.b r2, com.apple.android.music.model.CollectionItemView r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f42689d = r1
            r0.f42686a = r2
            r0.f42687b = r3
            r0.f42688c = r4
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.music.model.BaseResponse r3) throws java.lang.Throwable {
            r2 = this;
            com.apple.android.music.model.BaseResponse r3 = (com.apple.android.music.model.BaseResponse) r3
            Xa.c$b r3 = Xa.c.b.hide
            Xa.c$b r0 = r2.f42686a
            com.apple.android.music.model.CollectionItemView r1 = r2.f42687b
            if (r0 != r3) goto Lf
            r3 = 1
            r1.setHiddenOnSocialProfile(r3)
            goto L13
        Lf:
            r3 = 0
            r1.setHiddenOnSocialProfile(r3)
        L13:
            com.apple.android.music.common.r r3 = r2.f42689d
            int r2 = r2.f42688c
            r3.o(r2, r1)
            return
    }
}
