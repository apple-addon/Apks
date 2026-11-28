package com.apple.android.music.icloud2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.model.AbstractC12559a;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import com.apple.android.music.utils.C15495G;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p046C2.C0482h;
import p087E.C0911a;
import p089E1.C0953M;
import p135G5.C1552h;
import p151H0.C1853i;
import p195J3.C2454F;
import p262M9.C3671p;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4390w;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p567b9.AbstractC9873Z;
import p567b9.C9855G;
import p567b9.C9856H;
import p567b9.C9857I;
import p567b9.C9860L;
import p580c9.C10164e;
import p712ja.C19418a1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyInfoFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44578e = 0;

    /* JADX INFO: renamed from: d */
    public final C9163d0 f44579d;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12477a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f44581b;

        public C12477a(InterfaceC25623t0 interfaceC25623t0) {
            this.f44581b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                int i10 = FamilyInfoFragment.f44578e;
                InterfaceC25623t0 interfaceC25623t0 = this.f44581b;
                C10164e c10164e = ((FamilyInfoViewModel.C12542c) interfaceC25623t0.getValue()).f44718b;
                interfaceC25604n2.mo31810P(433592857);
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                FamilyInfoFragment familyInfoFragment = FamilyInfoFragment.this;
                if (c10164e != null) {
                    boolean z10 = ((FamilyInfoViewModel.C12542c) interfaceC25623t0.getValue()).f44723g;
                    interfaceC25604n2.mo31810P(1930581346);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(familyInfoFragment);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == c26305a) {
                        objMo31795A = new C12524h(0, familyInfoFragment, FamilyInfoFragment.class, "showPaymentInformation", "showPaymentInformation()V", 0);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C9860L.m14171b(c10164e, z10, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(433609074);
                Bundle arguments = familyInfoFragment.getArguments();
                if (arguments != null && arguments.getBoolean(C15495G.f52486e, false)) {
                    interfaceC25604n2.mo31810P(433611155);
                    boolean zMo31797C2 = interfaceC25604n2.mo31797C(familyInfoFragment);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == c26305a) {
                        C12525i c12525i = new C12525i(0, familyInfoFragment, FamilyInfoFragment.class, "finish", "finish()V", 0);
                        interfaceC25604n2.mo31830t(c12525i);
                        objMo31795A2 = c12525i;
                    }
                    interfaceC25604n2.mo31804J();
                    C9860L.m14170a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A2), interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12478b extends C19980k implements InterfaceC21233l<AbstractC12559a.b, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC12559a.b bVar) {
            boolean z10;
            AbstractC12559a.b p8 = bVar;
            C19981l.m26525g(p8, "p0");
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f44578e;
            FamilyInfoViewModel.C12542c value = familyInfoFragment.m16377z1().getState().getValue();
            C4390w c4390wM1666g = C0953M.m1666g(familyInfoFragment);
            Bundle bundleM16376y1 = familyInfoFragment.m16376y1(value);
            float f10 = C9860L.f35981a;
            List<AbstractC12559a> list = value.f44717a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof AbstractC12559a.b) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                z10 = false;
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((AbstractC12559a.b) it.next()).f44801f.getAgeClassification() == ICloudMemberType.CHILD) {
                        z10 = true;
                    }
                }
                z10 = false;
            }
            bundleM16376y1.putBoolean("intent_key_family_has_u13", z10);
            bundleM16376y1.putSerializable("key_family_member_details", p8.f44801f);
            Unit unit = Unit.f64582a;
            C3671p.m5699p(c4390wM1666g, R.id.family_member_details_fragment, bundleM16376y1, null, null, 12);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12479c extends C19980k implements InterfaceC21233l<AbstractC12559a.c, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC12559a.c cVar) {
            AbstractC12559a.c p8 = cVar;
            C19981l.m26525g(p8, "p0");
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f44578e;
            FamilyInfoViewModel.C12542c value = familyInfoFragment.m16377z1().getState().getValue();
            C4390w c4390wM1666g = C0953M.m1666g(familyInfoFragment);
            Bundle bundleM16376y1 = familyInfoFragment.m16376y1(value);
            bundleM16376y1.putSerializable("key_family_pending_member_details", p8.f44805d);
            Unit unit = Unit.f64582a;
            C3671p.m5699p(c4390wM1666g, R.id.family_member_details_fragment, bundleM16376y1, null, null, 12);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12480d extends C19980k implements InterfaceC21222a<Unit> {
        /* JADX WARN: Code duplicated, block: B:8:0x0043  */
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
            int i10 = FamilyInfoFragment.f44578e;
            FamilyInfoViewModel.C12542c value = familyInfoFragment.m16377z1().getState().getValue();
            if (value.f44720d) {
                C3671p.m5699p(C0953M.m1666g(familyInfoFragment), R.id.family_add_new_member_fragment, C22902c.m29230a(new Pair(C15495G.f52485d, Boolean.valueOf(value.f44720d))), null, null, 12);
            } else {
                if (C19981l.m26521c(value.f44721e, Boolean.TRUE)) {
                    C3671p.m5699p(C0953M.m1666g(familyInfoFragment), R.id.family_add_new_member_fragment, C22902c.m29230a(new Pair(C15495G.f52485d, Boolean.valueOf(value.f44720d))), null, null, 12);
                } else {
                    C3671p.m5699p(C0953M.m1666g(familyInfoFragment), R.id.family_cvv_verification_fragment, C22902c.m29230a(new Pair("intent_key_is_create_child_id", Boolean.FALSE)), null, null, 12);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12481e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12481e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return FamilyInfoFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12482f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12481e f44583a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12482f(C12481e c12481e) {
            super(0);
            this.f44583a = c12481e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44583a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12483g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44584a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12483g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44584a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44584a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12484h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44585a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12484h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44585a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44585a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilyInfoFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12485i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44587b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12485i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44587b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44587b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = FamilyInfoFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilyInfoFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12482f(new C12481e()));
        this.f44579d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(FamilyInfoViewModel.class), new C12483g(interfaceC8534kM11030a), new C12484h(interfaceC8534kM11030a), new C12485i(interfaceC8534kM11030a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: x1 */
    public static final Object m16375x1(FamilyInfoFragment familyInfoFragment, FamilyInfoViewModel.AbstractC12541b abstractC12541b, AbstractC18775c abstractC18775c) {
        C9857I c9857i;
        familyInfoFragment.getClass();
        if (abstractC18775c instanceof C9857I) {
            c9857i = (C9857I) abstractC18775c;
            int i10 = c9857i.f35976d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9857i.f35976d = i10 - Integer.MIN_VALUE;
            } else {
                c9857i = new C9857I(familyInfoFragment, abstractC18775c);
            }
        } else {
            c9857i = new C9857I(familyInfoFragment, abstractC18775c);
        }
        Object objM25680e = c9857i.f35974b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9857i.f35976d;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            if (!C19981l.m26521c(abstractC12541b, FamilyInfoViewModel.AbstractC12541b.c.f44716a)) {
                if (C19981l.m26521c(abstractC12541b, FamilyInfoViewModel.AbstractC12541b.a.f44713a)) {
                    C19418a1 c19418a1 = C19418a1.f62237a;
                    c9857i.f35973a = familyInfoFragment;
                    c9857i.f35976d = 1;
                    c19418a1.getClass();
                    objM25680e = C19418a1.m25769j().m25680e(C19418a1.f62260x, Boolean.FALSE, c9857i);
                    if (objM25680e == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (!(abstractC12541b instanceof FamilyInfoViewModel.AbstractC12541b.b)) {
                        throw new C8537n();
                    }
                    FamilyInfoViewModel.AbstractC12541b.b bVar = (FamilyInfoViewModel.AbstractC12541b.b) abstractC12541b;
                    familyInfoFragment.m14178w1(bVar.f44714a, bVar.f44715b, new C1552h(3));
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        familyInfoFragment = c9857i.f35973a;
        C8541r.m11034b(objM25680e);
        if (((Boolean) objM25680e).booleanValue()) {
            C3671p.m5699p(C0953M.m1666g(familyInfoFragment), R.id.family_setup_fragment, C22902c.m29230a(new Pair("key_navigate_to_family_info", Boolean.TRUE)), null, null, 12);
        } else {
            familyInfoFragment.finish();
        }
        return Unit.f64582a;
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        getParentFragmentManager().m12191h0("requestkey_verifyCVV", getViewLifecycleOwner(), new C0482h(this));
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9855G(this, null), 3);
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C9856H(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1349481188);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16377z1().getState(), interfaceC25604n);
        List<AbstractC12559a> list = ((FamilyInfoViewModel.C12542c) interfaceC25623t0M28510c.getValue()).f44717a;
        interfaceC25604n.mo31810P(-602908611);
        boolean zMo31809O = interfaceC25604n.mo31809O(list);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = m16377z1().getPreferenceItems(((FamilyInfoViewModel.C12542c) interfaceC25623t0M28510c.getValue()).f44717a, new C12478b(1, this, FamilyInfoFragment.class, "openMemberDetails", "openMemberDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$Member;)V", 0), new C12479c(1, this, FamilyInfoFragment.class, "openPendingInviteDetails", "openPendingInviteDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$PendingInvite;)V", 0), new C12480d(0, this, FamilyInfoFragment.class, "onAddMemberClicked", "onAddMemberClicked()V", 0));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        List list2 = (List) objMo31795A;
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
        C6111o2.m8434a(list2, m16377z1().getSettingsManager(), null, null, C4303q.m6520s(interfaceC25604n, R.string.settings_label_family), 0.0f, null, null, C1853i.m3073c(1742517986, true, new C12477a(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 100663296, C13449BR.isLive);
        interfaceC25604n.mo31810P(-417494950);
        if (((FamilyInfoViewModel.C12542c) interfaceC25623t0M28510c.getValue()).f44719c) {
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
        if (error instanceof AbstractC12039a.c) {
            finish();
        } else {
            if (error instanceof AbstractC12039a.f) {
                return;
            }
            super.mo14176u1(error);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final Bundle m16376y1(FamilyInfoViewModel.C12542c c12542c) {
        Object next;
        ICloudFamilyMember iCloudFamilyMember;
        long jM3864b = C2454F.m3864b();
        List<AbstractC12559a> list = c12542c.f44717a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof AbstractC12559a.b) {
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
        } while (((AbstractC12559a.b) next).f44796a != jM3864b);
        AbstractC12559a.b bVar = (AbstractC12559a.b) next;
        ICloudMemberType ageClassification = (bVar == null || (iCloudFamilyMember = bVar.f44801f) == null) ? null : iCloudFamilyMember.getAgeClassification();
        Long organizerDsid = m14175t1().getOrganizerDsid();
        Pair pair = new Pair("key_icloud_is_family_organizer_dsid", Long.valueOf(organizerDsid != null ? organizerDsid.longValue() : 0L));
        Pair pair2 = new Pair(C15495G.f52485d, Boolean.valueOf(c12542c.f44720d));
        String strName = ageClassification != null ? ageClassification.name() : null;
        if (strName == null) {
            strName = "";
        }
        return C22902c.m29230a(pair, pair2, new Pair("key_intent_viewing_member_ageclassififcation", strName));
    }

    /* JADX INFO: renamed from: z1 */
    public final FamilyInfoViewModel m16377z1() {
        return (FamilyInfoViewModel) this.f44579d.getValue();
    }
}
