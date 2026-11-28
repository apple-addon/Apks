package com.apple.android.music.icloud2.fragment;

import Ck.v0;
import Fj.n;
import K.C1543k0;
import Nj.K;
import O1.q;
import S.C2062f1;
import S.C2076l;
import Sb.C2253o2;
import Sb.E1;
import Vb.B;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p011a9.o;
import p011a9.u;
import p033b9.d0;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;", "Lb9/d0;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;", "selected", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IcloudMemberInviteOptionsFragment extends d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43438f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f43439e = C4.f.h(Boolean.FALSE);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ENTER_PASSWORD;
        public static final a SEND_EMAIL;

        static {
            a aVar = new a("SEND_EMAIL", 0);
            SEND_EMAIL = aVar;
            a aVar2 = new a("ENTER_PASSWORD", 1);
            ENTER_PASSWORD = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static p169hi.a<a> a() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            String string;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = IcloudMemberInviteOptionsFragment.f43438f;
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = IcloudMemberInviteOptionsFragment.this;
                Bundle arguments = icloudMemberInviteOptionsFragment.getArguments();
                if (arguments == null || (string = arguments.getString("key_intent_contact_display_name")) == null) {
                    Bundle arguments2 = icloudMemberInviteOptionsFragment.getArguments();
                    string = arguments2 != null ? arguments2.getString("key_intent_invitee_emailid") : null;
                }
                if (string == null) {
                    string = "";
                }
                u.a(0, null, q.r(R.string.family_text_join_icloud_member, new Object[]{string}, interfaceC6988n2), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<a> f43442b;

        public c(InterfaceC7000t0<a> interfaceC7000t0) {
            this.f43442b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = q.s(interfaceC6988n2, R.string.next);
                interfaceC6988n2.P(-1838422365);
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = IcloudMemberInviteOptionsFragment.this;
                boolean zO = interfaceC6988n2.O(icloudMemberInviteOptionsFragment);
                InterfaceC7000t0<a> interfaceC7000t0 = this.f43442b;
                boolean zO2 = zO | interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1543k0(icloudMemberInviteOptionsFragment, 1, interfaceC7000t0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                o.a(strS, false, 0, (p308oi.a) objA, interfaceC6988n2, 0, 6);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43443a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SEND_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ENTER_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43443a = iArr;
        }
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        L0.a.f(requireActivity().m0(), getViewLifecycleOwner(), new n(this, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        interfaceC6988n.P(-1908583316);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(-55026244);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new v0(6);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        a aVar = (a) interfaceC7000t0.getValue();
        interfaceC6988n.P(-55019622);
        boolean zO = interfaceC6988n.O(aVar);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == c0912a) {
            a aVar2 = (a) interfaceC7000t0.getValue();
            B b10 = new B(interfaceC7000t0, 2);
            p169hi.a<a> aVarA = a.a();
            ArrayList arrayList = new ArrayList(p042bi.p.A(aVarA, 10));
            Iterator<a> it = aVarA.iterator();
            while (it.hasNext()) {
                a next = it.next();
                int i12 = d.f43443a[next.ordinal()];
                if (i12 == 1) {
                    i11 = R.string.button_send_email_invitation;
                } else {
                    if (i12 != 2) {
                        throw new p020ai.n();
                    }
                    i11 = R.string.button_enter_password;
                }
                String string = getString(i11);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.g(string, next == aVar2, null, false, false, new androidx.work.impl.utils.b(b10, 2, next), 28));
            }
            objA2 = Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
            interfaceC6988n.t(objA2);
        }
        List list = (List) objA2;
        interfaceC6988n.J();
        O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar3 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar3);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        C2253o2.a(list, (E0) this.f35463b.getValue(), null, null, q.s(interfaceC6988n, R.string.add_family_member_actionbar), 0.0f, null, H0.i.c(-1992791925, true, new b(), interfaceC6988n), H0.i.c(1414137834, true, new c(interfaceC7000t0), interfaceC6988n), interfaceC6988n, 113246208, 108);
        interfaceC6988n.P(-1315285705);
        if (((Boolean) this.f43439e.getValue()).booleanValue()) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f43439e.setValue(Boolean.FALSE);
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.f43439e.setValue(Boolean.FALSE);
        error.toString();
    }
}
