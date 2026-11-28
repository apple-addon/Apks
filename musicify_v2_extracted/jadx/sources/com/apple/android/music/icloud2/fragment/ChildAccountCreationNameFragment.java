package com.apple.android.music.icloud2.fragment;

import F7.C1132k;
import S.A;
import Ua.N;
import com.apple.android.music.R;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import kotlin.Metadata;
import kotlin.Unit;
import p011a9.m;
import p011a9.s;
import p033b9.AbstractC3088b;
import p033b9.C3098l;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;", "Lb9/b;", "<init>", "()V", "", AccountProperties.FirstName, AccountProperties.LastName, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationNameFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43335e = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43337b;

        public a(InterfaceC7000t0<String> interfaceC7000t0, InterfaceC7000t0<String> interfaceC7000t1) {
            this.f43336a = interfaceC7000t0;
            this.f43337b = interfaceC7000t1;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A FlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                s.a(null, H0.i.c(-39486315, true, new d(H0.i.c(-1812982915, true, new f(this.f43337b), interfaceC6988n2), H0.i.c(952956581, true, new e(this.f43336a), interfaceC6988n2)), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1147573436);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(-861965267);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new C1132k(2);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC6988n.P(-861963219);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new N(1);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, interfaceC6988n, 48);
        String strS = O1.q.s(interfaceC6988n, R.string.add_child_name_actionbar);
        String strS2 = O1.q.s(interfaceC6988n, R.string.next);
        interfaceC6988n.P(-861957431);
        boolean zO = interfaceC6988n.O(interfaceC7000t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4) | interfaceC6988n.O(interfaceC7000t1);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == obj) {
            objA3 = new C3098l(this, interfaceC7000t0, interfaceC7000t1, 0);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        m.a(strS, null, false, new p011a9.i(strS2, true, (p308oi.a) objA3), H0.i.c(1814881758, true, new a(interfaceC7000t0, interfaceC7000t1), interfaceC6988n), interfaceC6988n, 196608, 22);
        interfaceC6988n.J();
    }
}
