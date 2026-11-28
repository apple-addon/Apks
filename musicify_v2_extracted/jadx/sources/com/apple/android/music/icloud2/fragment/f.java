package com.apple.android.music.icloud2.fragment;

import O1.q;
import com.apple.android.music.R;
import kotlin.Unit;
import p011a9.s;
import p033b9.C3100n;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43452a;

    public f(InterfaceC7000t0<String> interfaceC7000t0) {
        this.f43452a = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = ChildAccountCreationNameFragment.f43335e;
            InterfaceC7000t0<String> interfaceC7000t0 = this.f43452a;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(-1826856314);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3100n(interfaceC7000t0, 0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            s.c(value, (p308oi.l) objA, null, null, null, q.s(interfaceC6988n2, R.string.add_child_lastname_hint), false, 0, 7, null, null, interfaceC6988n2, 100663296, 0, 1756);
        }
        return Unit.f62964a;
    }
}
