package p482xh;

import H0.h;
import O1.c;
import V0.f0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.V;

/* JADX INFO: renamed from: xh.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6877w extends n implements q<Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P<Object> f84100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f84101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f84102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f84104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f84105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f84106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f84107h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f84108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f84109k;
    public final /* synthetic */ h l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6877w(P p8, c cVar, float f10, boolean z10, f0 f0Var, long j10, long j11, float f11, float f12, h hVar, h hVar2) {
        super(3);
        this.f84100a = p8;
        this.f84101b = cVar;
        this.f84102c = f10;
        this.f84103d = z10;
        this.f84104e = f0Var;
        this.f84105f = j10;
        this.f84106g = j11;
        this.f84107h = f11;
        this.f84108j = f12;
        this.f84109k = hVar;
        this.l = hVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 14) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 4 : 2;
        }
        if ((iIntValue2 & 91) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.z(-1811412425);
            P<Object> p8 = this.f84100a;
            boolean zO = interfaceC6988n2.O(p8) | interfaceC6988n2.e(iIntValue);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new C6874t(p8, iIntValue);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.N();
            S s10 = V.f85954a;
            interfaceC6988n2.D((a) objA);
            Q<Object> q2 = p8.f83965a;
            interfaceC6988n2.z(-1811412120);
            boolean zE = interfaceC6988n2.e(iIntValue);
            c cVar = this.f84101b;
            boolean zO2 = zE | interfaceC6988n2.O(cVar) | interfaceC6988n2.O(p8);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C6876v(iIntValue, cVar, p8);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.N();
            N.c(q2, (l) objA2, this.f84102c, this.f84103d, this.f84104e, this.f84105f, this.f84106g, this.f84107h, this.f84108j, this.f84109k, this.l, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
