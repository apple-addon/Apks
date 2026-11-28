package com.apple.android.music.settings2.fragment;

import ac.C8475b;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.p586ui.modal.C15407X0;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p010Aa.C0108n;
import p032Ba.C0287J;
import p032Ba.C0290M;
import p032Ba.C0293P;
import p087E.C0911a;
import p089E1.C0953M;
import p116F7.C1335r;
import p135G5.C1549e;
import p151H0.C1853i;
import p212K.C3024k1;
import p212K.C3027l1;
import p234L0.C3414g;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p298O4.C4344A;
import p298O4.C4345B;
import p298O4.C4355L;
import p304Oa.C4428e;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p361R4.C5017n;
import p377S.C5546M0;
import p388Sa.C5773J;
import p389Sb.C6111o2;
import p449Vb.C7086A0;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import ua.C23435a;
import ua.C23437c;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0017²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/SettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isNetworkAvailable", "", "crossFadeSummary", "downloadLocationSummary", "isSpatialAudioAvailable", "isSpatialAudioEnabled", "isSpatialAudioDownloadEnabled", "isListeningHistoryEnabled", "isPinsDownloadEnabled", "isPinsDownloadRowEnabled", "isAddFavoritesToLibraryEnabled", "isAddPlaylistSongsToLibraryEnabled", "isMediaLibraryReady", "isSpatialAudioConfirmShown", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "pinState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ int f50859Y = 0;

    /* JADX INFO: renamed from: H */
    public final C0100f f50860H;

    /* JADX INFO: renamed from: L */
    public final C1549e f50861L;

    /* JADX INFO: renamed from: M */
    public final C3414g f50862M;

    /* JADX INFO: renamed from: Q */
    public final C0287J f50863Q;

    /* JADX INFO: renamed from: T */
    public final ViewOnClickListenerC14887E f50864T;

    /* JADX INFO: renamed from: U */
    public final C0290M f50865U;

    /* JADX INFO: renamed from: V */
    public final C0108n f50866V;

    /* JADX INFO: renamed from: W */
    public final C5017n f50867W;

    /* JADX INFO: renamed from: X */
    public final C0293P f50868X;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50869a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f50870b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f50871c;

    /* JADX INFO: renamed from: d */
    public final C4355L f50872d;

    /* JADX INFO: renamed from: e */
    public final C7086A0 f50873e;

    /* JADX INFO: renamed from: f */
    public final C1335r f50874f;

    /* JADX INFO: renamed from: g */
    public final C4344A f50875g;

    /* JADX INFO: renamed from: h */
    public final C4345B f50876h;

    /* JADX INFO: renamed from: j */
    public final C0095a f50877j;

    /* JADX INFO: renamed from: k */
    public final C5546M0 f50878k;

    /* JADX INFO: renamed from: l */
    public final C3024k1 f50879l;

    /* JADX INFO: renamed from: x */
    public final C3027l1 f50880x;

    /* JADX INFO: renamed from: y */
    public final C0099e f50881y;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14934a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((SettingsViewModel) this.receiver).dismissSpatialAudioConfirm();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14935b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14935b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.settings_dolby_atmos_confirm_positive);
                int i10 = SettingsFragment.f50859Y;
                SettingsViewModel settingsViewModelM19006t1 = SettingsFragment.this.m19006t1();
                interfaceC25604n2.mo31810P(-960508919);
                boolean zMo31797C = interfaceC25604n2.mo31797C(settingsViewModelM19006t1);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14888F c14888f = new C14888F(0, settingsViewModelM19006t1, SettingsViewModel.class, "confirmSpatialAudioEnabled", "confirmSpatialAudioEnabled()V", 0);
                    interfaceC25604n2.mo31830t(c14888f);
                    objMo31795A = c14888f;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14936c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14936c() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.cancel);
                int i10 = SettingsFragment.f50859Y;
                SettingsViewModel settingsViewModelM19006t1 = SettingsFragment.this.m19006t1();
                interfaceC25604n2.mo31810P(-960500887);
                boolean zMo31797C = interfaceC25604n2.mo31797C(settingsViewModelM19006t1);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14889G c14889g = new C14889G(0, settingsViewModelM19006t1, SettingsViewModel.class, "dismissSpatialAudioConfirm", "dismissSpatialAudioConfirm()V", 0);
                    interfaceC25604n2.mo31830t(c14889g);
                    objMo31795A = c14889g;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14937d extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((PinViewModel) this.receiver).dismiss();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1", m24904f = "SettingsFragment.kt", m24905l = {65}, m24906m = "invokeSuspend")
    public static final class C14938e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50884a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1$1", m24904f = "SettingsFragment.kt", m24905l = {66}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50886a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SettingsFragment f50887b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26182a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ SettingsFragment f50888a;

                public C26182a(SettingsFragment settingsFragment) {
                    this.f50888a = settingsFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    Boolean bool = (Boolean) obj;
                    bool.getClass();
                    this.f50888a.f50873e.invoke(bool);
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingsFragment settingsFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50887b = settingsFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f50887b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50886a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    int i11 = SettingsFragment.f50859Y;
                    SettingsFragment settingsFragment = this.f50887b;
                    InterfaceC4864g<Boolean> signInFinished = settingsFragment.m19006t1().getSignInFinished();
                    C26182a c26182a = new C26182a(settingsFragment);
                    this.f50886a = 1;
                    if (signInFinished.collect(c26182a, this) == enumC18475a) {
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

        public C14938e(Continuation<? super C14938e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C14938e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14938e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50884a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                SettingsFragment settingsFragment = SettingsFragment.this;
                a aVar = new a(settingsFragment, null);
                this.f50884a = 1;
                if (C9146P.m12787b(settingsFragment, bVar, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1", m24904f = "SettingsFragment.kt", m24905l = {C13449BR.isDescriptionEnabled}, m24906m = "invokeSuspend")
    public static final class C14939f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50889a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$f$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1$1", m24904f = "SettingsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f50891a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f50891a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                boolean z10 = this.f50891a;
                int i10 = SettingsFragment.f50859Y;
                return Boolean.valueOf(!z10);
            }
        }

        public C14939f(Continuation<? super C14939f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C14939f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14939f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50889a;
            SettingsFragment settingsFragment = SettingsFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<Boolean> privacyPageVisible = ((OffersOrStorePageVisibilityViewModel) settingsFragment.f50869a.getValue()).getPrivacyPageVisible();
                a aVar = new a(2, null);
                this.f50889a = 1;
                if (C12947Q0.m16693w(privacyPageVisible, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (settingsFragment.isAdded()) {
                C0953M.m1666g(settingsFragment).m6720e(R.id.action_pop_to_music_content, null, null, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14940g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14940g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return SettingsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14941h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14941h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return SettingsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14942i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14942i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = SettingsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14943j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50896b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14943j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50896b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50896b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14944k extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14944k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14945l extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14944k f50898a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14945l(C14944k c14944k) {
            super(0);
            this.f50898a = c14944k;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50898a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14946m extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50899a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14946m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50899a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50899a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14947n extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50900a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14947n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50900a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50900a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14948o extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50902b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14948o(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50902b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50902b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14949p extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14949p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14950q extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14949p f50904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14950q(C14949p c14949p) {
            super(0);
            this.f50904a = c14949p;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50904a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14951r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50905a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14951r(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50905a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50905a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14952s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50906a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14952s(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50906a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50906a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SettingsFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f50869a = C9009a0.m12306a(this, c19966h.mo26494b(OffersOrStorePageVisibilityViewModel.class), new C14940g(), new C14941h(), new C14942i());
        C14944k c14944k = new C14944k();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C14945l(c14944k));
        this.f50870b = C9009a0.m12306a(this, c19966h.mo26494b(SettingsViewModel.class), new C14946m(interfaceC8534kM11030a), new C14947n(interfaceC8534kM11030a), new C14948o(interfaceC8534kM11030a));
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C14950q(new C14949p()));
        this.f50871c = C9009a0.m12306a(this, c19966h.mo26494b(PinViewModel.class), new C14951r(interfaceC8534kM11030a2), new C14952s(interfaceC8534kM11030a2), new C14943j(interfaceC8534kM11030a2));
        this.f50872d = new C4355L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f50873e = new C7086A0(this, 5);
        this.f50874f = new C1335r(this, 11);
        this.f50875g = new C4344A(this, 5);
        this.f50876h = new C4345B(this, 9);
        this.f50877j = new C0095a(this, 10);
        this.f50878k = new C5546M0(this, 13);
        this.f50879l = new C3024k1(this, 4);
        this.f50880x = new C3027l1(this, 3);
        this.f50881y = new C0099e(this, 8);
        this.f50860H = new C0100f(this, 8);
        this.f50861L = new C1549e(this, 6);
        this.f50862M = new C3414g(this, 7);
        this.f50863Q = new C0287J(this, 7);
        this.f50864T = new ViewOnClickListenerC14887E(this, 0);
        this.f50865U = new C0290M(this, 6);
        this.f50866V = new C0108n(this, 1);
        this.f50867W = new C5017n(this, 8);
        this.f50868X = new C0293P(this, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        Integer numValueOf;
        interfaceC25604n.mo31810P(84428496);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m19006t1().getPreferencesStateFlow(), interfaceC25604n);
        C4428e.f15080a.getClass();
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(C4428e.f15083d, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m19006t1().getCrossFadeSummary(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(m19006t1().getDownloadLocationSummary(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m19006t1().isSpatialAudioAvailable(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c6 = C21844b.m28510c(m19006t1().isSpatialAudioEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c7 = C21844b.m28510c(m19006t1().isSpatialAudioDownloadEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c8 = C21844b.m28510c(m19006t1().isListeningHistoryEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c9 = C21844b.m28510c(m19006t1().isPinsDownloadEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c10 = C21844b.m28510c(m19006t1().isPinsDownloadRowEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c11 = C21844b.m28510c(m19006t1().isAddFavoritesToLibraryEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c12 = C21844b.m28510c(m19006t1().isAddPlaylistSongsToLibraryEnabled(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c13 = C21844b.m28510c(m19006t1().isMediaLibraryReady(), interfaceC25604n);
        C6111o2.m8434a(m19006t1().getPreferenceItems(((Boolean) interfaceC25623t0M28510c2.getValue()).booleanValue(), this.f50876h, this.f50863Q, this.f50865U, this.f50879l, this.f50880x, this.f50881y, this.f50860H, this.f50878k, this.f50866V, this.f50867W, this.f50868X, this.f50874f, this.f50875g, this.f50861L, this.f50862M, this.f50877j, (String) interfaceC25623t0M28510c3.getValue(), ((Boolean) interfaceC25623t0M28510c5.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c6.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c7.getValue()).booleanValue(), (String) interfaceC25623t0M28510c4.getValue(), ((Boolean) interfaceC25623t0M28510c8.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c9.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c10.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c11.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c12.getValue()).booleanValue(), ((Boolean) interfaceC25623t0M28510c13.getValue()).booleanValue()), m19006t1().getSettingsManager(), null, (AbstractC4310e) interfaceC25623t0M28510c.getValue(), C4303q.m6520s(interfaceC25604n, R.string.settings), 0.0f, null, null, null, interfaceC25604n, 0, 484);
        InterfaceC25623t0 interfaceC25623t0M28510c14 = C21844b.m28510c(m19006t1().isSpatialAudioConfirmShown(), interfaceC25604n);
        interfaceC25604n.mo31810P(-678142335);
        boolean zBooleanValue = ((Boolean) interfaceC25623t0M28510c14.getValue()).booleanValue();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zBooleanValue) {
            SettingsViewModel settingsViewModelM19006t1 = m19006t1();
            interfaceC25604n.mo31810P(-678134038);
            boolean zMo31797C = interfaceC25604n.mo31797C(settingsViewModelM19006t1);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == c26305a) {
                C14934a c14934a = new C14934a(0, settingsViewModelM19006t1, SettingsViewModel.class, "dismissSpatialAudioConfirm", "dismissSpatialAudioConfirm()V", 0);
                interfaceC25604n.mo31830t(c14934a);
                objMo31795A = c14934a;
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A), C1853i.m3073c(139154749, true, new C14935b(), interfaceC25604n), null, C1853i.m3073c(-784012677, true, new C14936c(), interfaceC25604n), C14974v.f50950a, C14974v.f50951b, interfaceC25604n, 224304, 4);
        }
        interfaceC25604n.mo31804J();
        C9163d0 c9163d0 = this.f50871c;
        InterfaceC25623t0 interfaceC25623t0M28510c15 = C21844b.m28510c(((PinViewModel) c9163d0.getValue()).getUiState(), interfaceC25604n);
        if (((PinViewModel.C15057a) interfaceC25623t0M28510c15.getValue()).f51184a) {
            PinViewModel.C15057a c15057a = (PinViewModel.C15057a) interfaceC25623t0M28510c15.getValue();
            c15057a.getClass();
            int i12 = PinViewModel.C15057a.a.f51188a[c15057a.f51185b.ordinal()];
            if (i12 == 1) {
                i11 = R.string.create_explicit_pin_title;
            } else {
                if (i12 != 2 && i12 != 3) {
                    throw new C8537n();
                }
                i11 = R.string.enter_previously_created_pin_to_unlock;
            }
            String strM6520s = C4303q.m6520s(interfaceC25604n, i11);
            PinViewModel.C15057a c15057a2 = (PinViewModel.C15057a) interfaceC25623t0M28510c15.getValue();
            if (c15057a2.f51186c) {
                numValueOf = Integer.valueOf(R.string.create_explicit_pin_error);
            } else {
                numValueOf = c15057a2.f51185b == PinViewModel.EnumC15058b.CREATE ? Integer.valueOf(R.string.create_explicit_pin_message) : null;
            }
            interfaceC25604n.mo31810P(-678099873);
            String strM6520s2 = numValueOf != null ? C4303q.m6520s(interfaceC25604n, numValueOf.intValue()) : null;
            interfaceC25604n.mo31804J();
            boolean z10 = ((PinViewModel.C15057a) interfaceC25623t0M28510c15.getValue()).f51186c;
            int i13 = ((PinViewModel.C15057a) interfaceC25623t0M28510c15.getValue()).f51187d;
            PinViewModel pinViewModel = (PinViewModel) c9163d0.getValue();
            interfaceC25604n.mo31810P(-678083334);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(pinViewModel);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                C14937d c14937d = new C14937d(0, pinViewModel, PinViewModel.class, "dismiss", "dismiss()V", 0);
                interfaceC25604n.mo31830t(c14937d);
                objMo31795A2 = c14937d;
            }
            InterfaceC23818g interfaceC23818g = (InterfaceC23818g) objMo31795A2;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-678094552);
            boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C5773J(this, 3);
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            C15407X0.m19253a(strM6520s, (InterfaceC21233l) objMo31795A3, (InterfaceC21222a) interfaceC23818g, null, strM6520s2, z10, i13, interfaceC25604n, 0);
        }
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C14938e(null), 3);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m19006t1().notifyLifecycleStarted(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        m19006t1().notifyLifecycleStarted(false);
    }

    /* JADX INFO: renamed from: s1 */
    public final void m19005s1() {
        C23435a c23435aM29724a = C23437c.f78255d.m29724a();
        if (c23435aM29724a == null) {
            return;
        }
        int iM29723a = c23435aM29724a.m29723a();
        Intent intent = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        intent.putExtra("android.media.extra.PACKAGE_NAME", AppleMusicApplication.C10541a.m15193a().getPackageName());
        intent.putExtra("android.media.extra.AUDIO_SESSION", iM29723a);
        intent.putExtra("android.media.extra.CONTENT_TYPE", 0);
        try {
            startActivityForResult(intent, 112);
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final SettingsViewModel m19006t1() {
        return (SettingsViewModel) this.f50870b.getValue();
    }
}
