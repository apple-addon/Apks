package p106Ei;

import ci.C10360c;
import com.apple.android.music.playback.model.PlaybackSource;

/* JADX INFO: renamed from: Ei.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1161p0 {

    /* JADX INFO: renamed from: a */
    public static final C10360c f3450a;

    /* JADX INFO: renamed from: Ei.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final a f3451d = new a("inherited", false);
    }

    /* JADX INFO: renamed from: Ei.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final b f3452d = new b("internal", false);
    }

    /* JADX INFO: renamed from: Ei.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final c f3453d = new c("invisible_fake", false);
    }

    /* JADX INFO: renamed from: Ei.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final d f3454d = new d("local", false);
    }

    /* JADX INFO: renamed from: Ei.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final e f3455d = new e("private", false);
    }

    /* JADX INFO: renamed from: Ei.p0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final f f3456d = new f("private_to_this", false);

        @Override // p106Ei.AbstractC1163q0
        /* JADX INFO: renamed from: s */
        public final String mo1915s() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: renamed from: Ei.p0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final g f3457d = new g("protected", true);
    }

    /* JADX INFO: renamed from: Ei.p0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final h f3458d = new h("public", true);
    }

    /* JADX INFO: renamed from: Ei.p0$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC1163q0 {

        /* JADX INFO: renamed from: d */
        public static final i f3459d = new i(PlaybackSource.UNKNOWN, false);
    }

    static {
        C10360c c10360c = new C10360c();
        c10360c.put(f.f3456d, 0);
        c10360c.put(e.f3455d, 0);
        c10360c.put(b.f3452d, 1);
        c10360c.put(g.f3457d, 1);
        c10360c.put(h.f3458d, 2);
        f3450a = c10360c.m14842b();
    }
}
