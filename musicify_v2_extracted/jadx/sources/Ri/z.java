package Ri;

import Ei.b0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends Hi.P {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f18447H;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ui.t f18448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qi.i f18449h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p065cj.e f18450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.i f18451k;
    public final C2026e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p408tj.i<List<p087dj.c>> f18452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Fi.g f18453y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18454a;

        static {
            int[] iArr = new int[Xi.a.EnumC0281a.values().length];
            try {
                iArr[Xi.a.EnumC0281a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Xi.a.EnumC0281a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18454a = iArr;
        }
    }

    static {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(z.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        f18447H = new p445vi.l[]{h3.g(xVar), H4.a.c(z.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, h3)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(Qi.i outerContext, Ui.t tVar) {
        kotlin.jvm.internal.l.g(outerContext, "outerContext");
        Qi.c cVar = outerContext.f15907a;
        super(cVar.f15887o, tVar.c());
        this.f18448g = tVar;
        Qi.i iVarE = D1.c.e(outerContext, this, null, 6);
        this.f18449h = iVarE;
        this.f18450j = Bf.d.d(cVar.f15877d.c().f74443c);
        Qi.c cVar2 = iVarE.f15907a;
        p408tj.c cVar3 = cVar2.f15874a;
        w wVar = new w(this, 0);
        cVar3.getClass();
        this.f18451k = new tj.c.h(cVar3, wVar);
        this.l = new C2026e(iVarE, tVar, this);
        x xVar = new x(this, 0);
        cVar3.getClass();
        this.f18452x = new p408tj.d(cVar3, xVar);
        this.f18453y = cVar2.f15894v.f13548c ? Fi.g.a.f4448a : D1.v.i(iVarE, tVar);
        cVar3.c(new y(this, 0));
    }

    @Override // Ck.b0, Fi.a
    public final Fi.g getAnnotations() {
        return this.f18453y;
    }

    @Override // Hi.P, Hi.AbstractC1220t, Ei.InterfaceC1081n
    public final b0 h() {
        return new Wi.v(this);
    }

    @Override // Ei.I
    public final p288nj.l l() {
        return this.l;
    }

    @Override // Hi.P, Hi.AbstractC1219s
    public final String toString() {
        return "Lazy Java package fragment: " + this.f6418e + " of module " + this.f18449h.f15907a.f15887o;
    }
}
