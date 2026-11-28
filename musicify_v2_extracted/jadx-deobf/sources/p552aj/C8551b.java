package p552aj;

import p515Yi.C7997b;
import p515Yi.EnumC8004i;
import p515Yi.EnumC8005j;
import p515Yi.EnumC8018w;
import p626ej.C18321i;

/* JADX INFO: renamed from: aj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8551b {

    /* JADX INFO: renamed from: A */
    public static final a f29550A;

    /* JADX INFO: renamed from: B */
    public static final a f29551B;

    /* JADX INFO: renamed from: C */
    public static final a f29552C;

    /* JADX INFO: renamed from: D */
    public static final a f29553D;

    /* JADX INFO: renamed from: E */
    public static final a f29554E;

    /* JADX INFO: renamed from: F */
    public static final a f29555F;

    /* JADX INFO: renamed from: G */
    public static final a f29556G;

    /* JADX INFO: renamed from: H */
    public static final a f29557H;

    /* JADX INFO: renamed from: I */
    public static final a f29558I;

    /* JADX INFO: renamed from: J */
    public static final a f29559J;

    /* JADX INFO: renamed from: K */
    public static final a f29560K;

    /* JADX INFO: renamed from: L */
    public static final a f29561L;

    /* JADX INFO: renamed from: M */
    public static final a f29562M;

    /* JADX INFO: renamed from: N */
    public static final a f29563N;

    /* JADX INFO: renamed from: a */
    public static final a f29564a;

    /* JADX INFO: renamed from: b */
    public static final a f29565b;

    /* JADX INFO: renamed from: c */
    public static final a f29566c;

    /* JADX INFO: renamed from: d */
    public static final b f29567d;

    /* JADX INFO: renamed from: e */
    public static final b f29568e;

    /* JADX INFO: renamed from: f */
    public static final b f29569f;

    /* JADX INFO: renamed from: g */
    public static final a f29570g;

    /* JADX INFO: renamed from: h */
    public static final a f29571h;

    /* JADX INFO: renamed from: i */
    public static final a f29572i;

    /* JADX INFO: renamed from: j */
    public static final a f29573j;

    /* JADX INFO: renamed from: k */
    public static final a f29574k;

    /* JADX INFO: renamed from: l */
    public static final a f29575l;

    /* JADX INFO: renamed from: m */
    public static final a f29576m;

    /* JADX INFO: renamed from: n */
    public static final a f29577n;

    /* JADX INFO: renamed from: o */
    public static final a f29578o;

    /* JADX INFO: renamed from: p */
    public static final b f29579p;

    /* JADX INFO: renamed from: q */
    public static final a f29580q;

    /* JADX INFO: renamed from: r */
    public static final a f29581r;

    /* JADX INFO: renamed from: s */
    public static final a f29582s;

    /* JADX INFO: renamed from: t */
    public static final a f29583t;

    /* JADX INFO: renamed from: u */
    public static final a f29584u;

    /* JADX INFO: renamed from: v */
    public static final a f29585v;

    /* JADX INFO: renamed from: w */
    public static final a f29586w;

    /* JADX INFO: renamed from: x */
    public static final a f29587x;

    /* JADX INFO: renamed from: y */
    public static final a f29588y;

    /* JADX INFO: renamed from: z */
    public static final a f29589z;

    /* JADX INFO: renamed from: aj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c<Boolean> {
        /* JADX INFO: renamed from: c */
        public final Boolean m11037c(int i10) {
            return Boolean.valueOf(((1 << this.f29591a) & i10) != 0);
        }
    }

    /* JADX INFO: renamed from: aj.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<E extends C18321i.a> extends c<E> {

        /* JADX INFO: renamed from: c */
        public final E[] f29590c;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(int i10, E[] eArr) {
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
            this.f29590c = eArr;
        }

        /* JADX INFO: renamed from: c */
        public final Object m11038c(int i10) {
            int i11 = (1 << this.f29592b) - 1;
            int i12 = this.f29591a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e10 : this.f29590c) {
                if (e10.getNumber() == i13) {
                    return e10;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: aj.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> {

        /* JADX INFO: renamed from: a */
        public final int f29591a;

        /* JADX INFO: renamed from: b */
        public final int f29592b;

        public c(int i10, int i11) {
            this.f29591a = i10;
            this.f29592b = i11;
        }

        /* JADX INFO: renamed from: a */
        public static a m11039a(c<?> cVar) {
            return new a(cVar.f29591a + cVar.f29592b, 1);
        }

        /* JADX INFO: renamed from: b */
        public static a m11040b() {
            return new a(0, 1);
        }
    }

    static {
        a aVarM11040b = c.m11040b();
        f29564a = aVarM11040b;
        f29565b = c.m11039a(aVarM11040b);
        a aVarM11040b2 = c.m11040b();
        f29566c = aVarM11040b2;
        EnumC8018w[] enumC8018wArrValues = EnumC8018w.values();
        int i10 = aVarM11040b2.f29591a + aVarM11040b2.f29592b;
        b bVar = new b(i10, enumC8018wArrValues);
        f29567d = bVar;
        EnumC8005j[] enumC8005jArrValues = EnumC8005j.values();
        int i11 = i10 + bVar.f29592b;
        b bVar2 = new b(i11, enumC8005jArrValues);
        f29568e = bVar2;
        C7997b.c[] cVarArrValues = C7997b.c.values();
        int i12 = bVar2.f29592b;
        b bVar3 = new b(i11 + i12, cVarArrValues);
        f29569f = bVar3;
        a aVarM11039a = c.m11039a(bVar3);
        f29570g = aVarM11039a;
        a aVarM11039a2 = c.m11039a(aVarM11039a);
        f29571h = aVarM11039a2;
        a aVarM11039a3 = c.m11039a(aVarM11039a2);
        f29572i = aVarM11039a3;
        a aVarM11039a4 = c.m11039a(aVarM11039a3);
        f29573j = aVarM11039a4;
        a aVarM11039a5 = c.m11039a(aVarM11039a4);
        f29574k = aVarM11039a5;
        a aVarM11039a6 = c.m11039a(aVarM11039a5);
        f29575l = aVarM11039a6;
        f29576m = c.m11039a(aVarM11039a6);
        a aVarM11039a7 = c.m11039a(bVar);
        f29577n = aVarM11039a7;
        f29578o = c.m11039a(aVarM11039a7);
        b bVar4 = new b(i11 + i12, EnumC8004i.values());
        f29579p = bVar4;
        a aVarM11039a8 = c.m11039a(bVar4);
        f29580q = aVarM11039a8;
        a aVarM11039a9 = c.m11039a(aVarM11039a8);
        f29581r = aVarM11039a9;
        a aVarM11039a10 = c.m11039a(aVarM11039a9);
        f29582s = aVarM11039a10;
        a aVarM11039a11 = c.m11039a(aVarM11039a10);
        f29583t = aVarM11039a11;
        a aVarM11039a12 = c.m11039a(aVarM11039a11);
        f29584u = aVarM11039a12;
        a aVarM11039a13 = c.m11039a(aVarM11039a12);
        f29585v = aVarM11039a13;
        a aVarM11039a14 = c.m11039a(aVarM11039a13);
        f29586w = aVarM11039a14;
        f29587x = c.m11039a(aVarM11039a14);
        a aVarM11039a15 = c.m11039a(bVar4);
        f29588y = aVarM11039a15;
        a aVarM11039a16 = c.m11039a(aVarM11039a15);
        f29589z = aVarM11039a16;
        a aVarM11039a17 = c.m11039a(aVarM11039a16);
        f29550A = aVarM11039a17;
        a aVarM11039a18 = c.m11039a(aVarM11039a17);
        f29551B = aVarM11039a18;
        a aVarM11039a19 = c.m11039a(aVarM11039a18);
        f29552C = aVarM11039a19;
        a aVarM11039a20 = c.m11039a(aVarM11039a19);
        f29553D = aVarM11039a20;
        a aVarM11039a21 = c.m11039a(aVarM11039a20);
        f29554E = aVarM11039a21;
        a aVarM11039a22 = c.m11039a(aVarM11039a21);
        f29555F = aVarM11039a22;
        f29556G = c.m11039a(aVarM11039a22);
        a aVarM11039a23 = c.m11039a(aVarM11040b2);
        f29557H = aVarM11039a23;
        a aVarM11039a24 = c.m11039a(aVarM11039a23);
        f29558I = aVarM11039a24;
        f29559J = c.m11039a(aVarM11039a24);
        a aVarM11039a25 = c.m11039a(bVar2);
        f29560K = aVarM11039a25;
        a aVarM11039a26 = c.m11039a(aVarM11039a25);
        f29561L = aVarM11039a26;
        f29562M = c.m11039a(aVarM11039a26);
        f29563N = c.m11040b();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11036a(int i10) {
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
