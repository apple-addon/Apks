package com.apple.android.music.icloud2.fragment;

import Ba.k0;
import Nj.C1699g;
import S.A;
import Sa.G;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Metadata;
import kotlin.Unit;
import p011a9.m;
import p011a9.s;
import p011a9.u;
import p033b9.AbstractC3088b;
import p033b9.C3095i;
import p033b9.C3097k;
import p308oi.q;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;", "Lb9/b;", "<init>", "()V", "", "localPart", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationEmailFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43321f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43322e = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationEmailFragment f43324b;

        public a(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC7000t0 interfaceC7000t0) {
            this.f43323a = interfaceC7000t0;
            this.f43324b = childAccountCreationEmailFragment;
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
                u.a(0, null, O1.q.s(interfaceC6988n2, R.string.add_child_create_id_description), interfaceC6988n2);
                s.a(null, H0.i.c(-780512957, true, new c(this.f43324b, this.f43323a), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43325a;

        static {
            int[] iArr = new int[Z8.a.b.values().length];
            try {
                iArr[Z8.a.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z8.a.b.FAILURE_GENERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43325a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-500346830);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1885353060);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new G(1);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        String strS = O1.q.s(interfaceC6988n, R.string.add_child_create_id);
        boolean zBooleanValue = ((Boolean) this.f43322e.getValue()).booleanValue();
        String strS2 = O1.q.s(interfaceC6988n, R.string.next);
        interfaceC6988n.P(1885360355);
        boolean zO = interfaceC6988n.O(interfaceC7000t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new C3095i(this, 0, interfaceC7000t0);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        m.a(strS, null, zBooleanValue, new p011a9.i(strS2, true, (p308oi.a) objA2), H0.i.c(-1144222644, true, new a(this, interfaceC7000t0), interfaceC6988n), interfaceC6988n, 196608, 18);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        String str;
        kotlin.jvm.internal.l.g(error, "error");
        this.f43322e.setValue(Boolean.FALSE);
        if ((error instanceof com.apple.android.music.common.viewmodel.a.g) && ((str = ((com.apple.android.music.common.viewmodel.a.g) error).f42153b) == null || str.length() == 0)) {
            w1(getString(R.string.error_appleid_exists_title), getString(R.string.error_appleid_exists_body), new k0(1));
        } else {
            super.u1(error);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(String str) {
        C0 c10 = this.f43322e;
        if (((Boolean) c10.getValue()).booleanValue()) {
            return;
        }
        String strD = A.c.d(str, "@icloud.com");
        Z8.a.b bVarA = new Z8.a(Z8.a.c.ICLOUD_EMAIL).a(strD);
        int i10 = bVarA == null ? -1 : b.f43325a[bVarA.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            w1(getString(R.string.error_invalid_emailid_title), getString(R.string.error_invalid_emailid_body), new k0(1));
            return;
        }
        ChildAccount childAccountY1 = y1();
        if (childAccountY1 != null) {
            childAccountY1.appleId = strD;
        }
        ChildAccount childAccountY2 = y1();
        if (childAccountY2 == null) {
            return;
        }
        c10.setValue(Boolean.TRUE);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C3097k(this, childAccountY2, null), 3);
    }
}
