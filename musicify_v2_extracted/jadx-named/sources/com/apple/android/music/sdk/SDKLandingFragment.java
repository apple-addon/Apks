package com.apple.android.music.sdk;

import ai.C8531h;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.navigation.deeplink.C13383A;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p054Ca.C0613c;
import p054Ca.EnumC0614d;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4355L;
import p298O4.C4386s;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p609e.AbstractC18209t;
import p609e.C18214y;
import p658gc.C18715d;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p843r2.C22902c;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/sdk/SDKLandingFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SDKLandingFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50109a;

    /* JADX INFO: renamed from: b */
    public SdkLandingViewModel.C14633d f50110b;

    /* JADX INFO: renamed from: c */
    public String f50111c;

    /* JADX INFO: renamed from: d */
    public String f50112d;

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14622a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50113a;

        static {
            int[] iArr = new int[SdkLandingViewModel.EnumC14631b.values().length];
            try {
                iArr[SdkLandingViewModel.EnumC14631b.TOKEN_FETCH_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SdkLandingViewModel.EnumC14631b.NO_SUBSCRIPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SdkLandingViewModel.EnumC14631b.CONSENT_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SdkLandingViewModel.EnumC14631b.SIGN_IN_CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50113a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14623b extends AbstractC18209t {
        public C14623b() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            SDKLandingFragment.this.m18869d1(0, SDKLandingFragment.m18868e1(EnumC0614d.USER_CANCELLED));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3", m24904f = "SDKLandingFragment.kt", m24905l = {85}, m24906m = "invokeSuspend")
    public static final class C14624c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50115a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4386s f50116b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SDKLandingFragment f50117c;

        /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SDKLandingFragment$onViewCreated$3$1", m24904f = "SDKLandingFragment.kt", m24905l = {86}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50118a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SDKLandingFragment f50119b;

            /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26179a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ SDKLandingFragment f50120a;

                public C26179a(SDKLandingFragment sDKLandingFragment) {
                    this.f50120a = sDKLandingFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    SdkLandingViewModel.C14634e c14634e = (SdkLandingViewModel.C14634e) obj;
                    SDKLandingFragment sDKLandingFragment = this.f50120a;
                    Objects.toString(c14634e.f50137f);
                    SdkLandingViewModel.EnumC14631b enumC14631b = c14634e.f50137f;
                    if (enumC14631b != null) {
                        int i10 = C14622a.f50113a[enumC14631b.ordinal()];
                        if (i10 == 1) {
                            sDKLandingFragment.m18869d1(-1, SDKLandingFragment.m18868e1(EnumC0614d.TOKEN_FETCH_ERROR));
                        } else if (i10 == 2) {
                            sDKLandingFragment.m18869d1(0, SDKLandingFragment.m18868e1(EnumC0614d.NO_SUBSCRIPTION));
                        } else if (i10 == 3) {
                            sDKLandingFragment.m18869d1(0, SDKLandingFragment.m18868e1(EnumC0614d.USER_CANCELLED));
                        } else {
                            if (i10 != 4) {
                                throw new C8537n();
                            }
                            C18715d c18715dM24829d = C18715d.m24829d();
                            Context contextRequireContext = sDKLandingFragment.requireContext();
                            c18715dM24829d.getClass();
                            sDKLandingFragment.m18869d1(0, SDKLandingFragment.m18868e1(C18715d.m24831f(contextRequireContext) ? EnumC0614d.USER_CANCELLED : EnumC0614d.TOKEN_FETCH_ERROR));
                        }
                    } else {
                        SdkLandingViewModel.C14632c c14632c = c14634e.f50136e;
                        if (c14632c != null) {
                            Intent intent = new Intent();
                            intent.putExtra("music_user_token", c14632c.f50127a);
                            intent.putExtra("music_storefront", c14632c.f50128b);
                            intent.putExtra("apple_music_storefront", C0767v.m1394e().m26799k());
                            sDKLandingFragment.m18869d1(-1, intent);
                        } else if (c14634e.f50134c) {
                            C0953M.m1666g(sDKLandingFragment).m6720e(R.id.sdk_approve_access_fragment, C22902c.m29230a(new Pair("sdk_app_name", sDKLandingFragment.f50111c), new Pair("sdk_app_package", sDKLandingFragment.f50112d)), new C4355L(true, false, -1, false, false, -1, -1, -1, -1), null);
                        }
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SDKLandingFragment sDKLandingFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50119b = sDKLandingFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f50119b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50118a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    SDKLandingFragment sDKLandingFragment = this.f50119b;
                    InterfaceC4899x0<SdkLandingViewModel.C14634e> state = ((SdkLandingViewModel) sDKLandingFragment.f50109a.getValue()).getState();
                    C26179a c26179a = new C26179a(sDKLandingFragment);
                    this.f50118a = 1;
                    if (state.collect(c26179a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14624c(C4386s c4386s, SDKLandingFragment sDKLandingFragment, Continuation<? super C14624c> continuation) {
            super(2, continuation);
            this.f50116b = c4386s;
            this.f50117c = sDKLandingFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14624c(this.f50116b, this.f50117c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14624c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50115a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9187u.b bVar = AbstractC9187u.b.RESUMED;
                a aVar = new a(this.f50117c, null);
                this.f50115a = 1;
                if (C9146P.m12787b(this.f50116b, bVar, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14625d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14625d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SDKLandingFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14626e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14625d f50122a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14626e(C14625d c14625d) {
            super(0);
            this.f50122a = c14625d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50122a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14627f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50123a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14627f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50123a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50123a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14628g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50124a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14628g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50124a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50124a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SDKLandingFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14629h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50126b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14629h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50126b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50126b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SDKLandingFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SDKLandingFragment() {
        super(R.layout.view_loader);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14626e(new C14625d()));
        this.f50109a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SdkLandingViewModel.class), new C14627f(interfaceC8534kM11030a), new C14628g(interfaceC8534kM11030a), new C14629h(interfaceC8534kM11030a));
        this.f50111c = "";
    }

    /* JADX INFO: renamed from: e1 */
    public static Intent m18868e1(EnumC0614d enumC0614d) {
        Intent intentPutExtra = new Intent().putExtra("music_user_token_error", enumC0614d.m1174a());
        C19981l.m26524f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m18869d1(int i10, Intent intent) {
        if (((SdkLandingViewModel) this.f50109a.getValue()).processResult()) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("sdk_auth_result_key") : null;
            if (string != null) {
                C8990H c8990hM12337M = requireActivity().m12337M();
                Bundle bundle = new Bundle();
                bundle.putInt("sdk_auth_result_code", i10);
                bundle.putParcelable("sdk_auth_result_data", intent);
                Unit unit = Unit.f64582a;
                c8990hM12337M.m12189g0(string, bundle);
            } else {
                C13383A c13383a = C13383A.f46805a;
                ActivityC9033t activityC9033tRequireActivity = requireActivity();
                C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                c13383a.getClass();
                C13383A.m16979c(i10, intent, activityC9033tRequireActivity);
            }
            C0953M.m1666g(this).f14923b.m7313l(R.id.sdk_landing_fragment, true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        setCancelable(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("sdk_app_package") : null;
        this.f50112d = string2;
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
                C19981l.m26524f(applicationInfo, "getApplicationInfo(...)");
                string = requireContext().getPackageManager().getApplicationLabel(applicationInfo).toString();
            } catch (PackageManager.NameNotFoundException unused) {
                if (string3 == null) {
                    string3 = "";
                }
                string = string3;
            }
        }
        this.f50111c = string;
        Bundle arguments3 = getArguments();
        String string4 = arguments3 != null ? arguments3.getString("developer_token") : null;
        Bundle arguments4 = getArguments();
        String string5 = arguments4 != null ? arguments4.getString("buyParams") : null;
        String str = this.f50112d;
        boolean z10 = false;
        if (str != null && str.length() != 0) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            if (contextRequireContext.getPackageManager().checkSignatures(contextRequireContext.getPackageName(), str) == 0) {
                z10 = true;
            }
        }
        this.f50110b = new SdkLandingViewModel.C14633d(string4, string5, z10);
        C18214y c18214y = requireComponentDialog().f58548c;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        c18214y.m24231a(viewLifecycleOwner, new C14623b());
        C19754V.m26292e(this, "sdk_approve_access_consent", new C0613c(this, 0));
        C4386s c4386sM7306e = C0953M.m1666g(this).f14923b.m7306e(R.id.sdk_landing_fragment);
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C14624c(c4386sM7306e, this, null), 3);
        SdkLandingViewModel sdkLandingViewModel = (SdkLandingViewModel) this.f50109a.getValue();
        SdkLandingViewModel.C14633d c14633d = this.f50110b;
        if (c14633d != null) {
            sdkLandingViewModel.execute(c14633d);
        } else {
            C19981l.m26531m("request");
            throw null;
        }
    }
}
