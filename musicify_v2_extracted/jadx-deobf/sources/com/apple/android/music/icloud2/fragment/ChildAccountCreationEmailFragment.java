package com.apple.android.music.icloud2.fragment;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p032Ba.C0324k0;
import p048C4.C0558f;
import p087E.C0911a;
import p151H0.C1853i;
import p234L0.C3411d;
import p292Nj.C4101g;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p388Sa.C5770G;
import p526Z8.C8250a;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8462s;
import p548a9.C8464u;
import p567b9.AbstractC9876b;
import p567b9.C9888i;
import p567b9.C9890k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;", "Lb9/b;", "<init>", "()V", "", "localPart", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationEmailFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44539f = 0;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44540e = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12460a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<String> f44541a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ChildAccountCreationEmailFragment f44542b;

        public C12460a(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC25623t0 interfaceC25623t0) {
            this.f44541a = interfaceC25623t0;
            this.f44542b = childAccountCreationEmailFragment;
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
                C8464u.m10972a(0, null, C4303q.m6520s(interfaceC25604n2, R.string.add_child_create_id_description), interfaceC25604n2);
                C8462s.m10969a(null, C1853i.m3073c(-780512957, true, new C12519c(this.f44542b, this.f44541a), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12461b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44543a;

        static {
            int[] iArr = new int[C8250a.b.values().length];
            try {
                iArr[C8250a.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8250a.b.FAILURE_GENERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44543a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-500346830);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1885353060);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C5770G(1);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_child_create_id);
        boolean zBooleanValue = ((Boolean) this.f44540e.getValue()).booleanValue();
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        interfaceC25604n.mo31810P(1885360355);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C9888i(this, 0, interfaceC25623t0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, zBooleanValue, new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A2), C1853i.m3073c(-1144222644, true, new C12460a(this, interfaceC25623t0), interfaceC25604n), interfaceC25604n, 196608, 18);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        String str;
        C19981l.m26525g(error, "error");
        this.f44540e.setValue(Boolean.FALSE);
        if ((error instanceof AbstractC12039a.g) && ((str = ((AbstractC12039a.g) error).f43349b) == null || str.length() == 0)) {
            m14178w1(getString(R.string.error_appleid_exists_title), getString(R.string.error_appleid_exists_body), new C0324k0(1));
        } else {
            super.mo14176u1(error);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z1 */
    public final void m16373z1(String str) {
        C25512C0 c25512c0 = this.f44540e;
        if (((Boolean) c25512c0.getValue()).booleanValue()) {
            return;
        }
        String strM10d = C0002c.m10d(str, "@icloud.com");
        C8250a.b bVarM10792a = new C8250a(C8250a.c.ICLOUD_EMAIL).m10792a(strM10d);
        int i10 = bVarM10792a == null ? -1 : C12461b.f44543a[bVarM10792a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            m14178w1(getString(R.string.error_invalid_emailid_title), getString(R.string.error_invalid_emailid_body), new C0324k0(1));
            return;
        }
        ChildAccount childAccountM14181y1 = m14181y1();
        if (childAccountM14181y1 != null) {
            childAccountM14181y1.appleId = strM10d;
        }
        ChildAccount childAccountM14181y2 = m14181y1();
        if (childAccountM14181y2 == null) {
            return;
        }
        c25512c0.setValue(Boolean.TRUE);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9890k(this, childAccountM14181y2, null), 3);
    }
}
