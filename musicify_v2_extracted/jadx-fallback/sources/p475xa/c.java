package p475xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f83710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p475xa.b f83711b;

    public c(java.lang.String r1, boolean r2, p475xa.b r3) {
            r0 = this;
            Nj.D$a r1 = Nj.D.a.f13561a
            r0.f83710a = r2
            r0.f83711b = r3
            r0.<init>(r1)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
            r2 = this;
            boolean r3 = r2.f83710a
            if (r3 == 0) goto L59
            boolean r3 = r4 instanceof java.net.SocketTimeoutException
            xa.b r2 = r2.f83711b
            if (r3 != 0) goto L4a
            java.lang.Throwable r3 = r4.getCause()
            boolean r3 = r3 instanceof java.net.SocketTimeoutException
            if (r3 == 0) goto L13
            goto L4a
        L13:
            boolean r3 = r4 instanceof android.accounts.NetworkErrorException
            if (r3 != 0) goto L3b
            java.lang.Throwable r3 = r4.getCause()
            boolean r3 = r3 instanceof android.accounts.NetworkErrorException
            if (r3 != 0) goto L3b
            boolean r3 = r4 instanceof java.net.ConnectException
            if (r3 != 0) goto L3b
            java.lang.Throwable r3 = r4.getCause()
            boolean r3 = r3 instanceof java.net.ConnectException
            if (r3 == 0) goto L2c
            goto L3b
        L2c:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r2 = r2.f83694e
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3.<init>(r0, r1, r4)
            r2.postValue(r3)
            return
        L3b:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r2 = r2.f83694e
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NETWORK_FAIL
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3.<init>(r0, r1, r4)
            r2.postValue(r3)
            return
        L4a:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r2 = r2.f83694e
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3.<init>(r0, r1, r4)
            r2.postValue(r3)
            return
        L59:
            throw r4
    }
}
