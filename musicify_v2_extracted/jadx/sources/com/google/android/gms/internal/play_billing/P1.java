package com.google.android.gms.internal.play_billing;

import C3.C0993k;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P1 implements T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1 f54011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54012b;

    public P1(Gj.r rVar, L1 l10) {
        this.f54012b = l10 instanceof AbstractC4790m1;
        this.f54011a = l10;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void a(Object obj) {
        C4763f2 c4763f2 = ((AbstractC4802p1) obj).zzc;
        if (c4763f2.f54106e) {
            c4763f2.f54106e = false;
        }
        ((AbstractC4790m1) obj).zzb.c();
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void b(Object obj, Object obj2) {
        U1.o(obj, obj2);
        if (!this.f54012b || ((AbstractC4790m1) obj2).zzb.f54110a.isEmpty()) {
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean c(AbstractC4802p1 abstractC4802p1, AbstractC4802p1 abstractC4802p2) {
        if (!abstractC4802p1.zzc.equals(abstractC4802p2.zzc)) {
            return false;
        }
        if (this.f54012b) {
            return ((AbstractC4790m1) abstractC4802p1).zzb.equals(((AbstractC4790m1) abstractC4802p2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final AbstractC4802p1 d() {
        L1 l10 = this.f54011a;
        return l10 instanceof AbstractC4802p1 ? ((AbstractC4802p1) l10).o() : l10.m().c();
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean e(Object obj) {
        ((AbstractC4790m1) obj).zzb.e();
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void f(Object obj, Y0 y10) throws IOException {
        Iterator itB = ((AbstractC4790m1) obj).zzb.b();
        if (itB.hasNext()) {
            ((InterfaceC4766g1) ((Map.Entry) itB.next()).getKey()).c();
            throw null;
        }
        C4763f2 c4763f2 = ((AbstractC4802p1) obj).zzc;
        for (int i10 = 0; i10 < c4763f2.f54102a; i10++) {
            int i11 = c4763f2.f54103b[i10] >>> 3;
            Object obj2 = c4763f2.f54104c[i10];
            y10.getClass();
            boolean z10 = obj2 instanceof U0;
            W0 w10 = y10.f54059a;
            if (z10) {
                w10.s(11);
                w10.r(2, i11);
                w10.f(3, (U0) obj2);
                w10.s(12);
            } else {
                w10.s(11);
                w10.r(2, i11);
                w10.s(26);
                w10.n((L1) obj2);
                w10.s(12);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int g(AbstractC4802p1 abstractC4802p1) {
        C4763f2 c4763f2 = abstractC4802p1.zzc;
        int iA = c4763f2.f54105d;
        if (iA == -1) {
            iA = 0;
            for (int i10 = 0; i10 < c4763f2.f54102a; i10++) {
                int i11 = c4763f2.f54103b[i10] >>> 3;
                U0 u9 = (U0) c4763f2.f54104c[i10];
                int iV = W0.v(8);
                int iV2 = W0.v(i11) + W0.v(16);
                int iV3 = W0.v(24);
                int iF = u9.f();
                iA += iV + iV + iV2 + C0993k.a(iF, iF, iV3);
            }
            c4763f2.f54105d = iA;
        }
        if (this.f54012b) {
            V1 v9 = ((AbstractC4790m1) abstractC4802p1).zzb.f54110a;
            if (v9.f54066b > 0) {
                C4770h1.g(v9.d(0));
                throw null;
            }
            Iterator it = v9.b().iterator();
            if (it.hasNext()) {
                C4770h1.g((Map.Entry) it.next());
                throw null;
            }
        }
        return iA;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int h(AbstractC4802p1 abstractC4802p1) {
        int iHashCode = abstractC4802p1.zzc.hashCode();
        if (!this.f54012b) {
            return iHashCode;
        }
        return ((AbstractC4790m1) abstractC4802p1).zzb.f54110a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void i(Object obj, byte[] bArr, int i10, int i11, N0 n10) throws IOException {
        AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) obj;
        if (abstractC4802p1.zzc == C4763f2.f54101f) {
            abstractC4802p1.zzc = C4763f2.b();
        }
        throw null;
    }
}
