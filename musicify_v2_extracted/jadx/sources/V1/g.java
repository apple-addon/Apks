package V1;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23357a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23361e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f23365j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23358b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23359c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23360d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23362f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f23363g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f23364h = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b[] f23366k = new b[16];
    public int l = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f23367x = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a CONSTANT;
        public static final a ERROR;
        public static final a SLACK;
        public static final a UNKNOWN;
        public static final a UNRESTRICTED;

        static {
            a aVar = new a("UNRESTRICTED", 0);
            UNRESTRICTED = aVar;
            a aVar2 = new a("CONSTANT", 1);
            CONSTANT = aVar2;
            a aVar3 = new a("SLACK", 2);
            SLACK = aVar3;
            a aVar4 = new a("ERROR", 3);
            ERROR = aVar4;
            a aVar5 = new a("UNKNOWN", 4);
            UNKNOWN = aVar5;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public g(a aVar) {
        this.f23365j = aVar;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.l;
            if (i10 >= i11) {
                b[] bVarArr = this.f23366k;
                if (i11 >= bVarArr.length) {
                    this.f23366k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f23366k;
                int i12 = this.l;
                bVarArr2[i12] = bVar;
                this.l = i12 + 1;
                return;
            }
            if (this.f23366k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(g gVar) {
        return this.f23358b - gVar.f23358b;
    }

    public final void e(b bVar) {
        int i10 = this.l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f23366k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f23366k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.l--;
                return;
            }
            i11++;
        }
    }

    public final void g() {
        this.f23365j = a.UNKNOWN;
        this.f23360d = 0;
        this.f23358b = -1;
        this.f23359c = -1;
        this.f23361e = 0.0f;
        this.f23362f = false;
        int i10 = this.l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23366k[i11] = null;
        }
        this.l = 0;
        this.f23367x = 0;
        this.f23357a = false;
        Arrays.fill(this.f23364h, 0.0f);
    }

    public final void n(d dVar, float f10) {
        this.f23361e = f10;
        this.f23362f = true;
        int i10 = this.l;
        this.f23359c = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23366k[i11].h(dVar, this, false);
        }
        this.l = 0;
    }

    public final void o(d dVar, b bVar) {
        int i10 = this.l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23366k[i11].i(dVar, bVar, false);
        }
        this.l = 0;
    }

    public final String toString() {
        return "" + this.f23358b;
    }
}
