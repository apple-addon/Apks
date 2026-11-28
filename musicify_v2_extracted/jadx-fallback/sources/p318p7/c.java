package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends androidx.paging.AbstractC2935h.b<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f68132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.repository.MediaApiResponse f68133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> f68134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> f68135d;

    public c(p413u3.a r2, com.apple.android.music.mediaapi.repository.MediaApiResponse r3, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4, androidx.lifecycle.MutableLiveData r5) {
            r1 = this;
            java.lang.String r0 = "queryCmd"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r4 = "playlistLoadLiveData"
            kotlin.jvm.internal.l.g(r5, r4)
            r1.<init>()
            r1.f68132a = r2
            r1.f68133b = r3
            r1.f68134c = r5
            return
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final androidx.paging.AbstractC2935h<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> a() {
            r4 = this;
            androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r4.f68135d
            if (r0 == 0) goto L5
            return r0
        L5:
            p7.d r0 = new p7.d
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r4.f68134c
            u3.a r2 = r4.f68132a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r4.f68133b
            r0.<init>(r2, r3, r1)
            r4.f68135d = r0
            return r0
    }
}
