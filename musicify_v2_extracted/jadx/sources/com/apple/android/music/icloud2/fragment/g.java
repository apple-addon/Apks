package com.apple.android.music.icloud2.fragment;

import S.A;
import Sa.L;
import com.apple.android.music.R;
import kotlin.Unit;
import p011a9.s;
import p033b9.C3103q;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43454b;

    public g(InterfaceC7000t0<String> interfaceC7000t0, InterfaceC7000t0<String> interfaceC7000t1) {
        this.f43453a = interfaceC7000t0;
        this.f43454b = interfaceC7000t1;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 0;
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i11 = ChildAccountCreationPasswordFragment.f43342f;
            InterfaceC7000t0<String> interfaceC7000t0 = this.f43453a;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(-1995809834);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new L(interfaceC7000t0, 1);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            s.c(value, (p308oi.l) objA, null, null, null, O1.q.s(interfaceC6988n2, R.string.enter_password_edit_hint), true, 7, 0, null, null, interfaceC6988n2, 14155776, 0, 1820);
            s.b(interfaceC6988n2, 0);
            InterfaceC7000t0<String> interfaceC7000t1 = this.f43454b;
            String value2 = interfaceC7000t1.getValue();
            interfaceC6988n2.P(-1995797827);
            boolean zO2 = interfaceC6988n2.O(interfaceC7000t1);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C3103q(interfaceC7000t1, i10);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            s.c(value2, (p308oi.l) objA2, null, null, null, O1.q.s(interfaceC6988n2, R.string.confirm_password), true, 7, 7, null, null, interfaceC6988n2, 114819072, 0, 1564);
        }
        return Unit.f62964a;
    }
}
