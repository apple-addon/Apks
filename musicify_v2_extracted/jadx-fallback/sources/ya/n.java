package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements com.airbnb.epoxy.b0<com.apple.android.music.S0, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.t f85164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f85165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85167d;

    public n(com.apple.android.music.common.C3492t0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, ya.t r4) {
            r0 = this;
            r0.<init>()
            r0.f85164a = r4
            r0.f85165b = r1
            r0.f85166c = r2
            r0.f85167d = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, com.airbnb.epoxy.AbstractC3235l.a r8, int r9) {
            r6 = this;
            com.apple.android.music.S0 r7 = (com.apple.android.music.S0) r7
            com.airbnb.epoxy.l$a r8 = (com.airbnb.epoxy.AbstractC3235l.a) r8
            r7 = 0
            if (r8 == 0) goto La
            androidx.databinding.ViewDataBinding r8 = r8.f37500a
            goto Lb
        La:
            r8 = r7
        Lb:
            boolean r0 = r8 instanceof p338q8.Zb
            if (r0 == 0) goto L12
            r7 = r8
            q8.Zb r7 = (p338q8.Zb) r7
        L12:
            if (r7 == 0) goto L34
            ya.t r8 = r6.f85164a
            int r3 = r8.b(r9)
            X8.k r0 = new X8.k
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f85166c
            com.apple.android.music.common.t0 r1 = r6.f85165b
            java.lang.String r4 = r6.f85167d
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            android.view.View r6 = r7.f30564d
            r6.setOnClickListener(r0)
            X8.l r0 = new X8.l
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setOnLongClickListener(r0)
        L34:
            return
    }
}
