package com.apple.android.music.icloud2.fragment;

import E1.M;
import J3.F;
import Nj.C1699g;
import Nj.K;
import O1.q;
import O4.C1812w;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import Sb.C2253o2;
import Sb.E1;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import com.apple.android.music.utils.G;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.n;
import p020ai.m;
import p020ai.r;
import p033b9.H;
import p033b9.I;
import p033b9.L;
import p033b9.Z;
import p202ja.a1;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInfoFragment extends Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43360e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f43361d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43363b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f43363b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = FamilyInfoFragment.f43360e;
                InterfaceC7000t0 interfaceC7000t0 = this.f43363b;
                p055c9.e eVar = ((FamilyInfoViewModel.c) interfaceC7000t0.getValue()).f43500b;
                interfaceC6988n2.P(433592857);
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                FamilyInfoFragment familyInfoFragment = FamilyInfoFragment.this;
                if (eVar != null) {
                    boolean z10 = ((FamilyInfoViewModel.c) interfaceC7000t0.getValue()).f43505g;
                    interfaceC6988n2.P(1930581346);
                    boolean zC = interfaceC6988n2.C(familyInfoFragment);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == c0912a) {
                        objA = new com.apple.android.music.icloud2.fragment.h(0, familyInfoFragment, FamilyInfoFragment.class, "showPaymentInformation", "showPaymentInformation()V", 0);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    L.b(eVar, z10, (p308oi.a) ((p445vi.g) objA), interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.P(433609074);
                Bundle arguments = familyInfoFragment.getArguments();
                if (arguments != null && arguments.getBoolean(G.f51108e, false)) {
                    interfaceC6988n2.P(433611155);
                    boolean zC2 = interfaceC6988n2.C(familyInfoFragment);
                    Object objA2 = interfaceC6988n2.A();
                    if (zC2 || objA2 == c0912a) {
                        com.apple.android.music.icloud2.fragment.i iVar = new com.apple.android.music.icloud2.fragment.i(0, familyInfoFragment, FamilyInfoFragment.class, "finish", "finish()V", 0);
                        interfaceC6988n2.t(iVar);
                        objA2 = iVar;
                    }
                    interfaceC6988n2.J();
                    L.a((p308oi.a) ((p445vi.g) objA2), interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.l<com.apple.android.music.icloud2.model.a.b, Unit> {
        @Override // p308oi.l
        public final Unit invoke(com.apple.android.music.icloud2.model.a.b bVar) {
            boolean z10;
            com.apple.android.music.icloud2.model.a.b p8 = bVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f43360e;
            FamilyInfoViewModel.c value = familyInfoFragment.z1().getState().getValue();
            C1812w c1812wG = M.g(familyInfoFragment);
            Bundle bundleY1 = familyInfoFragment.y1(value);
            float f10 = L.f35434a;
            List<com.apple.android.music.icloud2.model.a> list = value.f43499a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof com.apple.android.music.icloud2.model.a.b) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                z10 = false;
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((com.apple.android.music.icloud2.model.a.b) it.next()).f43583f.getAgeClassification() == ICloudMemberType.CHILD) {
                        z10 = true;
                    }
                }
                z10 = false;
            }
            bundleY1.putBoolean("intent_key_family_has_u13", z10);
            bundleY1.putSerializable("key_family_member_details", p8.f43583f);
            Unit unit = Unit.f62964a;
            M9.p.p(c1812wG, R.id.family_member_details_fragment, bundleY1, null, null, 12);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.l<com.apple.android.music.icloud2.model.a.c, Unit> {
        @Override // p308oi.l
        public final Unit invoke(com.apple.android.music.icloud2.model.a.c cVar) {
            com.apple.android.music.icloud2.model.a.c p8 = cVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f43360e;
            FamilyInfoViewModel.c value = familyInfoFragment.z1().getState().getValue();
            C1812w c1812wG = M.g(familyInfoFragment);
            Bundle bundleY1 = familyInfoFragment.y1(value);
            bundleY1.putSerializable("key_family_pending_member_details", p8.f43587d);
            Unit unit = Unit.f62964a;
            M9.p.p(c1812wG, R.id.family_member_details_fragment, bundleY1, null, null, 12);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        /* JADX WARN: Code duplicated, block: B:8:0x0043  */
        @Override // p308oi.a
        public final Unit invoke() {
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f43360e;
            FamilyInfoViewModel.c value = familyInfoFragment.z1().getState().getValue();
            if (value.f43502d) {
                M9.p.p(M.g(familyInfoFragment), R.id.family_add_new_member_fragment, p352r2.c.a(new Pair(G.f51107d, Boolean.valueOf(value.f43502d))), null, null, 12);
            } else {
                if (kotlin.jvm.internal.l.c(value.f43503e, Boolean.TRUE)) {
                    M9.p.p(M.g(familyInfoFragment), R.id.family_add_new_member_fragment, p352r2.c.a(new Pair(G.f51107d, Boolean.valueOf(value.f43502d))), null, null, 12);
                } else {
                    M9.p.p(M.g(familyInfoFragment), R.id.family_cvv_verification_fragment, p352r2.c.a(new Pair("intent_key_is_create_child_id", Boolean.FALSE)), null, null, 12);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return FamilyInfoFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f43365a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f43365a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43365a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43366a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f43366a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43366a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43367a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f43367a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43367a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43369b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f43369b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43369b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = FamilyInfoFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilyInfoFragment() {
        p020ai.k kVarA = p020ai.l.a(m.NONE, new f(new e()));
        this.f43361d = a0.a(this, kotlin.jvm.internal.G.f62970a.b(FamilyInfoViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object x1(FamilyInfoFragment familyInfoFragment, FamilyInfoViewModel.b bVar, p150gi.c cVar) {
        I i10;
        familyInfoFragment.getClass();
        if (cVar instanceof I) {
            i10 = (I) cVar;
            int i11 = i10.f35429d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f35429d = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new I(familyInfoFragment, cVar);
            }
        } else {
            i10 = new I(familyInfoFragment, cVar);
        }
        Object objE = i10.f35427b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = i10.f35429d;
        if (i12 == 0) {
            r.b(objE);
            if (!kotlin.jvm.internal.l.c(bVar, FamilyInfoViewModel.b.c.f43498a)) {
                if (kotlin.jvm.internal.l.c(bVar, FamilyInfoViewModel.b.a.f43495a)) {
                    a1 a1Var = a1.f60659a;
                    i10.f35426a = familyInfoFragment;
                    i10.f35429d = 1;
                    a1Var.getClass();
                    objE = a1.j().e(a1.f60680x, Boolean.FALSE, i10);
                    if (objE == aVar) {
                        return aVar;
                    }
                } else {
                    if (!(bVar instanceof FamilyInfoViewModel.b.C0522b)) {
                        throw new p020ai.n();
                    }
                    FamilyInfoViewModel.b.C0522b c0522b = (FamilyInfoViewModel.b.C0522b) bVar;
                    familyInfoFragment.w1(c0522b.f43496a, c0522b.f43497b, new G5.h(3));
                }
            }
            return Unit.f62964a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        familyInfoFragment = i10.f35426a;
        r.b(objE);
        if (((Boolean) objE).booleanValue()) {
            M9.p.p(M.g(familyInfoFragment), R.id.family_setup_fragment, p352r2.c.a(new Pair("key_navigate_to_family_info", Boolean.TRUE)), null, null, 12);
        } else {
            familyInfoFragment.finish();
        }
        return Unit.f62964a;
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        getParentFragmentManager().h0("requestkey_verifyCVV", getViewLifecycleOwner(), new C2.h(this));
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new p033b9.G(this, null), 3);
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new H(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1349481188);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(z1().getState(), interfaceC6988n);
        List<com.apple.android.music.icloud2.model.a> list = ((FamilyInfoViewModel.c) interfaceC7000t0C.getValue()).f43499a;
        interfaceC6988n.P(-602908611);
        boolean zO = interfaceC6988n.O(list);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = z1().getPreferenceItems(((FamilyInfoViewModel.c) interfaceC7000t0C.getValue()).f43499a, new b(1, this, FamilyInfoFragment.class, "openMemberDetails", "openMemberDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$Member;)V", 0), new c(1, this, FamilyInfoFragment.class, "openPendingInviteDetails", "openPendingInviteDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$PendingInvite;)V", 0), new d(0, this, FamilyInfoFragment.class, "onAddMemberClicked", "onAddMemberClicked()V", 0));
            interfaceC6988n.t(objA);
        }
        List list2 = (List) objA;
        interfaceC6988n.J();
        O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        C2253o2.a(list2, z1().getSettingsManager(), null, null, q.s(interfaceC6988n, R.string.settings_label_family), 0.0f, null, null, H0.i.c(1742517986, true, new a(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 100663296, BR.isLive);
        interfaceC6988n.P(-417494950);
        if (((FamilyInfoViewModel.c) interfaceC7000t0C.getValue()).f43501c) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        if (error instanceof com.apple.android.music.common.viewmodel.a.c) {
            finish();
        } else {
            if (error instanceof com.apple.android.music.common.viewmodel.a.f) {
                return;
            }
            super.u1(error);
        }
    }

    public final Bundle y1(FamilyInfoViewModel.c cVar) {
        Object next;
        ICloudFamilyMember iCloudFamilyMember;
        long jB = F.b();
        List<com.apple.android.music.icloud2.model.a> list = cVar.f43499a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof com.apple.android.music.icloud2.model.a.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((com.apple.android.music.icloud2.model.a.b) next).f43578a != jB);
        com.apple.android.music.icloud2.model.a.b bVar = (com.apple.android.music.icloud2.model.a.b) next;
        ICloudMemberType ageClassification = (bVar == null || (iCloudFamilyMember = bVar.f43583f) == null) ? null : iCloudFamilyMember.getAgeClassification();
        Long organizerDsid = t1().getOrganizerDsid();
        Pair pair = new Pair("key_icloud_is_family_organizer_dsid", Long.valueOf(organizerDsid != null ? organizerDsid.longValue() : 0L));
        Pair pair2 = new Pair(G.f51107d, Boolean.valueOf(cVar.f43502d));
        String strName = ageClassification != null ? ageClassification.name() : null;
        if (strName == null) {
            strName = "";
        }
        return p352r2.c.a(pair, pair2, new Pair("key_intent_viewing_member_ageclassififcation", strName));
    }

    public final FamilyInfoViewModel z1() {
        return (FamilyInfoViewModel) this.f43361d.getValue();
    }
}
