package com.apple.android.music.commerce.activities;

import Nj.C1699g;
import Nj.G;
import Nj.J0;
import Qj.C1825c;
import Qj.InterfaceC1833h;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.L;
import com.apple.android.music.utils.M;
import com.apple.android.music.utils.N;
import com.apple.android.music.utils.O;
import com.apple.android.music.utils.P;
import com.apple.android.music.utils.Q;
import com.apple.android.music.utils.S;
import com.apple.android.music.utils.T;
import com.apple.android.music.utils.U;
import com.apple.android.music.utils.V;
import com.apple.android.music.utils.W;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.H;
import p020ai.r;
import p312p1.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/activities/p;", "Lk/d;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class p extends p212k.d {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f40018i0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d0 f40019d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final d0 f40020e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public J0 f40021f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ComposeView f40022g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p152h.g f40023h0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return p.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return p.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return p.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return p.this.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return p.this.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return p.this.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$startDialogEventCollection$1", f = "StoreBaseActivityKt.kt", l = {BR.frequencyTxt}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40030a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$startDialogEventCollection$1$1", f = "StoreBaseActivityKt.kt", l = {BR.friendsSetting}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f40032a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p f40033b;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.p$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0481a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p f40034a;

                public C0481a(p pVar) {
                    this.f40034a = pVar;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    V v9 = (V) obj;
                    int i10 = p.f40018i0;
                    O.f51156a.getClass();
                    kotlin.jvm.internal.l.g(v9, "<this>");
                    kotlin.jvm.internal.G.f62970a.b(v9.getClass()).h();
                    v9.toString();
                    boolean z10 = v9 instanceof P;
                    p pVar = this.f40034a;
                    if (z10) {
                        pVar.U().showAuthenticationDialog(((P) v9).f51161a);
                    } else if (v9 instanceof O) {
                        pVar.U().hideAuthenticationDialog();
                    } else if (v9 instanceof L) {
                        pVar.U().showAMSAuthWithType(((L) v9).f51147a);
                    } else {
                        if (v9 instanceof N) {
                            p139g7.a dialogState = pVar.U().getDialogState();
                            p496yb.c cVar = dialogState != null ? dialogState.f58651a : null;
                            p139g7.a aVar = ((N) v9).f51154a;
                            if (kotlin.jvm.internal.l.c(cVar, aVar.f58651a)) {
                                p496yb.d dVar = new p496yb.d();
                                dVar.f85202c = true;
                                aVar.f58652b.invoke(dVar);
                            } else {
                                pVar.U().showAuthFlowDialog(aVar);
                            }
                        } else if (v9.equals(M.f51152a)) {
                            pVar.U().hideAuthFlowDialog();
                        } else if (v9 instanceof S) {
                            S s10 = (S) v9;
                            pVar.U().showCommerceWebDialog(s10.f51168a, s10.f51169b);
                        } else if (v9 instanceof Q) {
                            p308oi.l<p496yb.d, Unit> lVarConsumePendingCommerceWebViewCallback = pVar.U().consumePendingCommerceWebViewCallback();
                            if (lVarConsumePendingCommerceWebViewCallback != null) {
                                p496yb.d dVar2 = new p496yb.d();
                                dVar2.f85202c = true;
                                lVarConsumePendingCommerceWebViewCallback.invoke(dVar2);
                            }
                            pVar.U().hideCommerceWebDialog();
                        } else if (v9 instanceof U) {
                            pVar.U().setPendingPrivacySplashCallback(((U) v9).f51188a);
                            Intent intent = new Intent(pVar, (Class<?>) StaticHtmlActivity.class);
                            intent.putExtra(pVar.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), "detail_page_privacy_apple_id");
                            intent.putExtra("startEnterTransition", R.anim.activity_slide_up);
                            intent.putExtra("finishExitTransition", R.anim.activity_slide_down);
                            pVar.f40023h0.a(intent, null);
                        } else {
                            if (!(v9 instanceof T)) {
                                throw new p020ai.n();
                            }
                            p308oi.l<p496yb.d, Unit> lVarConsumePendingPrivacySplashCallback = pVar.U().consumePendingPrivacySplashCallback();
                            if (lVarConsumePendingPrivacySplashCallback != null) {
                                p496yb.d dVar3 = new p496yb.d();
                                dVar3.f85202c = true;
                                lVarConsumePendingPrivacySplashCallback.invoke(dVar3);
                            }
                        }
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p pVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40033b = pVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40033b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f40032a;
                if (i10 == 0) {
                    r.b(obj);
                    C1825c c1825c = W.f51195b;
                    C0481a c0481a = new C0481a(this.f40033b);
                    this.f40032a = 1;
                    if (c1825c.collect(c0481a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40030a;
            if (i10 == 0) {
                r.b(obj);
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                p pVar = p.this;
                a aVar2 = new a(pVar, null);
                this.f40030a = 1;
                if (androidx.lifecycle.P.b(pVar, bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public p() {
        a aVar = new a();
        H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40019d0 = new d0(h3.b(DialogConnectorViewModel.class), new b(), aVar, new c());
        this.f40020e0 = new d0(h3.b(OffersOrStorePageVisibilityViewModel.class), new e(), new d(), new f());
        this.f40023h0 = (p152h.g) L(new p171i.f(), new I3.G(this, 4));
    }

    public static void T(ComposeView composeView) {
        kotlin.jvm.internal.l.g(composeView, "composeView");
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(com.apple.android.music.commerce.activities.b.f39983b);
    }

    public final void S() {
        if (this.f40022g0 == null) {
            ComposeView composeView = new ComposeView(this, null, 6, 0);
            addContentView(composeView, new ViewGroup.LayoutParams(-1, -1));
            T(composeView);
            this.f40022g0 = composeView;
        }
    }

    public final DialogConnectorViewModel U() {
        return (DialogConnectorViewModel) this.f40019d0.getValue();
    }

    public final OffersOrStorePageVisibilityViewModel V() {
        return (OffersOrStorePageVisibilityViewModel) this.f40020e0.getValue();
    }

    public final void W(K0 storepageBuildParams) {
        kotlin.jvm.internal.l.g(storepageBuildParams, "storepageBuildParams");
        String str = storepageBuildParams.f51141a;
        int iB = com.apple.android.music.utils.J0.b(str);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getResources().getResourceName(iB);
        if (iB != R.id.destination_none) {
            Bundle bundleD = F9.g.d(Event.PAGE_TYPE, str);
            bundleD.putSerializable("pageParams", storepageBuildParams.f51144d);
            bundleD.putBoolean("key_preselectfamilyplan", storepageBuildParams.f51146f);
            MediaEntity mediaEntity = storepageBuildParams.f51145e;
            if (mediaEntity != null) {
                mediaEntity.getImageUrl();
                bundleD.putString("artwork_url", mediaEntity.getImageUrl());
                bundleD.putString("adamId", mediaEntity.getId());
                mediaEntity.getContentType();
                bundleD.putInt("intent_key_content_type", mediaEntity.getContentType());
            }
            M9.p.d(this, iB, bundleD, 4);
        }
    }

    public final void X() {
        toString();
        J0 j10 = this.f40021f0;
        if (j10 == null || !j10.isActive()) {
            this.f40021f0 = C1699g.c(E.a.g(this), null, null, new g(null), 3);
        }
    }

    public final void Y() {
        toString();
        J0 j10 = this.f40021f0;
        if (j10 != null) {
            j10.a(null);
        }
        this.f40021f0 = null;
        ComposeView composeView = this.f40022g0;
        if (composeView != null) {
            ViewParent parent = composeView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(composeView);
            }
        }
        this.f40022g0 = null;
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        X();
    }
}
