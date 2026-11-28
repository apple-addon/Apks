package Sb;

import X.C2677d;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G4 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f19509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H4 f19510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f19511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O.v1 f19512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f19515h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19517k;
    public final /* synthetic */ boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ float f19518x;

    public G4(float f10, C2677d c2677d, H4 h10, float f11, O.v1 v1Var, List list, int i10, String str, p308oi.q qVar, p308oi.p pVar, boolean z10, float f12) {
        this.f19508a = f10;
        this.f19509b = c2677d;
        this.f19510c = h10;
        this.f19511d = f11;
        this.f19512e = v1Var;
        this.f19513f = list;
        this.f19514g = i10;
        this.f19515h = str;
        this.f19516j = qVar;
        this.f19517k = pVar;
        this.l = z10;
        this.f19518x = f12;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.e.b bVar = O0.c.a.f14348j;
            S.T0 t0B = S.O0.b(this.f19508a, 0.0f, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 10);
            interfaceC6988n2.P(-1680982577);
            List<MediaEntity> list = this.f19513f;
            boolean zC = interfaceC6988n2.C(list);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Ck.H(list, 1);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            H0.h hVarC = H0.i.c(-945719059, true, new F4(this.f19514g, this.f19513f, this.f19515h, this.f19516j, this.f19517k, this.l, this.f19518x), interfaceC6988n2);
            H4 h10 = this.f19510c;
            X.A.a(this.f19509b, null, t0B, h10, 0, this.f19511d, bVar, this.f19512e, false, (p308oi.l) objA, null, null, null, hVarC, interfaceC6988n2, 1572864, 15122);
        }
        return Unit.f62964a;
    }
}
