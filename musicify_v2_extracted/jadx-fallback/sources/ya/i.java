package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.airbnb.epoxy.b0<com.apple.android.music.w1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.k f85140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f85144e;

    public i(ya.k r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.common.C3492t0 r3, java.lang.String r4, androidx.lifecycle.MutableLiveData<java.lang.String[]> r5) {
            r0 = this;
            r0.<init>()
            r0.f85140a = r1
            r0.f85141b = r2
            r0.f85142c = r3
            r0.f85143d = r4
            r0.f85144e = r5
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r11, com.airbnb.epoxy.AbstractC3235l.a r12, int r13) {
            r10 = this;
            com.apple.android.music.w1 r11 = (com.apple.android.music.w1) r11
            com.airbnb.epoxy.l$a r12 = (com.airbnb.epoxy.AbstractC3235l.a) r12
            r11 = 0
            if (r12 == 0) goto La
            androidx.databinding.ViewDataBinding r12 = r12.f37500a
            goto Lb
        La:
            r12 = r11
        Lb:
            boolean r0 = r12 instanceof p338q8.Oe
            if (r0 == 0) goto L12
            q8.Oe r12 = (p338q8.Oe) r12
            goto L13
        L12:
            r12 = r11
        L13:
            if (r12 == 0) goto L53
            ya.k r0 = r10.f85140a
            int r13 = r0.b(r13)
            ya.g r1 = new ya.g
            com.apple.android.music.common.t0 r2 = r10.f85142c
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r10.f85141b
            java.lang.String r4 = r10.f85143d
            r1.<init>(r2, r3, r13, r4)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r12.f70769a0
            r5.setOnClickListener(r1)
            ya.h r1 = new ya.h
            r1.<init>(r2, r3, r13, r4)
            r5.setOnLongClickListener(r1)
            java.lang.Long r13 = r3.getPersistentId()
            if (r13 == 0) goto L53
            androidx.lifecycle.C r13 = r0.f85148b
            r12.g0(r13)
            com.apple.android.music.model.CollectionItemView r5 = r3.toCollectionItemView(r11)
            if (r5 == 0) goto L53
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r4 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r10.f85144e
            r8 = 4
            r9 = 0
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            com.apple.android.music.common.N r10 = com.apple.android.music.common.N.INSTANCE
            r10.w(r4)
        L53:
            return
    }
}
