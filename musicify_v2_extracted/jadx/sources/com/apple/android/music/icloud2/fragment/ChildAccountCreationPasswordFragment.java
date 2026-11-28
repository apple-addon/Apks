package com.apple.android.music.icloud2.fragment;

import Ba.k0;
import Nj.C1699g;
import S.A;
import Ua.S;
import Z8.a;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p011a9.m;
import p011a9.s;
import p011a9.u;
import p020ai.n;
import p033b9.AbstractC3088b;
import p033b9.C3101o;
import p308oi.q;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;", "Lb9/b;", "<init>", "()V", "", "password", "confirmPassword", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationPasswordFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43342f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43343e = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f43345b;

        public a(InterfaceC7000t0<String> interfaceC7000t0, InterfaceC7000t0<String> interfaceC7000t1) {
            this.f43344a = interfaceC7000t0;
            this.f43345b = interfaceC7000t1;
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
                u.a(0, null, O1.q.s(interfaceC6988n2, R.string.add_child_choose_password), interfaceC6988n2);
                s.a(null, H0.i.c(-2089815659, true, new g(this.f43344a, this.f43345b), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43346a;

        static {
            int[] iArr = new int[Z8.a.b.values().length];
            try {
                iArr[Z8.a.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z8.a.b.PASSWORD_LENGTH_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Z8.a.b.PASSWORD_LOWERCASE_MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Z8.a.b.PASSWORD_UPPERCASE_MISSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Z8.a.b.PASSWORD_NUMBER_MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Z8.a.b.FAILURE_GENERIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f43346a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1738686140);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(-1711459395);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new S(3);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC6988n.P(-1711457123);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new C3101o(0);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, interfaceC6988n, 48);
        String strS = O1.q.s(interfaceC6988n, R.string.add_child_name_actionbar);
        boolean zBooleanValue = ((Boolean) this.f43343e.getValue()).booleanValue();
        String strS2 = O1.q.s(interfaceC6988n, R.string.next);
        interfaceC6988n.P(-1711449780);
        boolean zO = interfaceC6988n.O(interfaceC7000t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4) | interfaceC6988n.O(interfaceC7000t1);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == obj) {
            objA3 = new p308oi.a() { // from class: b9.p
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    Integer numValueOf;
                    int i11 = ChildAccountCreationPasswordFragment.f43342f;
                    String str = (String) interfaceC7000t0.getValue();
                    String str2 = (String) interfaceC7000t1.getValue();
                    ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment = this.f35548a;
                    if (!((Boolean) childAccountCreationPasswordFragment.f43343e.getValue()).booleanValue()) {
                        if (l.c(str, str2)) {
                            a.b bVarA = new a(a.c.ICLOUD_PASSWORD).a(str);
                            switch (bVarA == null ? -1 : ChildAccountCreationPasswordFragment.b.f43346a[bVarA.ordinal()]) {
                                case 1:
                                    numValueOf = null;
                                    break;
                                case 2:
                                    numValueOf = Integer.valueOf(R.string.error_weak_password_short_body);
                                    break;
                                case 3:
                                    numValueOf = Integer.valueOf(R.string.error_weak_password_no_lowercase_body);
                                    break;
                                case 4:
                                    numValueOf = Integer.valueOf(R.string.error_weak_password_no_uppercase_body);
                                    break;
                                case 5:
                                    numValueOf = Integer.valueOf(R.string.error_weak_password_no_number_body);
                                    break;
                                case 6:
                                    numValueOf = Integer.valueOf(R.string.error_weak_password_short_body);
                                    break;
                                default:
                                    throw new n();
                            }
                            if (numValueOf != null) {
                                childAccountCreationPasswordFragment.w1(childAccountCreationPasswordFragment.getString(R.string.error_weak_password_title), childAccountCreationPasswordFragment.getString(numValueOf.intValue()), new k0(1));
                            } else {
                                ChildAccount childAccountY1 = childAccountCreationPasswordFragment.y1();
                                if (childAccountY1 != null) {
                                    childAccountY1.password = str;
                                }
                                ChildAccount childAccountY2 = childAccountCreationPasswordFragment.y1();
                                if (childAccountY2 != null) {
                                    childAccountCreationPasswordFragment.f43343e.setValue(Boolean.TRUE);
                                    C viewLifecycleOwner = childAccountCreationPasswordFragment.getViewLifecycleOwner();
                                    l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                    C1699g.c(E.a.g(viewLifecycleOwner), null, null, new r(childAccountCreationPasswordFragment, childAccountY2, null), 3);
                                }
                            }
                        } else {
                            childAccountCreationPasswordFragment.w1(childAccountCreationPasswordFragment.getString(R.string.error_verify_password_title), childAccountCreationPasswordFragment.getString(R.string.error_verify_password_body), new k0(1));
                        }
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        m.a(strS, null, zBooleanValue, new p011a9.i(strS2, true, (p308oi.a) objA3), H0.i.c(-738065954, true, new a(interfaceC7000t0, interfaceC7000t1), interfaceC6988n), interfaceC6988n, 196608, 18);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f43343e.setValue(Boolean.FALSE);
        super.u1(error);
    }
}
