package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3423n implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.BaseContentItem f41098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.C3413e f41099b;

    public ViewOnClickListenerC3423n(com.apple.android.music.common.actionsheet.C3413e r1, com.apple.android.music.model.BaseContentItem r2) {
            r0 = this;
            r0.<init>()
            r0.f41099b = r1
            r0.f41098a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r5) {
            r4 = this;
            com.apple.android.music.common.actionsheet.e r5 = r4.f41099b
            Ah.a r5 = r5.f40953f0
            com.apple.android.music.model.BaseContentItem r4 = r4.f41098a
            java.lang.String r0 = r4.getId()
            Xa.p r1 = Xa.p.f26160a
            java.lang.String r1 = "profileId"
            kotlin.jvm.internal.l.g(r0, r1)
            Xa.i r1 = new Xa.i
            r2 = 0
            r1.<init>(r0, r2)
            Xa.p r2 = Xa.p.f26160a
            r2.getClass()
            Xa.k r2 = new Xa.k
            java.lang.String r3 = "block"
            r2.<init>(r1, r3, r0)
            Mh.a r0 = new Mh.a
            r0.<init>(r2)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.Y r1 = new J4.Y
            r2 = 7
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            Hh.f r4 = r0.j(r1, r4)
            r5.c(r4)
            return
    }
}
