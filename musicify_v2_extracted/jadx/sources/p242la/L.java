package p242la;

import F7.m;
import F9.c;
import N8.d;
import U.InterfaceC2404d;
import U5.G;
import Z2.C2746c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p057cb.b1;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C5328d f63615H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f63617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Relationship f63620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63623h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Relationship f63625k;
    public final /* synthetic */ Relationship l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f63626x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Map<String, List<String>> f63627y;

    /* JADX WARN: Multi-variable type inference failed */
    public L(boolean z10, d dVar, int i10, String str, Relationship relationship, int i11, String str2, MediaEntity mediaEntity, MediaEntity mediaEntity2, Relationship relationship2, Relationship relationship3, String str3, Map<String, ? extends List<String>> map, C5328d c5328d) {
        this.f63616a = z10;
        this.f63617b = dVar;
        this.f63618c = i10;
        this.f63619d = str;
        this.f63620e = relationship;
        this.f63621f = i11;
        this.f63622g = str2;
        this.f63623h = mediaEntity;
        this.f63624j = mediaEntity2;
        this.f63625k = relationship2;
        this.l = relationship3;
        this.f63626x = str3;
        this.f63627y = map;
        this.f63615H = c5328d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [la.K] */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        a aVar;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-50613124);
            boolean z10 = this.f63616a;
            int i10 = this.f63618c;
            if (z10) {
                I.f(this.f63617b, c.a(i10, "featured/FEATURED_CONTENT#"), this.f63618c, this.f63619d, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-50604092);
            Relationship relationship = this.f63620e;
            boolean zI = I.i(relationship);
            final int i11 = this.f63621f;
            if (zI) {
                I.f(this.f63617b, I.n(i11), this.f63621f, this.f63622g, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-50594888);
            boolean zO = interfaceC6988n2.O(this.f63623h) | interfaceC6988n2.O(this.f63624j) | interfaceC6988n2.e(i10) | interfaceC6988n2.e(i11);
            Relationship relationship2 = this.f63625k;
            boolean zO2 = interfaceC6988n2.O(relationship) | zO | interfaceC6988n2.O(relationship2) | interfaceC6988n2.O(this.l) | interfaceC6988n2.O(this.f63626x);
            final Map<String, List<String>> map = this.f63627y;
            boolean zO3 = zO2 | interfaceC6988n2.O(map);
            Object objA = interfaceC6988n2.A();
            if (zO3 || objA == InterfaceC6988n.a.f86081a) {
                final Relationship relationship3 = this.f63620e;
                final String str = this.f63626x;
                boolean zL = I.l(relationship3, str, 0, 0);
                final C5328d c5328d = this.f63615H;
                final String str2 = this.f63622g;
                if (zL) {
                    final Relationship relationship4 = this.l;
                    aVar = new a() { // from class: la.J
                        @Override // p308oi.a
                        public final Object invoke() {
                            c5328d.f63898g.a("TOP_SONGS", relationship3, relationship4, str2, str, map);
                            return Unit.f62964a;
                        }
                    };
                } else {
                    aVar = null;
                }
                J j10 = aVar;
                k2 k2Var = new k2(this.f63623h, this.f63624j, new p011a9.q(c5328d, this.f63619d, i10), new b1(c5328d, i10, relationship2), new G(c5328d, 10), new m(c5328d, 12), new C2746c(i11, 2, c5328d, str2), new p() { // from class: la.K
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        Integer num2 = (Integer) obj;
                        int iIntValue2 = num2.intValue();
                        List list = (List) obj2;
                        l.g(list, "list");
                        c5328d.f63900i.invoke(Integer.valueOf(i11), relationship3, list.get(iIntValue2), num2);
                        return Unit.f62964a;
                    }
                }, j10, I.n(i11));
                interfaceC6988n2.t(k2Var);
                objA = k2Var;
            }
            interfaceC6988n2.J();
            f2.e((k2) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
