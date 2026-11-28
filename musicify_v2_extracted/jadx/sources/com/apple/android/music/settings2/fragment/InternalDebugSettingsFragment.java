package com.apple.android.music.settings2.fragment;

import Ck.e0;
import Ck.h0;
import Ck.i0;
import F7.C1126e;
import I.C1273x0;
import N5.S;
import N5.T;
import Nj.C1699g;
import Nj.Y;
import O.C1760l;
import Rb.I;
import S.C2074k;
import Sa.C2141o;
import Sa.C2142p;
import Sa.C2144s;
import Sa.C2145t;
import Sa.C2149x;
import Sa.C2151z;
import Sa.EnumC2148w;
import Sa.H;
import Sa.Q;
import Sb.A2;
import Sb.C2253o2;
import Sb.C2263p5;
import Sb.C2315x2;
import Vb.N;
import Vb.O;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Process;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3274d0;
import com.apple.android.music.common.views.N0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.ui.modal.C4116p;
import com.apple.android.music.ui.modal.p1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p031b7.C3063a;
import p242la.C5335f0;
import p446w0.S5;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "LSa/x;", "selectionDialog", "LSa/I;", "textInputDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternalDebugSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ int f49374l0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final S f49375H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final N f49376L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C1273x0 f49377M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C2263p5 f49378Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final O f49379T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Sa.E f49380U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C1126e f49381V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final N0.l f49382W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Ck.F f49383X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Ck.G f49384Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final C2141o f49385Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49386a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C2142p f49387a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f49388b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final A2 f49389b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f49390c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Q7.f f49391c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1760l f49392d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final C2144s f49393d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q7.b f49394e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final N5.B f49395e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3063a f49396f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C2145t f49397f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f49398g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Ck.d0 f49399g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pb.c f49400h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final e0 f49401h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Bc.c f49402i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2151z f49403j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final h0 f49404j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final N0 f49405k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f49406k0;
    public final C2074k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final T f49407x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Fj.m f49408y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((InternalDebugSettingsViewModel) this.receiver).dismissSelectionDialog();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EnumC2148w f49409a;

        public b(EnumC2148w enumC2148w) {
            this.f49409a = enumC2148w;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, this.f49409a.e()), null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Q> f49410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2149x f49411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InternalDebugSettingsFragment f49412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EnumC2148w f49413d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String[] f49414e;

        public c(List<Q> list, C2149x c2149x, InternalDebugSettingsFragment internalDebugSettingsFragment, EnumC2148w enumC2148w, String[] strArr) {
            this.f49410a = list;
            this.f49411b = c2149x;
            this.f49412c = internalDebugSettingsFragment;
            this.f49413d = enumC2148w;
            this.f49414e = strArr;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String str = this.f49411b.f19321b;
                interfaceC6988n2.P(569614959);
                InternalDebugSettingsFragment internalDebugSettingsFragment = this.f49412c;
                boolean zC = interfaceC6988n2.C(internalDebugSettingsFragment);
                EnumC2148w enumC2148w = this.f49413d;
                boolean zO = zC | interfaceC6988n2.O(enumC2148w);
                String[] strArr = this.f49414e;
                boolean zC2 = zO | interfaceC6988n2.C(strArr);
                Object objA = interfaceC6988n2.A();
                if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3274d0(1, enumC2148w, internalDebugSettingsFragment, strArr);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2315x2.a(this.f49410a, str, (p308oi.l) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((InternalDebugSettingsViewModel) this.receiver).dismissTextInputDialog();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f49416b;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.INTERNAL_FEATURES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.JINGLE_IP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f49415a = iArr;
            int[] iArr2 = new int[EnumC2148w.values().length];
            try {
                iArr2[EnumC2148w.CHROMECAST_APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC2148w.ASSET_FLAVOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC2148w.PRESTO_APP_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC2148w.IDMS_ENV.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC2148w.APNS_ENVIRONMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f49416b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$onCaptureLogsClicked$1$1", f = "InternalDebugSettingsFragment.kt", l = {BR.seekBarHorizontalPadding}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Context, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49418b;

        public f() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(2, continuation);
            fVar.f49418b = obj;
            return fVar;
        }

        @Override // p308oi.p
        public final Object invoke(Context context, Continuation<? super String> continuation) {
            return ((f) create(context, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49417a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            Context context = (Context) this.f49418b;
            this.f49417a = 1;
            List<String> list = I.f16989a;
            Xj.c cVar = Y.f13596a;
            Object objF = C1699g.f(Xj.b.f26480b, new Rb.B(context, null), this);
            return objF == aVar ? aVar : objF;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$onDumpDbClicked$1$2", f = "InternalDebugSettingsFragment.kt", l = {BR.querySummarizationTitle}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Context, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49420b;

        public g() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(2, continuation);
            gVar.f49420b = obj;
            return gVar;
        }

        @Override // p308oi.p
        public final Object invoke(Context context, Continuation<? super String> continuation) {
            return ((g) create(context, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49419a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            Context context = (Context) this.f49420b;
            this.f49419a = 1;
            List<String> list = I.f16989a;
            Xj.c cVar = Y.f13596a;
            Object objF = C1699g.f(Xj.b.f26480b, new Rb.C(context, null), this);
            return objF == aVar ? aVar : objF;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$reportCapture$2", f = "InternalDebugSettingsFragment.kt", l = {BR.sidePadding}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Boolean, Unit> f49422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f49423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f49424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InternalDebugSettingsFragment f49425e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f49426f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f49427g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(p308oi.l<? super Boolean, Unit> lVar, p308oi.p<? super Context, ? super Continuation<? super String>, ? extends Object> pVar, ActivityC2871t activityC2871t, InternalDebugSettingsFragment internalDebugSettingsFragment, int i10, int i11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f49422b = lVar;
            this.f49423c = (p150gi.i) pVar;
            this.f49424d = activityC2871t;
            this.f49425e = internalDebugSettingsFragment;
            this.f49426f = i10;
            this.f49427g = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f49422b, this.f49423c, this.f49424d, this.f49425e, this.f49426f, this.f49427g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str;
            String string;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49421a;
            ActivityC2871t activityC2871t = this.f49424d;
            p308oi.l<Boolean, Unit> lVar = this.f49422b;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            p020ai.r.b(obj);
                            lVar.invoke(Boolean.TRUE);
                            ?? r10 = this.f49423c;
                            this.f49421a = 1;
                            obj = r10.invoke(activityC2871t, this);
                            if (obj == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj);
                        }
                        str = (String) obj;
                        lVar.invoke(Boolean.FALSE);
                    } catch (Exception unused) {
                        int i11 = InternalDebugSettingsFragment.f49374l0;
                        lVar.invoke(Boolean.FALSE);
                        str = null;
                    }
                    InternalDebugSettingsFragment internalDebugSettingsFragment = this.f49425e;
                    if (str != null) {
                        int i12 = InternalDebugSettingsFragment.f49374l0;
                        string = internalDebugSettingsFragment.getString(this.f49426f, str);
                    } else {
                        string = internalDebugSettingsFragment.getString(this.f49427g);
                    }
                    kotlin.jvm.internal.l.d(string);
                    new AlertDialog.Builder(activityC2871t).setMessage(string).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
                    return Unit.f62964a;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                lVar.invoke(Boolean.FALSE);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return InternalDebugSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f49429a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(i iVar) {
            super(0);
            this.f49429a = iVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49429a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49430a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f49430a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49430a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49431a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f49431a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49431a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49433b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f49433b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49433b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = InternalDebugSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public InternalDebugSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new j(new i()));
        this.f49386a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(InternalDebugSettingsViewModel.class), new k(kVarA), new l(kVarA), new m(kVarA));
        this.f49388b = C4.f.h(MediaPlaybackPreferences.getInstance().getFlavorModeSelected());
        this.f49390c = C4.f.h(Boolean.FALSE);
        this.f49392d = new C1760l(this, 5);
        this.f49394e = new Q7.b(5);
        this.f49396f = new C3063a(this, 5);
        this.f49398g = new i0(this, 4);
        this.f49400h = new Pb.c(this);
        this.f49403j = new C2151z(this);
        this.f49405k = new N0(this);
        this.l = new C2074k(this);
        this.f49407x = new T(this, 8);
        this.f49408y = new Fj.m(this, 9);
        this.f49375H = new S(this, 7);
        this.f49376L = new N(this);
        this.f49377M = new C1273x0(this, 6);
        this.f49378Q = new C2263p5(this, 5);
        this.f49379T = new O(3);
        this.f49380U = new Sa.E(4);
        this.f49381V = new C1126e(this, 5);
        this.f49382W = new N0.l(3);
        this.f49383X = new Ck.F(this, 3);
        this.f49384Y = new Ck.G(this, 5);
        this.f49385Z = new C2141o(this, 8);
        this.f49387a0 = new C2142p(this, 4);
        this.f49389b0 = new A2(5);
        this.f49391c0 = new Q7.f(4);
        this.f49393d0 = new C2144s(this, 3);
        this.f49395e0 = new N5.B(this, 6);
        this.f49397f0 = new C2145t(this, 4);
        int i10 = 6;
        this.f49399g0 = new Ck.d0(this, i10);
        this.f49401h0 = new e0(this, i10);
        this.f49402i0 = new Bc.c(1);
        this.f49404j0 = new h0(this, 9);
    }

    public static MediaPlaybackPreferences u1() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
        return mediaPlaybackPreferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1366092814);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(v1().getPreferencesStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(v1().getSelectionDialog(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(v1().getTextInputDialog(), interfaceC6988n);
        C2253o2.a(v1().getPreferenceItems(this.f49392d, this.f49394e, this.f49396f, this.f49398g, this.f49400h, this.f49403j, this.f49405k, this.l, this.f49407x, this.f49408y, this.f49375H, this.f49376L, this.f49377M, this.f49378Q, this.f49379T, this.f49380U, this.f49381V, this.f49382W, this.f49383X, this.f49384Y, this.f49387a0, this.f49389b0, this.f49391c0, this.f49393d0, this.f49395e0, this.f49397f0, this.f49399g0, this.f49401h0, this.f49402i0, this.f49404j0, this.f49385Z, (MediaPlaybackPreferences.FlavorSelection) this.f49388b.getValue(), ((Boolean) this.f49390c.getValue()).booleanValue(), u1().isBitStreamSwitchingEnabled(), u1().shouldAlwaysPlayHLS(), u1().useDefaultBandwidthMeter(), u1().isExperimentalAdaptiveTrackSelectorEnabled(), u1().isPAFWriteToFileEnabled(), C5335f0.z().a().a(), String.valueOf(Process.myUid())), v1().getSettingsManager(), null, (O2.e) interfaceC7000t0C.getValue(), O1.q.s(interfaceC6988n, R.string.debug_settings_title), 0.0f, null, null, null, interfaceC6988n, 0, 484);
        Sa.I i11 = (Sa.I) interfaceC7000t0C3.getValue();
        interfaceC6988n.P(-155570993);
        if (i11 != null) {
            t1(i11, interfaceC6988n, (i10 << 3) & 112);
            Unit unit = Unit.f62964a;
        }
        interfaceC6988n.J();
        C2149x c2149x = (C2149x) interfaceC7000t0C2.getValue();
        if (c2149x != null) {
            s1(c2149x, interfaceC6988n, (i10 << 3) & 112);
        }
        interfaceC6988n.J();
    }

    public final void s1(C2149x c2149x, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1433248744);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(c2149x) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            EnumC2148w enumC2148w = c2149x.f19320a;
            int iA = enumC2148w.a();
            J j10 = AndroidCompositionLocals_androidKt.f29973c;
            String[] stringArray = ((Resources) c6994qI.y(j10)).getStringArray(iA);
            String[] stringArray2 = ((Resources) c6994qI.y(j10)).getStringArray(enumC2148w.g());
            c6994qI.P(186637533);
            boolean zO = c6994qI.O(enumC2148w);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            Object obj = objA;
            if (zO || objA == c0912a) {
                int iMin = Math.min(stringArray.length, stringArray2.length);
                ArrayList arrayList = new ArrayList(iMin);
                for (int i12 = 0; i12 < iMin; i12++) {
                    arrayList.add(new Q(stringArray2[i12], stringArray[i12], null));
                }
                c6994qI.t(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            c6994qI.Y(false);
            InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = v1();
            c6994qI.P(186644413);
            boolean zC = c6994qI.C(internalDebugSettingsViewModelV1);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                a aVar = new a(0, internalDebugSettingsViewModelV1, InternalDebugSettingsViewModel.class, "dismissSelectionDialog", "dismissSelectionDialog()V", 0);
                c6994qI.t(aVar);
                objA2 = aVar;
            }
            c6994qI.Y(false);
            C4116p.a((p308oi.a) ((p445vi.g) objA2), t.f49575a, null, null, H0.i.c(249897325, true, new b(enumC2148w), c6994qI), H0.i.c(1961175692, true, new c(list, c2149x, this, enumC2148w, stringArray2), c6994qI), c6994qI, 221232, 12);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Ba.Y(i10, 1, this, c2149x);
        }
    }

    public final void t1(final Sa.I i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1467434424);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(this) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            H h3 = i10.f19211a;
            String strS = O1.q.s(c6994qI, h3.g());
            Integer numE = h3.e();
            c6994qI.P(-1406368569);
            String strS2 = numE == null ? null : O1.q.s(c6994qI, numE.intValue());
            c6994qI.Y(false);
            Integer numA = h3.a();
            c6994qI.P(-1406364505);
            String strS3 = numA != null ? O1.q.s(c6994qI, numA.intValue()) : null;
            c6994qI.Y(false);
            InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = v1();
            c6994qI.P(-1406362610);
            boolean zC = c6994qI.C(internalDebugSettingsViewModelV1);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                d dVar = new d(0, internalDebugSettingsViewModelV1, InternalDebugSettingsViewModel.class, "dismissTextInputDialog", "dismissTextInputDialog()V", 0);
                c6994qI.t(dVar);
                objA = dVar;
            }
            c6994qI.Y(false);
            p308oi.a aVar = (p308oi.a) ((p445vi.g) objA);
            c6994qI.P(-1406360629);
            boolean zC2 = c6994qI.C(this) | c6994qI.O(h3);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new z(this, 0, h3);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p1.a(strS, strS2, i10.f19212b, strS3, 0, aVar, (p308oi.l) objA2, c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.settings2.fragment.A
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i13 = InternalDebugSettingsFragment.f49374l0;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    this.f49247a.t1(i10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final InternalDebugSettingsViewModel v1() {
        return (InternalDebugSettingsViewModel) this.f49386a.getValue();
    }

    public final void w1(int i10, int i11, p308oi.l<? super Boolean, Unit> lVar, p308oi.p<? super Context, ? super Continuation<? super String>, ? extends Object> pVar) {
        ActivityC2871t activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new h(lVar, pVar, activity, this, i10, i11, null), 3);
    }
}
