package Ei;

import com.apple.android.music.playback.model.PlaybackSource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p064ci.c f3442a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f3443d = new a("inherited", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f3444d = new b("internal", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f3445d = new c("invisible_fake", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f3446d = new d("local", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f3447d = new e("private", false);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f3448d = new f("private_to_this", false);

        @Override // Ei.q0
        public final String s() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final g f3449d = new g("protected", true);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final h f3450d = new h("public", true);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f3451d = new i(PlaybackSource.UNKNOWN, false);
    }

    static {
        p064ci.c cVar = new p064ci.c();
        cVar.put(f.f3448d, 0);
        cVar.put(e.f3447d, 0);
        cVar.put(b.f3444d, 1);
        cVar.put(g.f3449d, 1);
        cVar.put(h.f3450d, 2);
        f3442a = cVar.b();
    }
}
