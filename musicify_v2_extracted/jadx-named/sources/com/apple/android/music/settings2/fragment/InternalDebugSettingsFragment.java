package com.apple.android.music.settings2.fragment;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Process;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10968d0;
import com.apple.android.music.common.views.C12097N0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.p586ui.modal.C15459p1;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p032Ba.C0301Y;
import p034Bc.C0350c;
import p048C4.C0558f;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p064Ck.C0685d0;
import p064Ck.C0687e0;
import p064Ck.C0693h0;
import p064Ck.C0695i0;
import p087E.C0911a;
import p116F7.C1322e;
import p128Fj.C1464m;
import p151H0.C1853i;
import p170I.C2162x0;
import p274N0.C3796l;
import p279N5.C3847B;
import p279N5.C3863S;
import p279N5.C3864T;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4227l;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p326Pb.C4601c;
import p343Q7.C4743b;
import p343Q7.C4747f;
import p368Rb.C5047B;
import p368Rb.C5048C;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5602k;
import p388Sa.C5768E;
import p388Sa.C5772I;
import p388Sa.C5780Q;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p388Sa.C5814s;
import p388Sa.C5815t;
import p388Sa.C5819x;
import p388Sa.C5821z;
import p388Sa.EnumC5771H;
import p388Sa.EnumC5818w;
import p389Sb.C5825A2;
import p389Sb.C6111o2;
import p389Sb.C6121p5;
import p389Sb.C6174x2;
import p449Vb.C7109N;
import p449Vb.C7110O;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p508Yb.AbstractC7972f;
import p565b7.C9820a;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p920w0.C23995S5;
import p984z0.C25512C0;
import p984z0.C25532J;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "LSa/x;", "selectionDialog", "LSa/I;", "textInputDialog", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class InternalDebugSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: l0 */
    public static final /* synthetic */ int f50743l0 = 0;

    /* JADX INFO: renamed from: H */
    public final C3863S f50744H;

    /* JADX INFO: renamed from: L */
    public final C7109N f50745L;

    /* JADX INFO: renamed from: M */
    public final C2162x0 f50746M;

    /* JADX INFO: renamed from: Q */
    public final C6121p5 f50747Q;

    /* JADX INFO: renamed from: T */
    public final C7110O f50748T;

    /* JADX INFO: renamed from: U */
    public final C5768E f50749U;

    /* JADX INFO: renamed from: V */
    public final C1322e f50750V;

    /* JADX INFO: renamed from: W */
    public final C3796l f50751W;

    /* JADX INFO: renamed from: X */
    public final C0658F f50752X;

    /* JADX INFO: renamed from: Y */
    public final C0659G f50753Y;

    /* JADX INFO: renamed from: Z */
    public final C5810o f50754Z;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50755a;

    /* JADX INFO: renamed from: a0 */
    public final C5811p f50756a0;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f50757b;

    /* JADX INFO: renamed from: b0 */
    public final C5825A2 f50758b0;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f50759c;

    /* JADX INFO: renamed from: c0 */
    public final C4747f f50760c0;

    /* JADX INFO: renamed from: d */
    public final C4227l f50761d;

    /* JADX INFO: renamed from: d0 */
    public final C5814s f50762d0;

    /* JADX INFO: renamed from: e */
    public final C4743b f50763e;

    /* JADX INFO: renamed from: e0 */
    public final C3847B f50764e0;

    /* JADX INFO: renamed from: f */
    public final C9820a f50765f;

    /* JADX INFO: renamed from: f0 */
    public final C5815t f50766f0;

    /* JADX INFO: renamed from: g */
    public final C0695i0 f50767g;

    /* JADX INFO: renamed from: g0 */
    public final C0685d0 f50768g0;

    /* JADX INFO: renamed from: h */
    public final C4601c f50769h;

    /* JADX INFO: renamed from: h0 */
    public final C0687e0 f50770h0;

    /* JADX INFO: renamed from: i0 */
    public final C0350c f50771i0;

    /* JADX INFO: renamed from: j */
    public final C5821z f50772j;

    /* JADX INFO: renamed from: j0 */
    public final C0693h0 f50773j0;

    /* JADX INFO: renamed from: k */
    public final C12097N0 f50774k;

    /* JADX INFO: renamed from: k0 */
    public int f50775k0;

    /* JADX INFO: renamed from: l */
    public final C5602k f50776l;

    /* JADX INFO: renamed from: x */
    public final C3864T f50777x;

    /* JADX INFO: renamed from: y */
    public final C1464m f50778y;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14890a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((InternalDebugSettingsViewModel) this.receiver).dismissSelectionDialog();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14891b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EnumC5818w f50779a;

        public C14891b(EnumC5818w enumC5818w) {
            this.f50779a = enumC5818w;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(C4303q.m6520s(interfaceC25604n2, this.f50779a.m8311e()), null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14892c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<C5780Q> f50780a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5819x f50781b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InternalDebugSettingsFragment f50782c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnumC5818w f50783d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String[] f50784e;

        public C14892c(List<C5780Q> list, C5819x c5819x, InternalDebugSettingsFragment internalDebugSettingsFragment, EnumC5818w enumC5818w, String[] strArr) {
            this.f50780a = list;
            this.f50781b = c5819x;
            this.f50782c = internalDebugSettingsFragment;
            this.f50783d = enumC5818w;
            this.f50784e = strArr;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String str = this.f50781b.f19568b;
                interfaceC25604n2.mo31810P(569614959);
                InternalDebugSettingsFragment internalDebugSettingsFragment = this.f50782c;
                boolean zMo31797C = interfaceC25604n2.mo31797C(internalDebugSettingsFragment);
                EnumC5818w enumC5818w = this.f50783d;
                boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(enumC5818w);
                String[] strArr = this.f50784e;
                boolean zMo31797C2 = zMo31809O | interfaceC25604n2.mo31797C(strArr);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10968d0(1, enumC5818w, internalDebugSettingsFragment, strArr);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C6174x2.m8451a(this.f50780a, str, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14893d extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((InternalDebugSettingsViewModel) this.receiver).dismissTextInputDialog();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14894e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50785a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f50786b;

        static {
            int[] iArr = new int[EnumC5771H.values().length];
            try {
                iArr[EnumC5771H.INTERNAL_FEATURES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5771H.JINGLE_IP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50785a = iArr;
            int[] iArr2 = new int[EnumC5818w.values().length];
            try {
                iArr2[EnumC5818w.CHROMECAST_APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC5818w.ASSET_FLAVOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC5818w.PRESTO_APP_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC5818w.IDMS_ENV.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC5818w.APNS_ENVIRONMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f50786b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$onCaptureLogsClicked$1$1", m24904f = "InternalDebugSettingsFragment.kt", m24905l = {C13449BR.seekBarHorizontalPadding}, m24906m = "invokeSuspend")
    public static final class C14895f extends AbstractC18781i implements InterfaceC21237p<Context, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50787a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50788b;

        public C14895f() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14895f c14895f = new C14895f(2, continuation);
            c14895f.f50788b = obj;
            return c14895f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Context context, Continuation<? super String> continuation) {
            return ((C14895f) create(context, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50787a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            Context context = (Context) this.f50788b;
            this.f50787a = 1;
            List<String> list = C5054I.f17205a;
            C7858c c7858c = C4087Y.f13770a;
            Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C5047B(context, null), this);
            return objM6224f == enumC18475a ? enumC18475a : objM6224f;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$onDumpDbClicked$1$2", m24904f = "InternalDebugSettingsFragment.kt", m24905l = {C13449BR.querySummarizationTitle}, m24906m = "invokeSuspend")
    public static final class C14896g extends AbstractC18781i implements InterfaceC21237p<Context, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50789a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50790b;

        public C14896g() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14896g c14896g = new C14896g(2, continuation);
            c14896g.f50790b = obj;
            return c14896g;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Context context, Continuation<? super String> continuation) {
            return ((C14896g) create(context, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50789a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            Context context = (Context) this.f50790b;
            this.f50789a = 1;
            List<String> list = C5054I.f17205a;
            C7858c c7858c = C4087Y.f13770a;
            Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C5048C(context, null), this);
            return objM6224f == enumC18475a ? enumC18475a : objM6224f;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$reportCapture$2", m24904f = "InternalDebugSettingsFragment.kt", m24905l = {C13449BR.sidePadding}, m24906m = "invokeSuspend")
    public static final class C14897h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50791a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f50792b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f50793c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ActivityC9033t f50794d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InternalDebugSettingsFragment f50795e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f50796f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f50797g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C14897h(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, InterfaceC21237p<? super Context, ? super Continuation<? super String>, ? extends Object> interfaceC21237p, ActivityC9033t activityC9033t, InternalDebugSettingsFragment internalDebugSettingsFragment, int i10, int i11, Continuation<? super C14897h> continuation) {
            super(2, continuation);
            this.f50792b = interfaceC21233l;
            this.f50793c = (AbstractC18781i) interfaceC21237p;
            this.f50794d = activityC9033t;
            this.f50795e = internalDebugSettingsFragment;
            this.f50796f = i10;
            this.f50797g = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14897h(this.f50792b, this.f50793c, this.f50794d, this.f50795e, this.f50796f, this.f50797g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14897h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str;
            String string;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50791a;
            ActivityC9033t activityC9033t = this.f50794d;
            InterfaceC21233l<Boolean, Unit> interfaceC21233l = this.f50792b;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            interfaceC21233l.invoke(Boolean.TRUE);
                            ?? r10 = this.f50793c;
                            this.f50791a = 1;
                            obj = r10.invoke(activityC9033t, this);
                            if (obj == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                        str = (String) obj;
                        interfaceC21233l.invoke(Boolean.FALSE);
                    } catch (Exception unused) {
                        int i11 = InternalDebugSettingsFragment.f50743l0;
                        interfaceC21233l.invoke(Boolean.FALSE);
                        str = null;
                    }
                    InternalDebugSettingsFragment internalDebugSettingsFragment = this.f50795e;
                    if (str != null) {
                        int i12 = InternalDebugSettingsFragment.f50743l0;
                        string = internalDebugSettingsFragment.getString(this.f50796f, str);
                    } else {
                        string = internalDebugSettingsFragment.getString(this.f50797g);
                    }
                    C19981l.m26522d(string);
                    new AlertDialog.Builder(activityC9033t).setMessage(string).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
                    return Unit.f64582a;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                interfaceC21233l.invoke(Boolean.FALSE);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14898i extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14898i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return InternalDebugSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14899j extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14898i f50799a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14899j(C14898i c14898i) {
            super(0);
            this.f50799a = c14898i;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50799a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14900k extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50800a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14900k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50800a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50800a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14901l extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50801a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14901l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50801a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50801a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14902m extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50803b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14902m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50803b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50803b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = InternalDebugSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public InternalDebugSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14899j(new C14898i()));
        this.f50755a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(InternalDebugSettingsViewModel.class), new C14900k(interfaceC8534kM11030a), new C14901l(interfaceC8534kM11030a), new C14902m(interfaceC8534kM11030a));
        this.f50757b = C0558f.m1093h(MediaPlaybackPreferences.getInstance().getFlavorModeSelected());
        this.f50759c = C0558f.m1093h(Boolean.FALSE);
        this.f50761d = new C4227l(this, 5);
        this.f50763e = new C4743b(5);
        this.f50765f = new C9820a(this, 5);
        this.f50767g = new C0695i0(this, 4);
        this.f50769h = new C4601c(this);
        this.f50772j = new C5821z(this);
        this.f50774k = new C12097N0(this);
        this.f50776l = new C5602k(this);
        this.f50777x = new C3864T(this, 8);
        this.f50778y = new C1464m(this, 9);
        this.f50744H = new C3863S(this, 7);
        this.f50745L = new C7109N(this);
        this.f50746M = new C2162x0(this, 6);
        this.f50747Q = new C6121p5(this, 5);
        this.f50748T = new C7110O(3);
        this.f50749U = new C5768E(4);
        this.f50750V = new C1322e(this, 5);
        this.f50751W = new C3796l(3);
        this.f50752X = new C0658F(this, 3);
        this.f50753Y = new C0659G(this, 5);
        this.f50754Z = new C5810o(this, 8);
        this.f50756a0 = new C5811p(this, 4);
        this.f50758b0 = new C5825A2(5);
        this.f50760c0 = new C4747f(4);
        this.f50762d0 = new C5814s(this, 3);
        this.f50764e0 = new C3847B(this, 6);
        this.f50766f0 = new C5815t(this, 4);
        int i10 = 6;
        this.f50768g0 = new C0685d0(this, i10);
        this.f50770h0 = new C0687e0(this, i10);
        this.f50771i0 = new C0350c(1);
        this.f50773j0 = new C0693h0(this, 9);
    }

    /* JADX INFO: renamed from: u1 */
    public static MediaPlaybackPreferences m18999u1() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
        return mediaPlaybackPreferences;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1366092814);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m19002v1().getPreferencesStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m19002v1().getSelectionDialog(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m19002v1().getTextInputDialog(), interfaceC25604n);
        C6111o2.m8434a(m19002v1().getPreferenceItems(this.f50761d, this.f50763e, this.f50765f, this.f50767g, this.f50769h, this.f50772j, this.f50774k, this.f50776l, this.f50777x, this.f50778y, this.f50744H, this.f50745L, this.f50746M, this.f50747Q, this.f50748T, this.f50749U, this.f50750V, this.f50751W, this.f50752X, this.f50753Y, this.f50756a0, this.f50758b0, this.f50760c0, this.f50762d0, this.f50764e0, this.f50766f0, this.f50768g0, this.f50770h0, this.f50771i0, this.f50773j0, this.f50754Z, (MediaPlaybackPreferences.FlavorSelection) this.f50757b.getValue(), ((Boolean) this.f50759c.getValue()).booleanValue(), m18999u1().isBitStreamSwitchingEnabled(), m18999u1().shouldAlwaysPlayHLS(), m18999u1().useDefaultBandwidthMeter(), m18999u1().isExperimentalAdaptiveTrackSelectorEnabled(), m18999u1().isPAFWriteToFileEnabled(), C20236f0.m26744z().m6894a().m16345a(), String.valueOf(Process.myUid())), m19002v1().getSettingsManager(), null, (AbstractC4310e) interfaceC25623t0M28510c.getValue(), C4303q.m6520s(interfaceC25604n, R.string.debug_settings_title), 0.0f, null, null, null, interfaceC25604n, 0, 484);
        C5772I c5772i = (C5772I) interfaceC25623t0M28510c3.getValue();
        interfaceC25604n.mo31810P(-155570993);
        if (c5772i != null) {
            m19001t1(c5772i, interfaceC25604n, (i10 << 3) & 112);
            Unit unit = Unit.f64582a;
        }
        interfaceC25604n.mo31804J();
        C5819x c5819x = (C5819x) interfaceC25623t0M28510c2.getValue();
        if (c5819x != null) {
            m19000s1(c5819x, interfaceC25604n, (i10 << 3) & 112);
        }
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m19000s1(C5819x c5819x, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1433248744);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(c5819x) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            EnumC5818w enumC5818w = c5819x.f19567a;
            int iM8310a = enumC5818w.m8310a();
            C25532J c25532j = AndroidCompositionLocals_androidKt.f30410c;
            String[] stringArray = ((Resources) c25613qMo31819i.mo31835y(c25532j)).getStringArray(iM8310a);
            String[] stringArray2 = ((Resources) c25613qMo31819i.mo31835y(c25532j)).getStringArray(enumC5818w.m8312g());
            c25613qMo31819i.mo31810P(186637533);
            boolean zMo31809O = c25613qMo31819i.mo31809O(enumC5818w);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            Object obj = objMo31795A;
            if (zMo31809O || objMo31795A == c26305a) {
                int iMin = Math.min(stringArray.length, stringArray2.length);
                ArrayList arrayList = new ArrayList(iMin);
                for (int i12 = 0; i12 < iMin; i12++) {
                    arrayList.add(new C5780Q(stringArray2[i12], stringArray[i12], null));
                }
                c25613qMo31819i.mo31830t(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            c25613qMo31819i.m31917Y(false);
            InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = m19002v1();
            c25613qMo31819i.mo31810P(186644413);
            boolean zMo31797C = c25613qMo31819i.mo31797C(internalDebugSettingsViewModelM19002v1);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                C14890a c14890a = new C14890a(0, internalDebugSettingsViewModelM19002v1, InternalDebugSettingsViewModel.class, "dismissSelectionDialog", "dismissSelectionDialog()V", 0);
                c25613qMo31819i.mo31830t(c14890a);
                objMo31795A2 = c14890a;
            }
            c25613qMo31819i.m31917Y(false);
            C15457p.m19259a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A2), C14972t.f50946a, null, null, C1853i.m3073c(249897325, true, new C14891b(enumC5818w), c25613qMo31819i), C1853i.m3073c(1961175692, true, new C14892c(list, c5819x, this, enumC5818w, stringArray2), c25613qMo31819i), c25613qMo31819i, 221232, 12);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0301Y(i10, 1, this, c5819x);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final void m19001t1(final C5772I c5772i, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1467434424);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c5772i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            EnumC5771H enumC5771H = c5772i.f19458a;
            String strM6520s = C4303q.m6520s(c25613qMo31819i, enumC5771H.m8308g());
            Integer numM8307e = enumC5771H.m8307e();
            c25613qMo31819i.mo31810P(-1406368569);
            String strM6520s2 = numM8307e == null ? null : C4303q.m6520s(c25613qMo31819i, numM8307e.intValue());
            c25613qMo31819i.m31917Y(false);
            Integer numM8306a = enumC5771H.m8306a();
            c25613qMo31819i.mo31810P(-1406364505);
            String strM6520s3 = numM8306a != null ? C4303q.m6520s(c25613qMo31819i, numM8306a.intValue()) : null;
            c25613qMo31819i.m31917Y(false);
            InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = m19002v1();
            c25613qMo31819i.mo31810P(-1406362610);
            boolean zMo31797C = c25613qMo31819i.mo31797C(internalDebugSettingsViewModelM19002v1);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                C14893d c14893d = new C14893d(0, internalDebugSettingsViewModelM19002v1, InternalDebugSettingsViewModel.class, "dismissTextInputDialog", "dismissTextInputDialog()V", 0);
                c25613qMo31819i.mo31830t(c14893d);
                objMo31795A = c14893d;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31810P(-1406360629);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31809O(enumC5771H);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C14978z(this, 0, enumC5771H);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C15459p1.m19263a(strM6520s, strM6520s2, c5772i.f19459b, strM6520s3, 0, interfaceC21222a, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.settings2.fragment.A
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i12 = InternalDebugSettingsFragment.f50743l0;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f50615a.m19001t1(c5772i, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final InternalDebugSettingsViewModel m19002v1() {
        return (InternalDebugSettingsViewModel) this.f50755a.getValue();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m19003w1(int i10, int i11, InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, InterfaceC21237p<? super Context, ? super Continuation<? super String>, ? extends Object> interfaceC21237p) {
        ActivityC9033t activity = getActivity();
        if (activity == null) {
            return;
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14897h(interfaceC21233l, interfaceC21237p, activity, this, i10, i11, null), 3);
    }
}
