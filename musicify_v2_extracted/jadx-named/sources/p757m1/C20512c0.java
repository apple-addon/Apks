package p757m1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p786o1.AbstractC20970L;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20512c0 implements InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final int f66606a;

    /* JADX INFO: renamed from: b */
    public final int f66607b;

    /* JADX INFO: renamed from: c */
    public final Map<AbstractC20507a, Integer> f66608c;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c f66609d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f66610e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC20514d0 f66611f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<AbstractC20556y0.a, Unit> f66612g;

    public C20512c0(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC20514d0 interfaceC20514d0, InterfaceC21233l interfaceC21233l) {
        this.f66610e = i10;
        this.f66611f = interfaceC20514d0;
        this.f66612g = interfaceC21233l;
        this.f66606a = i10;
        this.f66607b = i11;
        this.f66608c = map;
        this.f66609d = cVar;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f66607b;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f66606a;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f66608c;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        InterfaceC20514d0 interfaceC20514d0 = this.f66611f;
        boolean z10 = interfaceC20514d0 instanceof AbstractC20970L;
        InterfaceC21233l<AbstractC20556y0.a, Unit> interfaceC21233l = this.f66612g;
        if (z10) {
            interfaceC21233l.invoke(((AbstractC20970L) interfaceC20514d0).f68226x);
            return;
        }
        interfaceC21233l.invoke(new C20477J0(this.f66610e, interfaceC20514d0.getLayoutDirection(), interfaceC20514d0.getDensity(), interfaceC20514d0.mo6325y1()));
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f66609d;
    }
}
