package p089e;

import D1.v;
import Ei.N;
import I.C1273x0;
import J3.B;
import J4.RunnableC1401g1;
import M5.I;
import W.K;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.E;
import androidx.fragment.app.G;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.W;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.InterfaceC2824d;
import p020ai.t;
import p152h.b;
import p152h.e;
import p152h.j;
import p215k2.r;
import p215k2.s;
import p215k2.u;
import p468x2.C6766j;
import p468x2.InterfaceC6764h;
import p468x2.InterfaceC6767k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u0002:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Le/i;", "Lk2/f;", "", "Landroidx/lifecycle/C;", "Landroidx/lifecycle/g0;", "Landroidx/lifecycle/q;", "Lk5/e;", "Le/C;", "Lh/i;", "Ll2/b;", "Ll2/c;", "Lk2/r;", "Lk2/s;", "Lx2/h;", "<init>", "()V", "Landroid/view/View;", "view", "", "setContentView", "(Landroid/view/View;)V", "b", "c", "d", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class i extends p215k2.f implements g0, InterfaceC2919q, p218k5.e, C, p152h.i, p235l2.b, p235l2.c, r, s, InterfaceC6764h {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f56998V = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final CopyOnWriteArrayList<p448w2.a<u>> f56999H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final CopyOnWriteArrayList<Runnable> f57000L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f57001M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f57002Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final t f57003T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final t f57004U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p131g.a f57005b = new p131g.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6766j f57006c = new C6766j(new A3.b(this, 7));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p218k5.d f57007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f57008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f57009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f57010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f57011h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f57012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList<p448w2.a<Configuration>> f57013k;
    public final CopyOnWriteArrayList<p448w2.a<Integer>> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CopyOnWriteArrayList<p448w2.a<Intent>> f57014x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CopyOnWriteArrayList<p448w2.a<p215k2.h>> f57015y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements A {
        public a() {
        }

        @Override // androidx.lifecycle.A
        public final void i(C c10, AbstractC2922u.a aVar) {
            int i10 = i.f56998V;
            i iVar = i.this;
            if (iVar.f57008e == null) {
                c cVar = (c) iVar.getLastNonConfigurationInstance();
                if (cVar != null) {
                    iVar.f57008e = cVar.f57017a;
                }
                if (iVar.f57008e == null) {
                    iVar.f57008e = new f0();
                }
            }
            iVar.f61764a.d(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            l.f(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f0 f57017a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f57018a = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Runnable f57019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f57020c;

        public d() {
        }

        public final void a(View view) {
            if (this.f57020c) {
                return;
            }
            this.f57020c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            l.g(runnable, "runnable");
            this.f57019b = runnable;
            View decorView = i.this.getWindow().getDecorView();
            l.f(decorView, "window.decorView");
            if (!this.f57020c) {
                decorView.postOnAnimation(new I(this, 2));
            } else if (l.c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            boolean z10;
            Runnable runnable = this.f57019b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f57018a) {
                    this.f57020c = false;
                    i.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f57019b = null;
            s sVar = (s) i.this.f57010g.getValue();
            synchronized (sVar.f57036a) {
                z10 = sVar.f57037b;
            }
            if (z10) {
                this.f57020c = false;
                i.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p152h.e {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p152h.e
        public final void b(final int i10, p171i.a contract, Object obj, k2.d.a aVar) {
            Bundle bundle;
            final int i11;
            l.g(contract, "contract");
            i iVar = i.this;
            final p171i.a.C0701a c0701aB = contract.b(iVar, obj);
            if (c0701aB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.j
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Serializable serializable = c0701aB.f59382a;
                        i.e eVar = this.f57026a;
                        String str = (String) eVar.f58951a.get(Integer.valueOf(i10));
                        if (str == null) {
                            return;
                        }
                        e.a aVar2 = (e.a) eVar.f58955e.get(str);
                        if ((aVar2 != null ? aVar2.f58958a : null) == null) {
                            eVar.f58957g.remove(str);
                            eVar.f58956f.put(str, serializable);
                            return;
                        }
                        b<O> bVar = aVar2.f58958a;
                        l.e(bVar, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                        if (eVar.f58954d.remove(str)) {
                            bVar.c((O) serializable);
                        }
                    }
                });
                return;
            }
            Intent intentA = contract.a(iVar, obj);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                l.d(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(iVar.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundle = aVar != null ? aVar.f61762a.toBundle() : null;
            }
            Bundle bundle2 = bundle;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                HashSet hashSet = new HashSet();
                for (int i12 = 0; i12 < stringArrayExtra.length; i12++) {
                    if (TextUtils.isEmpty(stringArrayExtra[i12])) {
                        throw new IllegalArgumentException(B.a(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                    }
                    if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i12], "android.permission.POST_NOTIFICATIONS")) {
                        hashSet.add(Integer.valueOf(i12));
                    }
                }
                int size = hashSet.size();
                String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
                if (size > 0) {
                    if (size == stringArrayExtra.length) {
                        return;
                    }
                    int i13 = 0;
                    for (int i14 = 0; i14 < stringArrayExtra.length; i14++) {
                        if (!hashSet.contains(Integer.valueOf(i14))) {
                            strArr[i13] = stringArrayExtra[i14];
                            i13++;
                        }
                    }
                }
                if (iVar instanceof p215k2.a) {
                }
                iVar.requestPermissions(stringArrayExtra, i10);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                iVar.startActivityForResult(intentA, i10, bundle2);
                return;
            }
            j jVar = (j) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                l.d(jVar);
                i11 = i10;
                try {
                    iVar.startIntentSenderForResult(jVar.f58969a, i11, jVar.f58970b, jVar.f58971c, jVar.f58972d, 0, bundle2);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f57029a.a(i11, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i11 = i10;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<W> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final W invoke() {
            i iVar = i.this;
            return new W(iVar.getApplication(), iVar, iVar.getIntent() != null ? iVar.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<s> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final s invoke() {
            i iVar = i.this;
            return new s(iVar.f57009f, new l(iVar));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<y> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final y invoke() {
            i iVar = i.this;
            y yVar = new y(new p035bb.h(iVar, 1));
            if (Build.VERSION.SDK_INT >= 33) {
                if (!l.c(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1401g1(iVar, 2, yVar));
                    return yVar;
                }
                int i10 = i.f56998V;
                iVar.f61764a.a(new p089e.h(yVar, iVar));
            }
            return yVar;
        }
    }

    public i() {
        p256m5.b bVar = new p256m5.b(this, new C1273x0(this, 9));
        p218k5.d dVar = new p218k5.d(bVar);
        this.f57007d = dVar;
        this.f57009f = new d();
        this.f57010g = p020ai.l.b(new g());
        this.f57011h = new AtomicInteger();
        this.f57012j = new e();
        this.f57013k = new CopyOnWriteArrayList<>();
        this.l = new CopyOnWriteArrayList<>();
        this.f57014x = new CopyOnWriteArrayList<>();
        this.f57015y = new CopyOnWriteArrayList<>();
        this.f56999H = new CopyOnWriteArrayList<>();
        this.f57000L = new CopyOnWriteArrayList<>();
        D d10 = this.f61764a;
        if (d10 == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        d10.a(new A() { // from class: e.d
            @Override // androidx.lifecycle.A
            public final void i(C c10, AbstractC2922u.a aVar) {
                Window window;
                View viewPeekDecorView;
                int i10 = i.f56998V;
                if (aVar != AbstractC2922u.a.ON_STOP || (window = this.f56992a.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
                    return;
                }
                viewPeekDecorView.cancelPendingInputEvents();
            }
        });
        this.f61764a.a(new A() { // from class: e.e
            @Override // androidx.lifecycle.A
            public final void i(C c10, AbstractC2922u.a aVar) {
                i iVar = this.f56993a;
                int i10 = i.f56998V;
                if (aVar == AbstractC2922u.a.ON_DESTROY) {
                    iVar.f57005b.f58384b = null;
                    if (!iVar.isChangingConfigurations()) {
                        iVar.getViewModelStore().a();
                    }
                    i.d dVar2 = iVar.f57009f;
                    i iVar2 = i.this;
                    iVar2.getWindow().getDecorView().removeCallbacks(dVar2);
                    iVar2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(dVar2);
                }
            }
        });
        this.f61764a.a(new a());
        bVar.a();
        U.b(this);
        dVar.f61877b.c("android:support:activity-result", new k5.c.b() { // from class: e.f
            @Override // k5.c.b
            public final Bundle a() {
                int i10 = i.f56998V;
                Bundle bundle = new Bundle();
                i.e eVar = this.f56994a.f57012j;
                eVar.getClass();
                LinkedHashMap linkedHashMap = eVar.f58952b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(eVar.f58954d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(eVar.f58957g));
                return bundle;
            }
        });
        J(new p131g.b() { // from class: e.g
            @Override // p131g.b
            public final void a(i it) {
                int i10 = i.f56998V;
                l.g(it, "it");
                i iVar = this.f56995a;
                Bundle bundleA = iVar.f57007d.f61877b.a("android:support:activity-result");
                if (bundleA != null) {
                    i.e eVar = iVar.f57012j;
                    eVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        eVar.f58954d.addAll(stringArrayList2);
                    }
                    Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = eVar.f58957g;
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                    }
                    int size = stringArrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = stringArrayList.get(i11);
                        LinkedHashMap linkedHashMap = eVar.f58952b;
                        boolean zContainsKey = linkedHashMap.containsKey(str);
                        LinkedHashMap linkedHashMap2 = eVar.f58951a;
                        if (zContainsKey) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle2.containsKey(str)) {
                                J.b(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i11);
                        l.f(num2, "rcs[i]");
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i11);
                        l.f(str2, "keys[i]");
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        linkedHashMap.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        });
        this.f57003T = p020ai.l.b(new f());
        this.f57004U = p020ai.l.b(new h());
    }

    @Override // p215k2.s
    public final void D(E listener) {
        l.g(listener, "listener");
        this.f56999H.add(listener);
    }

    @Override // p235l2.b
    public final void F(p448w2.a<Configuration> listener) {
        l.g(listener, "listener");
        this.f57013k.add(listener);
    }

    public final void J(p131g.b bVar) {
        p131g.a aVar = this.f57005b;
        aVar.getClass();
        i iVar = aVar.f58384b;
        if (iVar != null) {
            bVar.a(iVar);
        }
        aVar.f58383a.add(bVar);
    }

    public final void K() {
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        Jc.a.e(decorView, this);
        View decorView2 = getWindow().getDecorView();
        l.f(decorView2, "window.decorView");
        v.k(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        l.f(decorView3, "window.decorView");
        K.h(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        l.f(decorView4, "window.decorView");
        N.h(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        l.f(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final <I, O> p152h.c<I> L(p171i.a<I, O> aVar, p152h.b<O> bVar) {
        e registry = this.f57012j;
        l.g(registry, "registry");
        return registry.c("activity_rq#" + this.f57011h.getAndIncrement(), this, aVar, bVar);
    }

    @Override // p235l2.b
    public final void a(p448w2.a<Configuration> listener) {
        l.g(listener, "listener");
        this.f57013k.remove(listener);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        this.f57009f.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p215k2.s
    public final void d(E listener) {
        l.g(listener, "listener");
        this.f56999H.remove(listener);
    }

    @Override // p152h.i
    public final p152h.e e() {
        return this.f57012j;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
        p374s3.d dVar = new p374s3.d((Object) null);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = dVar.f75176a;
        if (application != null) {
            e0.a.C0365a c0365a = e0.a.f31553d;
            Application application2 = getApplication();
            l.f(application2, "application");
            linkedHashMap.put(c0365a, application2);
        }
        linkedHashMap.put(U.f31500a, this);
        linkedHashMap.put(U.f31501b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(U.f31502c, extras);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final e0.c getDefaultViewModelProviderFactory() {
        return (e0.c) this.f57003T.getValue();
    }

    @Override // p215k2.f, androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        return this.f61764a;
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
        return this.f57007d.f61877b;
    }

    @Override // androidx.lifecycle.g0
    public final f0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f57008e == null) {
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null) {
                this.f57008e = cVar.f57017a;
            }
            if (this.f57008e == null) {
                this.f57008e = new f0();
            }
        }
        f0 f0Var = this.f57008e;
        l.d(f0Var);
        return f0Var;
    }

    @Override // p235l2.c
    public final void h(androidx.fragment.app.C listener) {
        l.g(listener, "listener");
        this.l.remove(listener);
    }

    @Override // p089e.C
    public final y m0() {
        return (y) this.f57004U.getValue();
    }

    @Override // p468x2.InterfaceC6764h
    public final void n(G.c provider) {
        l.g(provider, "provider");
        this.f57006c.a(provider);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f57012j.a(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void onBackPressed() {
        m0().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        l.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<p448w2.a<Configuration>> it = this.f57013k.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f57007d.a(bundle);
        p131g.a aVar = this.f57005b;
        aVar.getClass();
        aVar.f58384b = this;
        Iterator it = aVar.f58383a.iterator();
        while (it.hasNext()) {
            ((p131g.b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i10 = Q.f31493a;
        Q.a.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        l.g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator<InterfaceC6767k> it = this.f57006c.f82868b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem item) {
        l.g(item, "item");
        if (super.onMenuItemSelected(i10, item)) {
            return true;
        }
        if (i10 == 0) {
            Iterator<InterfaceC6767k> it = this.f57006c.f82868b.iterator();
            while (it.hasNext()) {
                if (it.next().c(item)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void onMultiWindowModeChanged(boolean z10) {
        if (this.f57001M) {
            return;
        }
        Iterator<p448w2.a<p215k2.h>> it = this.f57015y.iterator();
        while (it.hasNext()) {
            it.next().accept(new p215k2.h(z10));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        l.g(intent, "intent");
        super.onNewIntent(intent);
        Iterator<p448w2.a<Intent>> it = this.f57014x.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        l.g(menu, "menu");
        Iterator<InterfaceC6767k> it = this.f57006c.f82868b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void onPictureInPictureModeChanged(boolean z10) {
        if (this.f57002Q) {
            return;
        }
        Iterator<p448w2.a<u>> it = this.f56999H.iterator();
        while (it.hasNext()) {
            it.next().accept(new u(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu menu) {
        l.g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        Iterator<InterfaceC6767k> it = this.f57006c.f82868b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        l.g(permissions, "permissions");
        l.g(grantResults, "grantResults");
        if (this.f57012j.a(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i10, permissions, grantResults);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        c cVar;
        f0 f0Var = this.f57008e;
        if (f0Var == null && (cVar = (c) getLastNonConfigurationInstance()) != null) {
            f0Var = cVar.f57017a;
        }
        if (f0Var == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.f57017a = f0Var;
        return cVar2;
    }

    @Override // p215k2.f, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        l.g(outState, "outState");
        D d10 = this.f61764a;
        if (d10 != null) {
            d10.i(AbstractC2922u.b.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.f57007d.b(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<p448w2.a<Integer>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.f57000L.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // p215k2.r
    public final void q(androidx.fragment.app.D listener) {
        l.g(listener, "listener");
        this.f57015y.remove(listener);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                p415u5.a.b("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ((s) this.f57010g.getValue()).a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // p215k2.r
    public final void s(androidx.fragment.app.D listener) {
        l.g(listener, "listener");
        this.f57015y.add(listener);
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        K();
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        this.f57009f.a(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public void startActivityForResult(Intent intent, int i10) {
        l.g(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        l.g(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13);
    }

    @Override // p235l2.c
    public final void y(androidx.fragment.app.C listener) {
        l.g(listener, "listener");
        this.l.add(listener);
    }

    @Override // p468x2.InterfaceC6764h
    public final void z(G.c provider) {
        l.g(provider, "provider");
        C6766j c6766j = this.f57006c;
        c6766j.f82868b.add(provider);
        c6766j.f82867a.run();
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        l.g(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    @InterfaceC2824d
    public final void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        l.g(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration newConfig) {
        l.g(newConfig, "newConfig");
        this.f57001M = true;
        try {
            super.onMultiWindowModeChanged(z10, newConfig);
            this.f57001M = false;
            Iterator<p448w2.a<p215k2.h>> it = this.f57015y.iterator();
            while (it.hasNext()) {
                it.next().accept(new p215k2.h(z10));
            }
        } catch (Throwable th2) {
            this.f57001M = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10, Configuration newConfig) {
        l.g(newConfig, "newConfig");
        this.f57002Q = true;
        try {
            super.onPictureInPictureModeChanged(z10, newConfig);
            this.f57002Q = false;
            Iterator<p448w2.a<u>> it = this.f56999H.iterator();
            while (it.hasNext()) {
                it.next().accept(new u(z10));
            }
        } catch (Throwable th2) {
            this.f57002Q = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        K();
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        this.f57009f.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        this.f57009f.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
