package p439V1;

import java.util.Arrays;

/* JADX INFO: renamed from: V1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7025g implements Comparable<C7025g> {

    /* JADX INFO: renamed from: a */
    public boolean f23659a;

    /* JADX INFO: renamed from: e */
    public float f23663e;

    /* JADX INFO: renamed from: j */
    public a f23667j;

    /* JADX INFO: renamed from: b */
    public int f23660b = -1;

    /* JADX INFO: renamed from: c */
    public int f23661c = -1;

    /* JADX INFO: renamed from: d */
    public int f23662d = 0;

    /* JADX INFO: renamed from: f */
    public boolean f23664f = false;

    /* JADX INFO: renamed from: g */
    public final float[] f23665g = new float[9];

    /* JADX INFO: renamed from: h */
    public final float[] f23666h = new float[9];

    /* JADX INFO: renamed from: k */
    public C7020b[] f23668k = new C7020b[16];

    /* JADX INFO: renamed from: l */
    public int f23669l = 0;

    /* JADX INFO: renamed from: x */
    public int f23670x = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: V1.g$a */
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

    public C7025g(a aVar) {
        this.f23667j = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m9522a(C7020b c7020b) {
        int i10 = 0;
        while (true) {
            int i11 = this.f23669l;
            if (i10 >= i11) {
                C7020b[] c7020bArr = this.f23668k;
                if (i11 >= c7020bArr.length) {
                    this.f23668k = (C7020b[]) Arrays.copyOf(c7020bArr, c7020bArr.length * 2);
                }
                C7020b[] c7020bArr2 = this.f23668k;
                int i12 = this.f23669l;
                c7020bArr2[i12] = c7020b;
                this.f23669l = i12 + 1;
                return;
            }
            if (this.f23668k[i10] == c7020b) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(C7025g c7025g) {
        return this.f23660b - c7025g.f23660b;
    }

    /* JADX INFO: renamed from: e */
    public final void m9523e(C7020b c7020b) {
        int i10 = this.f23669l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f23668k[i11] == c7020b) {
                while (i11 < i10 - 1) {
                    C7020b[] c7020bArr = this.f23668k;
                    int i12 = i11 + 1;
                    c7020bArr[i11] = c7020bArr[i12];
                    i11 = i12;
                }
                this.f23669l--;
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9524g() {
        this.f23667j = a.UNKNOWN;
        this.f23662d = 0;
        this.f23660b = -1;
        this.f23661c = -1;
        this.f23663e = 0.0f;
        this.f23664f = false;
        int i10 = this.f23669l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23668k[i11] = null;
        }
        this.f23669l = 0;
        this.f23670x = 0;
        this.f23659a = false;
        Arrays.fill(this.f23666h, 0.0f);
    }

    /* JADX INFO: renamed from: n */
    public final void m9525n(C7022d c7022d, float f10) {
        this.f23663e = f10;
        this.f23664f = true;
        int i10 = this.f23669l;
        this.f23661c = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23668k[i11].m9497h(c7022d, this, false);
        }
        this.f23669l = 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m9526o(C7022d c7022d, C7020b c7020b) {
        int i10 = this.f23669l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23668k[i11].mo9498i(c7022d, c7020b, false);
        }
        this.f23669l = 0;
    }

    public final String toString() {
        return "" + this.f23660b;
    }
}
