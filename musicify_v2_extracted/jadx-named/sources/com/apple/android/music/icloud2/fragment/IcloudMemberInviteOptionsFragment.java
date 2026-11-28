package com.apple.android.music.icloud2.fragment;

import ai.C8537n;
import android.os.Bundle;
import android.view.View;
import androidx.work.impl.utils.C9558b;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p048C4.C0558f;
import p064Ck.C0721v0;
import p128Fj.C1465n;
import p151H0.C1853i;
import p212K.C3023k0;
import p234L0.C3408a;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p449Vb.C7087B;
import p548a9.C8458o;
import p548a9.C8464u;
import p567b9.AbstractC9881d0;
import p679hi.InterfaceC18961a;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;", "Lb9/d0;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;", "selected", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IcloudMemberInviteOptionsFragment extends AbstractC9881d0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44656f = 0;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f44657e = C0558f.m1093h(Boolean.FALSE);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12513a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12513a[] $VALUES;
        public static final EnumC12513a ENTER_PASSWORD;
        public static final EnumC12513a SEND_EMAIL;

        static {
            EnumC12513a enumC12513a = new EnumC12513a("SEND_EMAIL", 0);
            SEND_EMAIL = enumC12513a;
            EnumC12513a enumC12513a2 = new EnumC12513a("ENTER_PASSWORD", 1);
            ENTER_PASSWORD = enumC12513a2;
            EnumC12513a[] enumC12513aArr = {enumC12513a, enumC12513a2};
            $VALUES = enumC12513aArr;
            $ENTRIES = C17167h0.m21477e(enumC12513aArr);
        }

        public EnumC12513a() {
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC18961a<EnumC12513a> m16390a() {
            return $ENTRIES;
        }

        public static EnumC12513a valueOf(String str) {
            return (EnumC12513a) Enum.valueOf(EnumC12513a.class, str);
        }

        public static EnumC12513a[] values() {
            return (EnumC12513a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12514b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C12514b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            String string;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = IcloudMemberInviteOptionsFragment.f44656f;
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = IcloudMemberInviteOptionsFragment.this;
                Bundle arguments = icloudMemberInviteOptionsFragment.getArguments();
                if (arguments == null || (string = arguments.getString("key_intent_contact_display_name")) == null) {
                    Bundle arguments2 = icloudMemberInviteOptionsFragment.getArguments();
                    string = arguments2 != null ? arguments2.getString("key_intent_invitee_emailid") : null;
                }
                if (string == null) {
                    string = "";
                }
                C8464u.m10972a(0, null, C4303q.m6519r(R.string.family_text_join_icloud_member, new Object[]{string}, interfaceC25604n2), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12515c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<EnumC12513a> f44660b;

        public C12515c(InterfaceC25623t0<EnumC12513a> interfaceC25623t0) {
            this.f44660b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.next);
                interfaceC25604n2.mo31810P(-1838422365);
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = IcloudMemberInviteOptionsFragment.this;
                boolean zMo31809O = interfaceC25604n2.mo31809O(icloudMemberInviteOptionsFragment);
                InterfaceC25623t0<EnumC12513a> interfaceC25623t0 = this.f44660b;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C3023k0(icloudMemberInviteOptionsFragment, 1, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8458o.m10968a(strM6520s, false, 0, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 6);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12516d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44661a;

        static {
            int[] iArr = new int[EnumC12513a.values().length];
            try {
                iArr[EnumC12513a.SEND_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12513a.ENTER_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44661a = iArr;
        }
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C3408a.m5301f(requireActivity().mo12349m0(), getViewLifecycleOwner(), new C1465n(this, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        interfaceC25604n.mo31810P(-1908583316);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(-55026244);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C0721v0(6);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        EnumC12513a enumC12513a = (EnumC12513a) interfaceC25623t0.getValue();
        interfaceC25604n.mo31810P(-55019622);
        boolean zMo31809O = interfaceC25604n.mo31809O(enumC12513a);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == c26305a) {
            EnumC12513a enumC12513a2 = (EnumC12513a) interfaceC25623t0.getValue();
            C7087B c7087b = new C7087B(interfaceC25623t0, 2);
            InterfaceC18961a<EnumC12513a> interfaceC18961aM16390a = EnumC12513a.m16390a();
            ArrayList arrayList = new ArrayList(C10077p.m14397A(interfaceC18961aM16390a, 10));
            Iterator<EnumC12513a> it = interfaceC18961aM16390a.iterator();
            while (it.hasNext()) {
                EnumC12513a next = it.next();
                int i12 = C12516d.f44661a[next.ordinal()];
                if (i12 == 1) {
                    i11 = R.string.button_send_email_invitation;
                } else {
                    if (i12 != 2) {
                        throw new C8537n();
                    }
                    i11 = R.string.button_enter_password;
                }
                String string = getString(i11);
                C19981l.m26524f(string, "getString(...)");
                arrayList.add(new AbstractC15100b.b.g(string, next == enumC12513a2, null, false, false, new C9558b(c7087b, 2, next), 28));
            }
            objMo31795A2 = C0354c.m568l(new AbstractC15100b.a(null, arrayList, null, 59));
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        List list = (List) objMo31795A2;
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C6111o2.m8434a(list, (C19374E0) this.f36010b.getValue(), null, null, C4303q.m6520s(interfaceC25604n, R.string.add_family_member_actionbar), 0.0f, null, C1853i.m3073c(-1992791925, true, new C12514b(), interfaceC25604n), C1853i.m3073c(1414137834, true, new C12515c(interfaceC25623t0), interfaceC25604n), interfaceC25604n, 113246208, 108);
        interfaceC25604n.mo31810P(-1315285705);
        if (((Boolean) this.f44657e.getValue()).booleanValue()) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f44657e.setValue(Boolean.FALSE);
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        this.f44657e.setValue(Boolean.FALSE);
        error.toString();
    }
}
