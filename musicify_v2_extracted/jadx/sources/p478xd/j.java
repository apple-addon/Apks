package p478xd;

import p164hd.p;
import p303od.g;
import p303od.i;
import p303od.u;
import p323pd.e;
import p422ud.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f83815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f83816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.a f83817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f83818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p.b f83819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83820f;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83821a;

        static {
            int[] iArr = new int[p.a.values().length];
            f83821a = iArr;
            try {
                iArr[p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83821a[p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83821a[p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83821a[p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f83821a[p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f83821a[p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public j(u uVar, n nVar) {
        p.b bVarY;
        this.f83815a = uVar;
        this.f83816b = nVar;
        p.b bVarA = p.b.f59216e;
        p303od.a aVar = nVar.f76801d;
        if (aVar == null || (bVarY = aVar.y(nVar.f76802e)) == null) {
            bVarY = bVarA;
        } else if (bVarA != null) {
            bVarY = bVarA.a(bVarY);
        }
        uVar.h(nVar.f67365a.f67370b).getClass();
        bVarA = bVarY != null ? bVarY.a(bVarA) : bVarA;
        p.b bVar = uVar.f74290h.f74276a;
        this.f83819e = bVar == null ? bVarA : bVar.a(bVarA);
        this.f83820f = bVarA.f59217a == p.a.NON_DEFAULT;
        this.f83817c = uVar.c();
    }

    public final g a(p422ud.g gVar, boolean z10, g gVar2) throws i {
        p303od.a aVar = this.f83817c;
        g gVarA0 = aVar.a0(this.f83815a, gVar, gVar2);
        if (gVarA0 != gVar2) {
            Class<?> cls = gVarA0.f67370b;
            Class<?> cls2 = gVar2.f67370b;
            if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + gVar.getName() + "': class " + cls.getName() + " not a super-type of (declared) class " + cls2.getName());
            }
            gVar2 = gVarA0;
            z10 = true;
        }
        e.b bVarH = aVar.H(gVar);
        if (bVarH != null && bVarH != e.b.DEFAULT_TYPING) {
            z10 = bVarH == e.b.STATIC;
        }
        if (z10) {
            return gVar2.K1();
        }
        return null;
    }
}
