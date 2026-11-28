package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache f67103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o9.d.a f67104b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p157h5.a {
        @Override // p157h5.a
        public final void b(p316p5.b r1) {
                r0 = this;
                java.lang.String r0 = "database"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "ALTER TABLE cachedaudioanalysis ADD COLUMN hasFades INTEGER NOT NULL DEFAULT -1 "
                r1.F(r0)
                return
        }
    }

    static {
            o9.d$a r0 = new o9.d$a
            r1 = 3
            r2 = 4
            r0.<init>(r1, r2)
            p299o9.d.f67104b = r0
            return
    }

    public static final com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache a() {
            r0 = 0
            r1 = 1
            java.lang.Class<com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache> r2 = com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache.class
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r3.b(r2)
            monitor-enter(r2)
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r3 = p299o9.d.f67103a     // Catch: java.lang.Throwable -> L39
            if (r3 != 0) goto L3b
            lb.a r3 = Oc.c.h()     // Catch: java.lang.Throwable -> L39
            Ck.b0 r3 = r3.a()     // Catch: java.lang.Throwable -> L39
            java.lang.Object r3 = r3.f2301a     // Catch: java.lang.Throwable -> L39
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L39
            java.lang.Class<com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache> r4 = com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache.class
            java.lang.String r5 = "AudioAnalysisDB"
            androidx.room.w$a r3 = androidx.room.C2985t.a(r3, r4, r5)     // Catch: java.lang.Throwable -> L39
            h5.a[] r4 = new p157h5.a[r1]     // Catch: java.lang.Throwable -> L39
            o9.d$a r5 = p299o9.d.f67104b     // Catch: java.lang.Throwable -> L39
            r4[r0] = r5     // Catch: java.lang.Throwable -> L39
            r3.a(r4)     // Catch: java.lang.Throwable -> L39
            r3.f33825p = r0     // Catch: java.lang.Throwable -> L39
            r3.f33826q = r1     // Catch: java.lang.Throwable -> L39
            androidx.room.w r0 = r3.b()     // Catch: java.lang.Throwable -> L39
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r0 = (com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache) r0     // Catch: java.lang.Throwable -> L39
            p299o9.d.f67103a = r0     // Catch: java.lang.Throwable -> L39
            goto L3b
        L39:
            r0 = move-exception
            goto L4a
        L3b:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L39
            monitor-exit(r2)
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r0 = p299o9.d.f67103a
            if (r0 == 0) goto L43
            return r0
        L43:
            java.lang.String r0 = "INSTANCE"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L4a:
            monitor-exit(r2)
            throw r0
    }
}
