package Sb;

import S.C2062f1;
import S.InterfaceC2095v;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2166c implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ U4 f20056H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ O1.n f20057L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f20058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f20059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O1.c f20060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f20061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U0.d f20064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f20065h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f20066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f20067k;
    public final /* synthetic */ C2558y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ O1.h f20068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f20069y;

    public C2166c(float f10, float f11, O1.c cVar, p308oi.a aVar, String str, String str2, U0.d dVar, float f12, float f13, float f14, C2558y c2558y, O1.h hVar, p003a0.g gVar, U4 u9, O1.n nVar) {
        this.f20058a = f10;
        this.f20059b = f11;
        this.f20060c = cVar;
        this.f20061d = aVar;
        this.f20062e = str;
        this.f20063f = str2;
        this.f20064g = dVar;
        this.f20065h = f12;
        this.f20066j = f13;
        this.f20067k = f14;
        this.l = c2558y;
        this.f20068x = hVar;
        this.f20069y = gVar;
        this.f20056H = u9;
        this.f20057L = nVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float fD = BoxWithConstraints.d() * this.f20058a;
            float f10 = this.f20059b;
            float f11 = fD - (2 * f10);
            O1.n nVar = O1.n.Ltr;
            O1.n nVar2 = this.f20057L;
            O1.c cVar = this.f20060c;
            float fA1 = nVar2 == nVar ? cVar.A1((BoxWithConstraints.d() - fD) + f10) : cVar.A1(f10);
            O0.i iVarA = BoxWithConstraints.a(O0.i.a.f14365a, O0.c.a.f14341c);
            interfaceC6988n2.P(-270440553);
            final U0.d dVar = this.f20064g;
            boolean zO = interfaceC6988n2.O(dVar);
            final float f12 = this.f20065h;
            boolean zD = zO | interfaceC6988n2.d(f12);
            Object objA = interfaceC6988n2.A();
            if (zD || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: Sb.b
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        O1.c offset = (O1.c) obj;
                        kotlin.jvm.internal.l.g(offset, "$this$offset");
                        return new O1.j((((long) (offset.x0(f12) + p347qi.a.b(dVar.f21748d))) & 4294967295L) | (((long) 0) << 32));
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarS = C2062f1.s(S.O0.j(S.D0.a(iVarA, (p308oi.l) objA), 0.0f, 0.0f, this.f20059b, 0.0f, 11), f11);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.d() >> 32)) - fA1;
            float f13 = this.f20066j;
            D0.a(this.f20061d, this.f20062e, this.f20063f, Integer.valueOf(R.drawable.ic_classical_tooltip), iVarS, new Q(fIntBitsToFloat, f13, this.f20067k), S.O0.b(0.0f, f13, 0.0f, 0.0f, 13), this.l, this.f20068x, this.f20069y, this.f20056H, interfaceC6988n2, 0, 0);
        }
        return Unit.f62964a;
    }
}
