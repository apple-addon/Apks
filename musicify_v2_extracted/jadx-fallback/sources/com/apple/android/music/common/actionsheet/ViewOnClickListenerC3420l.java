package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3420l implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.BaseContentItem f40968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.C3413e f40970c;

    public ViewOnClickListenerC3420l(com.apple.android.music.common.actionsheet.C3413e r1, com.apple.android.music.model.BaseContentItem r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f40970c = r1
            r0.f40968a = r2
            r0.f40969b = r3
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r6) {
            r5 = this;
            com.apple.android.music.common.actionsheet.e r6 = r5.f40970c
            Ah.a r6 = r6.f40953f0
            com.apple.android.music.model.BaseContentItem r0 = r5.f40968a
            java.lang.String r1 = r0.getId()
            Xa.p r2 = Xa.p.f26160a
            java.lang.String r2 = "profileId"
            kotlin.jvm.internal.l.g(r1, r2)
            Xa.i r2 = new Xa.i
            r3 = 0
            r2.<init>(r1, r3)
            Xa.p r3 = Xa.p.f26160a
            r3.getClass()
            Xa.k r3 = new Xa.k
            java.lang.String r4 = "block"
            r3.<init>(r2, r4, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.common.actionsheet.k r2 = new com.apple.android.music.common.actionsheet.k
            int r3 = r5.f40969b
            r2.<init>(r5, r0, r3)
            com.apple.android.music.common.D0 r5 = new com.apple.android.music.common.D0
            r5.<init>()
            com.apple.android.music.common.D0$a r5 = r5.a()
            Hh.f r5 = r1.j(r2, r5)
            r6.c(r5)
            return
    }
}
