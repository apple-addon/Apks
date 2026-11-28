package p501Y3;

import p112F3.C1255m;

/* JADX INFO: renamed from: Y3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7909e {

    /* JADX INFO: renamed from: a */
    public final a f26980a;

    /* JADX INFO: renamed from: b */
    public final a f26981b;

    /* JADX INFO: renamed from: c */
    public final int f26982c;

    /* JADX INFO: renamed from: d */
    public final boolean f26983d;

    /* JADX INFO: renamed from: Y3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final b[] f26984a;

        public a(b... bVarArr) {
            this.f26984a = bVarArr;
        }
    }

    /* JADX INFO: renamed from: Y3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f26985a;

        /* JADX INFO: renamed from: b */
        public final int f26986b;

        /* JADX INFO: renamed from: c */
        public final float[] f26987c;

        /* JADX INFO: renamed from: d */
        public final float[] f26988d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f26985a = i10;
            C1255m.m2200n(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f26987c = fArr;
            this.f26988d = fArr2;
            this.f26986b = i11;
        }
    }

    public C7909e(a aVar, a aVar2, int i10) {
        this.f26980a = aVar;
        this.f26981b = aVar2;
        this.f26982c = i10;
        this.f26983d = aVar == aVar2;
    }
}
