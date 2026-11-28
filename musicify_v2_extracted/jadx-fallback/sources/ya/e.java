package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.airbnb.epoxy.b0<com.apple.android.music.v1, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.k f85126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85129d;

    public e(ya.k r1, com.apple.android.music.common.C3492t0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f85126a = r1
            r0.f85127b = r2
            r0.f85128c = r3
            r0.f85129d = r4
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, com.airbnb.epoxy.AbstractC3235l.a r8, int r9) {
            r6 = this;
            com.apple.android.music.v1 r7 = (com.apple.android.music.v1) r7
            com.airbnb.epoxy.l$a r8 = (com.airbnb.epoxy.AbstractC3235l.a) r8
            r7 = 0
            if (r8 == 0) goto La
            androidx.databinding.ViewDataBinding r8 = r8.f37500a
            goto Lb
        La:
            r8 = r7
        Lb:
            boolean r0 = r8 instanceof p338q8.Me
            if (r0 == 0) goto L12
            r7 = r8
            q8.Me r7 = (p338q8.Me) r7
        L12:
            if (r7 == 0) goto L33
            ya.k r8 = r6.f85126a
            int r3 = r8.b(r9)
            X8.f r0 = new X8.f
            com.apple.android.music.common.t0 r1 = r6.f85127b
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f85128c
            java.lang.String r4 = r6.f85129d
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.constraintlayout.widget.ConstraintLayout r6 = r7.f70586c0
            r6.setOnClickListener(r0)
            X8.g r0 = new X8.g
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setOnLongClickListener(r0)
        L33:
            return
    }
}
