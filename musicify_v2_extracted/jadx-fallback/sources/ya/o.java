package ya;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements com.airbnb.epoxy.i0<com.apple.android.music.S0, com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya.t f85168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f85169b;

    public o(ya.t r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f85168a = r1
            r0.f85169b = r2
            return
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r0 = this;
            com.apple.android.music.S0 r1 = (com.apple.android.music.S0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            if (r3 != 0) goto Lf
            ya.t r1 = r0.f85168a
            Xa.b r1 = r1.f85147a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f85169b
            r1.a(r0)
        Lf:
            return
    }
}
