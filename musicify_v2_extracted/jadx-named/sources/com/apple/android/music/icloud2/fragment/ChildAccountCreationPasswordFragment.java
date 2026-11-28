package com.apple.android.music.icloud2.fragment;

import ai.C8537n;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p048C4.C0558f;
import p087E.C0911a;
import p151H0.C1853i;
import p234L0.C3411d;
import p292Nj.C4101g;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p429Ua.C6693S;
import p526Z8.C8250a;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8462s;
import p548a9.C8464u;
import p567b9.AbstractC9876b;
import p567b9.C9894o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;", "Lb9/b;", "<init>", "()V", "", "password", "confirmPassword", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationPasswordFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44560f = 0;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44561e = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12466a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<String> f44562a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<String> f44563b;

        public C12466a(InterfaceC25623t0<String> interfaceC25623t0, InterfaceC25623t0<String> interfaceC25623t1) {
            this.f44562a = interfaceC25623t0;
            this.f44563b = interfaceC25623t1;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A FlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8464u.m10972a(0, null, C4303q.m6520s(interfaceC25604n2, R.string.add_child_choose_password), interfaceC25604n2);
                C8462s.m10969a(null, C1853i.m3073c(-2089815659, true, new C12523g(this.f44562a, this.f44563b), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12467b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44564a;

        static {
            int[] iArr = new int[C8250a.b.values().length];
            try {
                iArr[C8250a.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8250a.b.PASSWORD_LENGTH_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8250a.b.PASSWORD_LOWERCASE_MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8250a.b.PASSWORD_UPPERCASE_MISSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C8250a.b.PASSWORD_NUMBER_MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C8250a.b.FAILURE_GENERIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f44564a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1738686140);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(-1711459395);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C6693S(3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC25604n.mo31810P(-1711457123);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C9894o(0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, interfaceC25604n, 48);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_child_name_actionbar);
        boolean zBooleanValue = ((Boolean) this.f44561e.getValue()).booleanValue();
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        interfaceC25604n.mo31810P(-1711449780);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC25623t1);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == obj) {
            objMo31795A3 = new InterfaceC21222a() { // from class: b9.p
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Integer numValueOf;
                    int i11 = ChildAccountCreationPasswordFragment.f44560f;
                    String str = (String) interfaceC25623t0.getValue();
                    String str2 = (String) interfaceC25623t1.getValue();
                    ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment = this.f36095a;
                    if (!((Boolean) childAccountCreationPasswordFragment.f44561e.getValue()).booleanValue()) {
                        if (C19981l.m26521c(str, str2)) {
                            C8250a.b bVarM10792a = new C8250a(C8250a.c.ICLOUD_PASSWORD).m10792a(str);
                            switch (bVarM10792a == null ? -1 : ChildAccountCreationPasswordFragment.C12467b.f44564a[bVarM10792a.ordinal()]) {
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
                                    throw new C8537n();
                            }
                            if (numValueOf != null) {
                                childAccountCreationPasswordFragment.m14178w1(childAccountCreationPasswordFragment.getString(R.string.error_weak_password_title), childAccountCreationPasswordFragment.getString(numValueOf.intValue()), new C0324k0(1));
                            } else {
                                ChildAccount childAccountM14181y1 = childAccountCreationPasswordFragment.m14181y1();
                                if (childAccountM14181y1 != null) {
                                    childAccountM14181y1.password = str;
                                }
                                ChildAccount childAccountM14181y2 = childAccountCreationPasswordFragment.m14181y1();
                                if (childAccountM14181y2 != null) {
                                    childAccountCreationPasswordFragment.f44561e.setValue(Boolean.TRUE);
                                    InterfaceC9131C viewLifecycleOwner = childAccountCreationPasswordFragment.getViewLifecycleOwner();
                                    C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                    C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9897r(childAccountCreationPasswordFragment, childAccountM14181y2, null), 3);
                                }
                            }
                        } else {
                            childAccountCreationPasswordFragment.m14178w1(childAccountCreationPasswordFragment.getString(R.string.error_verify_password_title), childAccountCreationPasswordFragment.getString(R.string.error_verify_password_body), new C0324k0(1));
                        }
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, zBooleanValue, new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A3), C1853i.m3073c(-738065954, true, new C12466a(interfaceC25623t0, interfaceC25623t1), interfaceC25604n), interfaceC25604n, 196608, 18);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f44561e.setValue(Boolean.FALSE);
        super.mo14176u1(error);
    }
}
