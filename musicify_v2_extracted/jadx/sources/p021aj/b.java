package p021aj;

import Yi.j;
import Yi.w;
import p109ej.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final a f29136A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final a f29137B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final a f29138C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f29139D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f29140E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final a f29141F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f29142G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f29143H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final a f29144I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final a f29145J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f29146K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final a f29147L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final a f29148M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final a f29149N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f29151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0336b f29153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0336b f29154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0336b f29155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f29156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f29157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f29158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f29159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f29160k;
    public static final a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f29161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f29162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f29163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0336b f29164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f29165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f29166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f29167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f29168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f29169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f29170v;
    public static final a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f29171x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f29172y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f29173z;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c<Boolean> {
        public final Boolean c(int i10) {
            return Boolean.valueOf(((1 << this.f29175a) & i10) != 0);
        }
    }

    /* JADX INFO: renamed from: aj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0336b<E extends i.a> extends c<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f29174c;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0336b(int i10, E[] eArr) {
            if (eArr == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            }
            int i11 = 1;
            int length = eArr.length - 1;
            if (length != 0) {
                for (int i12 = 31; i12 >= 0; i12--) {
                    if (((1 << i12) & length) != 0) {
                        i11 = 1 + i12;
                    }
                }
                throw new IllegalStateException("Empty enum: " + eArr.getClass());
            }
            super(i10, i11);
            this.f29174c = eArr;
        }

        public final Object c(int i10) {
            int i11 = (1 << this.f29176b) - 1;
            int i12 = this.f29175a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e10 : this.f29174c) {
                if (e10.getNumber() == i13) {
                    return e10;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29176b;

        public c(int i10, int i11) {
            this.f29175a = i10;
            this.f29176b = i11;
        }

        public static a a(c<?> cVar) {
            return new a(cVar.f29175a + cVar.f29176b, 1);
        }

        public static a b() {
            return new a(0, 1);
        }
    }

    static {
        a aVarB = c.b();
        f29150a = aVarB;
        f29151b = c.a(aVarB);
        a aVarB2 = c.b();
        f29152c = aVarB2;
        w[] wVarArrValues = w.values();
        int i10 = aVarB2.f29175a + aVarB2.f29176b;
        C0336b c0336b = new C0336b(i10, wVarArrValues);
        f29153d = c0336b;
        j[] jVarArrValues = j.values();
        int i11 = i10 + c0336b.f29176b;
        C0336b c0336b2 = new C0336b(i11, jVarArrValues);
        f29154e = c0336b2;
        Yi.b.c[] cVarArrValues = Yi.b.c.values();
        int i12 = c0336b2.f29176b;
        C0336b c0336b3 = new C0336b(i11 + i12, cVarArrValues);
        f29155f = c0336b3;
        a aVarA = c.a(c0336b3);
        f29156g = aVarA;
        a aVarA2 = c.a(aVarA);
        f29157h = aVarA2;
        a aVarA3 = c.a(aVarA2);
        f29158i = aVarA3;
        a aVarA4 = c.a(aVarA3);
        f29159j = aVarA4;
        a aVarA5 = c.a(aVarA4);
        f29160k = aVarA5;
        a aVarA6 = c.a(aVarA5);
        l = aVarA6;
        f29161m = c.a(aVarA6);
        a aVarA7 = c.a(c0336b);
        f29162n = aVarA7;
        f29163o = c.a(aVarA7);
        C0336b c0336b4 = new C0336b(i11 + i12, Yi.i.values());
        f29164p = c0336b4;
        a aVarA8 = c.a(c0336b4);
        f29165q = aVarA8;
        a aVarA9 = c.a(aVarA8);
        f29166r = aVarA9;
        a aVarA10 = c.a(aVarA9);
        f29167s = aVarA10;
        a aVarA11 = c.a(aVarA10);
        f29168t = aVarA11;
        a aVarA12 = c.a(aVarA11);
        f29169u = aVarA12;
        a aVarA13 = c.a(aVarA12);
        f29170v = aVarA13;
        a aVarA14 = c.a(aVarA13);
        w = aVarA14;
        f29171x = c.a(aVarA14);
        a aVarA15 = c.a(c0336b4);
        f29172y = aVarA15;
        a aVarA16 = c.a(aVarA15);
        f29173z = aVarA16;
        a aVarA17 = c.a(aVarA16);
        f29136A = aVarA17;
        a aVarA18 = c.a(aVarA17);
        f29137B = aVarA18;
        a aVarA19 = c.a(aVarA18);
        f29138C = aVarA19;
        a aVarA20 = c.a(aVarA19);
        f29139D = aVarA20;
        a aVarA21 = c.a(aVarA20);
        f29140E = aVarA21;
        a aVarA22 = c.a(aVarA21);
        f29141F = aVarA22;
        f29142G = c.a(aVarA22);
        a aVarA23 = c.a(aVarB2);
        f29143H = aVarA23;
        a aVarA24 = c.a(aVarA23);
        f29144I = aVarA24;
        f29145J = c.a(aVarA24);
        a aVarA25 = c.a(c0336b2);
        f29146K = aVarA25;
        a aVarA26 = c.a(aVarA25);
        f29147L = aVarA26;
        f29148M = c.a(aVarA26);
        f29149N = c.b();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
