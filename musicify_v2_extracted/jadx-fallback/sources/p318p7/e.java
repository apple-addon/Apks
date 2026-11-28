package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.paging.AbstractC2935h.b<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f68150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p413u3.a f68151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p318p7.f f68152c;

    public e(java.util.List r2, p413u3.a r3) {
            r1 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f68150a = r2
            r1.f68151b = r3
            return
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final androidx.paging.AbstractC2935h<java.lang.Integer, com.apple.android.music.mediaapi.models.MediaEntity> a() {
            r3 = this;
            p7.f r0 = r3.f68152c
            if (r0 == 0) goto L5
            return r0
        L5:
            p7.f r0 = new p7.f
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f68150a
            u3.a r2 = r3.f68151b
            r0.<init>(r1, r2)
            r3.f68152c = r0
            return r0
    }
}
