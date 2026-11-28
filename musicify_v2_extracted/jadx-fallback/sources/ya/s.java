package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements com.airbnb.epoxy.b0<com.apple.android.music.C1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.t f85179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85181c;

    public s(ya.t r1, com.apple.android.music.common.C3492t0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = this;
            r0.<init>()
            r0.f85179a = r1
            r0.f85180b = r2
            r0.f85181c = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r2 = this;
            com.apple.android.music.C1 r3 = (com.apple.android.music.C1) r3
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            r3 = 0
            if (r4 == 0) goto La
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto Lb
        La:
            r4 = r3
        Lb:
            boolean r0 = r4 instanceof p338q8.AbstractC5848cf
            if (r0 == 0) goto L12
            r3 = r4
            q8.cf r3 = (p338q8.AbstractC5848cf) r3
        L12:
            if (r3 == 0) goto L31
            ya.t r4 = r2.f85179a
            int r4 = r4.b(r5)
            com.apple.android.music.search.fragments.viewpager.z r5 = new com.apple.android.music.search.fragments.viewpager.z
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f85181c
            com.apple.android.music.common.t0 r2 = r2.f85180b
            r1 = 1
            r5.<init>(r4, r1, r2, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f72067b0
            r3.setOnClickListener(r5)
            com.apple.android.music.search.fragments.viewpager.A r5 = new com.apple.android.music.search.fragments.viewpager.A
            r5.<init>(r4, r1, r2, r0)
            r3.setOnLongClickListener(r5)
        L31:
            return
    }
}
