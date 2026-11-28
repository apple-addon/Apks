package com.apple.android.music.icloud2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8529f;
import ai.InterfaceC8534k;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.fragment.FamilySetupFragment;
import com.apple.android.music.icloud2.model.FamilySetupViewModel;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19970a;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import mh.C20704w;
import p032Ba.C0324k0;
import p035Bd.C0354c;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1365k;
import p149Gj.C1715f;
import p212K.C2942A0;
import p212K.C3018i1;
import p262M9.C3671p;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4355L;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p388Sa.C5810o;
import p389Sb.C5852E1;
import p389Sb.C6152u1;
import p389Sb.C6157v;
import p506Y8.C7948a;
import p567b9.AbstractC9873Z;
import p567b9.C9854F;
import p567b9.C9866S;
import p567b9.C9868U;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p888u1.C23398c;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "state", "", "shouldLeave", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilySetupFragment extends AbstractC9873Z {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44613e = 0;

    /* JADX INFO: renamed from: d */
    public final C9163d0 f44614d;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$1$1", m24904f = "FamilySetupFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12499a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C12499a(Continuation<? super C12499a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new C12499a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12499a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = FamilySetupFragment.f44613e;
            FamilySetupFragment familySetupFragment = FamilySetupFragment.this;
            familySetupFragment.m16382x1().checkEligibility(familySetupFragment.m14175t1());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$2$1", m24904f = "FamilySetupFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12500b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f44617b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12500b(InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
            super(2, continuation);
            this.f44617b = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new C12500b(this.f44617b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12500b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC25623t0 interfaceC25623t0 = this.f44617b;
            int i10 = FamilySetupFragment.f44613e;
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                FamilySetupFragment.this.m16383y1();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12501c extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            FamilySetupFragment familySetupFragment = (FamilySetupFragment) this.receiver;
            int i10 = FamilySetupFragment.f44613e;
            String bag_value_family_setup_learn_more = familySetupFragment.m14175t1().getBAG_VALUE_FAMILY_SETUP_LEARN_MORE();
            Intent intent = new Intent(familySetupFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
            intent.putExtra("settings_detail_page_type", bag_value_family_setup_learn_more);
            intent.putExtra("key_webview_url", bag_value_family_setup_learn_more);
            familySetupFragment.startActivity(intent);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1", m24904f = "FamilySetupFragment.kt", m24905l = {70}, m24906m = "invokeSuspend")
    public static final class C12502d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44618a;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1$1", m24904f = "FamilySetupFragment.kt", m24905l = {71}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f44620a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FamilySetupFragment f44621b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26166a implements InterfaceC4866h, InterfaceC19977h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ FamilySetupFragment f44622a;

                public C26166a(FamilySetupFragment familySetupFragment) {
                    this.f44622a = familySetupFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    FamilySetupViewModel.AbstractC12555b abstractC12555b = (FamilySetupViewModel.AbstractC12555b) obj;
                    int i10 = FamilySetupFragment.f44613e;
                    FamilySetupFragment familySetupFragment = this.f44622a;
                    familySetupFragment.getClass();
                    if (C19981l.m26521c(abstractC12555b, FamilySetupViewModel.AbstractC12555b.a.f44774a)) {
                        familySetupFragment.m16383y1();
                    } else {
                        if (!(abstractC12555b instanceof FamilySetupViewModel.AbstractC12555b.b)) {
                            throw new C8537n();
                        }
                        FamilySetupViewModel.AbstractC12555b.b bVar = (FamilySetupViewModel.AbstractC12555b.b) abstractC12555b;
                        familySetupFragment.m14178w1(bVar.f44775a, bVar.f44776b, new C9866S(0, familySetupFragment, FamilySetupFragment.class, "finish", "finish()V", 0));
                    }
                    Unit unit = Unit.f64582a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    return unit;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC4866h) && (obj instanceof InterfaceC19977h)) {
                        return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.InterfaceC19977h
                public final InterfaceC8529f<?> getFunctionDelegate() {
                    return new C19970a(2, this.f44622a, FamilySetupFragment.class, "onCreateOutcome", "onCreateOutcome(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$FamilySetupOutcome;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupFragment familySetupFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44621b = familySetupFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44621b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f44620a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    int i11 = FamilySetupFragment.f44613e;
                    FamilySetupFragment familySetupFragment = this.f44621b;
                    InterfaceC4864g<FamilySetupViewModel.AbstractC12555b> createOutcome = familySetupFragment.m16382x1().getCreateOutcome();
                    C26166a c26166a = new C26166a(familySetupFragment);
                    this.f44620a = 1;
                    if (createOutcome.collect(c26166a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public C12502d(Continuation<? super C12502d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new C12502d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12502d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44618a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FamilySetupFragment familySetupFragment = FamilySetupFragment.this;
                InterfaceC9131C viewLifecycleOwner = familySetupFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(familySetupFragment, null);
                this.f44618a = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12503e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12503e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return FamilySetupFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12504f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12503e f44624a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12504f(C12503e c12503e) {
            super(0);
            this.f44624a = c12503e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44624a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12505g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44625a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12505g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44625a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44625a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12506h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44626a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12506h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44626a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44626a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12507i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44628b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12507i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44628b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44628b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = FamilySetupFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilySetupFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12504f(new C12503e()));
        this.f44614d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(FamilySetupViewModel.class), new C12505g(interfaceC8534kM11030a), new C12506h(interfaceC8534kM11030a), new C12507i(interfaceC8534kM11030a));
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12502d(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1398018280);
        final InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16382x1().getState(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16382x1().getNavigateToFamilyInfo(), interfaceC25604n);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-2060823254);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj) {
            objMo31795A = new C12499a(null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, interfaceC25604n);
        Boolean bool = (Boolean) interfaceC25623t0M28510c2.getValue();
        bool.getClass();
        interfaceC25604n.mo31810P(-2060817388);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M28510c2) | interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C12500b(interfaceC25623t0M28510c2, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar2);
        } else {
            interfaceC25604n.mo31828r();
        }
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C1715f.m2925k(C5589f1.m8193d(aVar, 1.0f), c20704wM2927m, 0.0f, 6), C3018i1.m4849b(interfaceC25604n), true, true);
        C6157v.f20766a.getClass();
        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM4850c, 0.0f, 0.0f, 0.0f, C6157v.m8444d(0.0f, interfaceC25604n, 48, 1).f18914e, 7);
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, interfaceC25604n, 48);
        int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n);
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar2);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
        C1365k.m2301e(iHashCode2, interfaceC25604n, bVar, interfaceC25604n, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
        C2942A0.m4779a(C23398c.m29691a(R.drawable.family_upsell_artwork, interfaceC25604n, 6), null, C5540J0.m8136a(C5589f1.m8194e(aVar, 1.0f), 1.1f, false), null, InterfaceC20527k.a.f66630a, 0.0f, null, interfaceC25604n, 25016, 104);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.family_setup_page_header);
        C25519E1 c25519e1 = C5068n.f17226e;
        C9868U.m14173a(strM6520s, ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36250d, null, C0953M.m1665f(interfaceC25604n, R.dimen.margin_24), interfaceC25604n, 0, 4);
        C9868U.m14173a(C4303q.m6520s(interfaceC25604n, R.string.description_family_setup), ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36258l, null, 0.0f, interfaceC25604n, 0, 12);
        C9868U.m14173a(C4303q.m6520s(interfaceC25604n, R.string.footer_family_setup), ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36258l, null, 0.0f, interfaceC25604n, 0, 12);
        C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n, R.dimen.margin_24)), interfaceC25604n);
        InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(interfaceC25604n, R.dimen.margin_24), 0.0f, 2);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.continue_button);
        C25519E1 c25519e2 = C5068n.f17225d;
        long j10 = ((C9916a) interfaceC25604n.mo31835y(c25519e2)).f36170J;
        long j11 = ((C9916a) interfaceC25604n.mo31835y(c25519e2)).f36171K;
        interfaceC25604n.mo31810P(-1473451880);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0M28510c) | interfaceC25604n.mo31797C(this);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A3 == obj) {
            objMo31795A3 = new InterfaceC21222a() { // from class: b9.Q
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    int i11 = FamilySetupFragment.f44613e;
                    FamilySetupViewModel.C12556c c12556c = (FamilySetupViewModel.C12556c) interfaceC25623t0M28510c.getValue();
                    if (C19981l.m26521c(c12556c.f44777a, Boolean.TRUE) && !c12556c.f44778b) {
                        FamilySetupFragment familySetupFragment = this.f35990a;
                        familySetupFragment.m16382x1().createFamily(familySetupFragment.m14175t1());
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C6152u1.m8442a(strM6520s2, (InterfaceC21222a) objMo31795A3, interfaceC4280iM8150h, null, j11, j10, null, false, interfaceC25604n, 12582912, 72);
        C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n, R.dimen.padding_8)), interfaceC25604n);
        InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(interfaceC25604n, R.dimen.margin_24), 0.0f, 2);
        String strM6520s3 = C4303q.m6520s(interfaceC25604n, R.string.learn_more_family_sharing);
        long j12 = ((C9916a) interfaceC25604n.mo31835y(c25519e2)).f36170J;
        interfaceC25604n.mo31810P(-1473424536);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A4 == obj) {
            Object c12501c = new C12501c(0, this, FamilySetupFragment.class, "showLearnMore", "showLearnMore()V", 0);
            interfaceC25604n.mo31830t(c12501c);
            objMo31795A4 = c12501c;
        }
        interfaceC25604n.mo31804J();
        C6152u1.m8442a(strM6520s3, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A4), interfaceC4280iM8150h2, null, j12, 0L, null, false, interfaceC25604n, 0, C13449BR.isInitialized);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31810P(2036682855);
        if (((FamilySetupViewModel.C12556c) interfaceC25623t0M28510c.getValue()).f44778b) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C9854F.f35957a, interfaceC25604n, 56);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16382x1().onRequestFailed();
        if (!(error instanceof AbstractC12039a.b)) {
            super.mo14176u1(error);
            return;
        }
        AbstractC12039a.b bVar = (AbstractC12039a.b) error;
        String string = getString(R.string.ok);
        C19981l.m26524f(string, "getString(...)");
        List listM568l = C0354c.m568l(new C15402V.b(string, new C5810o(this, 3), 2));
        showAlertDialog(new C15402V(bVar.f43342a, bVar.f43343b, listM568l, null, 56));
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16382x1().onRequestFailed();
        if (error instanceof AbstractC12039a.h) {
            C7948a c7948a = ((AbstractC12039a.h) error).f43351a;
            m14178w1(c7948a != null ? c7948a.m10410c() : null, c7948a != null ? c7948a.m10409b() : null, new C0324k0(1));
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final FamilySetupViewModel m16382x1() {
        return (FamilySetupViewModel) this.f44614d.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final void m16383y1() {
        C3671p.m5699p(C0953M.m1666g(this), R.id.family_info_fragment, null, new C4355L(true, false, R.id.family_setup_fragment, true, false, -1, -1, -1, -1), null, 10);
    }
}
