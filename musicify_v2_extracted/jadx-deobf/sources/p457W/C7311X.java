package p457W;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p108F.C1175B;
import p108F.C1217l;
import p295O1.EnumC4300n;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: W.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7311X implements InterfaceC7310W, InterfaceC20514d0 {

    /* JADX INFO: renamed from: a */
    public final C7290H f24764a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20485N0 f24765b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7298L f24766c;

    /* JADX INFO: renamed from: d */
    public final C1175B<List<InterfaceC20506Z>> f24767d;

    public C7311X(C7290H c7290h, InterfaceC20485N0 interfaceC20485N0) {
        this.f24764a = c7290h;
        this.f24765b = interfaceC20485N0;
        this.f24766c = (InterfaceC7298L) c7290h.f24723b.invoke();
        C1217l.m2119a();
        this.f24767d = new C1175B<>();
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: A1 */
    public final float mo6312A1(float f10) {
        return this.f24765b.mo6312A1(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: B */
    public final long mo6313B(float f10) {
        return this.f24765b.mo6313B(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: C */
    public final long mo6314C(long j10) {
        return this.f24765b.mo6314C(j10);
    }

    @Override // p757m1.InterfaceC20514d0
    /* JADX INFO: renamed from: G0 */
    public final InterfaceC20510b0 mo9770G0(int i10, int i11, Map<AbstractC20507a, Integer> map, InterfaceC21233l<? super AbstractC20556y0.a, Unit> interfaceC21233l) {
        return this.f24765b.mo9770G0(i10, i11, map, interfaceC21233l);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: H0 */
    public final float mo6315H0(long j10) {
        return this.f24765b.mo6315H0(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: K */
    public final float mo6316K(long j10) {
        return this.f24765b.mo6316K(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U */
    public final long mo6317U(float f10) {
        return this.f24765b.mo6317U(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U1 */
    public final long mo6318U1(long j10) {
        return this.f24765b.mo6318U1(j10);
    }

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC20506Z> m9771b(int i10) {
        C1175B<List<InterfaceC20506Z>> c1175b = this.f24767d;
        List<InterfaceC20506Z> listM2118b = c1175b.m2118b(i10);
        if (listM2118b != null) {
            return listM2118b;
        }
        InterfaceC7298L interfaceC7298L = this.f24766c;
        Object objMo8790f = interfaceC7298L.mo8790f(i10);
        List<InterfaceC20506Z> listMo27036S = this.f24765b.mo27036S(objMo8790f, this.f24764a.m9755a(objMo8790f, i10, interfaceC7298L.mo8789d(i10)));
        c1175b.m2002i(i10, listMo27036S);
        return listMo27036S;
    }

    @Override // p757m1.InterfaceC20514d0
    /* JADX INFO: renamed from: e2 */
    public final InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
        return this.f24765b.mo9772e2(i10, i11, map, cVar, interfaceC21233l);
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f24765b.getDensity();
    }

    @Override // p757m1.InterfaceC20549v
    public final EnumC4300n getLayoutDirection() {
        return this.f24765b.getLayoutDirection();
    }

    @Override // p757m1.InterfaceC20549v
    /* JADX INFO: renamed from: k0 */
    public final boolean mo9773k0() {
        return this.f24765b.mo9773k0();
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: q1 */
    public final float mo6322q1(int i10) {
        return this.f24765b.mo6322q1(i10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: r1 */
    public final float mo6323r1(float f10) {
        return this.f24765b.mo6323r1(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: x0 */
    public final int mo6324x0(float f10) {
        return this.f24765b.mo6324x0(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f24765b.mo6325y1();
    }
}
