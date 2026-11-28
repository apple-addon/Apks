package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements p308oi.l<java.lang.Boolean, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f46334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f46335c;

    public a1(com.apple.android.music.model.CollectionItemView r1, J4.C1483x r2, androidx.lifecycle.C r3) {
            r0 = this;
            r0.<init>()
            r0.f46333a = r1
            r0.f46334b = r2
            r0.f46335c = r3
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Boolean r5) {
            r4 = this;
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L39
            com.apple.android.music.model.CollectionItemView r5 = r4.f46333a
            java.lang.String r0 = r5.getTitle()
            com.apple.android.music.model.PlaybackItem r5 = (com.apple.android.music.model.PlaybackItem) r5
            java.lang.String r5 = r5.getArtistName()
            java.lang.String r1 = "title"
            kotlin.jvm.internal.l.g(r0, r1)
            J4.x r1 = r4.f46334b
            r2 = 0
            androidx.lifecycle.C r4 = r4.f46335c
            if (r4 == 0) goto L2e
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.utils.n0 r3 = new com.apple.android.music.utils.n0
            r3.<init>(r1, r0, r5, r2)
            r5 = 3
            Nj.J0 r2 = Nj.C1699g.c(r4, r2, r2, r3, r5)
        L2e:
            if (r2 == 0) goto L39
            I.g1 r4 = new I.g1
            r5 = 6
            r4.<init>(r5)
            r2.G(r4)
        L39:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
