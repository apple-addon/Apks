package androidx.media3.exoplayer.drm;

import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f31914i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f31917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31922h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f31923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f31924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f31925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f31926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f31927e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f31928f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f31929g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f31930h;
    }

    static {
        a aVar = new a();
        aVar.f31923a = C.TIME_UNSET;
        aVar.f31924b = C.TIME_UNSET;
        aVar.f31925c = null;
        aVar.f31926d = C.TIME_UNSET;
        aVar.f31927e = -1L;
        aVar.f31929g = "";
        aVar.f31930h = "";
        aVar.f31928f = "";
        f31914i = new e(aVar);
    }

    public e(a aVar) {
        aVar.getClass();
        this.f31915a = aVar.f31923a;
        this.f31916b = aVar.f31924b;
        byte[] bArr = aVar.f31925c;
        this.f31917c = bArr == null ? new byte[0] : bArr;
        this.f31918d = aVar.f31926d;
        this.f31919e = aVar.f31927e;
        this.f31921g = aVar.f31929g;
        this.f31922h = aVar.f31930h;
        this.f31920f = aVar.f31928f;
    }

    public final a a() {
        a aVar = new a();
        aVar.f31923a = this.f31915a;
        aVar.f31924b = this.f31916b;
        aVar.f31925c = this.f31917c;
        aVar.f31926d = this.f31918d;
        aVar.f31927e = this.f31919e;
        aVar.f31929g = this.f31921g;
        aVar.f31930h = this.f31922h;
        aVar.f31928f = this.f31920f;
        return aVar;
    }
}
