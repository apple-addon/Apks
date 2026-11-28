package p056ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static p056ca.a f36639b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.mediarouter.cast.CastManager f36640a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<ca.a> r1 = p056ca.a.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public a(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.player.mediarouter.cast.CastManager$Companion r0 = com.apple.android.music.player.mediarouter.cast.CastManager.Companion
            com.apple.android.music.player.mediarouter.cast.CastManager r2 = r0.getInstance(r2)
            r1.f36640a = r2
            return
    }
}
