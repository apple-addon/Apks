package com.apple.android.music.commerce.activities;

import ai.C8531h;
import ai.C8535l;
import ai.C8540q;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p546a7.ViewOnClickListenerC8433f;
import p546a7.ViewOnClickListenerC8434g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22241Vf;
import p829q8.AbstractC22489jg;
import p829q8.AbstractC22509l0;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/activities/SonosAppleFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SonosAppleFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public AbstractC22509l0 f41133a;

    /* JADX INFO: renamed from: b */
    public HashMap<String, String> f41134b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final C9163d0 f41135c;

    /* JADX INFO: renamed from: d */
    public boolean f41136d;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.SonosAppleFragment$onCreate$1", m24904f = "SonosAppleFragment.kt", m24905l = {61}, m24906m = "invokeSuspend")
    public static final class C11253a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41137a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SonosAppleFragment f41139a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26146a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f41140a;

                static {
                    int[] iArr = new int[EnumC15618e.values().length];
                    try {
                        iArr[EnumC15618e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f41140a = iArr;
                }
            }

            public a(SonosAppleFragment sonosAppleFragment) {
                this.f41139a = sonosAppleFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                if (C26146a.f41140a[((C4589a) obj).f15516a.ordinal()] == 1) {
                    boolean zM7g = C0001b.m7g();
                    SonosAppleFragment sonosAppleFragment = this.f41139a;
                    if (zM7g) {
                        C4777a.f15977a.getClass();
                        if (C4777a.m7056j()) {
                            sonosAppleFragment.m15632f1();
                        } else {
                            ActivityC9033t activity = sonosAppleFragment.getActivity();
                            ActivityC11278p activityC11278p = activity instanceof ActivityC11278p ? (ActivityC11278p) activity : null;
                            if (activityC11278p != null) {
                                activityC11278p.m15658W(new C15504K0("sonosauth"));
                            }
                        }
                    } else {
                        sonosAppleFragment.m15630d1(0, sonosAppleFragment.m15631e1().getErrorIntent("User Cancelled"));
                    }
                }
                return Unit.f64582a;
            }
        }

        public C11253a(Continuation<? super C11253a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SonosAppleFragment.this.new C11253a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11253a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41137a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                a aVar = new a(SonosAppleFragment.this);
                this.f41137a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11254b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11254b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SonosAppleFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11255c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11254b f41142a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11255c(C11254b c11254b) {
            super(0);
            this.f41142a = c11254b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41142a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11256d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41143a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11256d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41143a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41143a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11257e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41144a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11257e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41144a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41144a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11258f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41146b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11258f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41146b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41146b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SonosAppleFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SonosAppleFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11255c(new C11254b()));
        this.f41135c = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SonosViewModel.class), new C11256d(interfaceC8534kM11030a), new C11257e(interfaceC8534kM11030a), new C11258f(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final void m15630d1(int i10, Intent intent) {
        Object objM11033a;
        if (this.f41136d) {
            return;
        }
        this.f41136d = true;
        C4594f.m6896a(new C4589a(EnumC15618e.SONOS_AUTH_RESULT, new C11266d(i10, intent)));
        try {
            objM11033a = Boolean.valueOf(C0953M.m1666g(this).m6721f());
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        if (C8540q.m11032a(objM11033a) == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    /* JADX INFO: renamed from: e1 */
    public final SonosViewModel m15631e1() {
        return (SonosViewModel) this.f41135c.getValue();
    }

    /* JADX INFO: renamed from: f1 */
    public final void m15632f1() {
        AbstractC22489jg abstractC22489jg;
        AbstractC22489jg abstractC22489jg2;
        AbstractC22489jg abstractC22489jg3;
        CustomTextView customTextView;
        AbstractC22489jg abstractC22489jg4;
        CustomTextView customTextView2;
        AbstractC22489jg abstractC22489jg5;
        CustomTextView customTextView3;
        AbstractC22489jg abstractC22489jg6;
        CustomTextView customTextView4;
        AbstractC22489jg abstractC22489jg7;
        CustomTextView customTextView5;
        AbstractC22489jg abstractC22489jg8;
        View view;
        AbstractC22489jg abstractC22489jg9;
        View view2;
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("url")) != null) {
            Uri uri = Uri.parse(string);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Bundle bundle = new Bundle();
            HashMap map = new HashMap();
            C19981l.m26522d(queryParameterNames);
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    map.put(str, queryParameter);
                }
            }
            bundle.putSerializable("request_params", map);
            m15631e1().parseArguments(bundle);
        }
        AbstractC22509l0 abstractC22509l0 = this.f41133a;
        if (abstractC22509l0 != null && (abstractC22489jg9 = abstractC22509l0.f74535Z) != null && (view2 = abstractC22489jg9.f31017d) != null) {
            view2.setVisibility(0);
        }
        AbstractC22509l0 abstractC22509l1 = this.f41133a;
        if (abstractC22509l1 != null && (abstractC22489jg8 = abstractC22509l1.f74535Z) != null && (view = abstractC22489jg8.f31017d) != null) {
            view.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
        }
        AbstractC22509l0 abstractC22509l2 = this.f41133a;
        if (abstractC22509l2 != null && (abstractC22489jg7 = abstractC22509l2.f74535Z) != null && (customTextView5 = abstractC22489jg7.f74465d0) != null) {
            customTextView5.setVisibility(8);
        }
        AbstractC22509l0 abstractC22509l3 = this.f41133a;
        if (abstractC22509l3 != null && (abstractC22489jg6 = abstractC22509l3.f74535Z) != null && (customTextView4 = abstractC22489jg6.f74459X) != null) {
            customTextView4.setVisibility(8);
        }
        AbstractC22509l0 abstractC22509l4 = this.f41133a;
        if (abstractC22509l4 != null && (abstractC22489jg5 = abstractC22509l4.f74535Z) != null && (customTextView3 = abstractC22489jg5.f74461Z) != null) {
            customTextView3.setVisibility(8);
        }
        AbstractC22509l0 abstractC22509l5 = this.f41133a;
        if (abstractC22509l5 != null && (abstractC22489jg4 = abstractC22509l5.f74535Z) != null && (customTextView2 = abstractC22489jg4.f74466e0) != null) {
            customTextView2.setText(getString(R.string.sonos_link_title));
        }
        AbstractC22509l0 abstractC22509l6 = this.f41133a;
        if (abstractC22509l6 != null && (abstractC22489jg3 = abstractC22509l6.f74535Z) != null && (customTextView = abstractC22489jg3.f74462a0) != null) {
            customTextView.setText(getString(R.string.sonos_link_description, C0767v.m1394e().m26791a().userEmail()));
        }
        AbstractC22509l0 abstractC22509l7 = this.f41133a;
        ImageView imageView = null;
        CustomTextButton customTextButton = (abstractC22509l7 == null || (abstractC22489jg2 = abstractC22509l7.f74535Z) == null) ? null : abstractC22489jg2.f74463b0;
        if (customTextButton != null) {
            customTextButton.setText(getString(R.string.continue_button));
        }
        if (customTextButton != null) {
            customTextButton.setOnClickListener(new ViewOnClickListenerC8433f(this, 1));
        }
        AbstractC22509l0 abstractC22509l8 = this.f41133a;
        if (abstractC22509l8 != null && (abstractC22489jg = abstractC22509l8.f74535Z) != null) {
            imageView = abstractC22489jg.f74460Y;
        }
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC8434g(this, 1));
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1007 && i11 == -1) {
            Objects.toString(intent);
            m15632f1();
        } else if (i10 == 1009) {
            m15630d1(i11, intent);
        } else {
            m15630d1(0, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11253a(null), 3);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        AbstractC22509l0 abstractC22509l0 = (AbstractC22509l0) C8878g.m11715d(inflater, R.layout.activity_sonos_layout, viewGroup, false, C8878g.f31039b);
        this.f41133a = abstractC22509l0;
        if (abstractC22509l0 != null) {
            return abstractC22509l0.f31017d;
        }
        return null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        this.f41133a = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        WindowManager.LayoutParams attributes;
        if (C15557f1.m19406j(getActivity())) {
            if (getDialog() != null) {
                Dialog dialog = getDialog();
                C19981l.m26522d(dialog);
                Window window = dialog.getWindow();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ActivityC9033t activity = getActivity();
                Object systemService = activity != null ? activity.getSystemService("window") : null;
                C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                Resources resources = getResources();
                C19981l.m26524f(resources, "getResources(...)");
                int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
                int dimension2 = (int) resources.getDimension(R.dimen.dialog_height_tablet);
                int i10 = displayMetrics.heightPixels;
                int iM19405i = C15557f1.m19405i(getActivity());
                if (iM19405i == 0) {
                    iM19405i = ((int) displayMetrics.density) * 21;
                }
                int iMin = Math.min(i10 - (iM19405i * 2), dimension2);
                if (window != null) {
                    window.setLayout(dimension, iMin);
                }
                if (window != null) {
                    window.setGravity(17);
                }
                attributes = window != null ? window.getAttributes() : null;
                if (attributes != null) {
                    attributes.x = 0;
                }
                if (attributes != null) {
                    attributes.y = 0;
                }
                if (window != null) {
                    window.setAttributes(attributes);
                }
            }
        } else if (getDialog() != null) {
            Dialog dialog2 = getDialog();
            C19981l.m26522d(dialog2);
            Window window2 = dialog2.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
            if (window2 != null) {
                window2.setGravity(80);
            }
            attributes = window2 != null ? window2.getAttributes() : null;
            if (attributes != null) {
                attributes.x = 0;
            }
            if (attributes != null) {
                attributes.y = 0;
            }
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        AbstractC22241Vf abstractC22241Vf;
        Loader loader;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Uri uri = null;
        uri = null;
        if (C15502J0.m19364h(getContext(), "sonosauth")) {
            AbstractC22509l0 abstractC22509l0 = this.f41133a;
            if (abstractC22509l0 != null && (abstractC22241Vf = abstractC22509l0.f74534Y) != null && (loader = abstractC22241Vf.f73104X) != null) {
                loader.m16163e(true);
            }
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                if (C4777a.m7056j()) {
                    m15632f1();
                    return;
                }
                return;
            } else {
                ActivityC9033t activity = getActivity();
                ActivityC11278p activityC11278p = activity instanceof ActivityC11278p ? (ActivityC11278p) activity : null;
                if (activityC11278p != null) {
                    activityC11278p.m15658W(new C15504K0("sonosauth"));
                    return;
                }
                return;
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("content_uri")) != null) {
            uri = Uri.parse(string);
        }
        Objects.toString(uri);
        if (uri != null) {
            this.f41134b = new HashMap<>();
            for (String str : uri.getQueryParameterNames()) {
                this.f41134b.put(str, uri.getQueryParameter(str));
            }
            Bundle bundle2 = new Bundle();
            this.f41134b.put("deepLink", "true");
            bundle2.putString("url", uri.toString());
            bundle2.putString("bag_key", "sonosauth");
            bundle2.putSerializable("request_params", this.f41134b);
            bundle2.putInt("intentFlag", 33554432);
            C3671p.m5699p(C0953M.m1666g(this), R.id.sonos_page_commerce_view, bundle2, null, null, 12);
        }
    }
}
