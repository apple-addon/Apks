package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.airbnb.epoxy.b0<com.apple.android.music.R0, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.k f85123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85125c;

    public d(ya.k r1, com.apple.android.music.common.C3492t0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = this;
            r0.<init>()
            r0.f85123a = r1
            r0.f85124b = r2
            r0.f85125c = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r1 = this;
            com.apple.android.music.R0 r2 = (com.apple.android.music.R0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            r2 = 0
            if (r3 == 0) goto La
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto Lb
        La:
            r3 = r2
        Lb:
            boolean r0 = r3 instanceof p338q8.Xb
            if (r0 == 0) goto L12
            r2 = r3
            q8.Xb r2 = (p338q8.Xb) r2
        L12:
            if (r2 == 0) goto L30
            ya.k r3 = r1.f85123a
            int r3 = r3.b(r4)
            ya.b r4 = new ya.b
            com.apple.android.music.common.t0 r0 = r1.f85124b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f85125c
            r4.<init>(r3, r0, r1)
            android.view.View r2 = r2.f30564d
            r2.setOnClickListener(r4)
            ya.c r4 = new ya.c
            r4.<init>(r3, r0, r1)
            r2.setOnLongClickListener(r4)
        L30:
            return
    }
}
