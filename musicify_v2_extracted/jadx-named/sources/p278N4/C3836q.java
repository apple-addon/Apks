package p278N4;

import android.os.Bundle;

/* JADX INFO: renamed from: N4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3836q {

    /* JADX INFO: renamed from: a */
    public final int f13038a;

    /* JADX INFO: renamed from: b */
    public final boolean f13039b;

    /* JADX INFO: renamed from: c */
    public final boolean f13040c;

    /* JADX INFO: renamed from: d */
    public final boolean f13041d;

    /* JADX INFO: renamed from: e */
    public final boolean f13042e;

    /* JADX INFO: renamed from: f */
    public final Bundle f13043f;

    public C3836q(a aVar) {
        this.f13038a = aVar.f13044a;
        this.f13039b = aVar.f13045b;
        this.f13040c = aVar.f13046c;
        this.f13041d = aVar.f13047d;
        this.f13042e = aVar.f13048e;
        Bundle bundle = aVar.f13049f;
        this.f13043f = bundle == null ? Bundle.EMPTY : new Bundle(bundle);
    }

    /* JADX INFO: renamed from: N4.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f13044a;

        /* JADX INFO: renamed from: b */
        public boolean f13045b;

        /* JADX INFO: renamed from: c */
        public boolean f13046c;

        /* JADX INFO: renamed from: d */
        public boolean f13047d;

        /* JADX INFO: renamed from: e */
        public boolean f13048e;

        /* JADX INFO: renamed from: f */
        public final Bundle f13049f;

        public a() {
            this.f13044a = 1;
            this.f13045b = true;
        }

        public a(C3836q c3836q) {
            this.f13044a = c3836q.f13038a;
            this.f13046c = c3836q.f13040c;
            this.f13047d = c3836q.f13041d;
            this.f13045b = c3836q.f13039b;
            this.f13048e = c3836q.f13042e;
            Bundle bundle = c3836q.f13043f;
            this.f13049f = bundle == null ? null : new Bundle(bundle);
        }
    }
}
