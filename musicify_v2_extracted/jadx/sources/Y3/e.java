package Y3;

import F3.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26625d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b[] f26626a;

        public a(b... bVarArr) {
            this.f26626a = bVarArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f26629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f26630d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f26627a = i10;
            m.n(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f26629c = fArr;
            this.f26630d = fArr2;
            this.f26628b = i11;
        }
    }

    public e(a aVar, a aVar2, int i10) {
        this.f26622a = aVar;
        this.f26623b = aVar2;
        this.f26624c = i10;
        this.f26625d = aVar == aVar2;
    }
}
