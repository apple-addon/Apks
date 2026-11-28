package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.airbnb.epoxy.b0<com.apple.android.music.T0, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.t f85175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85178d;

    public r(com.apple.android.music.common.C3492t0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, ya.t r4) {
            r0 = this;
            r0.<init>()
            r0.f85175a = r4
            r0.f85176b = r2
            r0.f85177c = r1
            r0.f85178d = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r8, com.airbnb.epoxy.AbstractC3235l.a r9, int r10) {
            r7 = this;
            com.apple.android.music.T0 r8 = (com.apple.android.music.T0) r8
            com.airbnb.epoxy.l$a r9 = (com.airbnb.epoxy.AbstractC3235l.a) r9
            r8 = 0
            if (r9 == 0) goto La
            androidx.databinding.ViewDataBinding r9 = r9.f37500a
            goto Lb
        La:
            r9 = r8
        Lb:
            boolean r0 = r9 instanceof p338q8.AbstractC5845cc
            if (r0 == 0) goto L12
            r8 = r9
            q8.cc r8 = (p338q8.AbstractC5845cc) r8
        L12:
            if (r8 == 0) goto L75
            ya.t r9 = r7.f85175a
            int r3 = r9.b(r10)
            q8.ye r10 = r8.f72022X
            if (r10 == 0) goto L25
            android.view.View r0 = r10.f30564d
            if (r0 != 0) goto L23
            goto L25
        L23:
            r6 = r0
            goto L2d
        L25:
            java.lang.String r0 = "getRoot(...)"
            android.view.View r1 = r8.f30564d
            kotlin.jvm.internal.l.f(r1, r0)
            r6 = r1
        L2d:
            X8.m r0 = new X8.m
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f85176b
            com.apple.android.music.common.t0 r1 = r7.f85177c
            java.lang.String r4 = r7.f85178d
            r0.<init>(r1, r2, r3, r4)
            r6.setOnClickListener(r0)
            X8.n r0 = new X8.n
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setOnLongClickListener(r0)
            if (r10 == 0) goto L4a
            com.apple.android.music.common.SwipingTrackActionButton r7 = r10.f73978g0
            if (r7 != 0) goto L4c
        L4a:
            com.apple.android.music.common.SwipingTrackActionButton r7 = r8.f72033i0
        L4c:
            if (r7 == 0) goto L51
            r7.setMediaEntity(r2)
        L51:
            if (r10 == 0) goto L57
            android.widget.ImageView r7 = r10.f73974c0
            if (r7 != 0) goto L59
        L57:
            com.apple.android.music.common.views.TintableImageView r7 = r8.f72028d0
        L59:
            if (r7 == 0) goto L63
            ya.p r0 = new ya.p
            r0.<init>(r3, r1, r2)
            r7.setOnClickListener(r0)
        L63:
            if (r10 == 0) goto L69
            com.apple.android.music.common.views.CustomCheckBox r7 = r10.f73975d0
            if (r7 != 0) goto L6b
        L69:
            com.apple.android.music.common.views.CustomCheckBox r7 = r8.f72030f0
        L6b:
            if (r7 == 0) goto L75
            ya.q r8 = new ya.q
            r8.<init>(r9, r2)
            r7.setOnCheckedChangeListener(r8)
        L75:
            return
    }
}
