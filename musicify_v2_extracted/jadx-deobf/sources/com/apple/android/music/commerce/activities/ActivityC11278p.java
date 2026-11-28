package com.apple.android.music.commerce.activities;

import ai.C8537n;
import ai.C8541r;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15505L;
import com.apple.android.music.utils.C15508M;
import com.apple.android.music.utils.C15510N;
import com.apple.android.music.utils.C15512O;
import com.apple.android.music.utils.C15514P;
import com.apple.android.music.utils.C15516Q;
import com.apple.android.music.utils.C15519S;
import com.apple.android.music.utils.C15526T;
import com.apple.android.music.utils.C15528U;
import com.apple.android.music.utils.C15532W;
import com.apple.android.music.utils.InterfaceC15530V;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p118F9.C1361g;
import p174I3.C2187G;
import p262M9.C3671p;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4856c;
import p355Qj.InterfaceC4866h;
import p655g7.C18683a;
import p661h.C18838g;
import p681i.C19026f;
import p722k.ActivityC19609d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p865s3.AbstractC23015a;
import p974yb.C25371c;
import p974yb.C25372d;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/activities/p;", "Lk/d;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class ActivityC11278p extends ActivityC19609d {

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ int f41198i0 = 0;

    /* JADX INFO: renamed from: d0 */
    public final C9163d0 f41199d0;

    /* JADX INFO: renamed from: e0 */
    public final C9163d0 f41200e0;

    /* JADX INFO: renamed from: f0 */
    public C4059J0 f41201f0;

    /* JADX INFO: renamed from: g0 */
    public ComposeView f41202g0;

    /* JADX INFO: renamed from: h0 */
    public final C18838g f41203h0;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return ActivityC11278p.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ActivityC11278p.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ActivityC11278p.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return ActivityC11278p.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ActivityC11278p.this.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ActivityC11278p.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$startDialogEventCollection$1", m24904f = "StoreBaseActivityKt.kt", m24905l = {C13449BR.frequencyTxt}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41210a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$startDialogEventCollection$1$1", m24904f = "StoreBaseActivityKt.kt", m24905l = {C13449BR.friendsSetting}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f41212a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ActivityC11278p f41213b;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26148a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ActivityC11278p f41214a;

                public C26148a(ActivityC11278p activityC11278p) {
                    this.f41214a = activityC11278p;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    InterfaceC15530V interfaceC15530V = (InterfaceC15530V) obj;
                    int i10 = ActivityC11278p.f41198i0;
                    C15512O.f52536a.getClass();
                    C19981l.m26525g(interfaceC15530V, "<this>");
                    C19965G.f64588a.mo26494b(interfaceC15530V.getClass()).mo26514h();
                    interfaceC15530V.toString();
                    boolean z10 = interfaceC15530V instanceof C15514P;
                    ActivityC11278p activityC11278p = this.f41214a;
                    if (z10) {
                        activityC11278p.m15656U().showAuthenticationDialog(((C15514P) interfaceC15530V).f52541a);
                    } else if (interfaceC15530V instanceof C15512O) {
                        activityC11278p.m15656U().hideAuthenticationDialog();
                    } else if (interfaceC15530V instanceof C15505L) {
                        activityC11278p.m15656U().showAMSAuthWithType(((C15505L) interfaceC15530V).f52527a);
                    } else {
                        if (interfaceC15530V instanceof C15510N) {
                            C18683a dialogState = activityC11278p.m15656U().getDialogState();
                            C25371c c25371c = dialogState != null ? dialogState.f60206a : null;
                            C18683a c18683a = ((C15510N) interfaceC15530V).f52534a;
                            if (C19981l.m26521c(c25371c, c18683a.f60206a)) {
                                C25372d c25372d = new C25372d();
                                c25372d.f87095c = true;
                                c18683a.f60207b.invoke(c25372d);
                            } else {
                                activityC11278p.m15656U().showAuthFlowDialog(c18683a);
                            }
                        } else if (interfaceC15530V.equals(C15508M.f52532a)) {
                            activityC11278p.m15656U().hideAuthFlowDialog();
                        } else if (interfaceC15530V instanceof C15519S) {
                            C15519S c15519s = (C15519S) interfaceC15530V;
                            activityC11278p.m15656U().showCommerceWebDialog(c15519s.f52548a, c15519s.f52549b);
                        } else if (interfaceC15530V instanceof C15516Q) {
                            InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingCommerceWebViewCallback = activityC11278p.m15656U().consumePendingCommerceWebViewCallback();
                            if (interfaceC21233lConsumePendingCommerceWebViewCallback != null) {
                                C25372d c25372d2 = new C25372d();
                                c25372d2.f87095c = true;
                                interfaceC21233lConsumePendingCommerceWebViewCallback.invoke(c25372d2);
                            }
                            activityC11278p.m15656U().hideCommerceWebDialog();
                        } else if (interfaceC15530V instanceof C15528U) {
                            activityC11278p.m15656U().setPendingPrivacySplashCallback(((C15528U) interfaceC15530V).f52569a);
                            Intent intent = new Intent(activityC11278p, (Class<?>) StaticHtmlActivity.class);
                            intent.putExtra(activityC11278p.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), "detail_page_privacy_apple_id");
                            intent.putExtra("startEnterTransition", R.anim.activity_slide_up);
                            intent.putExtra("finishExitTransition", R.anim.activity_slide_down);
                            activityC11278p.f41203h0.mo12333a(intent, null);
                        } else {
                            if (!(interfaceC15530V instanceof C15526T)) {
                                throw new C8537n();
                            }
                            InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingPrivacySplashCallback = activityC11278p.m15656U().consumePendingPrivacySplashCallback();
                            if (interfaceC21233lConsumePendingPrivacySplashCallback != null) {
                                C25372d c25372d3 = new C25372d();
                                c25372d3.f87095c = true;
                                interfaceC21233lConsumePendingPrivacySplashCallback.invoke(c25372d3);
                            }
                        }
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ActivityC11278p activityC11278p, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41213b = activityC11278p;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41213b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41212a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4856c c4856c = C15532W.f52576b;
                    C26148a c26148a = new C26148a(this.f41213b);
                    this.f41212a = 1;
                    if (c4856c.collect(c26148a, this) == enumC18475a) {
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

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActivityC11278p.this.new g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41210a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                ActivityC11278p activityC11278p = ActivityC11278p.this;
                a aVar = new a(activityC11278p, null);
                this.f41210a = 1;
                if (C9146P.m12787b(activityC11278p, bVar, aVar, this) == enumC18475a) {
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

    public ActivityC11278p() {
        a aVar = new a();
        C19966H c19966h = C19965G.f64588a;
        this.f41199d0 = new C9163d0(c19966h.mo26494b(DialogConnectorViewModel.class), new b(), aVar, new c());
        this.f41200e0 = new C9163d0(c19966h.mo26494b(OffersOrStorePageVisibilityViewModel.class), new e(), new d(), new f());
        this.f41203h0 = (C18838g) m24215L(new C19026f(), new C2187G(this, 4));
    }

    /* JADX INFO: renamed from: T */
    public static void m15654T(ComposeView composeView) {
        C19981l.m26525g(composeView, "composeView");
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(C11264b.f41163b);
    }

    /* JADX INFO: renamed from: S */
    public final void m15655S() {
        if (this.f41202g0 == null) {
            ComposeView composeView = new ComposeView(this, null, 6, 0);
            addContentView(composeView, new ViewGroup.LayoutParams(-1, -1));
            m15654T(composeView);
            this.f41202g0 = composeView;
        }
    }

    /* JADX INFO: renamed from: U */
    public final DialogConnectorViewModel m15656U() {
        return (DialogConnectorViewModel) this.f41199d0.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final OffersOrStorePageVisibilityViewModel m15657V() {
        return (OffersOrStorePageVisibilityViewModel) this.f41200e0.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m15658W(C15504K0 storepageBuildParams) {
        C19981l.m26525g(storepageBuildParams, "storepageBuildParams");
        String str = storepageBuildParams.f52521a;
        int iM19358b = C15502J0.m19358b(str);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(iM19358b);
        if (iM19358b != R.id.destination_none) {
            Bundle bundleM2291d = C1361g.m2291d(Event.PAGE_TYPE, str);
            bundleM2291d.putSerializable("pageParams", storepageBuildParams.f52524d);
            bundleM2291d.putBoolean("key_preselectfamilyplan", storepageBuildParams.f52526f);
            MediaEntity mediaEntity = storepageBuildParams.f52525e;
            if (mediaEntity != null) {
                mediaEntity.getImageUrl();
                bundleM2291d.putString("artwork_url", mediaEntity.getImageUrl());
                bundleM2291d.putString("adamId", mediaEntity.getId());
                mediaEntity.getContentType();
                bundleM2291d.putInt("intent_key_content_type", mediaEntity.getContentType());
            }
            C3671p.m5687d(this, iM19358b, bundleM2291d, 4);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m15659X() {
        toString();
        C4059J0 c4059j0 = this.f41201f0;
        if (c4059j0 == null || !c4059j0.isActive()) {
            this.f41201f0 = C4101g.m6221c(C0911a.m1575g(this), null, null, new g(null), 3);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m15660Y() {
        toString();
        C4059J0 c4059j0 = this.f41201f0;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f41201f0 = null;
        ComposeView composeView = this.f41202g0;
        if (composeView != null) {
            ViewParent parent = composeView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(composeView);
            }
        }
        this.f41202g0 = null;
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m15659X();
    }
}
