package com.apple.android.music.icloud2.fragment;

import K.P;
import S.A;
import com.apple.android.music.R;
import kotlin.Unit;
import p011a9.s;
import p033b9.e0;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ICloudMemberEnterPasswordFragment f43464b;

    public l(ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f43463a = interfaceC7000t0;
        this.f43464b = iCloudMemberEnterPasswordFragment;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = ICloudMemberEnterPasswordFragment.f43428e;
            InterfaceC7000t0<String> interfaceC7000t0 = this.f43463a;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(-1644761442);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new P(interfaceC7000t0, 3);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            String strS = O1.q.s(interfaceC6988n2, R.string.enter_password_edit_hint);
            interfaceC6988n2.P(-1644751957);
            ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = this.f43464b;
            boolean zO2 = interfaceC6988n2.O(iCloudMemberEnterPasswordFragment) | interfaceC6988n2.O(interfaceC7000t0);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new e0(iCloudMemberEnterPasswordFragment, interfaceC7000t0, 0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            s.c(value, lVar, null, null, null, strS, true, 7, 7, (p308oi.a) objA2, null, interfaceC6988n2, 114819072, 0, 1052);
        }
        return Unit.f62964a;
    }
}
