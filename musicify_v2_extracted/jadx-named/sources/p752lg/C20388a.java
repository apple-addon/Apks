package p752lg;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.BinderC17195l0;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.android.gms.internal.measurement.C16973G0;
import com.google.android.gms.internal.measurement.C16980H0;
import com.google.android.gms.internal.measurement.C16987I0;
import com.google.android.gms.internal.measurement.C17008L0;
import com.google.android.gms.internal.measurement.C17015M0;
import com.google.android.gms.internal.measurement.C17036P0;
import com.google.android.gms.internal.measurement.C17043Q0;
import com.google.android.gms.internal.measurement.C17049R0;
import com.google.android.gms.internal.measurement.C17056S0;
import com.google.android.gms.internal.measurement.C17063T0;
import com.google.android.gms.internal.measurement.C17077V0;
import com.google.android.gms.internal.measurement.C17091X0;
import com.google.android.gms.internal.measurement.C17105Z0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p371Re.InterfaceC5353s2;

/* JADX INFO: renamed from: lg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20388a implements InterfaceC5353s2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16945C0 f66122a;

    public C20388a(C16945C0 c16945c0) {
        this.f66122a = c16945c0;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: e */
    public final long mo7943e() {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17056S0(c16945c0, binderC17195l0));
        Long l = (Long) BinderC17195l0.m21570j1(binderC17195l0.m21571A(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNanoTime = System.nanoTime();
        c16945c0.f54838b.getClass();
        long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
        int i10 = c16945c0.f54842f + 1;
        c16945c0.f54842f = i10;
        return jNextLong + ((long) i10);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: g */
    public final String mo7944g() {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17077V0(c16945c0, binderC17195l0));
        return (String) BinderC17195l0.m21570j1(binderC17195l0.m21571A(500L), String.class);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: h */
    public final String mo7945h() {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17036P0(c16945c0, binderC17195l0));
        return (String) BinderC17195l0.m21570j1(binderC17195l0.m21571A(50L), String.class);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: i */
    public final String mo7946i() {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17049R0(c16945c0, binderC17195l0));
        return (String) BinderC17195l0.m21570j1(binderC17195l0.m21571A(500L), String.class);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: j */
    public final String mo7947j() {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17043Q0(c16945c0, binderC17195l0));
        return (String) BinderC17195l0.m21570j1(binderC17195l0.m21571A(500L), String.class);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: n */
    public final int mo7948n(String str) {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17091X0(c16945c0, str, binderC17195l0));
        Integer num = (Integer) BinderC17195l0.m21570j1(binderC17195l0.m21571A(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: o */
    public final void mo7949o(Bundle bundle) {
        C16945C0 c16945c0 = this.f66122a;
        c16945c0.m20747b(new C16980H0(c16945c0, bundle));
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: p */
    public final void mo7950p(String str, String str2, Bundle bundle) {
        C16945C0 c16945c0 = this.f66122a;
        c16945c0.m20747b(new C16973G0(c16945c0, str, str2, bundle));
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: q */
    public final void mo7951q(String str) {
        C16945C0 c16945c0 = this.f66122a;
        c16945c0.m20747b(new C17008L0(c16945c0, str));
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: r */
    public final void mo7952r(String str, String str2, Bundle bundle) {
        C16945C0 c16945c0 = this.f66122a;
        c16945c0.m20747b(new C17105Z0(c16945c0, str, str2, bundle));
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: s */
    public final void mo7953s(String str) {
        C16945C0 c16945c0 = this.f66122a;
        c16945c0.m20747b(new C17015M0(c16945c0, str));
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: t */
    public final Map<String, Object> mo7954t(String str, String str2, boolean z10) {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C17063T0(c16945c0, str, str2, z10, binderC17195l0));
        Bundle bundleM21571A = binderC17195l0.m21571A(5000L);
        if (bundleM21571A == null || bundleM21571A.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM21571A.size());
        for (String str3 : bundleM21571A.keySet()) {
            Object obj = bundleM21571A.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: u */
    public final List<Bundle> mo7955u(String str, String str2) {
        C16945C0 c16945c0 = this.f66122a;
        BinderC17195l0 binderC17195l0 = new BinderC17195l0();
        c16945c0.m20747b(new C16987I0(c16945c0, str, str2, binderC17195l0));
        List<Bundle> list = (List) BinderC17195l0.m21570j1(binderC17195l0.m21571A(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }
}
