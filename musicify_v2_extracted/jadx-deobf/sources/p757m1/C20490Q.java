package p757m1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p786o1.C21030v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20490Q implements InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66546a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f66547b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<AbstractC20507a, Integer> f66548c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c f66549d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20488P.c f66550e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20488P f66551f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<AbstractC20556y0.a, Unit> f66552g;

    public C20490Q(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, C20488P.c cVar2, C20488P c20488p, InterfaceC21233l interfaceC21233l) {
        this.f66546a = i10;
        this.f66547b = i11;
        this.f66548c = map;
        this.f66549d = cVar;
        this.f66550e = cVar2;
        this.f66551f = c20488p;
        this.f66552g = interfaceC21233l;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f66547b;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f66546a;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f66548c;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        C21030v.a aVar;
        boolean zMo9773k0 = this.f66550e.mo9773k0();
        InterfaceC21233l<AbstractC20556y0.a, Unit> interfaceC21233l = this.f66552g;
        C20488P c20488p = this.f66551f;
        if (!zMo9773k0 || (aVar = c20488p.f66516a.f68163i0.f68351c.f68484A0) == null) {
            interfaceC21233l.invoke(c20488p.f66516a.f68163i0.f68351c.f68226x);
        } else {
            interfaceC21233l.invoke(aVar.f68226x);
        }
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f66549d;
    }
}
