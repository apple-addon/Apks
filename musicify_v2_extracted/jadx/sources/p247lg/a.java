package p247lg;

import Re.InterfaceC1978s2;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.BinderC4637l0;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.G0;
import com.google.android.gms.internal.measurement.H0;
import com.google.android.gms.internal.measurement.I0;
import com.google.android.gms.internal.measurement.L0;
import com.google.android.gms.internal.measurement.M0;
import com.google.android.gms.internal.measurement.P0;
import com.google.android.gms.internal.measurement.Q0;
import com.google.android.gms.internal.measurement.R0;
import com.google.android.gms.internal.measurement.S0;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.V0;
import com.google.android.gms.internal.measurement.X0;
import com.google.android.gms.internal.measurement.Z0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC1978s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f64477a;

    public a(C0 c10) {
        this.f64477a = c10;
    }

    @Override // Re.InterfaceC1978s2
    public final long e() {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new S0(c10, binderC4637l0));
        Long l = (Long) BinderC4637l0.j1(binderC4637l0.A(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNanoTime = System.nanoTime();
        c10.f53397b.getClass();
        long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
        int i10 = c10.f53401f + 1;
        c10.f53401f = i10;
        return jNextLong + ((long) i10);
    }

    @Override // Re.InterfaceC1978s2
    public final String g() {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new V0(c10, binderC4637l0));
        return (String) BinderC4637l0.j1(binderC4637l0.A(500L), String.class);
    }

    @Override // Re.InterfaceC1978s2
    public final String h() {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new P0(c10, binderC4637l0));
        return (String) BinderC4637l0.j1(binderC4637l0.A(50L), String.class);
    }

    @Override // Re.InterfaceC1978s2
    public final String i() {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new R0(c10, binderC4637l0));
        return (String) BinderC4637l0.j1(binderC4637l0.A(500L), String.class);
    }

    @Override // Re.InterfaceC1978s2
    public final String j() {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new Q0(c10, binderC4637l0));
        return (String) BinderC4637l0.j1(binderC4637l0.A(500L), String.class);
    }

    @Override // Re.InterfaceC1978s2
    public final int n(String str) {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new X0(c10, str, binderC4637l0));
        Integer num = (Integer) BinderC4637l0.j1(binderC4637l0.A(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // Re.InterfaceC1978s2
    public final void o(Bundle bundle) {
        C0 c10 = this.f64477a;
        c10.b(new H0(c10, bundle));
    }

    @Override // Re.InterfaceC1978s2
    public final void p(String str, String str2, Bundle bundle) {
        C0 c10 = this.f64477a;
        c10.b(new G0(c10, str, str2, bundle));
    }

    @Override // Re.InterfaceC1978s2
    public final void q(String str) {
        C0 c10 = this.f64477a;
        c10.b(new L0(c10, str));
    }

    @Override // Re.InterfaceC1978s2
    public final void r(String str, String str2, Bundle bundle) {
        C0 c10 = this.f64477a;
        c10.b(new Z0(c10, str, str2, bundle));
    }

    @Override // Re.InterfaceC1978s2
    public final void s(String str) {
        C0 c10 = this.f64477a;
        c10.b(new M0(c10, str));
    }

    @Override // Re.InterfaceC1978s2
    public final Map<String, Object> t(String str, String str2, boolean z10) {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new T0(c10, str, str2, z10, binderC4637l0));
        Bundle bundleA = binderC4637l0.A(5000L);
        if (bundleA == null || bundleA.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleA.size());
        for (String str3 : bundleA.keySet()) {
            Object obj = bundleA.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    @Override // Re.InterfaceC1978s2
    public final List<Bundle> u(String str, String str2) {
        C0 c10 = this.f64477a;
        BinderC4637l0 binderC4637l0 = new BinderC4637l0();
        c10.b(new I0(c10, str, str2, binderC4637l0));
        List<Bundle> list = (List) BinderC4637l0.j1(binderC4637l0.A(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }
}
