package com.apple.android.music.replay;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mli.C13354c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.RunnableC13650d;
import com.apple.android.music.replay.ReplayFragment;
import com.apple.android.music.utils.C15551d1;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C17563c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p087E.C0911a;
import p089E1.C0953M;
import p195J3.RunnableC2517p;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4856c;
import p355Qj.InterfaceC4866h;
import p358R1.RunnableC4922a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22220Ub;
import p865s3.AbstractC23015a;
import p886u.C23380a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/replay/ReplayFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "Lcom/apple/android/music/replay/a$c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayFragment extends C17563c implements ReplayViewModel.InterfaceC14447b, C14454a.c {

    /* JADX INFO: renamed from: a */
    public DialogInterfaceC8598d f49693a;

    /* JADX INFO: renamed from: b */
    public C14454a f49694b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f49695c;

    /* JADX INFO: renamed from: d */
    public int f49696d;

    /* JADX INFO: renamed from: e */
    public boolean f49697e;

    /* JADX INFO: renamed from: f */
    public boolean f49698f;

    /* JADX INFO: renamed from: g */
    public final MutableLiveData<DialogC11724v> f49699g;

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14435a implements C14454a.d {
        public C14435a() {
        }

        @Override // com.apple.android.music.replay.C14454a.d
        /* JADX INFO: renamed from: a */
        public final void mo18795a(int i10) {
            ReplayFragment.this.f49696d = i10;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14436b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final Bitmap getDefaultVideoPoster() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawColor(0);
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayFragment$onCreateView$4$1", m24904f = "ReplayFragment.kt", m24905l = {C13449BR.errorMode}, m24906m = "invokeSuspend")
    public static final class C14437c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49701a;

        /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ReplayFragment f49703a;

            public a(ReplayFragment replayFragment) {
                this.f49703a = replayFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                String str = (String) obj;
                C14454a c14454a = this.f49703a.f49694b;
                if (c14454a != null) {
                    c14454a.evaluateJavascript(str, new C13354c());
                }
                return Unit.f64582a;
            }
        }

        public C14437c(Continuation<? super C14437c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayFragment.this.new C14437c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14437c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49701a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ReplayFragment replayFragment = ReplayFragment.this;
                C4856c c4856cM16666D = C12947Q0.m16666D(replayFragment.m18791d1().getPostJsChannel());
                a aVar = new a(replayFragment);
                this.f49701a = 1;
                if (c4856cM16666D.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14438d {

        /* JADX INFO: renamed from: a */
        public final Handler f49704a = new Handler(Looper.getMainLooper());

        public C14438d() {
        }

        @JavascriptInterface
        public final void dismissWebSheet() {
            ReplayFragment.this.mo18789a();
        }

        @JavascriptInterface
        public final void lookupMediaWithURL(String requestURL, String callbackFn) {
            C19981l.m26525g(requestURL, "requestURL");
            C19981l.m26525g(callbackFn, "callbackFn");
            this.f49704a.post(new RunnableC13650d(ReplayFragment.this, requestURL, callbackFn, 1));
        }

        @JavascriptInterface
        public final void openURLInApp(String url) {
            C19981l.m26525g(url, "url");
            ReplayFragment.this.m18791d1().openURLInApp(url);
        }

        @JavascriptInterface
        public final void openURLInBrowser(String url) {
            C19981l.m26525g(url, "url");
            ReplayFragment.this.m18791d1().openURLInBrowser(url);
        }

        @JavascriptInterface
        public final void shareFromReplayWeb(String base64EncodedString, String type, String str) {
            C19981l.m26525g(base64EncodedString, "base64EncodedString");
            C19981l.m26525g(type, "type");
            ReplayFragment.this.m18791d1().shareFromWebView(base64EncodedString, type, str);
        }

        @JavascriptInterface
        public final void shareMetricsDataForReplayWeb(String callbackFn) {
            C19981l.m26525g(callbackFn, "callbackFn");
            ReplayFragment.this.m18791d1().shareMetricsData(callbackFn);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC14439e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f49706a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ReplayFragment f49707b;

        public RunnableC14439e(View view, ReplayFragment replayFragment) {
            this.f49706a = view;
            this.f49707b = replayFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C19964F c19964f = new C19964F();
            C19964F c19964f2 = new C19964F();
            ReplayFragment replayFragment = this.f49707b;
            InterfaceC9131C viewLifecycleOwner = replayFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14440f(c19964f, replayFragment, c19964f2, null), 3);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14441g extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14441g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReplayFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14442h extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14441g f49717a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14442h(C14441g c14441g) {
            super(0);
            this.f49717a = c14441g;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49717a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14443i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49718a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14443i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49718a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49718a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14444j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49719a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14444j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49719a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49719a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14445k extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49721b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14445k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49721b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49721b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReplayFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ReplayFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14442h(new C14441g()));
        this.f49695c = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ReplayViewModel.class), new C14443i(interfaceC8534kM11030a), new C14444j(interfaceC8534kM11030a), new C14445k(interfaceC8534kM11030a));
        this.f49697e = true;
        this.f49699g = new MutableLiveData<>();
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.InterfaceC14447b
    /* JADX INFO: renamed from: J */
    public final void mo18787J(String str) {
        new Handler(Looper.getMainLooper()).post(new RunnableC2517p(this, 1));
        if (str.length() == 0) {
            return;
        }
        Uri uri = Uri.parse(str);
        int iMatch = new C15551d1().f52626a.match(uri);
        if (iMatch == -1) {
            String path = uri.getPath();
            int i10 = 0;
            while (true) {
                Pattern[] patternArr = C15551d1.f52625b;
                if (i10 >= patternArr.length) {
                    iMatch = -1;
                    break;
                }
                Matcher matcher = patternArr[i10].matcher(path);
                Bundle bundle = new Bundle();
                if (matcher.find()) {
                    C15551d1.m19392a(i10, matcher, bundle);
                    iMatch = bundle.getInt("page_code");
                    break;
                }
                i10++;
            }
        }
        if (iMatch != -1) {
            if (iMatch != 14) {
                ExtensionsKt.m19317w(this);
            } else {
                Bundle bundle2 = new Bundle();
                List<String> pathSegments = uri.getPathSegments();
                C19981l.m26524f(pathSegments, "getPathSegments(...)");
                bundle2.putString("adamId", (String) C10083v.m14456l0(pathSegments));
                bundle2.putString("url", str);
                C3671p.m5699p(C0953M.m1666g(this), R.id.action_playlist, bundle2, null, null, 12);
            }
        }
        ExtensionsKt.m19317w(this);
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.InterfaceC14447b
    /* JADX INFO: renamed from: R */
    public final void mo18788R(String str) {
        C23380a c23380aM29684a = new C23380a.d().m29684a();
        Context context = getContext();
        if (context != null) {
            c23380aM29684a.m29680a(context, Uri.parse(str));
        }
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.InterfaceC14447b
    /* JADX INFO: renamed from: a */
    public final void mo18789a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC4922a(this, 7));
        if (this.f49698f) {
            C13606L0.m17223R(getActivity(), false);
        }
    }

    @Override // com.apple.android.music.replay.C14454a.c
    /* JADX INFO: renamed from: b */
    public final void mo18790b() {
        DialogInterfaceC8598d dialogInterfaceC8598d;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: va.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                ReplayFragment replayFragment = this.f79341a;
                replayFragment.m18792e1();
                ExtensionsKt.m19317w(replayFragment);
            }
        };
        String string = getString(R.string.mli_error_alert_title);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getString(R.string.mli_generic_error_message);
        C19981l.m26524f(string2, "getString(...)");
        String string3 = getString(R.string.ok);
        C19981l.m26524f(string3, "getString(...)");
        Context context = getContext();
        if (context == null) {
            onClickListener.onClick(null, -1);
            return;
        }
        DialogInterfaceC8598d dialogInterfaceC8598d2 = this.f49693a;
        if (dialogInterfaceC8598d2 != null && dialogInterfaceC8598d2.isShowing() && (dialogInterfaceC8598d = this.f49693a) != null) {
            dialogInterfaceC8598d.dismiss();
        }
        DialogInterfaceC8598d.a title = new DialogInterfaceC8598d.a(context).setTitle(string);
        title.f29760a.f29736f = string2;
        title.m11194c(string3, onClickListener);
        this.f49693a = title.m11195d();
    }

    /* JADX INFO: renamed from: d1 */
    public final ReplayViewModel m18791d1() {
        return (ReplayViewModel) this.f49695c.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m18792e1() {
        C14454a c14454a = this.f49694b;
        if (c14454a != null) {
            c14454a.removeJavascriptInterface("ReplayBridge");
        }
        C14454a c14454a2 = this.f49694b;
        if (c14454a2 != null) {
            c14454a2.loadUrl("about:blank");
        }
        C14454a c14454a3 = this.f49694b;
        if (c14454a3 != null) {
            c14454a3.setTag(null);
        }
        C14454a c14454a4 = this.f49694b;
        if (c14454a4 != null) {
            c14454a4.clearHistory();
        }
        C14454a c14454a5 = this.f49694b;
        if (c14454a5 != null) {
            c14454a5.removeAllViews();
        }
        C14454a c14454a6 = this.f49694b;
        if (c14454a6 != null) {
            c14454a6.destroy();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f49697e = arguments != null ? arguments.getBoolean("intent_key_media_playback_requires_user_gesture") : true;
        Bundle arguments2 = getArguments();
        this.f49698f = arguments2 != null ? arguments2.getBoolean("intent_key_disable_screen_timeout") : false;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC11724v dialogC11724v = new DialogC11724v(requireContext(), getTheme());
        dialogC11724v.f42317Q = 0;
        dialogC11724v.f42318T = 3;
        dialogC11724v.setCanceledOnTouchOutside(false);
        this.f49699g.setValue(dialogC11724v);
        return dialogC11724v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        WebSettings settings;
        C19981l.m26525g(inflater, "inflater");
        AbstractC22220Ub abstractC22220Ub = (AbstractC22220Ub) C8878g.m11715d(inflater, R.layout.replay_page_layout, viewGroup, false, C8878g.f31039b);
        C14454a c14454a = this.f49694b;
        if (c14454a == null) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            this.f49694b = new C14454a(contextRequireContext);
        } else {
            LinkedHashSet linkedHashSet = c14454a.f49740b;
            if (linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
            }
        }
        C14454a c14454a2 = this.f49694b;
        if (c14454a2 != null && (settings = c14454a2.getSettings()) != null) {
            settings.setMediaPlaybackRequiresUserGesture(this.f49697e);
        }
        C14454a c14454a3 = this.f49694b;
        if (c14454a3 != null) {
            synchronized (c14454a3.f49740b) {
                c14454a3.f49740b.add(this);
            }
        }
        C14454a c14454a4 = this.f49694b;
        if (c14454a4 != null) {
            c14454a4.setOnScrollChangedCallback(new C14435a());
        }
        m18791d1().setCallbacks(this);
        C14454a c14454a5 = this.f49694b;
        if (c14454a5 != null) {
            c14454a5.setWebChromeClient(new C14436b());
        }
        abstractC22220Ub.f72968a0.addView(this.f49694b, new FrameLayout.LayoutParams(-1, -1));
        abstractC22220Ub.f72967Z.setOnClickListener(new View.OnClickListener() { // from class: va.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79340a.mo18789a();
            }
        });
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("metrics_page_url")) == null) {
            string = "";
        }
        C14454a c14454a6 = this.f49694b;
        if (c14454a6 != null) {
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14437c(null), 3);
            c14454a6.loadUrl(string);
            c14454a6.addJavascriptInterface(new C14438d(), "ReplayBridge");
        }
        View view = abstractC22220Ub.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        C0496J c0496j = new C0496J();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(view, c0496j);
        View view2 = abstractC22220Ub.f31017d;
        C19981l.m26524f(view2, "getRoot(...)");
        return view2;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @SuppressLint({"ResourceType"})
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC14439e(view, this));
        if (this.f49698f) {
            C13606L0.m17223R(getActivity(), true);
        }
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.InterfaceC14447b
    /* JADX INFO: renamed from: s0 */
    public final void mo18793s0(Bitmap bitmap) {
        Context context = getContext();
        String strInsertImage = MediaStore.Images.Media.insertImage(context != null ? context.getContentResolver() : null, bitmap, C0496J.m865b(System.currentTimeMillis(), "IMG_"), (String) null);
        C19981l.m26524f(strInsertImage, "insertImage(...)");
        Uri uri = Uri.parse(strInsertImage);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uri);
        startActivity(Intent.createChooser(intent, "Share"));
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.InterfaceC14447b
    /* JADX INFO: renamed from: w0 */
    public final void mo18794w0(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(MimeTypes.VIDEO_MP4);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, "Share"));
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayFragment$onViewCreated$1$1", m24904f = "ReplayFragment.kt", m24905l = {C13449BR.isDescriptionVisible}, m24906m = "invokeSuspend")
    public static final class C14440f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f49708a;

        /* JADX INFO: renamed from: b */
        public int f49709b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<DialogC11724v> f49710c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ReplayFragment f49711d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19964F<BottomSheetBehavior.AbstractC17558c> f49712e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14440f(C19964F<DialogC11724v> c19964f, ReplayFragment replayFragment, C19964F<BottomSheetBehavior.AbstractC17558c> c19964f2, Continuation<? super C14440f> continuation) {
            super(2, continuation);
            this.f49710c = c19964f;
            this.f49711d = replayFragment;
            this.f49712e = c19964f2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14440f(this.f49710c, this.f49711d, this.f49712e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14440f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v4, types: [T, com.apple.android.music.replay.ReplayFragment$f$a, com.google.android.material.bottomsheet.BottomSheetBehavior$c] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C19964F<DialogC11724v> c19964f;
            T t9;
            BottomSheetBehavior<View> bottomSheetBehavior;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49709b;
            ReplayFragment replayFragment = this.f49711d;
            C19964F<DialogC11724v> c19964f2 = this.f49710c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MutableLiveData<DialogC11724v> mutableLiveData = replayFragment.f49699g;
                InterfaceC9131C viewLifecycleOwner = replayFragment.getViewLifecycleOwner();
                this.f49708a = c19964f2;
                this.f49709b = 1;
                Object objM16147g = C12079G.m16147g(mutableLiveData, viewLifecycleOwner, this);
                if (objM16147g == enumC18475a) {
                    return enumC18475a;
                }
                c19964f = c19964f2;
                t9 = objM16147g;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f = this.f49708a;
                C8541r.m11034b(obj);
                t9 = obj;
            }
            c19964f.f64587a = t9;
            C19964F<BottomSheetBehavior.AbstractC17558c> c19964f3 = this.f49712e;
            ?? aVar = new a(replayFragment, c19964f2, c19964f3);
            DialogC11724v dialogC11724v = c19964f2.f64587a;
            if (dialogC11724v != null && (bottomSheetBehavior = dialogC11724v.f42319U) != null) {
                bottomSheetBehavior.m22251x(aVar);
            }
            c19964f3.f64587a = aVar;
            return Unit.f64582a;
        }

        /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayFragment$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends BottomSheetBehavior.AbstractC17558c {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ReplayFragment f49713a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C19964F<DialogC11724v> f49714b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C19964F<BottomSheetBehavior.AbstractC17558c> f49715c;

            public a(ReplayFragment replayFragment, C19964F<DialogC11724v> c19964f, C19964F<BottomSheetBehavior.AbstractC17558c> c19964f2) {
                this.f49713a = replayFragment;
                this.f49714b = c19964f;
                this.f49715c = c19964f2;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
            /* JADX INFO: renamed from: c */
            public final void mo15935c(View view, int i10) {
                DialogC11724v dialogC11724v;
                BottomSheetBehavior<View> bottomSheetBehavior;
                BottomSheetBehavior<View> bottomSheetBehavior2;
                C19964F<DialogC11724v> c19964f = this.f49714b;
                ReplayFragment replayFragment = this.f49713a;
                if (i10 == 1 && replayFragment.f49696d > 0) {
                    DialogC11724v dialogC11724v2 = c19964f.f64587a;
                    if (dialogC11724v2 == null || (bottomSheetBehavior2 = dialogC11724v2.f42319U) == null) {
                        return;
                    }
                    bottomSheetBehavior2.m22239M(3);
                    return;
                }
                if (i10 == 5) {
                    BottomSheetBehavior.AbstractC17558c abstractC17558c = this.f49715c.f64587a;
                    if (abstractC17558c != null && (dialogC11724v = c19964f.f64587a) != null && (bottomSheetBehavior = dialogC11724v.f42319U) != null) {
                        bottomSheetBehavior.m22235I(abstractC17558c);
                    }
                    replayFragment.mo18789a();
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
            /* JADX INFO: renamed from: b */
            public final void mo15934b(View view, float f10) {
            }
        }
    }
}
