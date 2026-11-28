package p475xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends androidx.paging.AbstractC2935h.b<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f83686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.String> f83687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> f83688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p413u3.a f83689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f83690e;

    public a(java.lang.String r2, java.util.Map r3, androidx.lifecycle.MutableLiveData r4, p413u3.a r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "mPathQueryParams"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mPaginationStatusResult"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f83686a = r2
            r1.f83687b = r3
            r1.f83688c = r4
            r1.f83689d = r5
            r1.f83690e = r6
            return
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final androidx.paging.AbstractC2935h<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> a() {
            r6 = this;
            xa.b r0 = new xa.b
            java.util.Map<java.lang.String, java.lang.String> r2 = r6.f83687b
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r3 = r6.f83688c
            java.lang.String r1 = r6.f83686a
            u3.a r4 = r6.f83689d
            boolean r5 = r6.f83690e
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
