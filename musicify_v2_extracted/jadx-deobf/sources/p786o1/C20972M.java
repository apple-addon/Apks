package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20972M implements InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68238b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<AbstractC20507a, Integer> f68239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c f68240d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<AbstractC20556y0.a, Unit> f68241e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20970L f68242f;

    public C20972M(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l, AbstractC20970L abstractC20970L) {
        this.f68237a = i10;
        this.f68238b = i11;
        this.f68239c = map;
        this.f68240d = cVar;
        this.f68241e = interfaceC21233l;
        this.f68242f = abstractC20970L;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f68238b;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f68237a;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f68239c;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        this.f68241e.invoke(this.f68242f.f68226x);
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f68240d;
    }
}
