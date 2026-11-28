package com.apple.android.music.replay;

import C3.J;
import E1.M;
import J3.RunnableC1356p;
import Nj.C1699g;
import Nj.G;
import Qj.C1825c;
import Qj.InterfaceC1833h;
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
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.RunnableC3888d;
import com.apple.android.music.replay.ReplayFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.d1;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.m;
import p020ai.r;
import p042bi.v;
import p308oi.p;
import p338q8.Ub;
import p468x2.E;
import p468x2.Q;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/replay/ReplayFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "Lcom/apple/android/music/replay/a$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayFragment extends com.google.android.material.bottomsheet.c implements ReplayViewModel.b, com.apple.android.music.replay.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.d f48335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.replay.a f48336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f48337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<DialogC3430v> f48341g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.replay.a.d {
        public a() {
        }

        @Override // com.apple.android.music.replay.a.d
        public final void a(int i10) {
            ReplayFragment.this.f48338d = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final Bitmap getDefaultVideoPoster() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            l.f(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawColor(0);
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayFragment$onCreateView$4$1", f = "ReplayFragment.kt", l = {BR.errorMode}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48343a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ReplayFragment f48345a;

            public a(ReplayFragment replayFragment) {
                this.f48345a = replayFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                String str = (String) obj;
                com.apple.android.music.replay.a aVar = this.f48345a.f48336b;
                if (aVar != null) {
                    aVar.evaluateJavascript(str, new com.apple.android.music.mli.c());
                }
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayFragment.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48343a;
            if (i10 == 0) {
                r.b(obj);
                ReplayFragment replayFragment = ReplayFragment.this;
                C1825c c1825cD = Q0.D(replayFragment.d1().getPostJsChannel());
                a aVar2 = new a(replayFragment);
                this.f48343a = 1;
                if (c1825cD.collect(aVar2, this) == aVar) {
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
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f48346a = new Handler(Looper.getMainLooper());

        public d() {
        }

        @JavascriptInterface
        public final void dismissWebSheet() {
            ReplayFragment.this.a();
        }

        @JavascriptInterface
        public final void lookupMediaWithURL(String requestURL, String callbackFn) {
            l.g(requestURL, "requestURL");
            l.g(callbackFn, "callbackFn");
            this.f48346a.post(new RunnableC3888d(ReplayFragment.this, requestURL, callbackFn, 1));
        }

        @JavascriptInterface
        public final void openURLInApp(String url) {
            l.g(url, "url");
            ReplayFragment.this.d1().openURLInApp(url);
        }

        @JavascriptInterface
        public final void openURLInBrowser(String url) {
            l.g(url, "url");
            ReplayFragment.this.d1().openURLInBrowser(url);
        }

        @JavascriptInterface
        public final void shareFromReplayWeb(String base64EncodedString, String type, String str) {
            l.g(base64EncodedString, "base64EncodedString");
            l.g(type, "type");
            ReplayFragment.this.d1().shareFromWebView(base64EncodedString, type, str);
        }

        @JavascriptInterface
        public final void shareMetricsDataForReplayWeb(String callbackFn) {
            l.g(callbackFn, "callbackFn");
            ReplayFragment.this.d1().shareMetricsData(callbackFn);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f48348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReplayFragment f48349b;

        public e(View view, ReplayFragment replayFragment) {
            this.f48348a = view;
            this.f48349b = replayFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            F f10 = new F();
            F f11 = new F();
            ReplayFragment replayFragment = this.f48349b;
            C viewLifecycleOwner = replayFragment.getViewLifecycleOwner();
            l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C1699g.c(E.a.g(viewLifecycleOwner), null, null, new f(f10, replayFragment, f11, null), 3);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReplayFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f48359a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f48359a = gVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48359a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48360a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f48360a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48360a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48361a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f48361a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48361a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48363b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f48363b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48363b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ReplayFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ReplayFragment() {
        p020ai.k kVarA = p020ai.l.a(m.NONE, new h(new g()));
        this.f48337c = a0.a(this, kotlin.jvm.internal.G.f62970a.b(ReplayViewModel.class), new i(kVarA), new j(kVarA), new k(kVarA));
        this.f48339e = true;
        this.f48341g = new MutableLiveData<>();
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void J(String str) {
        new Handler(Looper.getMainLooper()).post(new RunnableC1356p(this, 1));
        if (str.length() == 0) {
            return;
        }
        Uri uri = Uri.parse(str);
        int iMatch = new d1().f51245a.match(uri);
        if (iMatch == -1) {
            String path = uri.getPath();
            int i10 = 0;
            while (true) {
                Pattern[] patternArr = d1.f51244b;
                if (i10 >= patternArr.length) {
                    iMatch = -1;
                    break;
                }
                Matcher matcher = patternArr[i10].matcher(path);
                Bundle bundle = new Bundle();
                if (matcher.find()) {
                    d1.a(i10, matcher, bundle);
                    iMatch = bundle.getInt("page_code");
                    break;
                }
                i10++;
            }
        }
        if (iMatch != -1) {
            if (iMatch != 14) {
                ExtensionsKt.w(this);
            } else {
                Bundle bundle2 = new Bundle();
                List<String> pathSegments = uri.getPathSegments();
                l.f(pathSegments, "getPathSegments(...)");
                bundle2.putString("adamId", (String) v.l0(pathSegments));
                bundle2.putString("url", str);
                M9.p.p(M.g(this), R.id.action_playlist, bundle2, null, null, 12);
            }
        }
        ExtensionsKt.w(this);
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void R(String str) {
        p409u.a aVarA = new u.a.d().a();
        Context context = getContext();
        if (context != null) {
            aVarA.a(context, Uri.parse(str));
        }
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void a() {
        new Handler(Looper.getMainLooper()).post(new R1.a(this, 7));
        if (this.f48340f) {
            L0.R(getActivity(), false);
        }
    }

    @Override // com.apple.android.music.replay.a.c
    public final void b() {
        androidx.appcompat.app.d dVar;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: va.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                ReplayFragment replayFragment = this.f77582a;
                replayFragment.e1();
                ExtensionsKt.w(replayFragment);
            }
        };
        String string = getString(R.string.mli_error_alert_title);
        l.f(string, "getString(...)");
        String string2 = getString(R.string.mli_generic_error_message);
        l.f(string2, "getString(...)");
        String string3 = getString(R.string.ok);
        l.f(string3, "getString(...)");
        Context context = getContext();
        if (context == null) {
            onClickListener.onClick(null, -1);
            return;
        }
        androidx.appcompat.app.d dVar2 = this.f48335a;
        if (dVar2 != null && dVar2.isShowing() && (dVar = this.f48335a) != null) {
            dVar.dismiss();
        }
        androidx.appcompat.app.d.a title = new androidx.appcompat.app.d.a(context).setTitle(string);
        title.f29340a.f29317f = string2;
        title.c(string3, onClickListener);
        this.f48335a = title.d();
    }

    public final ReplayViewModel d1() {
        return (ReplayViewModel) this.f48337c.getValue();
    }

    public final void e1() {
        com.apple.android.music.replay.a aVar = this.f48336b;
        if (aVar != null) {
            aVar.removeJavascriptInterface("ReplayBridge");
        }
        com.apple.android.music.replay.a aVar2 = this.f48336b;
        if (aVar2 != null) {
            aVar2.loadUrl("about:blank");
        }
        com.apple.android.music.replay.a aVar3 = this.f48336b;
        if (aVar3 != null) {
            aVar3.setTag(null);
        }
        com.apple.android.music.replay.a aVar4 = this.f48336b;
        if (aVar4 != null) {
            aVar4.clearHistory();
        }
        com.apple.android.music.replay.a aVar5 = this.f48336b;
        if (aVar5 != null) {
            aVar5.removeAllViews();
        }
        com.apple.android.music.replay.a aVar6 = this.f48336b;
        if (aVar6 != null) {
            aVar6.destroy();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f48339e = arguments != null ? arguments.getBoolean("intent_key_media_playback_requires_user_gesture") : true;
        Bundle arguments2 = getArguments();
        this.f48340f = arguments2 != null ? arguments2.getBoolean("intent_key_disable_screen_timeout") : false;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC3430v dialogC3430v = new DialogC3430v(requireContext(), getTheme());
        dialogC3430v.f41125Q = 0;
        dialogC3430v.f41126T = 3;
        dialogC3430v.setCanceledOnTouchOutside(false);
        this.f48341g.setValue(dialogC3430v);
        return dialogC3430v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        WebSettings settings;
        l.g(inflater, "inflater");
        Ub ub2 = (Ub) androidx.databinding.g.d(inflater, R.layout.replay_page_layout, viewGroup, false, androidx.databinding.g.f30585b);
        com.apple.android.music.replay.a aVar = this.f48336b;
        if (aVar == null) {
            Context contextRequireContext = requireContext();
            l.f(contextRequireContext, "requireContext(...)");
            this.f48336b = new com.apple.android.music.replay.a(contextRequireContext);
        } else {
            LinkedHashSet linkedHashSet = aVar.f48382b;
            if (linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
            }
        }
        com.apple.android.music.replay.a aVar2 = this.f48336b;
        if (aVar2 != null && (settings = aVar2.getSettings()) != null) {
            settings.setMediaPlaybackRequiresUserGesture(this.f48339e);
        }
        com.apple.android.music.replay.a aVar3 = this.f48336b;
        if (aVar3 != null) {
            synchronized (aVar3.f48382b) {
                aVar3.f48382b.add(this);
            }
        }
        com.apple.android.music.replay.a aVar4 = this.f48336b;
        if (aVar4 != null) {
            aVar4.setOnScrollChangedCallback(new a());
        }
        d1().setCallbacks(this);
        com.apple.android.music.replay.a aVar5 = this.f48336b;
        if (aVar5 != null) {
            aVar5.setWebChromeClient(new b());
        }
        ub2.f71260a0.addView(this.f48336b, new FrameLayout.LayoutParams(-1, -1));
        ub2.f71259Z.setOnClickListener(new View.OnClickListener() { // from class: va.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77581a.a();
            }
        });
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("metrics_page_url")) == null) {
            string = "";
        }
        com.apple.android.music.replay.a aVar6 = this.f48336b;
        if (aVar6 != null) {
            C viewLifecycleOwner = getViewLifecycleOwner();
            l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C1699g.c(E.a.g(viewLifecycleOwner), null, null, new c(null), 3);
            aVar6.loadUrl(string);
            aVar6.addJavascriptInterface(new d(), "ReplayBridge");
        }
        View view = ub2.f30564d;
        l.f(view, "getRoot(...)");
        J j10 = new J();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(view, j10);
        View view2 = ub2.f30564d;
        l.f(view2, "getRoot(...)");
        return view2;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @SuppressLint({"ResourceType"})
    public final void onViewCreated(View view, Bundle bundle) {
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        ViewTreeObserverOnPreDrawListenerC6775t.a(view, new e(view, this));
        if (this.f48340f) {
            L0.R(getActivity(), true);
        }
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void s0(Bitmap bitmap) {
        Context context = getContext();
        String strInsertImage = MediaStore.Images.Media.insertImage(context != null ? context.getContentResolver() : null, bitmap, J.b(System.currentTimeMillis(), "IMG_"), (String) null);
        l.f(strInsertImage, "insertImage(...)");
        Uri uri = Uri.parse(strInsertImage);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uri);
        startActivity(Intent.createChooser(intent, "Share"));
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void w0(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(MimeTypes.VIDEO_MP4);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, "Share"));
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayFragment$onViewCreated$1$1", f = "ReplayFragment.kt", l = {BR.isDescriptionVisible}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f48350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<DialogC3430v> f48352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ReplayFragment f48353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F<BottomSheetBehavior.c> f48354e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(F<DialogC3430v> f10, ReplayFragment replayFragment, F<BottomSheetBehavior.c> f11, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f48352c = f10;
            this.f48353d = replayFragment;
            this.f48354e = f11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f48352c, this.f48353d, this.f48354e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v4, types: [T, com.apple.android.music.replay.ReplayFragment$f$a, com.google.android.material.bottomsheet.BottomSheetBehavior$c] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            F<DialogC3430v> f10;
            T t9;
            BottomSheetBehavior<View> bottomSheetBehavior;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48351b;
            ReplayFragment replayFragment = this.f48353d;
            F<DialogC3430v> f11 = this.f48352c;
            if (i10 == 0) {
                r.b(obj);
                MutableLiveData<DialogC3430v> mutableLiveData = replayFragment.f48341g;
                C viewLifecycleOwner = replayFragment.getViewLifecycleOwner();
                this.f48350a = f11;
                this.f48351b = 1;
                Object objG = com.apple.android.music.common.views.G.g(mutableLiveData, viewLifecycleOwner, this);
                if (objG == aVar) {
                    return aVar;
                }
                f10 = f11;
                t9 = objG;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f10 = this.f48350a;
                r.b(obj);
                t9 = obj;
            }
            f10.f62969a = t9;
            F<BottomSheetBehavior.c> f12 = this.f48354e;
            ?? aVar2 = new a(replayFragment, f11, f12);
            DialogC3430v dialogC3430v = f11.f62969a;
            if (dialogC3430v != null && (bottomSheetBehavior = dialogC3430v.f41127U) != null) {
                bottomSheetBehavior.x(aVar2);
            }
            f12.f62969a = aVar2;
            return Unit.f62964a;
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends BottomSheetBehavior.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ReplayFragment f48355a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ F<DialogC3430v> f48356b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ F<BottomSheetBehavior.c> f48357c;

            public a(ReplayFragment replayFragment, F<DialogC3430v> f10, F<BottomSheetBehavior.c> f11) {
                this.f48355a = replayFragment;
                this.f48356b = f10;
                this.f48357c = f11;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void c(View view, int i10) {
                DialogC3430v dialogC3430v;
                BottomSheetBehavior<View> bottomSheetBehavior;
                BottomSheetBehavior<View> bottomSheetBehavior2;
                F<DialogC3430v> f10 = this.f48356b;
                ReplayFragment replayFragment = this.f48355a;
                if (i10 == 1 && replayFragment.f48338d > 0) {
                    DialogC3430v dialogC3430v2 = f10.f62969a;
                    if (dialogC3430v2 == null || (bottomSheetBehavior2 = dialogC3430v2.f41127U) == null) {
                        return;
                    }
                    bottomSheetBehavior2.M(3);
                    return;
                }
                if (i10 == 5) {
                    BottomSheetBehavior.c cVar = this.f48357c.f62969a;
                    if (cVar != null && (dialogC3430v = f10.f62969a) != null && (bottomSheetBehavior = dialogC3430v.f41127U) != null) {
                        bottomSheetBehavior.I(cVar);
                    }
                    replayFragment.a();
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void b(View view, float f10) {
            }
        }
    }
}
