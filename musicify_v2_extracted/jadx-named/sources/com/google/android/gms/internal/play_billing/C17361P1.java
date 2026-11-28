package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p047C3.C0532k;
import p149Gj.C1727r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17361P1 implements InterfaceC17376T1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17345L1 f55456a;

    /* JADX INFO: renamed from: b */
    public final boolean f55457b;

    public C17361P1(C1727r c1727r, InterfaceC17345L1 interfaceC17345L1) {
        this.f55457b = interfaceC17345L1 instanceof AbstractC17464m1;
        this.f55456a = interfaceC17345L1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: a */
    public final void mo21899a(Object obj) {
        C17430f2 c17430f2 = ((AbstractC17479p1) obj).zzc;
        if (c17430f2.f55551e) {
            c17430f2.f55551e = false;
        }
        ((AbstractC17464m1) obj).zzb.m22072c();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: b */
    public final void mo21900b(Object obj, Object obj2) {
        C17380U1.m21949o(obj, obj2);
        if (!this.f55457b || ((AbstractC17464m1) obj2).zzb.f55555a.isEmpty()) {
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: c */
    public final boolean mo21901c(AbstractC17479p1 abstractC17479p1, AbstractC17479p1 abstractC17479p2) {
        if (!abstractC17479p1.zzc.equals(abstractC17479p2.zzc)) {
            return false;
        }
        if (this.f55457b) {
            return ((AbstractC17464m1) abstractC17479p1).zzb.equals(((AbstractC17464m1) abstractC17479p2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: d */
    public final AbstractC17479p1 mo21902d() {
        InterfaceC17345L1 interfaceC17345L1 = this.f55456a;
        return interfaceC17345L1 instanceof AbstractC17479p1 ? ((AbstractC17479p1) interfaceC17345L1).m22137o() : interfaceC17345L1.mo21848m().m22111c();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: e */
    public final boolean mo21903e(Object obj) {
        ((AbstractC17464m1) obj).zzb.m22073e();
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: f */
    public final void mo21904f(Object obj, C17395Y0 c17395y0) throws IOException {
        Iterator itM22071b = ((AbstractC17464m1) obj).zzb.m22071b();
        if (itM22071b.hasNext()) {
            ((InterfaceC17434g1) ((Map.Entry) itM22071b.next()).getKey()).mo22061c();
            throw null;
        }
        C17430f2 c17430f2 = ((AbstractC17479p1) obj).zzc;
        for (int i10 = 0; i10 < c17430f2.f55547a; i10++) {
            int i11 = c17430f2.f55548b[i10] >>> 3;
            Object obj2 = c17430f2.f55549c[i10];
            c17395y0.getClass();
            boolean z10 = obj2 instanceof AbstractC17379U0;
            C17387W0 c17387w0 = c17395y0.f55504a;
            if (z10) {
                c17387w0.m21985s(11);
                c17387w0.m21984r(2, i11);
                c17387w0.m21972f(3, (AbstractC17379U0) obj2);
                c17387w0.m21985s(12);
            } else {
                c17387w0.m21985s(11);
                c17387w0.m21984r(2, i11);
                c17387w0.m21985s(26);
                c17387w0.m21980n((InterfaceC17345L1) obj2);
                c17387w0.m21985s(12);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: g */
    public final int mo21905g(AbstractC17479p1 abstractC17479p1) {
        C17430f2 c17430f2 = abstractC17479p1.zzc;
        int iM1025a = c17430f2.f55550d;
        if (iM1025a == -1) {
            iM1025a = 0;
            for (int i10 = 0; i10 < c17430f2.f55547a; i10++) {
                int i11 = c17430f2.f55548b[i10] >>> 3;
                AbstractC17379U0 abstractC17379U0 = (AbstractC17379U0) c17430f2.f55549c[i10];
                int iM21965v = C17387W0.m21965v(8);
                int iM21965v2 = C17387W0.m21965v(i11) + C17387W0.m21965v(16);
                int iM21965v3 = C17387W0.m21965v(24);
                int iMo21926f = abstractC17379U0.mo21926f();
                iM1025a += iM21965v + iM21965v + iM21965v2 + C0532k.m1025a(iMo21926f, iMo21926f, iM21965v3);
            }
            c17430f2.f55550d = iM1025a;
        }
        if (this.f55457b) {
            C17384V1 c17384v1 = ((AbstractC17464m1) abstractC17479p1).zzb.f55555a;
            if (c17384v1.f55511b > 0) {
                C17439h1.m22070g(c17384v1.m22021d(0));
                throw null;
            }
            Iterator it = c17384v1.m22019b().iterator();
            if (it.hasNext()) {
                C17439h1.m22070g((Map.Entry) it.next());
                throw null;
            }
        }
        return iM1025a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: h */
    public final int mo21906h(AbstractC17479p1 abstractC17479p1) {
        int iHashCode = abstractC17479p1.zzc.hashCode();
        if (!this.f55457b) {
            return iHashCode;
        }
        return ((AbstractC17464m1) abstractC17479p1).zzb.f55555a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: i */
    public final void mo21907i(Object obj, byte[] bArr, int i10, int i11, C17352N0 c17352n0) throws IOException {
        AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) obj;
        if (abstractC17479p1.zzc == C17430f2.f55546f) {
            abstractC17479p1.zzc = C17430f2.m22051b();
        }
        throw null;
    }
}
