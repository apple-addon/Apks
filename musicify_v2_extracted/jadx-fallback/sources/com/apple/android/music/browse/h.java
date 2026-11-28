package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38371c;

    public /* synthetic */ h(int r1) {
            r0 = this;
            r0.f38371c = r1
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public int a(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            int r0 = r1.f38371c
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            int r1 = super.a(r2)
            return r1
        La:
            r1 = 2131560239(0x7f0d072f, float:1.8745845E38)
            return r1
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r1) {
            r0 = this;
            int r0 = r0.f38371c
            switch(r0) {
                case 0: goto L9;
                default: goto L5;
            }
        L5:
            r0 = 2131560239(0x7f0d072f, float:1.8745845E38)
            return r0
        L9:
            r0 = 1
            if (r1 == r0) goto L18
            r0 = 36
            if (r1 == r0) goto L18
            r0 = 42
            if (r1 == r0) goto L18
            r0 = 2131559318(0x7f0d0396, float:1.8743977E38)
            goto L1b
        L18:
            r0 = 2131560295(0x7f0d0767, float:1.8745958E38)
        L1b:
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r0.f38371c
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            int r0 = r2.getContentType()
            return r0
        La:
            int r0 = r2.getContentType()
            return r0
    }
}
