package androidx.media3.exoplayer.drm;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9206e {

    /* JADX INFO: renamed from: i */
    public static final C9206e f32390i;

    /* JADX INFO: renamed from: a */
    public final long f32391a;

    /* JADX INFO: renamed from: b */
    public final long f32392b;

    /* JADX INFO: renamed from: c */
    public final byte[] f32393c;

    /* JADX INFO: renamed from: d */
    public final long f32394d;

    /* JADX INFO: renamed from: e */
    public final long f32395e;

    /* JADX INFO: renamed from: f */
    public final String f32396f;

    /* JADX INFO: renamed from: g */
    public final String f32397g;

    /* JADX INFO: renamed from: h */
    public final String f32398h;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f32399a;

        /* JADX INFO: renamed from: b */
        public long f32400b;

        /* JADX INFO: renamed from: c */
        public byte[] f32401c;

        /* JADX INFO: renamed from: d */
        public long f32402d;

        /* JADX INFO: renamed from: e */
        public long f32403e;

        /* JADX INFO: renamed from: f */
        public String f32404f;

        /* JADX INFO: renamed from: g */
        public String f32405g;

        /* JADX INFO: renamed from: h */
        public String f32406h;
    }

    static {
        a aVar = new a();
        aVar.f32399a = C16311C.TIME_UNSET;
        aVar.f32400b = C16311C.TIME_UNSET;
        aVar.f32401c = null;
        aVar.f32402d = C16311C.TIME_UNSET;
        aVar.f32403e = -1L;
        aVar.f32405g = "";
        aVar.f32406h = "";
        aVar.f32404f = "";
        f32390i = new C9206e(aVar);
    }

    public C9206e(a aVar) {
        aVar.getClass();
        this.f32391a = aVar.f32399a;
        this.f32392b = aVar.f32400b;
        byte[] bArr = aVar.f32401c;
        this.f32393c = bArr == null ? new byte[0] : bArr;
        this.f32394d = aVar.f32402d;
        this.f32395e = aVar.f32403e;
        this.f32397g = aVar.f32405g;
        this.f32398h = aVar.f32406h;
        this.f32396f = aVar.f32404f;
    }

    /* JADX INFO: renamed from: a */
    public final a m12987a() {
        a aVar = new a();
        aVar.f32399a = this.f32391a;
        aVar.f32400b = this.f32392b;
        aVar.f32401c = this.f32393c;
        aVar.f32402d = this.f32394d;
        aVar.f32403e = this.f32395e;
        aVar.f32405g = this.f32397g;
        aVar.f32406h = this.f32398h;
        aVar.f32404f = this.f32396f;
        return aVar;
    }
}
