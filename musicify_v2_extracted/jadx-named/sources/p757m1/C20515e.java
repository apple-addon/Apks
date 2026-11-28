package p757m1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20515e implements InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final int f66613a;

    /* JADX INFO: renamed from: b */
    public final int f66614b;

    /* JADX INFO: renamed from: c */
    public final Map<AbstractC20507a, Integer> f66615c;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c f66616d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<AbstractC20556y0.a, Unit> f66617e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20517f f66618f;

    public C20515e(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l, C20517f c20517f) {
        this.f66617e = interfaceC21233l;
        this.f66618f = c20517f;
        this.f66613a = i10;
        this.f66614b = i11;
        this.f66615c = map;
        this.f66616d = cVar;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f66614b;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f66613a;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f66615c;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        this.f66617e.invoke(this.f66618f.f66619a.f68226x);
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f66616d;
    }
}
