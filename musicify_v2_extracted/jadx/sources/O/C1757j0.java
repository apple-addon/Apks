package O;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import p291o1.C5571k;

/* JADX INFO: renamed from: O.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1757j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f14049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a.C0138a f14050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a.d f14051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a.c f14052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a.b f14053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f14054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Wi.v f14055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14056h = 9205357640488583168L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x1 f14057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1759k0 f14058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f14059k;
    public long l;

    /* JADX INFO: renamed from: O.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: O.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0138a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public EnumC0139a f14060a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f14061b;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: O.j0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class EnumC0139a {
                private static final /* synthetic */ p169hi.a $ENTRIES;
                private static final /* synthetic */ EnumC0139a[] $VALUES;
                public static final EnumC0139a No;
                public static final EnumC0139a NotInitialized;
                public static final EnumC0139a Yes;

                static {
                    EnumC0139a enumC0139a = new EnumC0139a("Yes", 0);
                    Yes = enumC0139a;
                    EnumC0139a enumC0139a2 = new EnumC0139a("No", 1);
                    No = enumC0139a2;
                    EnumC0139a enumC0139a3 = new EnumC0139a("NotInitialized", 2);
                    NotInitialized = enumC0139a3;
                    EnumC0139a[] enumC0139aArr = {enumC0139a, enumC0139a2, enumC0139a3};
                    $VALUES = enumC0139aArr;
                    $ENTRIES = C4609h0.e(enumC0139aArr);
                }

                public EnumC0139a() {
                    throw null;
                }

                public static EnumC0139a valueOf(String str) {
                    return (EnumC0139a) Enum.valueOf(EnumC0139a.class, str);
                }

                public static EnumC0139a[] values() {
                    return (EnumC0139a[]) $VALUES.clone();
                }
            }

            public C0138a() {
                this(0);
            }

            public C0138a(int i10) {
                this.f14060a = EnumC0139a.NotInitialized;
                this.f14061b = false;
            }
        }

        /* JADX INFO: renamed from: O.j0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p112f1.c f14062a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f14063b;
        }

        /* JADX INFO: renamed from: O.j0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p112f1.c f14064a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f14065b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f14066c;
        }

        /* JADX INFO: renamed from: O.j0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f14067a;
        }
    }

    /* JADX INFO: renamed from: O.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14068a;

        static {
            int[] iArr = new int[a.C0138a.EnumC0139a.values().length];
            try {
                iArr[a.C0138a.EnumC0139a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14068a = iArr;
        }
    }

    public C1757j0(T t9) {
        this.f14049a = t9;
        C1759k0 c1759k0 = new C1759k0();
        c1759k0.f14071b = new ArrayList();
        this.f14058j = c1759k0;
        C0 c10 = new C0();
        c10.f13715b = new ArrayList();
        this.f14059k = c10;
        this.l = 0L;
    }

    public static void c(C1757j0 c1757j0, p112f1.c cVar, long j10, long j11, int i10) {
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        a.c cVar2 = c1757j0.f14052d;
        if (cVar2 == null) {
            cVar2 = new a.c();
            cVar2.f14064a = null;
            cVar2.f14065b = Long.MAX_VALUE;
            cVar2.f14066c = false;
            c1757j0.f14052d = cVar2;
        }
        cVar2.f14064a = cVar;
        cVar2.f14065b = j10;
        x1 x1Var = c1757j0.f14057i;
        T t9 = c1757j0.f14049a;
        if (x1Var == null) {
            c1757j0.f14057i = new x1(t9.f13855Q);
        } else {
            x1Var.f14313a = t9.f13855Q;
            x1Var.f14314b = j11;
        }
        cVar2.f14066c = false;
        c1757j0.f14054f = cVar2;
    }

    public final void a() {
        a.C0138a c0138a = this.f14050b;
        if (c0138a == null) {
            c0138a = new a.C0138a(0);
            this.f14050b = c0138a;
        }
        c0138a.f14060a = a.C0138a.EnumC0139a.NotInitialized;
        c0138a.f14061b = false;
        this.f14054f = c0138a;
    }

    public final void b(p112f1.c cVar, long j10, x1 x1Var) {
        a.b bVar = this.f14053e;
        if (bVar == null) {
            bVar = new a.b();
            bVar.f14062a = null;
            bVar.f14063b = Long.MAX_VALUE;
            this.f14053e = bVar;
        }
        bVar.f14062a = cVar;
        bVar.f14063b = j10;
        x1Var.f14314b = 0L;
        this.f14054f = bVar;
    }

    public final Wi.v d() {
        Wi.v vVar = this.f14055g;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    public final void e(p112f1.c cVar, p112f1.b bVar, long j10) {
        T t9 = this.f14049a;
        long jY = C5571k.f(t9).y(0L);
        if (!U0.c.b(this.f14056h, 9205357640488583168L) && !U0.c.b(jY, this.f14056h)) {
            this.l = U0.c.f(this.l, U0.c.e(jY, this.f14056h));
        }
        this.f14056h = jY;
        D0 d10 = t9.f13855Q;
        kotlin.jvm.internal.l.d(d10);
        C1737a0.a aVar = C1737a0.f13929a;
        if (Math.abs(Float.intBitsToFloat((int) (d10 == D0.Vertical ? j10 & 4294967295L : j10 >> 32))) > 2.0f) {
            B3.h.c(d(), cVar, t9.f13855Q, bVar, this.f14058j, this.l);
            C0 c10 = this.f14059k;
            ArrayList arrayList = c10.f13715b;
            if (arrayList.size() == 3) {
                int i10 = c10.f13714a;
                c10.f13714a = i10 + 1;
                arrayList.set(i10, new U0.c(j10));
            } else {
                arrayList.add(new U0.c(j10));
            }
            if (c10.f13714a == 3) {
                c10.f13714a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((U0.c) arrayList.get(i11)).f21743a >> 32))));
            }
            float fR = (float) p042bi.v.R(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((U0.c) arrayList.get(i12)).f21743a & 4294967295L))));
            }
            t9.C2(new F.b((((long) Float.floatToRawIntBits((float) p042bi.v.R(arrayList3))) & 4294967295L) | (((long) Float.floatToRawIntBits(fR)) << 32), true));
        }
    }

    public final void f(p112f1.c cVar, p112f1.c cVar2, p112f1.b bVar, long j10) {
        if (this.f14055g == null) {
            this.f14055g = new Wi.v(1);
        }
        this.l = 0L;
        Wi.v vVarD = d();
        T t9 = this.f14049a;
        B3.h.c(vVarD, cVar, t9.f13855Q, bVar, this.f14058j, this.l);
        long jE = U0.c.e(B3.h.o(cVar2, t9.f13855Q, bVar), j10);
        if (t9.f13856T.invoke(new p173i1.I(1)).booleanValue()) {
            this.f14056h = C5571k.f(t9).y(0L);
            t9.C2(new F.c(jE));
        }
        C0 c10 = this.f14059k;
        c10.f13714a = 0;
        c10.f13715b.clear();
    }
}
