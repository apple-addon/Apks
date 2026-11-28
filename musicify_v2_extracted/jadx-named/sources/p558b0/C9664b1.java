package p558b0;

import kotlin.jvm.internal.C19981l;
import p022B0.C0211b;
import p064Ck.C0674W;
import p108F.AbstractC1189P;
import p108F.C1181H;
import p108F.C1184K;
import p921w1.InterfaceC24253L;
import p984z0.C25506A0;
import p984z0.C25605n0;
import p984z0.C25611p0;

/* JADX INFO: renamed from: b0.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9664b1 {

    /* JADX INFO: renamed from: a */
    public final Object f35001a;

    /* JADX INFO: renamed from: b */
    public final Object f35002b;

    public C9664b1(C9676e1 c9676e1) {
        this.f35001a = c9676e1;
        this.f35002b = new C25506A0(-1);
    }

    /* JADX INFO: renamed from: b */
    public void m14013b(int i10) {
        ((C25506A0) this.f35002b).mo31949f(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public void m14014c(C25611p0 c25611p0) {
        V vM2072d = ((C1184K) this.f35002b).m2072d(c25611p0);
        if (vM2072d != 0) {
            boolean z10 = vM2072d instanceof C1181H;
            C1184K c1184k = (C1184K) this.f35001a;
            if (!z10) {
                C0211b.m400d(c1184k, (C25605n0) vM2072d, new C0674W(c25611p0, 9));
                return;
            }
            AbstractC1189P abstractC1189P = (AbstractC1189P) vM2072d;
            Object[] objArr = abstractC1189P.f3536a;
            int i10 = abstractC1189P.f3537b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                C19981l.m26523e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                C0211b.m400d(c1184k, (C25605n0) obj, new C0674W(c25611p0, 9));
            }
        }
    }

    public C9664b1() {
        this.f35001a = C0211b.m398b();
        this.f35002b = C0211b.m398b();
    }

    /* JADX INFO: renamed from: a */
    public void m14012a(InterfaceC24253L interfaceC24253L) {
    }
}
