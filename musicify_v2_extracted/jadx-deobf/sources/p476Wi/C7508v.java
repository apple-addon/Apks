package p476Wi;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p106Ei.InterfaceC1133b0;
import p210Ji.C2933e;
import p295O1.C4305s;
import p375Ri.C5483z;
import p703j1.C19259b;
import p741l1.C20115a;
import p920w0.EnumC24162o4;

/* JADX INFO: renamed from: Wi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7508v implements InterfaceC1133b0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25486b;

    /* JADX INFO: renamed from: c */
    public final Object f25487c;

    public C7508v(C5483z packageFragment) {
        this.f25486b = 0;
        C19981l.m26525g(packageFragment, "packageFragment");
        this.f25487c = packageFragment;
    }

    /* JADX INFO: renamed from: b */
    public void m9958b(EnumC24162o4 enumC24162o4, float f10) {
        ((LinkedHashMap) this.f25487c).put(enumC24162o4, Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: c */
    public long m9959c(long j10) {
        C19259b c19259b = (C19259b) this.f25487c;
        c19259b.getClass();
        if (C4305s.m6526b(j10) <= 0.0f || C4305s.m6527c(j10) <= 0.0f) {
            C20115a.m26657b("maximumVelocity should be a positive value. You specified=" + ((Object) C4305s.m6531g(j10)));
        }
        return C2933e.m4756b(c19259b.f61552a.m25617b(C4305s.m6526b(j10)), c19259b.f61553b.m25617b(C4305s.m6527c(j10)));
    }

    public String toString() {
        switch (this.f25486b) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                C5483z c5483z = (C5483z) this.f25487c;
                sb2.append(c5483z);
                sb2.append(": ");
                c5483z.getClass();
                sb2.append(((Map) C0767v.m1395f(c5483z.f18691k, C5483z.f18687H[0])).keySet());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C7508v(int i10) {
        this.f25486b = i10;
        switch (i10) {
            case 2:
                this.f25487c = new LinkedHashMap();
                break;
            default:
                this.f25487c = new C19259b();
                break;
        }
    }
}
