package p757m1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p295O1.EnumC4300n;
import p741l1.C20115a;
import p786o1.C20952C;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20517f implements InterfaceC20511c, InterfaceC20514d0 {

    /* JADX INFO: renamed from: a */
    public final C20952C f66619a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20513d f66620b;

    /* JADX INFO: renamed from: c */
    public boolean f66621c;

    public C20517f(C20952C c20952c, InterfaceC20513d interfaceC20513d) {
        this.f66619a = c20952c;
        this.f66620b = interfaceC20513d;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: A1 */
    public final float mo6312A1(float f10) {
        return this.f66619a.getDensity() * f10;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: B */
    public final long mo6313B(float f10) {
        return this.f66619a.mo6313B(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: C */
    public final long mo6314C(long j10) {
        return this.f66619a.mo6314C(j10);
    }

    @Override // p757m1.InterfaceC20514d0
    /* JADX INFO: renamed from: G0 */
    public final InterfaceC20510b0 mo9770G0(int i10, int i11, Map<AbstractC20507a, Integer> map, InterfaceC21233l<? super AbstractC20556y0.a, Unit> interfaceC21233l) {
        return this.f66619a.mo9772e2(i10, i11, map, null, interfaceC21233l);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: H0 */
    public final float mo6315H0(long j10) {
        return this.f66619a.mo6315H0(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: K */
    public final float mo6316K(long j10) {
        return this.f66619a.mo6316K(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U */
    public final long mo6317U(float f10) {
        return this.f66619a.mo6317U(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U1 */
    public final long mo6318U1(long j10) {
        return this.f66619a.mo6318U1(j10);
    }

    @Override // p757m1.InterfaceC20514d0
    /* JADX INFO: renamed from: e2 */
    public final InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            C20115a.m26657b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C20515e(i10, i11, map, cVar, interfaceC21233l, this);
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f66619a.getDensity();
    }

    @Override // p757m1.InterfaceC20549v
    public final EnumC4300n getLayoutDirection() {
        return this.f66619a.f68382M.f68152c0;
    }

    @Override // p757m1.InterfaceC20549v
    /* JADX INFO: renamed from: k0 */
    public final boolean mo9773k0() {
        return false;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: q1 */
    public final float mo6322q1(int i10) {
        return this.f66619a.mo6322q1(i10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: r1 */
    public final float mo6323r1(float f10) {
        return f10 / this.f66619a.getDensity();
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: x0 */
    public final int mo6324x0(float f10) {
        return this.f66619a.mo6324x0(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f66619a.mo6325y1();
    }
}
