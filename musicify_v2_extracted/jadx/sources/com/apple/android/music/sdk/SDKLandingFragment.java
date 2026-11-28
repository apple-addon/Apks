package com.apple.android.music.sdk;

import D1.v;
import E1.M;
import Nj.C1699g;
import Nj.G;
import O4.C1808s;
import O4.L;
import Qj.InterfaceC1833h;
import Qj.x0;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.H;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.P;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.navigation.deeplink.A;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.m;
import p020ai.n;
import p020ai.r;
import p089e.t;
import p089e.y;
import p150gi.i;
import p221k8.V;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/sdk/SDKLandingFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLandingFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f48746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SdkLandingViewModel.d f48747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f48748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f48749d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48750a;

        static {
            int[] iArr = new int[SdkLandingViewModel.b.values().length];
            try {
                iArr[SdkLandingViewModel.b.TOKEN_FETCH_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SdkLandingViewModel.b.NO_SUBSCRIPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SdkLandingViewModel.b.CONSENT_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SdkLandingViewModel.b.SIGN_IN_CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f48750a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends t {
        public b() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            SDKLandingFragment.this.d1(0, SDKLandingFragment.e1(Ca.d.USER_CANCELLED));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3", f = "SDKLandingFragment.kt", l = {85}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1808s f48753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SDKLandingFragment f48754c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3$1", f = "SDKLandingFragment.kt", l = {86}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48755a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SDKLandingFragment f48756b;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0569a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ SDKLandingFragment f48757a;

                public C0569a(SDKLandingFragment sDKLandingFragment) {
                    this.f48757a = sDKLandingFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    SdkLandingViewModel.e eVar = (SdkLandingViewModel.e) obj;
                    SDKLandingFragment sDKLandingFragment = this.f48757a;
                    Objects.toString(eVar.f48774f);
                    SdkLandingViewModel.b bVar = eVar.f48774f;
                    if (bVar != null) {
                        int i10 = a.f48750a[bVar.ordinal()];
                        if (i10 == 1) {
                            sDKLandingFragment.d1(-1, SDKLandingFragment.e1(Ca.d.TOKEN_FETCH_ERROR));
                        } else if (i10 == 2) {
                            sDKLandingFragment.d1(0, SDKLandingFragment.e1(Ca.d.NO_SUBSCRIPTION));
                        } else if (i10 == 3) {
                            sDKLandingFragment.d1(0, SDKLandingFragment.e1(Ca.d.USER_CANCELLED));
                        } else {
                            if (i10 != 4) {
                                throw new n();
                            }
                            p144gc.d dVarD = p144gc.d.d();
                            Context contextRequireContext = sDKLandingFragment.requireContext();
                            dVarD.getClass();
                            sDKLandingFragment.d1(0, SDKLandingFragment.e1(p144gc.d.f(contextRequireContext) ? Ca.d.USER_CANCELLED : Ca.d.TOKEN_FETCH_ERROR));
                        }
                    } else {
                        SdkLandingViewModel.c cVar = eVar.f48773e;
                        if (cVar != null) {
                            Intent intent = new Intent();
                            intent.putExtra("music_user_token", cVar.f48764a);
                            intent.putExtra("music_storefront", cVar.f48765b);
                            intent.putExtra("apple_music_storefront", v.e().k());
                            sDKLandingFragment.d1(-1, intent);
                        } else if (eVar.f48771c) {
                            M.g(sDKLandingFragment).e(R.id.sdk_approve_access_fragment, p352r2.c.a(new Pair("sdk_app_name", sDKLandingFragment.f48748c), new Pair("sdk_app_package", sDKLandingFragment.f48749d)), new L(true, false, -1, false, false, -1, -1, -1, -1), null);
                        }
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SDKLandingFragment sDKLandingFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f48756b = sDKLandingFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f48756b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f48755a;
                if (i10 == 0) {
                    r.b(obj);
                    SDKLandingFragment sDKLandingFragment = this.f48756b;
                    x0<SdkLandingViewModel.e> state = ((SdkLandingViewModel) sDKLandingFragment.f48746a.getValue()).getState();
                    C0569a c0569a = new C0569a(sDKLandingFragment);
                    this.f48755a = 1;
                    if (state.collect(c0569a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                throw new p020ai.h();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1808s c1808s, SDKLandingFragment sDKLandingFragment, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f48753b = c1808s;
            this.f48754c = sDKLandingFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f48753b, this.f48754c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48752a;
            if (i10 == 0) {
                r.b(obj);
                AbstractC2922u.b bVar = AbstractC2922u.b.RESUMED;
                a aVar2 = new a(this.f48754c, null);
                this.f48752a = 1;
                if (P.b(this.f48753b, bVar, aVar2, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SDKLandingFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f48759a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f48759a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48759a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48760a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(0);
            this.f48760a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48760a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48761a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f48761a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48761a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48763b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f48763b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48763b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SDKLandingFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SDKLandingFragment() {
        super(R.layout.view_loader);
        k kVarA = p020ai.l.a(m.NONE, new e(new d()));
        this.f48746a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(SdkLandingViewModel.class), new f(kVarA), new g(kVarA), new h(kVarA));
        this.f48748c = "";
    }

    public static Intent e1(Ca.d dVar) {
        Intent intentPutExtra = new Intent().putExtra("music_user_token_error", dVar.a());
        l.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public final void d1(int i10, Intent intent) {
        if (((SdkLandingViewModel) this.f48746a.getValue()).processResult()) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("sdk_auth_result_key") : null;
            if (string != null) {
                H hM = requireActivity().M();
                Bundle bundle = new Bundle();
                bundle.putInt("sdk_auth_result_code", i10);
                bundle.putParcelable("sdk_auth_result_data", intent);
                Unit unit = Unit.f62964a;
                hM.g0(string, bundle);
            } else {
                A a10 = A.f45557a;
                ActivityC2871t activityC2871tRequireActivity = requireActivity();
                l.f(activityC2871tRequireActivity, "requireActivity(...)");
                a10.getClass();
                A.c(i10, intent, activityC2871tRequireActivity);
            }
            M.g(this).f14735b.l(R.id.sdk_landing_fragment, true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        setCancelable(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("sdk_app_package") : null;
        this.f48749d = string2;
        Bundle arguments2 = getArguments();
        String string3 = arguments2 != null ? arguments2.getString("sdk_app_name") : null;
        if (string2 == null || string2.length() == 0) {
            if (string3 == null) {
                string3 = "";
            }
            string = string3;
        } else {
            try {
                ApplicationInfo applicationInfo = requireContext().getPackageManager().getApplicationInfo(string2, 128);
                l.f(applicationInfo, "getApplicationInfo(...)");
                string = requireContext().getPackageManager().getApplicationLabel(applicationInfo).toString();
            } catch (PackageManager.NameNotFoundException unused) {
                if (string3 == null) {
                    string3 = "";
                }
                string = string3;
            }
        }
        this.f48748c = string;
        Bundle arguments3 = getArguments();
        String string4 = arguments3 != null ? arguments3.getString("developer_token") : null;
        Bundle arguments4 = getArguments();
        String string5 = arguments4 != null ? arguments4.getString("buyParams") : null;
        String str = this.f48749d;
        boolean z10 = false;
        if (str != null && str.length() != 0) {
            Context contextRequireContext = requireContext();
            l.f(contextRequireContext, "requireContext(...)");
            if (contextRequireContext.getPackageManager().checkSignatures(contextRequireContext.getPackageName(), str) == 0) {
                z10 = true;
            }
        }
        this.f48747b = new SdkLandingViewModel.d(string4, string5, z10);
        y yVar = requireComponentDialog().f57035c;
        C viewLifecycleOwner = getViewLifecycleOwner();
        l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        yVar.a(viewLifecycleOwner, new b());
        V.e(this, "sdk_approve_access_consent", new Ca.c(this, 0));
        C1808s c1808sE = M.g(this).f14735b.e(R.id.sdk_landing_fragment);
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new c(c1808sE, this, null), 3);
        SdkLandingViewModel sdkLandingViewModel = (SdkLandingViewModel) this.f48746a.getValue();
        SdkLandingViewModel.d dVar = this.f48747b;
        if (dVar != null) {
            sdkLandingViewModel.execute(dVar);
        } else {
            l.m("request");
            throw null;
        }
    }
}
