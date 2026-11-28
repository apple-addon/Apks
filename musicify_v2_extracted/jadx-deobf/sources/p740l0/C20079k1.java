package p740l0;

import ai.C8531h;
import java.util.LinkedHashMap;
import java.util.Map;
import p067D1.AbstractC0751f;
import p295O1.C4287a;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p356R.C4907d;
import p388Sa.C5773J;
import p497Y.C7872f;
import p558b0.C9638T0;
import p558b0.C9697l1;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C21004i;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21026t;
import p808p1.C21471o0;
import p985z1.C25659Q;
import p985z1.C25665X;

/* JADX INFO: renamed from: l0.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20079k1 extends AbstractC21012m implements InterfaceC20950B, InterfaceC21026t, InterfaceC21002h {

    /* JADX INFO: renamed from: Q */
    public C20082l1 f64933Q;

    /* JADX INFO: renamed from: T */
    public boolean f64934T;

    /* JADX INFO: renamed from: U */
    public final C7872f f64935U;

    /* JADX INFO: renamed from: V */
    public Map<AbstractC20507a, Integer> f64936V;

    public C20079k1(C20082l1 c20082l1, C20085m1 c20085m1, C25665X c25665x, boolean z10, C9638T0 c9638t0) {
        this.f64933Q = c20082l1;
        this.f64934T = z10;
        C7872f c7872f = new C7872f(c20082l1.f64945g);
        m27774r2(c7872f);
        this.f64935U = c7872f;
        C20082l1 c20082l2 = this.f64933Q;
        c20082l2.getClass();
        boolean z11 = this.f64934T;
        boolean z12 = !z11;
        C20073i1 c20073i1 = c20082l2.f64939a;
        c20073i1.getClass();
        c20073i1.f64895a.setValue(new C20073i1.c(c20085m1, c25665x, z11, z12, c9638t0.f34899c == 4));
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        this.f64933Q.f64941c.setValue(abstractC20995d0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        C20082l1 c20082l1 = this.f64933Q;
        EnumC4300n layoutDirection = interfaceC20514d0.getLayoutDirection();
        AbstractC0751f.a aVar = (AbstractC0751f.a) C21004i.m27763a(this, C21471o0.f69654k);
        C20073i1 c20073i1 = c20082l1.f64939a;
        c20073i1.getClass();
        C20073i1.b bVar = new C20073i1.b(interfaceC20514d0, layoutDirection, aVar, j10);
        c20073i1.f64896b.setValue(bVar);
        C20073i1.c cVar = (C20073i1.c) c20073i1.f64895a.getValue();
        if (cVar == null) {
            C4907d.m7142d("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
            throw new C8531h();
        }
        C25659Q c25659qM26593e = c20073i1.m26593e(cVar, bVar);
        long j11 = c25659qM26593e.f88233c;
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.a.m6458b(i10, i10, i11, i11));
        this.f64933Q.f64944f.setValue(new C4292f(this.f64934T ? interfaceC20514d0.mo6322q1(C9697l1.m14029a(c25659qM26593e.f88232b.m32037b(0))) : 0));
        Map<AbstractC20507a, Integer> linkedHashMap = this.f64936V;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(C20509b.f66602a, Integer.valueOf(Math.round(c25659qM26593e.f88234d)));
        linkedHashMap.put(C20509b.f66603b, Integer.valueOf(Math.round(c25659qM26593e.f88235e)));
        this.f64936V = linkedHashMap;
        return interfaceC20514d0.mo9770G0(i10, i11, linkedHashMap, new C5773J(abstractC20556y0Mo27057z, 5));
    }
}
