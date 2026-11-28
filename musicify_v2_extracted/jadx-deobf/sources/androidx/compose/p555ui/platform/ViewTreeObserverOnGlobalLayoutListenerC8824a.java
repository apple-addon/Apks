package androidx.compose.p555ui.platform;

import ai.C8531h;
import ai.C8537n;
import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.emoji2.text.C8975c;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9170h;
import bi.C10073l;
import bi.C10076o;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10812E0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kg.C19941b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0212c;
import p047C3.C0514b;
import p048C4.C0558f;
import p064Ck.C0711q0;
import p067D1.AbstractC0751f;
import p067D1.C0756k;
import p067D1.C0767v;
import p067D1.InterfaceC0750e;
import p089E1.C0941A;
import p089E1.C0952L;
import p089E1.C0953M;
import p089E1.C0954N;
import p089E1.C0956P;
import p089E1.C0958S;
import p089E1.C0982q;
import p089E1.C0989x;
import p089E1.InputConnectionC0946F;
import p108F.C1175B;
import p108F.C1176C;
import p108F.C1181H;
import p108F.C1184K;
import p108F.C1190Q;
import p108F.C1217l;
import p145Gf.RunnableC1687o;
import p149Gj.C1710a;
import p152H1.C1878n;
import p192J0.C2433a;
import p192J0.C2436d;
import p192J0.InterfaceC2438f;
import p195J3.C2497f;
import p195J3.C2510l0;
import p196J4.C2720i3;
import p196J4.C2756o3;
import p196J4.RunnableC2674b;
import p196J4.RunnableC2680c;
import p196J4.RunnableC2791u2;
import p204Jc.C2859a;
import p213K0.C3068a;
import p216K3.C3161I;
import p253M0.C3581n;
import p253M0.C3584q;
import p253M0.C3587t;
import p292Nj.C4054H;
import p292Nj.C4130u0;
import p294O0.C4273b;
import p294O0.C4283l;
import p294O0.C4284m;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4290d;
import p295O1.C4291e;
import p295O1.C4296j;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p315P0.AbstractC4564j;
import p315P0.C4555a;
import p315P0.C4556b;
import p315P0.C4563i;
import p315P0.C4565k;
import p315P0.C4566l;
import p315P0.C4571q;
import p315P0.C4572r;
import p315P0.InterfaceC4562h;
import p336Q0.InterfaceC4718f;
import p336Q0.ViewOnAttachStateChangeListenerC4713a;
import p337Q1.C4719a;
import p352Qg.C4791b;
import p357R0.C4911c;
import p357R0.C4921m;
import p357R0.ViewOnDragListenerC4910b;
import p358R1.C4940s;
import p378S0.C5671u;
import p398T0.C6228J;
import p398T0.C6230L;
import p398T0.C6235Q;
import p398T0.C6243g;
import p398T0.C6247k;
import p398T0.C6253q;
import p398T0.C6255s;
import p398T0.InterfaceC6227I;
import p398T0.InterfaceC6234P;
import p398T0.InterfaceC6250n;
import p398T0.InterfaceC6254r;
import p419U0.C6544d;
import p419U0.C6546f;
import p436Uj.C6877d;
import p437V.C6915P;
import p438V0.C6973T;
import p438V0.C6982b;
import p438V0.C6990f;
import p438V0.InterfaceC6963I;
import p457W.C7296K;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p592d1.C18031b;
import p592d1.InterfaceC18030a;
import p611e1.C18224a;
import p611e1.C18226c;
import p611e1.InterfaceC18225b;
import p625ei.InterfaceC18310e;
import p630f1.C18355b;
import p630f1.InterfaceC18357d;
import p649g1.C18621a;
import p649g1.C18623c;
import p649g1.InterfaceC18626f;
import p683i1.C19039A;
import p683i1.C19040B;
import p683i1.C19046H;
import p683i1.C19058a;
import p683i1.C19059b;
import p683i1.C19063f;
import p683i1.C19069l;
import p683i1.C19079v;
import p683i1.C19083z;
import p683i1.InterfaceC19053O;
import p683i1.InterfaceC19068k;
import p683i1.InterfaceC19077t;
import p683i1.InterfaceC19078u;
import p724k1.InterfaceC19639a;
import p728k5.InterfaceC19679e;
import p741l1.C20115a;
import p753lh.C20394f;
import p757m1.AbstractC20556y0;
import p757m1.C20467E0;
import p757m1.C20495T;
import p757m1.C20502W0;
import p757m1.C20504X0;
import p757m1.C20548u0;
import p757m1.C20558z0;
import p757m1.InterfaceC20459A0;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20498U0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.RunnableC20545t;
import p770n1.C20723e;
import p786o1.AbstractC20986Y;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20949A0;
import p786o1.C20956E;
import p786o1.C20962H;
import p786o1.C20966J;
import p786o1.C20977O0;
import p786o1.C20980S;
import p786o1.C20981T;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.C21016o;
import p786o1.C21025s0;
import p786o1.C21028u;
import p786o1.EnumC21036y;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20955D0;
import p786o1.InterfaceC20957E0;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21017o0;
import p786o1.InterfaceC21019p0;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21375A0;
import p808p1.C21377B;
import p808p1.C21380C;
import p808p1.C21381C0;
import p808p1.C21383D;
import p808p1.C21385E;
import p808p1.C21388F0;
import p808p1.C21396J0;
import p808p1.C21399L;
import p808p1.C21400L0;
import p808p1.C21407P;
import p808p1.C21409Q;
import p808p1.C21420W;
import p808p1.C21422X;
import p808p1.C21424Y;
import p808p1.C21426Z;
import p808p1.C21429a0;
import p808p1.C21432b0;
import p808p1.C21435c0;
import p808p1.C21449h;
import p808p1.C21452i;
import p808p1.C21455j;
import p808p1.C21470o;
import p808p1.C21473p;
import p808p1.C21474p0;
import p808p1.C21477q0;
import p808p1.C21478q1;
import p808p1.C21479r;
import p808p1.C21482s;
import p808p1.C21484s1;
import p808p1.C21500y;
import p808p1.C21503z;
import p808p1.EnumC21445f1;
import p808p1.InterfaceC21430a1;
import p808p1.InterfaceC21442e1;
import p808p1.InterfaceC21475p1;
import p808p1.InterfaceC21481r1;
import p808p1.RunnableC21461l;
import p808p1.RunnableC21476q;
import p842r1.C22899a;
import p863s1.C23011a;
import p865s3.AbstractC23015a;
import p874t1.C23246b;
import p874t1.InterfaceC23245a;
import p890u3.C23411d;
import p906v1.C23630h;
import p906v1.C23631i;
import p906v1.C23632j;
import p906v1.C23633k;
import p906v1.C23634l;
import p906v1.ScrollCaptureCallbackC23623a;
import p921w1.C24242A;
import p921w1.C24243B;
import p921w1.C24244C;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24267h;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.C24284y;
import p921w1.C24285z;
import p921w1.InterfaceC24253L;
import p921w1.InterfaceC24278s;
import p942x1.C24854d;
import p942x1.C24856f;
import p943x2.C24861E;
import p984z0.C25512C0;
import p984z0.C25538M;
import p984z0.C25567a1;
import p984z0.InterfaceC25580f;
import p984z0.InterfaceC25623t0;
import p985z1.C25664W;
import p985z1.C25672c;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.compose.ui.platform.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC8824a extends ViewGroup implements InterfaceC21021q0, InterfaceC6234P, InterfaceC20957E0, InterfaceC19068k, InterfaceC9170h, InterfaceC21017o0, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, InterfaceC6250n {

    /* JADX INFO: renamed from: l1 */
    public static Class<?> f30434l1;

    /* JADX INFO: renamed from: m1 */
    public static Method f30435m1;

    /* JADX INFO: renamed from: n1 */
    public static final C1181H<ViewTreeObserverOnGlobalLayoutListenerC8824a> f30436n1 = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: o1 */
    public static RunnableC21461l f30437o1;

    /* JADX INFO: renamed from: p1 */
    public static Method f30438p1;

    /* JADX INFO: renamed from: A0 */
    public final int[] f30439A0;

    /* JADX INFO: renamed from: B0 */
    public final float[] f30440B0;

    /* JADX INFO: renamed from: C0 */
    public final float[] f30441C0;

    /* JADX INFO: renamed from: D0 */
    public final float[] f30442D0;

    /* JADX INFO: renamed from: E0 */
    public long f30443E0;

    /* JADX INFO: renamed from: F0 */
    public boolean f30444F0;

    /* JADX INFO: renamed from: G0 */
    public long f30445G0;

    /* JADX INFO: renamed from: H */
    public InterfaceC18310e f30446H;

    /* JADX INFO: renamed from: H0 */
    public final C25512C0 f30447H0;

    /* JADX INFO: renamed from: I0 */
    public final C25538M f30448I0;

    /* JADX INFO: renamed from: J0 */
    public InterfaceC21233l<? super b, Unit> f30449J0;

    /* JADX INFO: renamed from: K0 */
    public final C0956P f30450K0;

    /* JADX INFO: renamed from: L */
    public final ViewOnDragListenerC4910b f30451L;

    /* JADX INFO: renamed from: L0 */
    public final C0954N f30452L0;

    /* JADX INFO: renamed from: M */
    public final C21396J0 f30453M;

    /* JADX INFO: renamed from: M0 */
    public final AtomicReference<C4283l<C21407P>> f30454M0;

    /* JADX INFO: renamed from: N0 */
    public final C21474p0 f30455N0;

    /* JADX INFO: renamed from: O0 */
    public final C21399L f30456O0;

    /* JADX INFO: renamed from: P0 */
    public final C25512C0 f30457P0;

    /* JADX INFO: renamed from: Q */
    public final C20394f f30458Q;

    /* JADX INFO: renamed from: Q0 */
    public final C25512C0 f30459Q0;

    /* JADX INFO: renamed from: R0 */
    public final C18031b f30460R0;

    /* JADX INFO: renamed from: S0 */
    public final C18226c f30461S0;

    /* JADX INFO: renamed from: T */
    public final C21420W f30462T;

    /* JADX INFO: renamed from: T0 */
    public final C20723e f30463T0;

    /* JADX INFO: renamed from: U */
    public final RunnableC20545t f30464U;

    /* JADX INFO: renamed from: U0 */
    public final C21409Q f30465U0;

    /* JADX INFO: renamed from: V */
    public final C20956E f30466V;

    /* JADX INFO: renamed from: V0 */
    public MotionEvent f30467V0;

    /* JADX INFO: renamed from: W */
    public final C1175B<C20956E> f30468W;

    /* JADX INFO: renamed from: W0 */
    public long f30469W0;

    /* JADX INFO: renamed from: X0 */
    public final C4791b f30470X0;

    /* JADX INFO: renamed from: Y0 */
    public final C1181H<InterfaceC21222a<Unit>> f30471Y0;

    /* JADX INFO: renamed from: Z0 */
    public float f30472Z0;

    /* JADX INFO: renamed from: a */
    public long f30473a;

    /* JADX INFO: renamed from: a0 */
    public final C24854d f30474a0;

    /* JADX INFO: renamed from: a1 */
    public float f30475a1;

    /* JADX INFO: renamed from: b */
    public final boolean f30476b;

    /* JADX INFO: renamed from: b0 */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f30477b0;

    /* JADX INFO: renamed from: b1 */
    public final m f30478b1;

    /* JADX INFO: renamed from: c */
    public C18355b f30479c;

    /* JADX INFO: renamed from: c0 */
    public final C24243B f30480c0;

    /* JADX INFO: renamed from: c1 */
    public final RunnableC2680c f30481c1;

    /* JADX INFO: renamed from: d */
    public final C20962H f30482d;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnAttachStateChangeListenerC8825b f30483d0;

    /* JADX INFO: renamed from: d1 */
    public boolean f30484d1;

    /* JADX INFO: renamed from: e */
    public LifecycleRetainedValuesStoreOwner.InterfaceC8822a f30485e;

    /* JADX INFO: renamed from: e0 */
    public ViewOnAttachStateChangeListenerC4713a f30486e0;

    /* JADX INFO: renamed from: e1 */
    public final C21381C0 f30487e1;

    /* JADX INFO: renamed from: f */
    public LifecycleRetainedValuesStoreOwner.C8823b f30488f;

    /* JADX INFO: renamed from: f0 */
    public final C21449h f30489f0;

    /* JADX INFO: renamed from: f1 */
    public final l f30490f1;

    /* JADX INFO: renamed from: g */
    public InterfaceC2438f f30491g;

    /* JADX INFO: renamed from: g0 */
    public final C6990f f30492g0;

    /* JADX INFO: renamed from: g1 */
    public final C21435c0 f30493g1;

    /* JADX INFO: renamed from: h */
    public final C10073l<InterfaceC21222a<Unit>> f30494h;

    /* JADX INFO: renamed from: h0 */
    public final C4566l f30495h0;

    /* JADX INFO: renamed from: h1 */
    public boolean f30496h1;

    /* JADX INFO: renamed from: i0 */
    public final C1181H<InterfaceC21019p0> f30497i0;

    /* JADX INFO: renamed from: i1 */
    public final C23633k f30498i1;

    /* JADX INFO: renamed from: j */
    public final RunnableC2674b f30499j;

    /* JADX INFO: renamed from: j0 */
    public C1181H<InterfaceC21019p0> f30500j0;

    /* JADX INFO: renamed from: j1 */
    public View f30501j1;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f30502k;

    /* JADX INFO: renamed from: k0 */
    public boolean f30503k0;

    /* JADX INFO: renamed from: k1 */
    public final k f30504k1;

    /* JADX INFO: renamed from: l */
    public final View f30505l;

    /* JADX INFO: renamed from: l0 */
    public boolean f30506l0;

    /* JADX INFO: renamed from: m0 */
    public final C19069l f30507m0;

    /* JADX INFO: renamed from: n0 */
    public final C19040B f30508n0;

    /* JADX INFO: renamed from: o0 */
    public final C25512C0 f30509o0;

    /* JADX INFO: renamed from: p0 */
    public final C4555a f30510p0;

    /* JADX INFO: renamed from: q0 */
    public final C4556b f30511q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f30512r0;

    /* JADX INFO: renamed from: s0 */
    public final C21455j f30513s0;

    /* JADX INFO: renamed from: t0 */
    public final C21452i f30514t0;

    /* JADX INFO: renamed from: u0 */
    public final C20949A0 f30515u0;

    /* JADX INFO: renamed from: v0 */
    public C21422X f30516v0;

    /* JADX INFO: renamed from: w0 */
    public C4287a f30517w0;

    /* JADX INFO: renamed from: x */
    public final boolean f30518x;

    /* JADX INFO: renamed from: x0 */
    public boolean f30519x0;

    /* JADX INFO: renamed from: y */
    public final C6255s f30520y;

    /* JADX INFO: renamed from: y0 */
    public final C20980S f30521y0;

    /* JADX INFO: renamed from: z0 */
    public long f30522z0;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC9131C f30528a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC19679e f30529b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC9169g0 f30530c;

        public b(InterfaceC9131C interfaceC9131C, InterfaceC19679e interfaceC19679e, InterfaceC9169g0 interfaceC9169g0) {
            this.f30528a = interfaceC9131C;
            this.f30529b = interfaceC19679e;
            this.f30530c = interfaceC9169g0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<C18224a, Boolean> {
        public c() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C18224a c18224a) {
            int i10 = c18224a.f58591a;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
            boolean zRequestFocusFromTouch = true;
            if (i10 == 1) {
                zRequestFocusFromTouch = viewTreeObserverOnGlobalLayoutListenerC8824a.isInTouchMode();
            } else if (i10 != 2) {
                zRequestFocusFromTouch = false;
            } else if (viewTreeObserverOnGlobalLayoutListenerC8824a.isInTouchMode()) {
                zRequestFocusFromTouch = viewTreeObserverOnGlobalLayoutListenerC8824a.requestFocusFromTouch();
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends C19980k implements InterfaceC21222a<InterfaceC4718f> {
        @Override // p803oi.InterfaceC21222a
        public final InterfaceC4718f invoke() {
            View view = (View) this.receiver;
            C21385E.a aVar = C21385E.f69470a;
            view.setImportantForContentCapture(1);
            ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
            if (contentCaptureSession == null) {
                return null;
            }
            return new C23011a(contentCaptureSession, view);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<Boolean> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ KeyEvent f30533b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(KeyEvent keyEvent) {
            super(0);
            this.f30533b = keyEvent;
        }

        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            return Boolean.valueOf(ViewTreeObserverOnGlobalLayoutListenerC8824a.super.dispatchKeyEvent(this.f30533b));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class f extends C19980k implements InterfaceC21238q<C4921m, C6546f, InterfaceC21233l<? super InterfaceC7568e, ? extends Unit>, Boolean> {
        @Override // p803oi.InterfaceC21238q
        public final Boolean invoke(C4921m c4921m, C6546f c6546f, InterfaceC21233l<? super InterfaceC7568e, ? extends Unit> interfaceC21233l) {
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = (ViewTreeObserverOnGlobalLayoutListenerC8824a) this.receiver;
            Resources resources = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getResources();
            C4911c c4911c = new C4911c(new C4290d(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), c6546f.f22033a, interfaceC21233l);
            return Boolean.valueOf(C21503z.f69749a.m28205a(viewTreeObserverOnGlobalLayoutListenerC8824a, c4921m, c4911c));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<C6228J> f30534a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C19964F<C6228J> c19964f) {
            super(1);
            this.f30534a = c19964f;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, T0.J] */
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C6228J c6228j) {
            this.f30534a.f64587a = c6228j;
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final h f30535a = new h(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Boolean invoke(C6228J c6228j) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21233l<C6243g, Unit> {
        public i() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C6243g c6243g) {
            ViewTreeObserverOnGlobalLayoutListenerC8824a.this.getFocusOwner().mo8560c(c6243g.f20979a, false);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21222a<C21477q0> {
        public j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C21477q0 invoke() {
            return C21424Y.m28163a(ViewTreeObserverOnGlobalLayoutListenerC8824a.this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC19078u {

        /* JADX INFO: renamed from: a */
        public InterfaceC19077t f30538a;

        public k() {
            InterfaceC19077t.f61088a.getClass();
        }

        @Override // p683i1.InterfaceC19078u
        /* JADX INFO: renamed from: a */
        public final InterfaceC19077t mo11488a() {
            return this.f30538a;
        }

        @Override // p683i1.InterfaceC19078u
        /* JADX INFO: renamed from: b */
        public final void mo11489b(InterfaceC19077t interfaceC19077t) {
            this.f30538a = interfaceC19077t;
        }

        @Override // p683i1.InterfaceC19078u
        /* JADX INFO: renamed from: c */
        public final void mo11490c(InterfaceC19077t interfaceC19077t) {
            if (interfaceC19077t == null) {
                InterfaceC19077t.f61088a.getClass();
                interfaceC19077t = C19079v.f61090a;
            }
            C21380C.f69462a.m28143a(ViewTreeObserverOnGlobalLayoutListenerC8824a.this, interfaceC19077t);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            int actionMasked;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
            MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
            if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                viewTreeObserverOnGlobalLayoutListenerC8824a.f30469W0 = SystemClock.uptimeMillis();
                viewTreeObserverOnGlobalLayoutListenerC8824a.post(viewTreeObserverOnGlobalLayoutListenerC8824a.f30478b1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
            viewTreeObserverOnGlobalLayoutListenerC8824a.removeCallbacks(this);
            MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
            if (motionEvent != null) {
                boolean z10 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z10) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i10 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i10 = 2;
                }
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2 = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
                viewTreeObserverOnGlobalLayoutListenerC8824a2.m11470O(motionEvent, i10, viewTreeObserverOnGlobalLayoutListenerC8824a2.f30469W0, false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$n */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, m26487d2 = {"androidx/compose/ui/platform/a$n", "Lo1/Y;", "Landroidx/compose/ui/platform/a$a;", "Landroidx/compose/ui/platform/a;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class n extends AbstractC20986Y<a> {
        public n() {
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: a */
        public final InterfaceC4280i.c mo3013a() {
            return ViewTreeObserverOnGlobalLayoutListenerC8824a.this.new a();
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: c */
        public final /* bridge */ /* synthetic */ void mo3014c(InterfaceC4280i.c cVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return ViewTreeObserverOnGlobalLayoutListenerC8824a.this.hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends AbstractC19983n implements InterfaceC21233l<InterfaceC21222a<? extends Unit>, Unit> {
        public o() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21222a<? extends Unit> interfaceC21222a) {
            InterfaceC21222a<? extends Unit> interfaceC21222a2 = interfaceC21222a;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
            viewTreeObserverOnGlobalLayoutListenerC8824a.getUncaughtExceptionHandler$ui();
            Handler handler = viewTreeObserverOnGlobalLayoutListenerC8824a.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                interfaceC21222a2.invoke();
            } else {
                Handler handler2 = viewTreeObserverOnGlobalLayoutListenerC8824a.getHandler();
                if (handler2 != null) {
                    handler2.post(new RunnableC21476q(interfaceC21222a2, 0));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AbstractC19983n implements InterfaceC21222a<b> {
        public p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final b invoke() {
            return ViewTreeObserverOnGlobalLayoutListenerC8824a.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnGlobalLayoutListenerC8824a(Context context, InterfaceC18310e interfaceC18310e) {
        EnumC4300n enumC4300n;
        super(context);
        int i10 = 0;
        this.f30473a = 9205357640488583168L;
        int i11 = 1;
        this.f30476b = true;
        this.f30482d = new C20962H();
        this.f30491g = C2433a.f7924a;
        this.f30494h = new C10073l<>();
        this.f30499j = new RunnableC2674b(this, 2);
        C4291e c4291eM6258b = C4130u0.m6258b(context);
        C25567a1 c25567a1 = C25567a1.f87906a;
        this.f30502k = new C25512C0(c4291eM6258b, c25567a1);
        int i12 = Build.VERSION.SDK_INT;
        boolean z10 = i12 >= 35;
        this.f30518x = z10;
        C24267h c24267h = new C24267h();
        this.f30520y = new C6255s(this, this);
        this.f30446H = interfaceC18310e;
        this.f30451L = new ViewOnDragListenerC4910b(new f(3, this, ViewTreeObserverOnGlobalLayoutListenerC8824a.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0));
        this.f30453M = new C21396J0();
        this.f30458Q = new C20394f();
        this.f30462T = new C21420W(ViewConfiguration.get(context));
        this.f30464U = new RunnableC20545t();
        C20956E c20956e = new C20956E(3);
        c20956e.mo27584d(C20467E0.f66477b);
        c20956e.m27591k0(getDensity());
        c20956e.m27597n0(getViewConfiguration());
        c20956e.mo27589j(new n().mo6436d1(getFocusOwner().mo8558a()).mo6436d1(getDragAndDropManager().f16487c));
        this.f30466V = c20956e;
        C1175B c1175b = C1217l.f3654a;
        this.f30468W = new C1175B<>();
        m32320getLayoutNodes();
        this.f30474a0 = new C24854d();
        this.f30477b0 = this;
        this.f30480c0 = new C24243B(getRoot(), c24267h, m32320getLayoutNodes());
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = new ViewOnAttachStateChangeListenerC8825b(this);
        this.f30483d0 = viewOnAttachStateChangeListenerC8825b;
        this.f30486e0 = new ViewOnAttachStateChangeListenerC4713a(this, new d(0, this, C21385E.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1));
        this.f30489f0 = new C21449h(context);
        this.f30492g0 = new C6990f(this);
        this.f30495h0 = new C4566l();
        C23633k c23633k = null;
        this.f30497i0 = new C1181H<>(c23633k);
        this.f30507m0 = new C19069l();
        this.f30508n0 = new C19040B(getRoot());
        this.f30509o0 = C0558f.m1093h(new Configuration(context.getResources().getConfiguration()));
        this.f30510p0 = new C4555a(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw C2497f.m3983a("Autofill service could not be located.");
        }
        this.f30511q0 = new C4556b(new C4571q(autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.f30513s0 = new C21455j(context);
        this.f30514t0 = new C21452i(getClipboardManager());
        this.f30515u0 = new C20949A0(new o());
        this.f30521y0 = new C20980S(getRoot());
        long j10 = Log.LOG_LEVEL_OFF;
        this.f30522z0 = (j10 & 4294967295L) | (j10 << 32);
        this.f30439A0 = new int[]{0, 0};
        this.f30440B0 = C6973T.m9363a();
        this.f30441C0 = C6973T.m9363a();
        this.f30442D0 = C6973T.m9363a();
        this.f30443E0 = -1L;
        this.f30445G0 = 9187343241974906880L;
        this.f30447H0 = C0558f.m1093h(null);
        this.f30448I0 = C0558f.m1091f(new p());
        C0956P c0956p = new C0956P(getView(), this);
        this.f30450K0 = c0956p;
        C21385E.f69470a.getClass();
        this.f30452L0 = new C0954N(c0956p);
        this.f30454M0 = new AtomicReference<>(null);
        this.f30455N0 = new C21474p0(getTextInputService());
        this.f30456O0 = new C21399L();
        this.f30457P0 = new C25512C0(C0756k.m1389a(context), c25567a1);
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = C6247k.f20980a;
        if (layoutDirection != 0) {
            enumC4300n = layoutDirection != 1 ? null : EnumC4300n.Rtl;
        } else {
            enumC4300n = EnumC4300n.Ltr;
        }
        this.f30459Q0 = C0558f.m1093h(enumC4300n == null ? EnumC4300n.Ltr : enumC4300n);
        this.f30460R0 = new C18031b(this, i10);
        this.f30461S0 = new C18226c(isInTouchMode() ? 1 : 2, new c());
        this.f30463T0 = new C20723e(this);
        C21409Q c21409q = new C21409Q();
        new C22899a(new C10812E0(c21409q, i11));
        EnumC21445f1 enumC21445f1 = EnumC21445f1.Hidden;
        this.f30465U0 = c21409q;
        this.f30470X0 = new C4791b();
        this.f30471Y0 = new C1181H<>(c23633k);
        this.f30478b1 = new m();
        this.f30481c1 = new RunnableC2680c(this, 4);
        this.f30487e1 = new C21381C0(context, new i());
        this.f30490f1 = new l();
        this.f30493g1 = new C21435c0();
        addOnAttachStateChangeListener(this.f30486e0);
        setWillNotDraw(false);
        setFocusable(true);
        C21383D.f69468a.m28146a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        C24861E.m30926k(this, viewOnAttachStateChangeListenerC8825b);
        setOnDragListener(getDragAndDropManager());
        getRoot().m27596n(this);
        C21500y.f69744a.m28204a(this);
        if (z10) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.f30505l = view;
            addView(view, -1);
        }
        this.f30498i1 = i12 >= 31 ? new C23633k() : null;
        this.f30504k1 = new k();
    }

    /* JADX INFO: renamed from: f */
    public static final void m11448f(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iM2112b;
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = viewTreeObserverOnGlobalLayoutListenerC8824a.f30483d0;
        if (C19981l.m26521c(str, viewOnAttachStateChangeListenerC8825b.f30567g0)) {
            int iM2112b2 = viewOnAttachStateChangeListenerC8825b.f30563e0.m2112b(i10);
            if (iM2112b2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM2112b2);
                return;
            }
            return;
        }
        if (!C19981l.m26521c(str, viewOnAttachStateChangeListenerC8825b.f30569h0) || (iM2112b = viewOnAttachStateChangeListenerC8825b.f30565f0.m2112b(i10)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iM2112b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final b get_viewTreeOwners() {
        return (b) this.f30447H0.getValue();
    }

    /* JADX INFO: renamed from: k */
    public static void m11452k(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC8824a) {
                ((ViewTreeObserverOnGlobalLayoutListenerC8824a) childAt).m11457B();
            } else if (childAt instanceof ViewGroup) {
                m11452k((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static long m11453l(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Log.LOG_LEVEL_OFF);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j10 = size;
        return (j10 << 32) | j10;
    }

    /* JADX INFO: renamed from: q */
    public static void m11454q(C20956E c20956e) {
        c20956e.m27570O();
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            m11454q(c20956eArr[i11]);
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m11455s(MotionEvent motionEvent) {
        boolean z10 = (Float.floatToRawIntBits(motionEvent.getX()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Log.LOG_LEVEL_OFF) >= 2139095040;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                z10 = (Float.floatToRawIntBits(motionEvent.getX(i10)) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i10)) & Log.LOG_LEVEL_OFF) >= 2139095040 || !C21400L0.f69499a.m28152a(motionEvent, i10);
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    private void setDensity(InterfaceC4289c interfaceC4289c) {
        this.f30502k.setValue(interfaceC4289c);
    }

    private void setFontFamilyResolver(AbstractC0751f.a aVar) {
        this.f30457P0.setValue(aVar);
    }

    private void setLayoutDirection(EnumC4300n enumC4300n) {
        this.f30459Q0.setValue(enumC4300n);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.f30447H0.setValue(bVar);
    }

    /* JADX INFO: renamed from: A */
    public final void m11456A(InterfaceC21019p0 interfaceC21019p0, boolean z10) {
        C1181H<InterfaceC21019p0> c1181h = this.f30497i0;
        if (!z10) {
            if (this.f30503k0) {
                return;
            }
            c1181h.m2028k(interfaceC21019p0);
            C1181H<InterfaceC21019p0> c1181h2 = this.f30500j0;
            if (c1181h2 != null) {
                c1181h2.m2028k(interfaceC21019p0);
                return;
            }
            return;
        }
        if (!this.f30503k0) {
            c1181h.m2024g(interfaceC21019p0);
            return;
        }
        C1181H<InterfaceC21019p0> c1181h3 = this.f30500j0;
        if (c1181h3 == null) {
            c1181h3 = new C1181H<>((Object) null);
            this.f30500j0 = c1181h3;
        }
        c1181h3.m2024g(interfaceC21019p0);
    }

    /* JADX INFO: renamed from: B */
    public final void m11457B() {
        if (this.f30512r0) {
            C3587t c3587t = getSnapshotObserver().f68113a;
            C21025s0 c21025s0 = C21025s0.f68470a;
            synchronized (c3587t.f12070g) {
                try {
                    C0212c<C3587t.a> c0212c = c3587t.f12069f;
                    int i10 = c0212c.f734c;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        C3587t.a aVar = c0212c.f732a[i12];
                        aVar.m5568d(c21025s0);
                        if (!aVar.f12079f.m2074f()) {
                            i11++;
                        } else if (i11 > 0) {
                            C3587t.a[] aVarArr = c0212c.f732a;
                            aVarArr[i12 - i11] = aVarArr[i12];
                        }
                    }
                    int i13 = i10 - i11;
                    Arrays.fill(c0212c.f732a, i13, i10, (Object) null);
                    c0212c.f734c = i13;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f30512r0 = false;
        }
        C21422X c21422x = this.f30516v0;
        if (c21422x != null) {
            m11452k(c21422x);
        }
        C4556b c4556b = this.f30511q0;
        if (c4556b != null) {
            C1176C c1176c = c4556b.f15445h;
            if (c1176c.f3658d == 0 && c4556b.f15446j) {
                c4556b.f15438a.f15465a.commit();
                c4556b.f15446j = false;
            }
            if (c1176c.f3658d != 0) {
                c4556b.f15446j = true;
            }
        }
        while (this.f30471Y0.m2064e() && this.f30471Y0.m2061b(0) != null) {
            int i14 = this.f30471Y0.f3537b;
            for (int i15 = 0; i15 < i14; i15++) {
                InterfaceC21222a<Unit> interfaceC21222aM2061b = this.f30471Y0.m2061b(i15);
                C1181H<InterfaceC21222a<Unit>> c1181h = this.f30471Y0;
                if (i15 < 0 || i15 >= c1181h.f3537b) {
                    c1181h.m2065f(i15);
                    throw null;
                }
                Object[] objArr = c1181h.f3536a;
                Object obj = objArr[i15];
                objArr[i15] = null;
                if (interfaceC21222aM2061b != null) {
                    interfaceC21222aM2061b.invoke();
                }
            }
            this.f30471Y0.m2030m(0, i14);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m11458C(C20956E c20956e) {
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = this.f30483d0;
        viewOnAttachStateChangeListenerC8825b.f30557a0 = true;
        if (viewOnAttachStateChangeListenerC8825b.m11523v()) {
            viewOnAttachStateChangeListenerC8825b.m11524w(c20956e);
        }
        ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = this.f30486e0;
        viewOnAttachStateChangeListenerC4713a.f15786g = true;
        if (viewOnAttachStateChangeListenerC4713a.m6992e()) {
            viewOnAttachStateChangeListenerC4713a.f15787h.mo6950e(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m11459D(C20956E c20956e, boolean z10, boolean z11, boolean z12) {
        C20956E c20956eM27563H;
        C20956E c20956eM27563H2;
        C20980S c20980s = this.f30521y0;
        if (!z10) {
            if (c20980s.m27685p(c20956e, z11) && z12) {
                m11467L(c20956e);
                return;
            }
            return;
        }
        c20980s.getClass();
        if (c20956e.f68164j == null) {
            C20115a.m26657b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        C20966J c20966j = c20956e.f68165j0;
        int i10 = C20980S.b.f68293a[c20966j.f68202d.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                c20980s.f68288h.m403e(new C20980S.a(c20956e, true, z11));
                return;
            }
            if (i10 != 5) {
                throw new C8537n();
            }
            if (!c20966j.f68203e || z11) {
                c20966j.f68203e = true;
                c20966j.f68214p.f68302X = true;
                if (c20956e.f68177t0) {
                    return;
                }
                boolean zM26521c = C19981l.m26521c(c20956e.m27574S(), Boolean.TRUE);
                C21016o c21016o = c20980s.f68282b;
                if ((zM26521c || C20980S.m27672h(c20956e)) && ((c20956eM27563H = c20956e.m27563H()) == null || !c20956eM27563H.f68165j0.f68203e)) {
                    c21016o.m27777a(c20956e, EnumC21036y.LookaheadMeasurement);
                } else if ((c20956e.mo27015h() || C20980S.m27673i(c20956e)) && ((c20956eM27563H2 = c20956e.m27563H()) == null || !c20956eM27563H2.m27559D())) {
                    c21016o.m27777a(c20956e, EnumC21036y.Measurement);
                }
                if (c20980s.f68284d || !z12) {
                    return;
                }
                m11467L(c20956e);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m11460E(C20956E c20956e, boolean z10, boolean z11) {
        C20980S c20980s = this.f30521y0;
        if (!z10) {
            c20980s.getClass();
            int i10 = C20980S.b.f68293a[c20956e.f68165j0.f68202d.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                return;
            }
            if (i10 != 5) {
                throw new C8537n();
            }
            C20956E c20956eM27563H = c20956e.m27563H();
            boolean z12 = c20956eM27563H == null || c20956eM27563H.mo27015h();
            C20966J c20966j = c20956e.f68165j0;
            if (!z11) {
                if (c20956e.m27559D()) {
                    return;
                }
                if (c20956e.m27558C() && c20956e.mo27015h() == z12 && c20956e.mo27015h() == c20966j.f68214p.f68301W) {
                    return;
                }
            }
            C20981T c20981t = c20966j.f68214p;
            c20981t.f68303Y = true;
            c20981t.f68304Z = true;
            if (!c20956e.f68177t0 && c20981t.f68301W && z12) {
                if ((c20956eM27563H == null || !c20956eM27563H.m27558C()) && (c20956eM27563H == null || !c20956eM27563H.m27559D())) {
                    c20980s.f68282b.m27777a(c20956e, EnumC21036y.Placement);
                }
                if (c20980s.f68284d) {
                    return;
                }
                m11467L(null);
                return;
            }
            return;
        }
        c20980s.getClass();
        int i11 = C20980S.b.f68293a[c20956e.f68165j0.f68202d.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    return;
                }
                if (i11 != 4 && i11 != 5) {
                    throw new C8537n();
                }
            }
            C20966J c20966j2 = c20956e.f68165j0;
            if ((c20966j2.f68203e || c20966j2.f68204f) && !z11) {
                return;
            }
            c20966j2.f68204f = true;
            c20966j2.f68205g = true;
            C20981T c20981t2 = c20966j2.f68214p;
            c20981t2.f68303Y = true;
            c20981t2.f68304Z = true;
            if (c20956e.f68177t0) {
                return;
            }
            C20956E c20956eM27563H2 = c20956e.m27563H();
            boolean zM26521c = C19981l.m26521c(c20956e.m27574S(), Boolean.TRUE);
            C21016o c21016o = c20980s.f68282b;
            if (zM26521c && ((c20956eM27563H2 == null || !c20956eM27563H2.f68165j0.f68203e) && (c20956eM27563H2 == null || !c20956eM27563H2.f68165j0.f68204f))) {
                c21016o.m27777a(c20956e, EnumC21036y.LookaheadPlacement);
            } else if (c20956e.mo27015h() && ((c20956eM27563H2 == null || !c20956eM27563H2.m27558C()) && (c20956eM27563H2 == null || !c20956eM27563H2.m27559D()))) {
                c21016o.m27777a(c20956e, EnumC21036y.Placement);
            }
            if (c20980s.f68284d) {
                return;
            }
            m11467L(null);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m11461F() {
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = this.f30483d0;
        viewOnAttachStateChangeListenerC8825b.f30557a0 = true;
        if (viewOnAttachStateChangeListenerC8825b.m11523v() && !viewOnAttachStateChangeListenerC8825b.f30576l0) {
            viewOnAttachStateChangeListenerC8825b.f30576l0 = true;
            viewOnAttachStateChangeListenerC8825b.f30573k.post(viewOnAttachStateChangeListenerC8825b.f30578n0);
        }
        ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = this.f30486e0;
        viewOnAttachStateChangeListenerC4713a.f15786g = true;
        if (!viewOnAttachStateChangeListenerC4713a.m6992e() || viewOnAttachStateChangeListenerC4713a.f15778H) {
            return;
        }
        viewOnAttachStateChangeListenerC4713a.f15778H = true;
        viewOnAttachStateChangeListenerC4713a.f15788j.post(viewOnAttachStateChangeListenerC4713a.f15779L);
    }

    /* JADX INFO: renamed from: G */
    public final void m11462G() {
        if (this.f30444F0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f30443E0) {
            this.f30443E0 = jCurrentAnimationTimeMillis;
            C21435c0 c21435c0 = this.f30493g1;
            float[] fArr = this.f30441C0;
            c21435c0.m28180a(this, fArr);
            C1878n.m3123f(fArr, this.f30442D0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f30439A0;
            view.getLocationOnScreen(iArr);
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f30445G0 = (((long) Float.floatToRawIntBits(f10 - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f11 - iArr[1])) & 4294967295L);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m11463H(MotionEvent motionEvent) {
        this.f30443E0 = AnimationUtils.currentAnimationTimeMillis();
        C21435c0 c21435c0 = this.f30493g1;
        float[] fArr = this.f30441C0;
        c21435c0.m28180a(this, fArr);
        C1878n.m3123f(fArr, this.f30442D0);
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        long jM9364b = C6973T.m9364b((((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jM9364b >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jM9364b & 4294967295L));
        this.f30445G0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    /* JADX INFO: renamed from: I */
    public final void m11464I(InterfaceC21222a<Unit> interfaceC21222a) {
        C1181H<InterfaceC21222a<Unit>> c1181h = this.f30471Y0;
        if (c1181h.m2062c(interfaceC21222a) >= 0) {
            return;
        }
        c1181h.m2024g(interfaceC21222a);
    }

    /* JADX INFO: renamed from: J */
    public final void m11465J(C20956E c20956e) {
        C6915P c6915p = this.f30521y0.f68285e;
        c6915p.getClass();
        if (c20956e.f68176s0 > 0) {
            ((C0212c) c6915p.f23345a).m403e(c20956e);
            c20956e.f68175r0 = true;
        }
        m11467L(null);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m11466K() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    /* JADX INFO: renamed from: L */
    public final void m11467L(C20956E c20956e) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c20956e != null) {
            while (c20956e != null && c20956e.m27560E() == C20956E.f.InMeasureBlock) {
                if (!this.f30519x0) {
                    C20956E c20956eM27563H = c20956e.m27563H();
                    if (c20956eM27563H == null) {
                        break;
                    }
                    long j10 = c20956eM27563H.f68163i0.f68351c.f66673d;
                    if (C4287a.m6451f(j10) && C4287a.m6450e(j10)) {
                        break;
                    }
                }
                c20956e = c20956e.m27563H();
            }
            if (c20956e == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: M */
    public final long m11468M(long j10) {
        m11462G();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (this.f30445G0 >> 32));
        return C6973T.m9364b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (this.f30445G0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.f30442D0);
    }

    /* JADX INFO: renamed from: N */
    public final int m11469N(MotionEvent motionEvent) {
        Object obj;
        if (this.f30496h1) {
            this.f30496h1 = false;
            int metaState = motionEvent.getMetaState();
            this.f30453M.getClass();
            C21484s1.f69717a.setValue(new C19046H(metaState));
        }
        C19069l c19069l = this.f30507m0;
        C19083z c19083zM25286c = c19069l.m25286c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        C19040B c19040b = this.f30508n0;
        if (c19083zM25286c == null) {
            if (!c19040b.f60985e) {
                c19040b.f60983c.f61108a.m2124a();
                c19040b.f60982b.m25277c();
            }
            return 0;
        }
        ArrayList arrayList = c19083zM25286c.f61112a;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i10 = size - 1;
            obj = arrayList.get(size);
            if (((C19039A) obj).f60974e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i10 < 0) {
                obj = null;
                break;
            }
            size = i10;
        }
        C19039A c19039a = (C19039A) obj;
        if (c19039a != null) {
            this.f30473a = c19039a.f60973d;
        }
        int iM25256a = c19040b.m25256a(c19083zM25286c, this, m11482t(motionEvent));
        c19083zM25286c.f61113b = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iM25256a & 1) != 0) {
            return iM25256a;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c19069l.f61064c.delete(pointerId);
        c19069l.f61063b.delete(pointerId);
        return iM25256a;
    }

    /* JADX INFO: renamed from: O */
    public final void m11470O(MotionEvent motionEvent, int i10, long j10, boolean z10) {
        int actionMasked = motionEvent.getActionMasked();
        int i11 = 1;
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerPropertiesArr[i12] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i13 = 0; i13 < pointerCount; i13++) {
            pointerCoordsArr[i13] = new MotionEvent.PointerCoords();
        }
        int i14 = 0;
        while (i14 < pointerCount) {
            int i15 = ((actionIndex < 0 || i14 < actionIndex) ? 0 : i11) + i14;
            motionEvent.getPointerProperties(i15, pointerPropertiesArr[i14]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i14];
            motionEvent.getPointerCoords(i15, pointerCoords);
            long jM11484w = m11484w((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(pointerCoords.x)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jM11484w >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jM11484w & 4294967295L));
            i14++;
            actionIndex = actionIndex;
            i11 = 1;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j10 : motionEvent.getDownTime(), j10, i10, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z10 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C19083z c19083zM25286c = this.f30507m0.m25286c(motionEventObtain, this);
        C19981l.m26522d(c19083zM25286c);
        this.f30508n0.m25256a(c19083zM25286c, this, true);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: P */
    public final void m11471P(Configuration configuration) {
        C25512C0 c25512c0;
        Configuration configuration2 = getConfiguration();
        if (C19981l.m26521c(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(C4130u0.m6258b(getContext()));
        }
        C21385E.a aVar = C21385E.f69470a;
        if ((configuration2.diff(configuration) & (-1342235264)) != 0 && (c25512c0 = this.f30453M.f69495b) != null) {
            c25512c0.setValue(C21424Y.m28163a(this));
        }
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 >= 31 ? configuration2.fontWeightAdjustment : 0) != (i10 >= 31 ? configuration.fontWeightAdjustment : 0)) {
            setFontFamilyResolver(C0756k.m1389a(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    /* JADX INFO: renamed from: Q */
    public final void m11472Q() {
        boolean z10;
        int i10;
        boolean z11;
        int[] iArr = this.f30439A0;
        getLocationOnScreen(iArr);
        long j10 = this.f30522z0;
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        int i13 = iArr[0];
        if (i11 == i13 && i12 == iArr[1] && this.f30443E0 >= 0) {
            z10 = false;
        } else {
            this.f30522z0 = (((long) i13) << 32) | (((long) iArr[1]) & 4294967295L);
            if (i11 == Integer.MAX_VALUE || i12 == Integer.MAX_VALUE) {
                z10 = false;
            } else {
                getRoot().f68165j0.f68214p.m27692n0();
                z10 = true;
            }
        }
        m11462G();
        View rootView = this.f30501j1;
        if (rootView == null) {
            rootView = getRootView();
            this.f30501j1 = rootView;
        }
        C24854d rectManager = getRectManager();
        long j11 = this.f30522z0;
        long jM1678s = C0953M.m1678s(this.f30445G0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.f30441C0;
        if (fArr.length < 16) {
            i10 = 0;
        } else {
            i10 = (((fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) ? 1 : 0);
        }
        if ((i10 & 2) != 0) {
            fArr = null;
        }
        C24856f c24856f = rectManager.f84599b;
        if (C4296j.m6482b(jM1678s, c24856f.f84618d)) {
            z11 = false;
        } else {
            c24856f.f84618d = jM1678s;
            z11 = true;
        }
        if (!C4296j.m6482b(j11, c24856f.f84619e)) {
            c24856f.f84619e = j11;
            z11 = true;
        }
        if (fArr != null) {
            c24856f.f84621g = fArr;
            z11 = true;
        }
        long j12 = (((long) width) << 32) | (((long) height) & 4294967295L);
        if (j12 != c24856f.f84620f) {
            c24856f.f84620f = j12;
            z11 = true;
        }
        rectManager.f84602e = z11 || rectManager.f84602e;
        this.f30521y0.m27674a(z10);
        getRectManager().m30903a();
    }

    /* JADX INFO: renamed from: R */
    public final void m11473R(float f10) {
        if (this.f30518x) {
            if (f10 > 0.0f) {
                if (Float.isNaN(this.f30472Z0) || f10 > this.f30472Z0) {
                    this.f30472Z0 = f10;
                    return;
                }
                return;
            }
            if (f10 < 0.0f) {
                if (Float.isNaN(this.f30475a1) || f10 < this.f30475a1) {
                    this.f30475a1 = f10;
                }
            }
        }
    }

    @Override // p398T0.InterfaceC6250n
    /* JADX INFO: renamed from: a */
    public final void mo6860a(InterfaceC6227I interfaceC6227I, C6228J c6228j) {
        C20991b0 c20991b0;
        C20991b0 c20991b1;
        if (interfaceC6227I != null) {
            if (!interfaceC6227I.mo6438g().f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVarMo6438g = interfaceC6227I.mo6438g();
            C20956E c20956eM27770g = C21008k.m27770g(interfaceC6227I);
            LinkedHashSet linkedHashSet = null;
            ArrayList arrayList = null;
            while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 2097152) != 0) {
                    while (cVarMo6438g != null) {
                        if ((cVarMo6438g.f14551c & 2097152) != 0) {
                            InterfaceC4280i.c cVarM27765b = cVarMo6438g;
                            C0212c c0212c = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof InterfaceC18357d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarM27765b);
                                } else if ((cVarM27765b.f14551c & 2097152) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i10 = 0;
                                    for (InterfaceC4280i.c cVar = ((AbstractC21012m) cVarM27765b).f68456M; cVar != null; cVar = cVar.f14554f) {
                                        if ((cVar.f14551c & 2097152) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarM27765b = cVar;
                                            } else {
                                                if (c0212c == null) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c.m403e(cVar);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVarMo6438g = cVarMo6438g.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVarMo6438g = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
            }
            if (arrayList == null) {
                return;
            }
            if (c6228j != null) {
                if (!c6228j.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar2 = c6228j.f14549a;
                C20956E c20956eM27770g2 = C21008k.m27770g(c6228j);
                LinkedHashSet linkedHashSet2 = null;
                while (c20956eM27770g2 != null) {
                    if ((c20956eM27770g2.f68163i0.f68354f.f14552d & 2097152) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14551c & 2097152) != 0) {
                                InterfaceC4280i.c cVarM27765b2 = cVar2;
                                C0212c c0212c2 = null;
                                while (cVarM27765b2 != null) {
                                    if (cVarM27765b2 instanceof InterfaceC18357d) {
                                        if (linkedHashSet2 == null) {
                                            linkedHashSet2 = new LinkedHashSet();
                                        }
                                        linkedHashSet2.add(cVarM27765b2);
                                    } else if ((cVarM27765b2.f14551c & 2097152) != 0 && (cVarM27765b2 instanceof AbstractC21012m)) {
                                        int i11 = 0;
                                        for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b2).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                            if ((cVar3.f14551c & 2097152) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    cVarM27765b2 = cVar3;
                                                } else {
                                                    if (c0212c2 == null) {
                                                        c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b2 != null) {
                                                        c0212c2.m403e(cVarM27765b2);
                                                        cVarM27765b2 = null;
                                                    }
                                                    c0212c2.m403e(cVar3);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    cVarM27765b2 = C21008k.m27765b(c0212c2);
                                }
                            }
                            cVar2 = cVar2.f14553e;
                        }
                    }
                    c20956eM27770g2 = c20956eM27770g2.m27563H();
                    cVar2 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
                }
                linkedHashSet = linkedHashSet2;
            }
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                InterfaceC18357d interfaceC18357d = (InterfaceC18357d) arrayList.get(i12);
                if (!(linkedHashSet != null ? linkedHashSet.contains(interfaceC18357d) : false)) {
                    interfaceC18357d.mo4824C1();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getFocusOwner().mo8571o()) {
            super.addFocusables(arrayList, i10, i11);
            if (getFocusOwner().mo8568l() || arrayList == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray<AutofillValue> sparseArray) {
        C24276q c24276qMo27604u;
        InterfaceC21233l interfaceC21233l;
        InterfaceC21233l interfaceC21233l2;
        C4556b c4556b = this.f30511q0;
        if (c4556b != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                AutofillValue autofillValue = sparseArray.get(iKeyAt);
                InterfaceC24278s interfaceC24278s = (InterfaceC24278s) c4556b.f15439b.f81870c.m2118b(iKeyAt);
                if (interfaceC24278s != null && (c24276qMo27604u = interfaceC24278s.mo27604u()) != null) {
                    C24260a c24260a = (C24260a) C24277r.m30491a(c24276qMo27604u, C24275p.f81984g);
                    if (c24260a != null && (interfaceC21233l2 = (InterfaceC21233l) c24260a.f81953b) != null) {
                    }
                    C24260a c24260a2 = (C24260a) C24277r.m30491a(c24276qMo27604u, C24275p.f81985h);
                    if (c24260a2 != null && (interfaceC21233l = (InterfaceC21233l) c24260a2.f81953b) != null) {
                    }
                }
            }
        }
        C4555a c4555a = this.f30510p0;
        if (c4555a != null) {
            C4566l c4566l = c4555a.f15435b;
            if (c4566l.f15456a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int iKeyAt2 = sparseArray.keyAt(i11);
                AutofillValue autofillValue2 = sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                } else {
                    if (autofillValue2.isDate()) {
                        throw new C8538o("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new C8538o("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new C8538o("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p786o1.InterfaceC21021q0
    /* JADX INFO: renamed from: b */
    public final EnumC18475a mo11474b(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C21479r c21479r;
        if (abstractC18775c instanceof C21479r) {
            c21479r = (C21479r) abstractC18775c;
            int i10 = c21479r.f69712c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21479r.f69712c = i10 - Integer.MIN_VALUE;
            } else {
                c21479r = new C21479r(this, abstractC18775c);
            }
        } else {
            c21479r = new C21479r(this, abstractC18775c);
        }
        Object obj = c21479r.f69710a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21479r.f69712c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AtomicReference<C4283l<C21407P>> atomicReference = this.f30454M0;
            C21482s c21482s = new C21482s(this);
            c21479r.f69712c = 1;
            if (C4054H.m6146e(new C4284m(c21482s, atomicReference, interfaceC21237p, null), c21479r) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    @Override // p683i1.InterfaceC19068k
    /* JADX INFO: renamed from: c */
    public final void mo11475c(float[] fArr) {
        m11462G();
        C6973T.m9367e(fArr, this.f30441C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f30445G0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f30445G0 & 4294967295L));
        C21385E.a aVar = C21385E.f69470a;
        float[] fArr2 = this.f30440B0;
        C6973T.m9366d(fArr2);
        C6973T.m9368f(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fM28149b = C21385E.m28149b(0, fArr2, fArr, 0);
        float fM28149b2 = C21385E.m28149b(0, fArr2, fArr, 1);
        float fM28149b3 = C21385E.m28149b(0, fArr2, fArr, 2);
        float fM28149b4 = C21385E.m28149b(0, fArr2, fArr, 3);
        float fM28149b5 = C21385E.m28149b(1, fArr2, fArr, 0);
        float fM28149b6 = C21385E.m28149b(1, fArr2, fArr, 1);
        float fM28149b7 = C21385E.m28149b(1, fArr2, fArr, 2);
        float fM28149b8 = C21385E.m28149b(1, fArr2, fArr, 3);
        float fM28149b9 = C21385E.m28149b(2, fArr2, fArr, 0);
        float fM28149b10 = C21385E.m28149b(2, fArr2, fArr, 1);
        float fM28149b11 = C21385E.m28149b(2, fArr2, fArr, 2);
        float fM28149b12 = C21385E.m28149b(2, fArr2, fArr, 3);
        float fM28149b13 = C21385E.m28149b(3, fArr2, fArr, 0);
        float fM28149b14 = C21385E.m28149b(3, fArr2, fArr, 1);
        float fM28149b15 = C21385E.m28149b(3, fArr2, fArr, 2);
        float fM28149b16 = C21385E.m28149b(3, fArr2, fArr, 3);
        fArr[0] = fM28149b;
        fArr[1] = fM28149b2;
        fArr[2] = fM28149b3;
        fArr[3] = fM28149b4;
        fArr[4] = fM28149b5;
        fArr[5] = fM28149b6;
        fArr[6] = fM28149b7;
        fArr[7] = fM28149b8;
        fArr[8] = fM28149b9;
        fArr[9] = fM28149b10;
        fArr[10] = fM28149b11;
        fArr[11] = fM28149b12;
        fArr[12] = fM28149b13;
        fArr[13] = fM28149b14;
        fArr[14] = fM28149b15;
        fArr[15] = fM28149b16;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f30483d0.m11515m(i10, this.f30473a, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f30483d0.m11515m(i10, this.f30473a, true);
    }

    @Override // p786o1.InterfaceC21017o0
    /* JADX INFO: renamed from: d */
    public final void mo11476d(C20495T c20495t) {
        C10073l<InterfaceC21222a<Unit>> c10073l = this.f30494h;
        boolean zIsEmpty = c10073l.isEmpty();
        c10073l.addLast(c20495t);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler == null) {
                throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
            handler.postAtFrontOfQueue(this.f30499j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            m11454q(getRoot());
        }
        m11485x(true);
        C3581n.m5537j().mo5492m();
        this.f30503k0 = true;
        C20394f c20394f = this.f30458Q;
        C6982b c6982b = (C6982b) c20394f.f66154a;
        Canvas canvas2 = c6982b.f23514a;
        c6982b.f23514a = canvas;
        getRoot().m27603s(c6982b, null);
        ((C6982b) c20394f.f66154a).f23514a = canvas2;
        C1181H<InterfaceC21019p0> c1181h = this.f30497i0;
        if (c1181h.m2064e()) {
            int i10 = c1181h.f3537b;
            for (int i11 = 0; i11 < i10; i11++) {
                c1181h.m2061b(i11).mo27794k();
            }
        }
        if (C21478q1.f69703j) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        c1181h.m2027j();
        this.f30503k0 = false;
        C1181H<InterfaceC21019p0> c1181h2 = this.f30500j0;
        if (c1181h2 != null) {
            c1181h.m2025h(c1181h2);
            c1181h2.m2027j();
        }
        if (this.f30518x) {
            C21429a0.m28176a(this, this.f30472Z0);
            View view = this.f30505l;
            if (view == null) {
                C19981l.m26531m("frameRateCategoryView");
                throw null;
            }
            C21429a0.m28176a(view, this.f30475a1);
            if (!Float.isNaN(this.f30475a1)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.f30472Z0 = Float.NaN;
            this.f30475a1 = Float.NaN;
        }
        getRectManager().m30903a();
    }

    /* JADX WARN: Failed to calculate best type for var: r4v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r39) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:72:0x016a A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z10;
        int i10;
        boolean z11 = this.f30484d1;
        RunnableC2680c runnableC2680c = this.f30481c1;
        if (z11) {
            removeCallbacks(runnableC2680c);
            runnableC2680c.run();
        }
        if (!m11455s(motionEvent) && isAttachedToWindow()) {
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = this.f30483d0;
            AccessibilityManager accessibilityManager = viewOnAttachStateChangeListenerC8825b.f30566g;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = viewOnAttachStateChangeListenerC8825b.f30560d;
                if (action == 7 || action == 9) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    viewTreeObserverOnGlobalLayoutListenerC8824a.m11485x(true);
                    C21028u c21028u = new C21028u();
                    C20956E root = viewTreeObserverOnGlobalLayoutListenerC8824a.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
                    C20956E.c cVar = C20956E.f68132u0;
                    C20991b0 c20991b0 = root.f68163i0;
                    AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
                    AbstractC20995d0.d dVar = AbstractC20995d0.f68375s0;
                    c20991b0.f68352d.m27748x1(AbstractC20995d0.f68381y0, abstractC20995d0.m27742j1(jFloatToRawIntBits), c21028u, 1, true);
                    int iM14389s = C10076o.m14389s(c21028u);
                    while (true) {
                        if (-1 < iM14389s) {
                            Object objM2061b = c21028u.f68472a.m2061b(iM14389s);
                            C19981l.m26523e(objM2061b, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                            C20956E c20956eM27770g = C21008k.m27770g((InterfaceC4280i.c) objM2061b);
                            if (viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(c20956eM27770g) == null) {
                                if (c20956eM27770g.f68163i0.m27708d(8)) {
                                    int iM11500A = viewOnAttachStateChangeListenerC8825b.m11500A(c20956eM27770g.f68149b);
                                    C24284y c24284yM30511a = C24285z.m30511a(c20956eM27770g, false);
                                    if (C24244C.m30460d(c24284yM30511a)) {
                                        if (!c24284yM30511a.m30504k().f82005a.m2070b(C24245D.f81873A)) {
                                            i10 = iM11500A;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                iM14389s--;
                            }
                        }
                        i10 = Integer.MIN_VALUE;
                        break;
                    }
                    viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i11 = viewOnAttachStateChangeListenerC8825b.f30562e;
                    if (i11 != i10) {
                        viewOnAttachStateChangeListenerC8825b.f30562e = i10;
                        ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i10, 128, null, 12);
                        ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i11, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i12 = viewOnAttachStateChangeListenerC8825b.f30562e;
                    if (i12 == Integer.MIN_VALUE) {
                        viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i12 != Integer.MIN_VALUE) {
                        viewOnAttachStateChangeListenerC8825b.f30562e = Integer.MIN_VALUE;
                        ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, Integer.MIN_VALUE, 128, null, 12);
                        ViewOnAttachStateChangeListenerC8825b.m11491E(viewOnAttachStateChangeListenerC8825b, i12, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 7) {
                z10 = 1;
                if (m11483v(motionEvent)) {
                    if ((m11480p(motionEvent) & z10) != 0) {
                        return z10;
                    }
                }
            } else if (actionMasked != 10 || !m11482t(motionEvent)) {
                z10 = 1;
                if ((m11480p(motionEvent) & z10) != 0) {
                    return z10;
                }
            } else if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                MotionEvent motionEvent2 = this.f30467V0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f30467V0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f30484d1 = true;
                postDelayed(runnableC2680c, 8L);
                return false;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().mo8569m(keyEvent, new e(keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f30453M.getClass();
        C21484s1.f69717a.setValue(new C19046H(metaState));
        return getFocusOwner().mo8569m(keyEvent, C6253q.f20987a) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().mo8561e(keyEvent)) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object c21432b0;
        C6228J c6228jMo8562f;
        if (this.f30484d1) {
            RunnableC2680c runnableC2680c = this.f30481c1;
            removeCallbacks(runnableC2680c);
            MotionEvent motionEvent2 = this.f30467V0;
            C19981l.m26522d(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f30484d1 = false;
            } else {
                runnableC2680c.run();
            }
        }
        if (!m11455s(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m11483v(motionEvent))) {
            int iM11480p = m11480p(motionEvent);
            int i10 = 1;
            if ((iM11480p & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z10 = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z11 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z10 && z11) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (c21432b0 = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    c21432b0 = new C21432b0(i10);
                }
                if (c21432b0.equals(new C21432b0(i10)) && (c6228jMo8562f = getFocusOwner().mo8562f()) != null) {
                    AbstractC20995d0 abstractC20995d0M27769f = C21008k.m27769f(c6228jMo8562f);
                    if (!C1710a.m2899m(abstractC20995d0M27769f).mo26996N(abstractC20995d0M27769f, true).m8820a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        getFocusOwner().mo8556x(false);
                    }
                }
            }
            if ((iM11480p & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p786o1.InterfaceC21021q0
    /* JADX INFO: renamed from: e */
    public final void mo11477e() {
        this.f30506l0 = true;
    }

    public final View findViewByAccessibilityIdTraversal(int i10) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i10));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        C6544d c6544dM8550a;
        if (view == null || this.f30521y0.f68283c) {
            return super.focusSearch(view, i10);
        }
        View rootView = getRootView();
        C19981l.m26523e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i10);
        if (viewFindNextFocus == null || !C21385E.m28148a(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view != this || (c6544dM8550a = getFocusOwner().mo8573q()) == null) {
            c6544dM8550a = C6247k.m8550a(view, this);
        }
        C6243g c6243gM8553d = C6247k.m8553d(i10);
        int i11 = c6243gM8553d != null ? c6243gM8553d.f20979a : 6;
        C19964F c19964f = new C19964F();
        if (getFocusOwner().mo8559b(i11, c6544dM8550a, new g(c19964f)) == null) {
            return view;
        }
        T t9 = c19964f.f64587a;
        if (t9 == 0) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i10);
            }
        } else if (viewFindNextFocus == null || i11 == 1 || i11 == 2 || C6235Q.m8538g(C6230L.m8523b((C6228J) t9), C6247k.m8550a(viewFindNextFocus, this), c6544dM8550a, i11)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final C21422X getAndroidViewsHandler$ui() {
        if (this.f30516v0 == null) {
            C21422X c21422x = new C21422X(getContext());
            this.f30516v0 = c21422x;
            addView(c21422x, -1);
            requestLayout();
        }
        C21422X c21422x2 = this.f30516v0;
        C19981l.m26522d(c21422x2);
        return c21422x2;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC4562h getAutofill() {
        return this.f30510p0;
    }

    @Override // p786o1.InterfaceC21021q0
    public AbstractC4564j getAutofillManager() {
        return this.f30511q0;
    }

    @Override // p786o1.InterfaceC21021q0
    public C4566l getAutofillTree() {
        return this.f30495h0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Configuration getConfiguration() {
        return (Configuration) this.f30509o0.getValue();
    }

    public final ViewOnAttachStateChangeListenerC4713a getContentCaptureManager$ui() {
        return this.f30486e0;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC18310e getCoroutineContext() {
        return this.f30446H;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC4289c getDensity() {
        return (InterfaceC4289c) this.f30502k.getValue();
    }

    @Override // p398T0.InterfaceC6234P
    public C6544d getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().mo8573q();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return C6247k.m8550a(viewFindFocus, this);
        }
        return null;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC6254r getFocusOwner() {
        return this.f30520y;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C6544d embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f22021a);
            rect.top = Math.round(embeddedViewFocusRect.f22022b);
            rect.right = Math.round(embeddedViewFocusRect.f22023c);
            rect.bottom = Math.round(embeddedViewFocusRect.f22024d);
            return;
        }
        if (C19981l.m26521c(getFocusOwner().mo8559b(6, null, h.f30535a), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // p786o1.InterfaceC21021q0
    public AbstractC0751f.a getFontFamilyResolver() {
        return (AbstractC0751f.a) this.f30457P0.getValue();
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC0750e.a getFontLoader() {
        return this.f30456O0;
    }

    public final LifecycleRetainedValuesStoreOwner.InterfaceC8822a getFrameEndScheduler$ui() {
        return this.f30485e;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC6963I getGraphicsContext() {
        return this.f30492g0;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC18030a getHapticFeedBack() {
        return this.f30460R0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f30521y0.f68282b.m27779c() || !this.f30494h.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC18225b getInputModeManager() {
        return this.f30461S0;
    }

    public final RunnableC20545t getInsetsListener() {
        return this.f30464U;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.f30443E0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.ViewParent, p786o1.InterfaceC21021q0
    public EnumC4300n getLayoutDirection() {
        return (EnumC4300n) this.f30459Q0.getValue();
    }

    public long getMeasureIteration() {
        C20980S c20980s = this.f30521y0;
        if (!c20980s.f68283c) {
            C20115a.m26656a("measureIteration should be only used during the measure/layout pass");
        }
        return c20980s.f68287g;
    }

    @Override // p786o1.InterfaceC21021q0
    public C20723e getModifierLocalManager() {
        return this.f30463T0;
    }

    @Override // p786o1.InterfaceC21021q0
    public AbstractC20556y0.a getPlacementScope() {
        C20558z0.a aVar = C20558z0.f66678a;
        return new C20548u0(this);
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC19078u getPointerIconService() {
        return this.f30504k1;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final C18355b m32318getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.f30479c;
    }

    @Override // p786o1.InterfaceC21021q0
    public C24854d getRectManager() {
        return this.f30474a0;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC2438f getRetainedValuesStore() {
        return this.f30491g;
    }

    @Override // p786o1.InterfaceC21021q0
    public C20956E getRoot() {
        return this.f30466V;
    }

    public InterfaceC20957E0 getRootForTest() {
        return this.f30477b0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getScrollCaptureInProgress$ui() {
        C23633k c23633k;
        if (Build.VERSION.SDK_INT < 31 || (c23633k = this.f30498i1) == null) {
            return false;
        }
        return ((Boolean) c23633k.f78936a.getValue()).booleanValue();
    }

    @Override // p786o1.InterfaceC21021q0
    public C24243B getSemanticsOwner() {
        return this.f30480c0;
    }

    @Override // p786o1.InterfaceC21021q0
    public C20962H getSharedDrawScope() {
        return this.f30482d;
    }

    @Override // p786o1.InterfaceC21021q0
    public boolean getShowLayoutBounds() {
        return C21426Z.f69557a.m28168a(this);
    }

    @Override // p786o1.InterfaceC21021q0
    public C20949A0 getSnapshotObserver() {
        return this.f30515u0;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC21430a1 getSoftwareKeyboardController() {
        return this.f30455N0;
    }

    @Override // p786o1.InterfaceC21021q0
    public C0954N getTextInputService() {
        return this.f30452L0;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC21442e1 getTextToolbar() {
        return this.f30465U0;
    }

    public final InterfaceC20957E0.a getUncaughtExceptionHandler$ui() {
        return null;
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC21475p1 getViewConfiguration() {
        return this.f30462T;
    }

    public final b getViewTreeOwners() {
        return (b) this.f30448I0.getValue();
    }

    @Override // p786o1.InterfaceC21021q0
    public InterfaceC21481r1 getWindowInfo() {
        return this.f30453M;
    }

    public final C4556b get_autofillManager$ui() {
        return this.f30511q0;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC21019p0 m11478n(InterfaceC21237p interfaceC21237p, AbstractC20995d0.f fVar, C7880e c7880e) {
        Reference referencePoll;
        C0212c c0212c;
        Object obj;
        if (c7880e != null) {
            return new C21375A0(c7880e, null, this, interfaceC21237p, fVar);
        }
        do {
            C4791b c4791b = this.f30470X0;
            referencePoll = ((ReferenceQueue) c4791b.f16025b).poll();
            c0212c = (C0212c) c4791b.f16024a;
            if (referencePoll != null) {
                c0212c.m411s(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) c0212c.m412t(i10 - 1)).get();
        } while (obj == null);
        InterfaceC21019p0 interfaceC21019p0 = (InterfaceC21019p0) obj;
        if (interfaceC21019p0 == null) {
            return new C21375A0(getGraphicsContext().mo8266c(), getGraphicsContext(), this, interfaceC21237p, fVar);
        }
        interfaceC21019p0.mo27791h(interfaceC21237p, fVar);
        return interfaceC21019p0;
    }

    /* JADX INFO: renamed from: o */
    public final void m11479o(C20956E c20956e, boolean z10) {
        this.f30521y0.m27677f(c20956e, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC2438f interfaceC2438f;
        AbstractC9187u lifecycle;
        super.onAttachedToWindow();
        this.f30464U.onViewAttachedToWindow(this);
        if (f30437o1 == null) {
            RunnableC21461l runnableC21461l = new RunnableC21461l();
            f30437o1 = runnableC21461l;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (f30434l1 == null) {
                    f30434l1 = Class.forName("android.os.SystemProperties");
                }
                if (f30435m1 == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class<?> cls = f30434l1;
                    f30435m1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                }
                Method method = f30435m1;
                if (method != null) {
                    method.invoke(null, runnableC21461l);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        C1181H<ViewTreeObserverOnGlobalLayoutListenerC8824a> c1181h = f30436n1;
        synchronized (c1181h) {
            c1181h.m2024g(this);
            Unit unit = Unit.f64582a;
        }
        this.f30453M.f69496c.setValue(Boolean.valueOf(hasWindowFocus()));
        C21396J0 c21396j0 = this.f30453M;
        j jVar = new j();
        if (c21396j0.f69495b == null) {
            c21396j0.f69494a = jVar;
        }
        C25512C0 c25512c0 = this.f30453M.f69495b;
        if (c25512c0 != null) {
            c25512c0.setValue(C21424Y.m28163a(this));
        }
        m11481r(getRoot());
        m11454q(getRoot());
        getSnapshotObserver().f68113a.m5564d();
        C4555a c4555a = this.f30510p0;
        if (c4555a != null) {
            C4563i c4563i = C4563i.f15455a;
            c4563i.getClass();
            c4555a.f15436c.registerCallback(c4563i);
        }
        InterfaceC9131C interfaceC9131CM4704b = C2859a.m4704b(this);
        InterfaceC19679e interfaceC19679eM9761d = C7296K.m9761d(this);
        InterfaceC9169g0 interfaceC9169g0M1393d = C0767v.m1393d(this);
        LifecycleRetainedValuesStoreOwner.InterfaceC8822a interfaceC8822a = this.f30485e;
        if (interfaceC9131CM4704b == null || interfaceC9169g0M1393d == null || interfaceC8822a == null) {
            interfaceC2438f = null;
        } else {
            C9167f0 store = interfaceC9169g0M1393d.getViewModelStore();
            C9165e0.d dVar = new C9165e0.d();
            AbstractC23015a.a extras = AbstractC23015a.a.f76903b;
            C19981l.m26525g(store, "store");
            C19981l.m26525g(extras, "extras");
            C23411d c23411d = new C23411d(store, dVar, extras);
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(LifecycleRetainedValuesStoreOwner.class);
            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            LifecycleRetainedValuesStoreOwner lifecycleRetainedValuesStoreOwner = (LifecycleRetainedValuesStoreOwner) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
            Object parent = getParent();
            C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.View");
            LifecycleRetainedValuesStoreOwner.C8823b orCreateRetainedValuesStoreEntry = lifecycleRetainedValuesStoreOwner.getOrCreateRetainedValuesStoreEntry(((View) parent).getId());
            this.f30488f = orCreateRetainedValuesStoreEntry;
            interfaceC2438f = orCreateRetainedValuesStoreEntry.f30431b;
        }
        if (interfaceC2438f == null) {
            interfaceC2438f = C2433a.f7924a;
        }
        this.f30491g = interfaceC2438f;
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC9131CM4704b != null && interfaceC19679eM9761d != null && (interfaceC9131CM4704b != viewTreeOwners.f30528a || interfaceC19679eM9761d != viewTreeOwners.f30529b || interfaceC9169g0M1393d != viewTreeOwners.f30530c))) {
            if (interfaceC9131CM4704b == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (interfaceC19679eM9761d == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f30528a.getLifecycle()) != null) {
                lifecycle.mo12772d(this);
            }
            interfaceC9131CM4704b.getLifecycle().mo12769a(this);
            b bVar = new b(interfaceC9131CM4704b, interfaceC19679eM9761d, interfaceC9169g0M1393d);
            set_viewTreeOwners(bVar);
            InterfaceC21233l<? super b, Unit> interfaceC21233l = this.f30449J0;
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(bVar);
            }
            this.f30449J0 = null;
        }
        C18226c c18226c = this.f30461S0;
        int i10 = isInTouchMode() ? 1 : 2;
        c18226c.getClass();
        c18226c.f58592a.setValue(new C18224a(i10));
        b viewTreeOwners2 = getViewTreeOwners();
        AbstractC9187u lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f30528a.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw C2497f.m3983a("No lifecycle owner exists");
        }
        lifecycle2.mo12769a(this);
        lifecycle2.mo12769a(this.f30486e0);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            C21377B.f69459a.m28142b(this);
        }
        C4556b c4556b = this.f30511q0;
        if (c4556b != null) {
            getFocusOwner().mo8577u().m2024g(c4556b);
            getSemanticsOwner().f81871d.m2024g(c4556b);
        }
        getFocusOwner().mo8577u().m2024g(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C4283l<C21407P> c4283l = this.f30454M0.get();
        C21407P c21407p = c4283l != null ? c4283l.f14564b : null;
        if (c21407p == null) {
            return this.f30450K0.f3084d;
        }
        C4283l<C21388F0> c4283l2 = c21407p.f69516d.get();
        C21388F0 c21388f0 = c4283l2 != null ? c4283l2.f14564b : null;
        return c21388f0 != null && (c21388f0.f69480e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m11471P(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i10;
        int i11 = 1;
        C4283l<C21407P> c4283l = this.f30454M0.get();
        C21407P c21407p = c4283l != null ? c4283l.f14564b : null;
        if (c21407p == null) {
            C0956P c0956p = this.f30450K0;
            if (c0956p.f3084d) {
                C0982q c0982q = c0956p.f3088h;
                C0952L c0952l = c0956p.f3087g;
                int i12 = c0982q.f3157e;
                boolean z10 = c0982q.f3153a;
                if (i12 == 1) {
                    i10 = z10 ? 6 : 0;
                } else if (i12 == 0) {
                    i10 = 1;
                } else if (i12 == 2) {
                    i10 = 2;
                } else if (i12 == 6) {
                    i10 = 5;
                } else if (i12 == 5) {
                    i10 = 7;
                } else if (i12 == 3) {
                    i10 = 3;
                } else if (i12 == 4) {
                    i10 = 4;
                } else {
                    if (i12 != 7) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                }
                editorInfo.imeOptions = i10;
                int i13 = c0982q.f3156d;
                if (i13 == 1) {
                    editorInfo.inputType = 1;
                } else if (i13 == 2) {
                    editorInfo.inputType = 1;
                    editorInfo.imeOptions = Integer.MIN_VALUE | i10;
                } else if (i13 == 3) {
                    editorInfo.inputType = 2;
                } else if (i13 == 4) {
                    editorInfo.inputType = 3;
                } else if (i13 == 5) {
                    editorInfo.inputType = 17;
                } else if (i13 == 6) {
                    editorInfo.inputType = 33;
                } else if (i13 == 7) {
                    editorInfo.inputType = 129;
                } else if (i13 == 8) {
                    editorInfo.inputType = 18;
                } else {
                    if (i13 != 9) {
                        throw new IllegalStateException("Invalid Keyboard Type");
                    }
                    editorInfo.inputType = 8194;
                }
                if (!z10) {
                    int i14 = editorInfo.inputType;
                    if ((i14 & 1) == 1) {
                        editorInfo.inputType = i14 | 131072;
                        if (i12 == 1) {
                            editorInfo.imeOptions |= C16311C.BUFFER_FLAG_ENCRYPTED;
                        }
                    }
                }
                int i15 = editorInfo.inputType;
                if ((i15 & 1) == 1) {
                    int i16 = c0982q.f3154b;
                    if (i16 == 1) {
                        editorInfo.inputType = i15 | 4096;
                    } else if (i16 == 2) {
                        editorInfo.inputType = i15 | C16311C.ROLE_FLAG_EASY_TO_READ;
                    } else if (i16 == 3) {
                        editorInfo.inputType = i15 | C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    if (c0982q.f3155c) {
                        editorInfo.inputType |= 32768;
                    }
                }
                long j10 = c0952l.f3075b;
                int i17 = C25664W.f88246c;
                editorInfo.initialSelStart = (int) (j10 >> 32);
                editorInfo.initialSelEnd = (int) (j10 & 4294967295L);
                editorInfo.setInitialSurroundingSubText(c0952l.f3074a.f88265b, 0);
                editorInfo.imeOptions |= 33554432;
                if (C8975c.m12122d()) {
                    C8975c.m12121a().m12129i(editorInfo);
                }
                InputConnectionC0946F inputConnectionC0946F = new InputConnectionC0946F(c0956p.f3087g, new C0958S(c0956p), c0956p.f3088h.f3155c);
                c0956p.f3089i.add(new WeakReference(inputConnectionC0946F));
                return inputConnectionC0946F;
            }
        } else {
            C4283l<C21388F0> c4283l2 = c21407p.f69516d.get();
            C21388F0 c21388f0 = c4283l2 != null ? c4283l2.f14564b : null;
            if (c21388f0 != null) {
                synchronized (c21388f0.f69478c) {
                    if (c21388f0.f69480e) {
                        return null;
                    }
                    InputConnection inputConnectionMo26537a = c21388f0.f69476a.mo26537a(editorInfo);
                    C5671u c5671u = new C5671u(c21388f0, i11);
                    InputConnection c0941a = Build.VERSION.SDK_INT >= 34 ? new C0941A(inputConnectionMo26537a, c5671u) : new C0989x(inputConnectionMo26537a, c5671u);
                    c21388f0.f69479d.m403e(new C20977O0(c0941a));
                    return c0941a;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C24284y c24284y;
        String strM7008b;
        ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = this.f30486e0;
        viewOnAttachStateChangeListenerC4713a.getClass();
        for (long j10 : jArr) {
            C24242A c24242aM2118b = viewOnAttachStateChangeListenerC4713a.m6991d().m2118b((int) j10);
            if (c24242aM2118b != null && (c24284y = c24242aM2118b.f81866a) != null) {
                C2720i3.m4380a();
                ViewTranslationRequest.Builder builderM4950b = C3161I.m4950b(viewOnAttachStateChangeListenerC4713a.f15780a.getAutofillId(), c24284y.f82019g);
                List list = (List) C24277r.m30491a(c24284y.f82016d, C24245D.f81874B);
                if (list != null && (strM7008b = C4719a.m7008b(list, "\n", null, 62)) != null) {
                    builderM4950b.setValue("android:text", TranslationRequestValue.forText(new C25672c(strM7008b)));
                    consumer.accept(builderM4950b.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f30464U.onViewDetachedFromWindow(this);
        if (this.f30518x) {
            View view = this.f30505l;
            if (view == null) {
                C19981l.m26531m("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        C1181H<ViewTreeObserverOnGlobalLayoutListenerC8824a> c1181h = f30436n1;
        synchronized (c1181h) {
            c1181h.m2028k(this);
            Unit unit = Unit.f64582a;
        }
        C3587t c3587t = getSnapshotObserver().f68113a;
        C2756o3 c2756o3 = c3587t.f12071h;
        if (c2756o3 != null) {
            c2756o3.dispose();
        }
        c3587t.m5561a();
        C21396J0 c21396j0 = this.f30453M;
        if (c21396j0.f69495b == null) {
            c21396j0.f69494a = null;
        }
        b viewTreeOwners = getViewTreeOwners();
        AbstractC9187u lifecycle = viewTreeOwners != null ? viewTreeOwners.f30528a.getLifecycle() : null;
        if (lifecycle == null) {
            throw C2497f.m3983a("No lifecycle owner exists");
        }
        lifecycle.mo12772d(this.f30486e0);
        lifecycle.mo12772d(this);
        C4555a c4555a = this.f30510p0;
        if (c4555a != null) {
            C4563i c4563i = C4563i.f15455a;
            c4563i.getClass();
            c4555a.f15436c.unregisterCallback(c4563i);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        LifecycleRetainedValuesStoreOwner.C8823b c8823b = this.f30488f;
        if (c8823b != null) {
            c8823b.f30432c = false;
        }
        this.f30488f = null;
        if (Build.VERSION.SDK_INT >= 31) {
            C21377B.f69459a.m28141a(this);
        }
        C4556b c4556b = this.f30511q0;
        if (c4556b != null) {
            getSemanticsOwner().f81871d.m2028k(c4556b);
            getFocusOwner().mo8577u().m2028k(c4556b);
        }
        C24854d rectManager = getRectManager();
        RunnableC1687o runnableC1687o = rectManager.f84604g;
        if (runnableC1687o != null) {
            C4273b.f14519a.removeCallbacks(runnableC1687o);
            rectManager.f84604g = null;
        }
        getFocusOwner().mo8577u().m2028k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10 || hasFocus()) {
            return;
        }
        getFocusOwner().mo8576t();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f30443E0 = 0L;
        m11472Q();
        int i10 = Build.VERSION.SDK_INT;
        if (32 > i10 || i10 >= 34) {
            return;
        }
        m11471P(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f30443E0 = 0L;
        this.f30521y0.m27679j(this.f30490f1);
        this.f30517w0 = null;
        m11472Q();
        if (this.f30516v0 != null) {
            getAndroidViewsHandler$ui().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        C20980S c20980s = this.f30521y0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m11481r(getRoot());
            }
            long jM11453l = m11453l(i10);
            long jM11453l2 = m11453l(i11);
            long jM6457a = C4287a.a.m6457a((int) (jM11453l >>> 32), (int) (jM11453l & 4294967295L), (int) (jM11453l2 >>> 32), (int) (4294967295L & jM11453l2));
            C4287a c4287a = this.f30517w0;
            if (c4287a == null) {
                this.f30517w0 = new C4287a(jM6457a);
                this.f30519x0 = false;
            } else if (!C4287a.m6447b(c4287a.f14574a, jM6457a)) {
                this.f30519x0 = true;
            }
            c20980s.m27686q(jM6457a);
            c20980s.m27681l();
            setMeasuredDimension(getRoot().f68165j0.f68214p.f66670a, getRoot().f68165j0.f68214p.f66671b);
            if (this.f30516v0 != null) {
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f68165j0.f68214p.f66670a, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(getRoot().f68165j0.f68214p.f66671b, C16311C.BUFFER_FLAG_ENCRYPTED));
            }
            Unit unit = Unit.f64582a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        if (viewStructure != null) {
            C4556b c4556b = this.f30511q0;
            if (c4556b != null) {
                C20956E c20956e = c4556b.f15439b.f81868a;
                AutofillId autofillId = c4556b.f15444g;
                String str = c4556b.f15442e;
                C24854d c24854d = c4556b.f15441d;
                C4572r.m6881a(viewStructure, c20956e, autofillId, str, c24854d);
                Object[] objArr = C1190Q.f3539a;
                C1181H c1181h = new C1181H(2);
                c1181h.m2024g(c20956e);
                c1181h.m2024g(viewStructure);
                while (c1181h.m2064e()) {
                    Object objM2029l = c1181h.m2029l(c1181h.f3537b - 1);
                    C19981l.m26523e(objM2029l, "null cannot be cast to non-null type android.view.ViewStructure");
                    ViewStructure viewStructure2 = (ViewStructure) objM2029l;
                    Object objM2029l2 = c1181h.m2029l(c1181h.f3537b - 1);
                    C19981l.m26523e(objM2029l2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
                    List<InterfaceC24278s> listMo27606w = ((InterfaceC24278s) objM2029l2).mo27606w();
                    int size = listMo27606w.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        InterfaceC24278s interfaceC24278s = listMo27606w.get(i11);
                        if (!interfaceC24278s.mo27016k() && interfaceC24278s.mo27013b() && interfaceC24278s.mo27015h()) {
                            C24276q c24276qMo27604u = interfaceC24278s.mo27604u();
                            if (c24276qMo27604u != null) {
                                C24252K<C24260a<InterfaceC21233l<C25672c, Boolean>>> c24252k = C24275p.f81984g;
                                C1184K<C24252K<?>, Object> c1184k = c24276qMo27604u.f82005a;
                                if (c1184k.m2069a(c24252k) || c1184k.m2069a(C24275p.f81985h) || c1184k.m2069a(C24245D.f81905q) || c1184k.m2069a(C24245D.f81906r)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    C4572r.m6881a(viewStructureNewChild, interfaceC24278s, autofillId, str, c24854d);
                                    c1181h.m2024g(interfaceC24278s);
                                    c1181h.m2024g(viewStructureNewChild);
                                } else {
                                    c1181h.m2024g(interfaceC24278s);
                                    c1181h.m2024g(viewStructure2);
                                }
                            } else {
                                c1181h.m2024g(interfaceC24278s);
                                c1181h.m2024g(viewStructure2);
                            }
                        }
                    }
                }
            }
            C4555a c4555a = this.f30510p0;
            if (c4555a != null) {
                C4566l c4566l = c4555a.f15435b;
                if (c4566l.f15456a.isEmpty()) {
                    return;
                }
                LinkedHashMap linkedHashMap = c4566l.f15456a;
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    C4565k c4565k = (C4565k) entry.getValue();
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId(c4555a.f15437d, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, c4555a.f15434a.getContext().getPackageName(), null, null);
                    viewStructureNewChild2.setAutofillType(1);
                    c4565k.getClass();
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        InterfaceC19077t interfaceC19077tMo11488a;
        int toolType = motionEvent.getToolType(i10);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (interfaceC19077tMo11488a = getPointerIconService().mo11488a()) == null)) {
            return super.onResolvePointerIcon(motionEvent, i10);
        }
        Context context = getContext();
        if (interfaceC19077tMo11488a instanceof C19058a) {
            return null;
        }
        return interfaceC19077tMo11488a instanceof C19059b ? PointerIcon.getSystemIcon(context, ((C19059b) interfaceC19077tMo11488a).f61039b) : PointerIcon.getSystemIcon(context, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onResume(InterfaceC9131C interfaceC9131C) {
        InterfaceC25580f interfaceC25580fMo11447a;
        LifecycleRetainedValuesStoreOwner.C8823b c8823b = this.f30488f;
        if (c8823b != null) {
            LifecycleRetainedValuesStoreOwner.InterfaceC8822a interfaceC8822a = this.f30485e;
            C19981l.m26522d(interfaceC8822a);
            C0711q0 c0711q0 = c8823b.f30430a;
            C2436d c2436d = (C2436d) c0711q0.f2389a;
            if (!c2436d.f7927a || c2436d.f7929c) {
                return;
            }
            try {
                interfaceC25580fMo11447a = interfaceC8822a.mo11447a(new C8826c(c8823b));
            } catch (CancellationException unused) {
                C2436d c2436d2 = (C2436d) c0711q0.f2389a;
                if (!c2436d2.f7928b) {
                    if (c2436d2.f7929c) {
                        C3068a.m4888a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    c2436d2.m3837a();
                    c2436d2.f7929c = true;
                }
                interfaceC25580fMo11447a = null;
            }
            InterfaceC25580f interfaceC25580f = c8823b.f30433d;
            if (interfaceC25580f != null) {
                interfaceC25580f.cancel();
            }
            c8823b.f30433d = interfaceC25580fMo11447a;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        EnumC4300n enumC4300n;
        if (this.f30476b) {
            int[] iArr = C6247k.f20980a;
            if (i10 != 0) {
                enumC4300n = i10 != 1 ? null : EnumC4300n.Rtl;
            } else {
                enumC4300n = EnumC4300n.Ltr;
            }
            if (enumC4300n == null) {
                enumC4300n = EnumC4300n.Ltr;
            }
            setLayoutDirection(enumC4300n);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer<ScrollCaptureTarget> consumer) {
        C23633k c23633k;
        if (Build.VERSION.SDK_INT < 31 || (c23633k = this.f30498i1) == null) {
            return;
        }
        C24243B semanticsOwner = getSemanticsOwner();
        InterfaceC18310e coroutineContext = getCoroutineContext();
        C0212c c0212c = new C0212c(0, new C23634l[16]);
        C19941b.m26412e(semanticsOwner.m30456a(), 0, new C23630h(1, c0212c, C0212c.class, "add", "add(Ljava/lang/Object;)Z", 8));
        C20236f0.m26718I(c0212c.f732a, C13017o.m16731f(C23631i.f78934a, C23632j.f78935a), 0, c0212c.f734c);
        int i10 = c0212c.f734c;
        C23634l c23634l = (C23634l) (i10 == 0 ? null : c0212c.f732a[i10 - 1]);
        if (c23634l == null) {
            return;
        }
        C6877d c6877dM6142a = C4054H.m6142a(coroutineContext);
        C24284y c24284y = c23634l.f78937a;
        C4297k c4297k = c23634l.f78939c;
        ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a = new ScrollCaptureCallbackC23623a(c24284y, c4297k, c6877dM6142a, c23633k, this);
        AbstractC20995d0 abstractC20995d0 = c23634l.f78940d;
        C6544d c6544dMo26996N = C1710a.m2899m(abstractC20995d0).mo26996N(abstractC20995d0, true);
        long jM6488c = c4297k.m6488c();
        ScrollCaptureTarget scrollCaptureTargetM4009a = C2510l0.m4009a(this, C13019q.m16768p(C0514b.m953l(c6544dMo26996N)), new Point((int) (jM6488c >> 32), (int) (jM6488c & 4294967295L)), scrollCaptureCallbackC23623a);
        scrollCaptureTargetM4009a.setScrollBounds(C13019q.m16768p(c4297k));
        consumer.accept(scrollCaptureTargetM4009a);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m11472Q();
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onStop(InterfaceC9131C interfaceC9131C) {
        LifecycleRetainedValuesStoreOwner.C8823b c8823b = this.f30488f;
        if (c8823b != null) {
            C2436d c2436d = (C2436d) c8823b.f30430a.f2389a;
            if (c2436d.f7927a && !c2436d.f7929c) {
                InterfaceC25580f interfaceC25580f = c8823b.f30433d;
                if (interfaceC25580f != null) {
                    interfaceC25580f.cancel();
                }
                c8823b.f30433d = null;
                return;
            }
            if (c2436d.f7928b) {
                return;
            }
            if (!c2436d.f7929c) {
                C3068a.m4888a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!c2436d.f7930d.m2073e()) {
                C3068a.m4888a("Attempted to start retaining exited values with pending exited values");
            }
            c2436d.f7929c = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z10) {
        int i10 = z10 ? 1 : 2;
        C18226c c18226c = this.f30461S0;
        c18226c.getClass();
        c18226c.f58592a.setValue(new C18224a(i10));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray<ViewTranslationResponse> longSparseArray) {
        ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = this.f30486e0;
        viewOnAttachStateChangeListenerC4713a.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (C19981l.m26521c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            ViewOnAttachStateChangeListenerC4713a.b.m6998a(viewOnAttachStateChangeListenerC4713a, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC4713a.f15780a.post(new RunnableC2791u2(viewOnAttachStateChangeListenerC4713a, 1, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        this.f30453M.f69496c.setValue(Boolean.valueOf(z10));
        this.f30496h1 = true;
        super.onWindowFocusChanged(z10);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX INFO: renamed from: p */
    public final int m11480p(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a;
        removeCallbacks(this.f30478b1);
        try {
            m11463H(motionEvent);
            this.f30444F0 = true;
            m11485x(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.f30467V0;
                boolean z10 = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                C19040B c19040b = this.f30508n0;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!c19040b.f60985e) {
                                c19040b.f60983c.f61108a.m2124a();
                                c19040b.f60982b.m25277c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z10) {
                            motionEvent2 = motionEvent3;
                        } else {
                            m11470O(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z11 = motionEvent.getToolType(0) == 3;
                if (z10 || !z11 || actionMasked2 == 3 || actionMasked2 == 9 || !m11482t(motionEvent)) {
                    viewTreeObserverOnGlobalLayoutListenerC8824a = this;
                } else {
                    viewTreeObserverOnGlobalLayoutListenerC8824a = this;
                    viewTreeObserverOnGlobalLayoutListenerC8824a.m11470O(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C19069l c19069l = viewTreeObserverOnGlobalLayoutListenerC8824a.f30507m0;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c19069l.f61064c.delete(pointerId);
                            c19069l.f61063b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
                        float x10 = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
                        boolean z12 = (x10 == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0;
                        boolean z13 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z12 || z13) {
                            if (pointerId >= 0) {
                                c19069l.f61064c.delete(pointerId);
                                c19069l.f61063b.delete(pointerId);
                            }
                            C19063f c19063f = c19040b.f60982b;
                            if (c19063f.f61047d) {
                                c19063f.f61047d = true;
                            } else {
                                c19063f.f61050g.f61078a.m408o();
                            }
                        }
                    }
                }
                viewTreeObserverOnGlobalLayoutListenerC8824a.f30467V0 = MotionEvent.obtainNoHistory(motionEvent);
                int iM11469N = m11469N(motionEvent);
                Trace.endSection();
                viewTreeObserverOnGlobalLayoutListenerC8824a.f30444F0 = false;
                return iM11469N;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            this.f30444F0 = false;
            throw th4;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11481r(C20956E c20956e) {
        this.f30521y0.m27685p(c20956e, false);
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            m11481r(c20956eArr[i11]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (!isFocused()) {
            C6243g c6243gM8553d = C6247k.m8553d(i10);
            int i11 = c6243gM8553d != null ? c6243gM8553d.f20979a : 7;
            Boolean boolMo8559b = getFocusOwner().mo8559b(i11, rect != null ? C13019q.m16770r(rect) : null, new C21470o(i11));
            Boolean bool = Boolean.TRUE;
            if (!C19981l.m26521c(boolMo8559b, bool) && !C19981l.m26521c(getFocusOwner().mo8559b(i11, null, new C21473p(i11)), bool)) {
                if (!hasFocus()) {
                    return false;
                }
                if (i11 == 1 || i11 == 2) {
                    return getFocusOwner().mo8572p(i11);
                }
                return false;
            }
        }
        return true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j10) {
        this.f30483d0.f30568h = j10;
    }

    public final void setConfiguration(Configuration configuration) {
        this.f30509o0.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a) {
        this.f30486e0 = viewOnAttachStateChangeListenerC4713a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public void setCoroutineContext(InterfaceC18310e interfaceC18310e) {
        this.f30446H = interfaceC18310e;
        ?? r10 = getRoot().f68163i0.f68354f;
        if (r10 instanceof InterfaceC19053O) {
            ((InterfaceC19053O) r10).mo25266M0();
        }
        if (!r10.f14549a.f14548H) {
            C20115a.m26657b("visitSubtreeIf called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = r10.f14549a;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 == null) {
            C21008k.m27764a(c0212c, cVar);
        } else {
            c0212c.m403e(cVar2);
        }
        while (true) {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                return;
            }
            InterfaceC4280i.c cVar3 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
            if ((cVar3.f14552d & 16) != 0) {
                for (InterfaceC4280i.c cVar4 = cVar3; cVar4 != null && cVar4.f14548H; cVar4 = cVar4.f14554f) {
                    if ((cVar4.f14551c & 16) != 0) {
                        ?? M27765b = cVar4;
                        ?? c0212c2 = 0;
                        while (M27765b != 0) {
                            if (M27765b instanceof InterfaceC20955D0) {
                                InterfaceC20955D0 interfaceC20955D0 = (InterfaceC20955D0) M27765b;
                                if (interfaceC20955D0 instanceof InterfaceC19053O) {
                                    ((InterfaceC19053O) interfaceC20955D0).mo25266M0();
                                }
                            } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                                InterfaceC4280i.c cVar5 = ((AbstractC21012m) M27765b).f68456M;
                                int i11 = 0;
                                M27765b = M27765b;
                                c0212c2 = c0212c2;
                                while (cVar5 != null) {
                                    if ((cVar5.f14551c & 16) != 0) {
                                        i11++;
                                        c0212c2 = c0212c2;
                                        if (i11 == 1) {
                                            M27765b = cVar5;
                                        } else {
                                            if (c0212c2 == 0) {
                                                c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (M27765b != 0) {
                                                c0212c2.m403e(M27765b);
                                                M27765b = 0;
                                            }
                                            c0212c2.m403e(cVar5);
                                        }
                                    }
                                    cVar5 = cVar5.f14554f;
                                    M27765b = M27765b;
                                    c0212c2 = c0212c2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c2);
                        }
                    }
                }
            }
            C21008k.m27764a(c0212c, cVar3);
        }
    }

    public final void setFrameEndScheduler$ui(LifecycleRetainedValuesStoreOwner.InterfaceC8822a interfaceC8822a) {
        this.f30485e = interfaceC8822a;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j10) {
        this.f30443E0 = j10;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC21233l<? super b, Unit> interfaceC21233l) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC21233l.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f30449J0 = interfaceC21233l;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m32319setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(C18355b c18355b) {
        this.f30479c = c18355b;
    }

    public void setUncaughtExceptionHandler(InterfaceC20957E0.a aVar) {
        this.f30521y0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11482t(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return 0.0f <= x10 && x10 <= ((float) getWidth()) && 0.0f <= y10 && y10 <= ((float) getHeight());
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11483v(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f30467V0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public final long m11484w(long j10) {
        m11462G();
        long jM9364b = C6973T.m9364b(j10, this.f30441C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f30445G0 >> 32)) + Float.intBitsToFloat((int) (jM9364b >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f30445G0 & 4294967295L)) + Float.intBitsToFloat((int) (jM9364b & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: x */
    public final void m11485x(boolean z10) {
        l lVar;
        C20980S c20980s = this.f30521y0;
        if (c20980s.f68282b.m27779c() || ((C0212c) c20980s.f68285e.f23345a).f734c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z10) {
                try {
                    lVar = this.f30490f1;
                } finally {
                    Trace.endSection();
                }
            } else {
                lVar = null;
            }
            if (c20980s.m27679j(lVar)) {
                requestLayout();
            }
            c20980s.m27674a(false);
            if (this.f30506l0) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f30506l0 = false;
            }
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m11486y(C20956E c20956e, long j10) {
        C20980S c20980s = this.f30521y0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c20980s.m27680k(c20956e, j10);
            if (!c20980s.f68282b.m27779c()) {
                c20980s.m27674a(false);
                if (this.f30506l0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f30506l0 = false;
                }
            }
            getRectManager().m30903a();
            Unit unit = Unit.f64582a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m11487z(int i10) {
        if (i10 == 7 || i10 == 8) {
            return false;
        }
        Integer numM8552c = C6247k.m8552c(i10);
        if (numM8552c == null) {
            throw C2497f.m3983a("Invalid focus direction");
        }
        int iIntValue = numM8552c.intValue();
        C6228J c6228jMo8562f = getFocusOwner().mo8562f();
        if (c6228jMo8562f == null) {
            throw new IllegalStateException("findNextViewInEmbeddedView called when owner does not have anything focused.");
        }
        Integer numM8552c2 = C6247k.m8552c(i10);
        if (numM8552c2 == null) {
            throw C2497f.m3983a("Invalid focus direction");
        }
        int iIntValue2 = numM8552c2.intValue();
        C4940s c4940s = C21008k.m27770g(c6228jMo8562f).f68138M;
        View interopView = c4940s != null ? c4940s.getInteropView() : null;
        View viewFindFocus = findFocus();
        FocusFinder focusFinder = FocusFinder.getInstance();
        View rootView = getRootView();
        C19981l.m26523e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
        if (viewFindNextFocus == null || interopView == null || !C21385E.m28148a(interopView, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (viewFindNextFocus != null) {
            return C6247k.m8551b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        C19981l.m26522d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // p786o1.InterfaceC21021q0
    public C21449h getAccessibilityManager() {
        return this.f30489f0;
    }

    @Override // p786o1.InterfaceC21021q0
    public C21452i getClipboard() {
        return this.f30514t0;
    }

    @Override // p786o1.InterfaceC21021q0
    public C21455j getClipboardManager() {
        return this.f30513s0;
    }

    @Override // p786o1.InterfaceC21021q0
    public ViewOnDragListenerC4910b getDragAndDropManager() {
        return this.f30451L;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public C1175B<C20956E> m32320getLayoutNodes() {
        return this.f30468W;
    }

    @Override // p786o1.InterfaceC21021q0
    public ViewTreeObserverOnGlobalLayoutListenerC8824a getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i10;
        layoutParamsGenerateDefaultLayoutParams.height = i11;
        Unit unit = Unit.f64582a;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @InterfaceC8527d
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m32317getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @InterfaceC8527d
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends InterfaceC4280i.c implements InterfaceC23245a, InterfaceC20961G0, InterfaceC19639a, InterfaceC18626f, InterfaceC20950B, InterfaceC20971L0 {

        /* JADX INFO: renamed from: L */
        public final c f30523L = new c();

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26087a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC20556y0 f30525a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26087a(AbstractC20556y0 abstractC20556y0) {
                super(1);
                this.f30525a = abstractC20556y0;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(AbstractC20556y0.a aVar) {
                aVar.m27094h(this.f30525a, 0, 0, 0.0f);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6243g f30526a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C6243g c6243g) {
                super(1);
                this.f30526a = c6243g;
            }

            @Override // p803oi.InterfaceC21233l
            public final Boolean invoke(C6228J c6228j) {
                return Boolean.valueOf(c6228j.mo8508v(this.f30526a.f20979a));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC19983n implements InterfaceC21233l<InterfaceC20473H0, Unit> {
            public c() {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(InterfaceC20473H0 interfaceC20473H0) {
                InterfaceC20473H0 interfaceC20473H1 = interfaceC20473H0;
                a aVar = a.this;
                if (ViewTreeObserverOnGlobalLayoutListenerC8824a.this.getInsetsListener().f66657f.mo31950p() > 0) {
                    C1175B c1175b = C20502W0.f66586a;
                    long jMo26997a = interfaceC20473H1.mo27019e1().mo26997a();
                    ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
                    C1184K c1184k = viewTreeObserverOnGlobalLayoutListenerC8824a.getInsetsListener().f66656e;
                    int i10 = (int) (jMo26997a >> 32);
                    int i11 = (int) (jMo26997a & 4294967295L);
                    for (InterfaceC20498U0 interfaceC20498U0 : C20502W0.f66587b) {
                        V vM2072d = c1184k.m2072d(interfaceC20498U0);
                        C19981l.m26522d(vM2072d);
                        C20504X0 c20504x0 = (C20504X0) vM2072d;
                        C20502W0.m27054a(interfaceC20473H1, interfaceC20498U0.mo27051b(), c20504x0.f66596h, i10, i11);
                        if (((Boolean) c20504x0.f66590b.getValue()).booleanValue()) {
                            C20502W0.m27054a(interfaceC20473H1, c20504x0.f66594f, c20504x0.f66598j, i10, i11);
                            C20502W0.m27054a(interfaceC20473H1, c20504x0.f66595g, c20504x0.f66599k, i10, i11);
                        }
                        C20502W0.m27054a(interfaceC20473H1, interfaceC20498U0.mo27052c(), c20504x0.f66597i, i10, i11);
                    }
                    C1181H<InterfaceC25623t0<Rect>> c1181h = viewTreeObserverOnGlobalLayoutListenerC8824a.getInsetsListener().f66658g;
                    if (c1181h.m2064e()) {
                        C3584q<InterfaceC20459A0> c3584q = viewTreeObserverOnGlobalLayoutListenerC8824a.getInsetsListener().f66659h;
                        Object[] objArr = c1181h.f3536a;
                        int i12 = c1181h.f3537b;
                        for (int i13 = 0; i13 < i12; i13++) {
                            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objArr[i13];
                            InterfaceC20459A0 interfaceC20459A0 = c3584q.get(i13);
                            Rect rect = (Rect) interfaceC25623t0.getValue();
                            interfaceC20473H1.mo27018C0(interfaceC20459A0.mo27005a(), rect.left);
                            interfaceC20473H1.mo27018C0(interfaceC20459A0.mo27006b(), rect.top);
                            interfaceC20473H1.mo27018C0(interfaceC20459A0.mo27008d(), rect.right);
                            interfaceC20473H1.mo27018C0(interfaceC20459A0.mo27007c(), rect.bottom);
                        }
                    }
                }
                return Unit.f64582a;
            }
        }

        public a() {
        }

        @Override // p649g1.InterfaceC18626f
        /* JADX INFO: renamed from: O0 */
        public final boolean mo4826O0(KeyEvent keyEvent) {
            return false;
        }

        @Override // p874t1.InterfaceC23245a
        /* JADX INFO: renamed from: Y1 */
        public final Object mo10319Y1(AbstractC20995d0 abstractC20995d0, C23246b c23246b, AbstractC18775c abstractC18775c) {
            long jMo26995I = abstractC20995d0.mo26995I(0L);
            C6544d c6544d = (C6544d) c23246b.invoke();
            C6544d c6544dM8829k = c6544d != null ? c6544d.m8829k(jMo26995I) : null;
            if (c6544dM8829k != null) {
                ViewTreeObserverOnGlobalLayoutListenerC8824a.this.requestRectangleOnScreen(new Rect((int) c6544dM8829k.f22021a, (int) c6544dM8829k.f22022b, (int) c6544dM8829k.f22023c, (int) c6544dM8829k.f22024d), false);
            }
            return Unit.f64582a;
        }

        @Override // p649g1.InterfaceC18626f
        /* JADX INFO: renamed from: g1 */
        public final boolean mo4829g1(KeyEvent keyEvent) {
            C6243g c6243g;
            int[] iArr = C6247k.f20980a;
            long jM24754i = C18623c.m24754i(keyEvent);
            boolean z10 = true;
            if (C18621a.m24746a(jM24754i, C18621a.f60013b)) {
                c6243g = new C6243g(2);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60014c)) {
                c6243g = new C6243g(1);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60027p)) {
                c6243g = new C6243g(keyEvent.isShiftPressed() ? 2 : 1);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60018g)) {
                c6243g = new C6243g(4);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60017f)) {
                c6243g = new C6243g(3);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60015d) || C18621a.m24746a(jM24754i, C18621a.f60008C)) {
                c6243g = new C6243g(5);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60016e) || C18621a.m24746a(jM24754i, C18621a.f60009D)) {
                c6243g = new C6243g(6);
            } else if (C18621a.m24746a(jM24754i, C18621a.f60019h) || C18621a.m24746a(jM24754i, C18621a.f60029r) || C18621a.m24746a(jM24754i, C18621a.f60010E)) {
                c6243g = new C6243g(7);
            } else {
                c6243g = (C18621a.m24746a(jM24754i, C18621a.f60012a) || C18621a.m24746a(jM24754i, C18621a.f60032u)) ? new C6243g(8) : null;
            }
            if (c6243g != null && C18623c.m24755j(keyEvent) == 2) {
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = ViewTreeObserverOnGlobalLayoutListenerC8824a.this;
                C6228J c6228jMo8562f = viewTreeObserverOnGlobalLayoutListenerC8824a.getFocusOwner().mo8562f();
                int i10 = c6243g.f20979a;
                if (c6228jMo8562f == null || !c6228jMo8562f.f20947L || !viewTreeObserverOnGlobalLayoutListenerC8824a.m11487z(i10)) {
                    Boolean boolMo8559b = viewTreeObserverOnGlobalLayoutListenerC8824a.getFocusOwner().mo8559b(i10, viewTreeObserverOnGlobalLayoutListenerC8824a.getEmbeddedViewFocusRect(), new b(c6243g));
                    if (!(boolMo8559b != null ? boolMo8559b.booleanValue() : true)) {
                        if (i10 != 1 && i10 != 2) {
                            z10 = false;
                        }
                        if (z10) {
                            Integer numM8552c = C6247k.m8552c(i10);
                            int iIntValue = numM8552c != null ? numM8552c.intValue() : 2;
                            FocusFinder focusFinder = FocusFinder.getInstance();
                            View rootView = viewTreeObserverOnGlobalLayoutListenerC8824a.getRootView();
                            C19981l.m26523e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewTreeObserverOnGlobalLayoutListenerC8824a.getView(), iIntValue);
                            if (viewFindNextFocus == null || viewFindNextFocus.equals(viewTreeObserverOnGlobalLayoutListenerC8824a)) {
                                return viewTreeObserverOnGlobalLayoutListenerC8824a.getFocusOwner().mo8572p(i10);
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }

        @Override // p786o1.InterfaceC20950B
        /* JADX INFO: renamed from: o */
        public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
            AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
            return interfaceC20514d0.mo9772e2(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, this.f30523L, new C26087a(abstractC20556y0Mo27057z));
        }

        @Override // p786o1.InterfaceC20971L0
        /* JADX INFO: renamed from: x */
        public final Object mo4831x() {
            return "androidx.compose.ui.layout.WindowInsetsRulers";
        }

        @Override // p786o1.InterfaceC20961G0
        /* JADX INFO: renamed from: I0 */
        public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // p786o1.InterfaceC21021q0
    public void setShowLayoutBounds(boolean z10) {
    }

    public final void setUncaughtExceptionHandler$ui(InterfaceC20957E0.a aVar) {
    }
}
