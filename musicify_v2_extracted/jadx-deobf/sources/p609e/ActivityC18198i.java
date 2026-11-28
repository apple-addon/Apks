package p609e;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8527d;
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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C8980C;
import androidx.fragment.app.C8981D;
import androidx.fragment.app.C8987E;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.C9152W;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.FragmentC9147Q;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bb.RunnableC9914h;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p003A3.RunnableC0047b;
import p067D1.C0767v;
import p106Ei.C1118N;
import p170I.C2162x0;
import p195J3.C2446B;
import p196J4.RunnableC2706g1;
import p204Jc.C2859a;
import p258M5.RunnableC3621I;
import p457W.C7296K;
import p647g.C18589a;
import p647g.InterfaceC18590b;
import p661h.AbstractC18834c;
import p661h.AbstractC18836e;
import p661h.C18841j;
import p661h.InterfaceC18833b;
import p661h.InterfaceC18840i;
import p681i.AbstractC19021a;
import p725k2.ActivityC19646f;
import p725k2.C19644d;
import p725k2.C19648h;
import p725k2.C19661u;
import p725k2.InterfaceC19641a;
import p725k2.InterfaceC19658r;
import p725k2.InterfaceC19659s;
import p728k5.C19677c;
import p728k5.C19678d;
import p728k5.InterfaceC19679e;
import p742l2.InterfaceC20118b;
import p742l2.InterfaceC20119c;
import p761m5.C20577b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p865s3.C23018d;
import p892u5.C23421a;
import p922w2.InterfaceC24286a;
import p943x2.C24888j;
import p943x2.InterfaceC24886h;
import p943x2.InterfaceC24889k;

/* JADX INFO: renamed from: e.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u0002:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m26487d2 = {"Le/i;", "Lk2/f;", "", "Landroidx/lifecycle/C;", "Landroidx/lifecycle/g0;", "Landroidx/lifecycle/q;", "Lk5/e;", "Le/C;", "Lh/i;", "Ll2/b;", "Ll2/c;", "Lk2/r;", "Lk2/s;", "Lx2/h;", "<init>", "()V", "Landroid/view/View;", "view", "", "setContentView", "(Landroid/view/View;)V", "b", "c", "d", "activity_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public class ActivityC18198i extends ActivityC19646f implements InterfaceC9169g0, InterfaceC9183q, InterfaceC19679e, InterfaceC18185C, InterfaceC18840i, InterfaceC20118b, InterfaceC20119c, InterfaceC19658r, InterfaceC19659s, InterfaceC24886h {

    /* JADX INFO: renamed from: V */
    public static final /* synthetic */ int f58510V = 0;

    /* JADX INFO: renamed from: H */
    public final CopyOnWriteArrayList<InterfaceC24286a<C19661u>> f58511H;

    /* JADX INFO: renamed from: L */
    public final CopyOnWriteArrayList<Runnable> f58512L;

    /* JADX INFO: renamed from: M */
    public boolean f58513M;

    /* JADX INFO: renamed from: Q */
    public boolean f58514Q;

    /* JADX INFO: renamed from: T */
    public final C8543t f58515T;

    /* JADX INFO: renamed from: U */
    public final C8543t f58516U;

    /* JADX INFO: renamed from: b */
    public final C18589a f58517b = new C18589a();

    /* JADX INFO: renamed from: c */
    public final C24888j f58518c = new C24888j(new RunnableC0047b(this, 7));

    /* JADX INFO: renamed from: d */
    public final C19678d f58519d;

    /* JADX INFO: renamed from: e */
    public C9167f0 f58520e;

    /* JADX INFO: renamed from: f */
    public final d f58521f;

    /* JADX INFO: renamed from: g */
    public final C8543t f58522g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f58523h;

    /* JADX INFO: renamed from: j */
    public final e f58524j;

    /* JADX INFO: renamed from: k */
    public final CopyOnWriteArrayList<InterfaceC24286a<Configuration>> f58525k;

    /* JADX INFO: renamed from: l */
    public final CopyOnWriteArrayList<InterfaceC24286a<Integer>> f58526l;

    /* JADX INFO: renamed from: x */
    public final CopyOnWriteArrayList<InterfaceC24286a<Intent>> f58527x;

    /* JADX INFO: renamed from: y */
    public final CopyOnWriteArrayList<InterfaceC24286a<C19648h>> f58528y;

    /* JADX INFO: renamed from: e.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC9129A {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            int i10 = ActivityC18198i.f58510V;
            ActivityC18198i activityC18198i = ActivityC18198i.this;
            if (activityC18198i.f58520e == null) {
                c cVar = (c) activityC18198i.getLastNonConfigurationInstance();
                if (cVar != null) {
                    activityC18198i.f58520e = cVar.f58530a;
                }
                if (activityC18198i.f58520e == null) {
                    activityC18198i.f58520e = new C9167f0();
                }
            }
            activityC18198i.f63366a.mo12772d(this);
        }
    }

    /* JADX INFO: renamed from: e.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m24216a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            C19981l.m26524f(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: renamed from: e.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public C9167f0 f58530a;
    }

    /* JADX INFO: renamed from: e.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: a */
        public final long f58531a = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: b */
        public Runnable f58532b;

        /* JADX INFO: renamed from: c */
        public boolean f58533c;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m24217a(View view) {
            if (this.f58533c) {
                return;
            }
            this.f58533c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C19981l.m26525g(runnable, "runnable");
            this.f58532b = runnable;
            View decorView = ActivityC18198i.this.getWindow().getDecorView();
            C19981l.m26524f(decorView, "window.decorView");
            if (!this.f58533c) {
                decorView.postOnAnimation(new RunnableC3621I(this, 2));
            } else if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            boolean z10;
            Runnable runnable = this.f58532b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f58531a) {
                    this.f58533c = false;
                    ActivityC18198i.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f58532b = null;
            C18208s c18208s = (C18208s) ActivityC18198i.this.f58522g.getValue();
            synchronized (c18208s.f58549a) {
                z10 = c18208s.f58550b;
            }
            if (z10) {
                this.f58533c = false;
                ActivityC18198i.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityC18198i.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: e.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC18836e {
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
        @Override // p661h.AbstractC18836e
        /* JADX INFO: renamed from: b */
        public final void mo24218b(final int i10, AbstractC19021a contract, Object obj, C19644d.a aVar) {
            Bundle bundle;
            final int i11;
            C19981l.m26525g(contract, "contract");
            ActivityC18198i activityC18198i = ActivityC18198i.this;
            final AbstractC19021a.a aVarMo25248b = contract.mo25248b(activityC18198i, obj);
            if (aVarMo25248b != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.j
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Serializable serializable = aVarMo25248b.f60944a;
                        ActivityC18198i.e eVar = this.f58539a;
                        String str = (String) eVar.f60511a.get(Integer.valueOf(i10));
                        if (str == null) {
                            return;
                        }
                        AbstractC18836e.a aVar2 = (AbstractC18836e.a) eVar.f60515e.get(str);
                        if ((aVar2 != null ? aVar2.f60518a : null) == null) {
                            eVar.f60517g.remove(str);
                            eVar.f60516f.put(str, serializable);
                            return;
                        }
                        InterfaceC18833b<O> interfaceC18833b = aVar2.f60518a;
                        C19981l.m26523e(interfaceC18833b, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                        if (eVar.f60514d.remove(str)) {
                            interfaceC18833b.mo1509c((O) serializable);
                        }
                    }
                });
                return;
            }
            Intent intentMo12220a = contract.mo12220a(activityC18198i, obj);
            if (intentMo12220a.getExtras() != null) {
                Bundle extras = intentMo12220a.getExtras();
                C19981l.m26522d(extras);
                if (extras.getClassLoader() == null) {
                    intentMo12220a.setExtrasClassLoader(activityC18198i.getClassLoader());
                }
            }
            if (intentMo12220a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = intentMo12220a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo12220a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundle = aVar != null ? aVar.f63364a.toBundle() : null;
            }
            Bundle bundle2 = bundle;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo12220a.getAction())) {
                String[] stringArrayExtra = intentMo12220a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                HashSet hashSet = new HashSet();
                for (int i12 = 0; i12 < stringArrayExtra.length; i12++) {
                    if (TextUtils.isEmpty(stringArrayExtra[i12])) {
                        throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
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
                if (activityC18198i instanceof InterfaceC19641a) {
                }
                activityC18198i.requestPermissions(stringArrayExtra, i10);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo12220a.getAction())) {
                activityC18198i.startActivityForResult(intentMo12220a, i10, bundle2);
                return;
            }
            C18841j c18841j = (C18841j) intentMo12220a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                C19981l.m26522d(c18841j);
                i11 = i10;
                try {
                    activityC18198i.startIntentSenderForResult(c18841j.f60529a, i11, c18841j.f60530b, c18841j.f60531c, c18841j.f60532d, 0, bundle2);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58542a.m25081a(i11, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i11 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: e.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<C9152W> {
        public f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9152W invoke() {
            ActivityC18198i activityC18198i = ActivityC18198i.this;
            return new C9152W(activityC18198i.getApplication(), activityC18198i, activityC18198i.getIntent() != null ? activityC18198i.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: renamed from: e.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<C18208s> {
        public g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C18208s invoke() {
            ActivityC18198i activityC18198i = ActivityC18198i.this;
            return new C18208s(activityC18198i.f58521f, new C18201l(activityC18198i));
        }
    }

    /* JADX INFO: renamed from: e.i$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21222a<C18214y> {
        public h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C18214y invoke() {
            ActivityC18198i activityC18198i = ActivityC18198i.this;
            C18214y c18214y = new C18214y(new RunnableC9914h(activityC18198i, 1));
            if (Build.VERSION.SDK_INT >= 33) {
                if (!C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC2706g1(activityC18198i, 2, c18214y));
                    return c18214y;
                }
                int i10 = ActivityC18198i.f58510V;
                activityC18198i.f63366a.mo12769a(new C18197h(c18214y, activityC18198i));
            }
            return c18214y;
        }
    }

    public ActivityC18198i() {
        C20577b c20577b = new C20577b(this, new C2162x0(this, 9));
        C19678d c19678d = new C19678d(c20577b);
        this.f58519d = c19678d;
        this.f58521f = new d();
        this.f58522g = C8535l.m11031b(new g());
        this.f58523h = new AtomicInteger();
        this.f58524j = new e();
        this.f58525k = new CopyOnWriteArrayList<>();
        this.f58526l = new CopyOnWriteArrayList<>();
        this.f58527x = new CopyOnWriteArrayList<>();
        this.f58528y = new CopyOnWriteArrayList<>();
        this.f58511H = new CopyOnWriteArrayList<>();
        this.f58512L = new CopyOnWriteArrayList<>();
        C9134D c9134d = this.f63366a;
        if (c9134d == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c9134d.mo12769a(new InterfaceC9129A() { // from class: e.d
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                Window window;
                View viewPeekDecorView;
                int i10 = ActivityC18198i.f58510V;
                if (aVar != AbstractC9187u.a.ON_STOP || (window = this.f58504a.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
                    return;
                }
                viewPeekDecorView.cancelPendingInputEvents();
            }
        });
        this.f63366a.mo12769a(new InterfaceC9129A() { // from class: e.e
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                ActivityC18198i activityC18198i = this.f58505a;
                int i10 = ActivityC18198i.f58510V;
                if (aVar == AbstractC9187u.a.ON_DESTROY) {
                    activityC18198i.f58517b.f59935b = null;
                    if (!activityC18198i.isChangingConfigurations()) {
                        activityC18198i.getViewModelStore().m12816a();
                    }
                    ActivityC18198i.d dVar = activityC18198i.f58521f;
                    ActivityC18198i activityC18198i2 = ActivityC18198i.this;
                    activityC18198i2.getWindow().getDecorView().removeCallbacks(dVar);
                    activityC18198i2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(dVar);
                }
            }
        });
        this.f63366a.mo12769a(new a());
        c20577b.m27123a();
        C9150U.m12798b(this);
        c19678d.f63481b.m26260c("android:support:activity-result", new C19677c.b() { // from class: e.f
            @Override // p728k5.C19677c.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo12148a() {
                int i10 = ActivityC18198i.f58510V;
                Bundle bundle = new Bundle();
                ActivityC18198i.e eVar = this.f58506a.f58524j;
                eVar.getClass();
                LinkedHashMap linkedHashMap = eVar.f60512b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(eVar.f60514d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(eVar.f60517g));
                return bundle;
            }
        });
        m24213J(new InterfaceC18590b() { // from class: e.g
            @Override // p647g.InterfaceC18590b
            /* JADX INFO: renamed from: a */
            public final void mo12335a(ActivityC18198i it) {
                int i10 = ActivityC18198i.f58510V;
                C19981l.m26525g(it, "it");
                ActivityC18198i activityC18198i = this.f58507a;
                Bundle bundleM26258a = activityC18198i.f58519d.f63481b.m26258a("android:support:activity-result");
                if (bundleM26258a != null) {
                    ActivityC18198i.e eVar = activityC18198i.f58524j;
                    eVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleM26258a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleM26258a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleM26258a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        eVar.f60514d.addAll(stringArrayList2);
                    }
                    Bundle bundle = bundleM26258a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = eVar.f60517g;
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                    }
                    int size = stringArrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = stringArrayList.get(i11);
                        LinkedHashMap linkedHashMap = eVar.f60512b;
                        boolean zContainsKey = linkedHashMap.containsKey(str);
                        LinkedHashMap linkedHashMap2 = eVar.f60511a;
                        if (zContainsKey) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle2.containsKey(str)) {
                                C19968J.m26504b(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i11);
                        C19981l.m26524f(num2, "rcs[i]");
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i11);
                        C19981l.m26524f(str2, "keys[i]");
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        linkedHashMap.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        });
        this.f58515T = C8535l.m11031b(new f());
        this.f58516U = C8535l.m11031b(new h());
    }

    @Override // p725k2.InterfaceC19659s
    /* JADX INFO: renamed from: D */
    public final void mo12338D(C8987E listener) {
        C19981l.m26525g(listener, "listener");
        this.f58511H.add(listener);
    }

    @Override // p742l2.InterfaceC20118b
    /* JADX INFO: renamed from: F */
    public final void mo12339F(InterfaceC24286a<Configuration> listener) {
        C19981l.m26525g(listener, "listener");
        this.f58525k.add(listener);
    }

    /* JADX INFO: renamed from: J */
    public final void m24213J(InterfaceC18590b interfaceC18590b) {
        C18589a c18589a = this.f58517b;
        c18589a.getClass();
        ActivityC18198i activityC18198i = c18589a.f59935b;
        if (activityC18198i != null) {
            interfaceC18590b.mo12335a(activityC18198i);
        }
        c18589a.f59934a.add(interfaceC18590b);
    }

    /* JADX INFO: renamed from: K */
    public final void m24214K() {
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        C2859a.m4707e(decorView, this);
        View decorView2 = getWindow().getDecorView();
        C19981l.m26524f(decorView2, "window.decorView");
        C0767v.m1399k(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        C19981l.m26524f(decorView3, "window.decorView");
        C7296K.m9765h(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        C19981l.m26524f(decorView4, "window.decorView");
        C1118N.m1835h(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        C19981l.m26524f(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    /* JADX INFO: renamed from: L */
    public final <I, O> AbstractC18834c<I> m24215L(AbstractC19021a<I, O> abstractC19021a, InterfaceC18833b<O> interfaceC18833b) {
        e registry = this.f58524j;
        C19981l.m26525g(registry, "registry");
        return registry.m25082c("activity_rq#" + this.f58523h.getAndIncrement(), this, abstractC19021a, interfaceC18833b);
    }

    @Override // p742l2.InterfaceC20118b
    /* JADX INFO: renamed from: a */
    public final void mo12340a(InterfaceC24286a<Configuration> listener) {
        C19981l.m26525g(listener, "listener");
        this.f58525k.remove(listener);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m24214K();
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        this.f58521f.m24217a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p725k2.InterfaceC19659s
    /* JADX INFO: renamed from: d */
    public final void mo12341d(C8987E listener) {
        C19981l.m26525g(listener, "listener");
        this.f58511H.remove(listener);
    }

    @Override // p661h.InterfaceC18840i
    /* JADX INFO: renamed from: e */
    public final AbstractC18836e mo12342e() {
        return this.f58524j;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public final AbstractC23015a getDefaultViewModelCreationExtras() {
        C23018d c23018d = new C23018d((Object) null);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = c23018d.f76902a;
        if (application != null) {
            C9165e0.a.C26095a c26095a = C9165e0.a.f32018d;
            Application application2 = getApplication();
            C19981l.m26524f(application2, "application");
            linkedHashMap.put(c26095a, application2);
        }
        linkedHashMap.put(C9150U.f31965a, this);
        linkedHashMap.put(C9150U.f31966b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(C9150U.f31967c, extras);
        }
        return c23018d;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public final C9165e0.c getDefaultViewModelProviderFactory() {
        return (C9165e0.c) this.f58515T.getValue();
    }

    @Override // p725k2.ActivityC19646f, androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        return this.f63366a;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        return this.f58519d.f63481b;
    }

    @Override // androidx.lifecycle.InterfaceC9169g0
    public final C9167f0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f58520e == null) {
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null) {
                this.f58520e = cVar.f58530a;
            }
            if (this.f58520e == null) {
                this.f58520e = new C9167f0();
            }
        }
        C9167f0 c9167f0 = this.f58520e;
        C19981l.m26522d(c9167f0);
        return c9167f0;
    }

    @Override // p742l2.InterfaceC20119c
    /* JADX INFO: renamed from: h */
    public final void mo12344h(C8980C listener) {
        C19981l.m26525g(listener, "listener");
        this.f58526l.remove(listener);
    }

    @Override // p609e.InterfaceC18185C
    /* JADX INFO: renamed from: m0 */
    public final C18214y mo12349m0() {
        return (C18214y) this.f58516U.getValue();
    }

    @Override // p943x2.InterfaceC24886h
    /* JADX INFO: renamed from: n */
    public final void mo11335n(AbstractC8989G.c provider) {
        C19981l.m26525g(provider, "provider");
        this.f58518c.m31037a(provider);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f58524j.m25081a(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void onBackPressed() {
        mo12349m0().m24234d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        C19981l.m26525g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<InterfaceC24286a<Configuration>> it = this.f58525k.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f58519d.m26262a(bundle);
        C18589a c18589a = this.f58517b;
        c18589a.getClass();
        c18589a.f59935b = this;
        Iterator it = c18589a.f59934a.iterator();
        while (it.hasNext()) {
            ((InterfaceC18590b) it.next()).mo12335a(this);
        }
        super.onCreate(bundle);
        int i10 = FragmentC9147Q.f31958a;
        FragmentC9147Q.a.m12789b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        C19981l.m26525g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator<InterfaceC24889k> it = this.f58518c.f84717b.iterator();
        while (it.hasNext()) {
            it.next().mo12218d(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem item) {
        C19981l.m26525g(item, "item");
        if (super.onMenuItemSelected(i10, item)) {
            return true;
        }
        if (i10 == 0) {
            Iterator<InterfaceC24889k> it = this.f58518c.f84717b.iterator();
            while (it.hasNext()) {
                if (it.next().mo12217c(item)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void onMultiWindowModeChanged(boolean z10) {
        if (this.f58513M) {
            return;
        }
        Iterator<InterfaceC24286a<C19648h>> it = this.f58528y.iterator();
        while (it.hasNext()) {
            it.next().accept(new C19648h(z10));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        C19981l.m26525g(intent, "intent");
        super.onNewIntent(intent);
        Iterator<InterfaceC24286a<Intent>> it = this.f58527x.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        C19981l.m26525g(menu, "menu");
        Iterator<InterfaceC24889k> it = this.f58518c.f84717b.iterator();
        while (it.hasNext()) {
            it.next().mo12215a(menu);
        }
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void onPictureInPictureModeChanged(boolean z10) {
        if (this.f58514Q) {
            return;
        }
        Iterator<InterfaceC24286a<C19661u>> it = this.f58511H.iterator();
        while (it.hasNext()) {
            it.next().accept(new C19661u(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu menu) {
        C19981l.m26525g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        Iterator<InterfaceC24889k> it = this.f58518c.f84717b.iterator();
        while (it.hasNext()) {
            it.next().mo12216b(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        C19981l.m26525g(permissions, "permissions");
        C19981l.m26525g(grantResults, "grantResults");
        if (this.f58524j.m25081a(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i10, permissions, grantResults);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        c cVar;
        C9167f0 c9167f0 = this.f58520e;
        if (c9167f0 == null && (cVar = (c) getLastNonConfigurationInstance()) != null) {
            c9167f0 = cVar.f58530a;
        }
        if (c9167f0 == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.f58530a = c9167f0;
        return cVar2;
    }

    @Override // p725k2.ActivityC19646f, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        C9134D c9134d = this.f63366a;
        if (c9134d != null) {
            c9134d.m12777i(AbstractC9187u.b.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.f58519d.m26263b(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<InterfaceC24286a<Integer>> it = this.f58526l.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.f58512L.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // p725k2.InterfaceC19658r
    /* JADX INFO: renamed from: q */
    public final void mo12350q(C8981D listener) {
        C19981l.m26525g(listener, "listener");
        this.f58528y.remove(listener);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                C23421a.m29714b("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ((C18208s) this.f58522g.getValue()).m24225a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // p725k2.InterfaceC19658r
    /* JADX INFO: renamed from: s */
    public final void mo12351s(C8981D listener) {
        C19981l.m26525g(listener, "listener");
        this.f58528y.add(listener);
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        m24214K();
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        this.f58521f.m24217a(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public void startActivityForResult(Intent intent, int i10) {
        C19981l.m26525g(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        C19981l.m26525g(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13);
    }

    @Override // p742l2.InterfaceC20119c
    /* JADX INFO: renamed from: y */
    public final void mo12352y(C8980C listener) {
        C19981l.m26525g(listener, "listener");
        this.f58526l.add(listener);
    }

    @Override // p943x2.InterfaceC24886h
    /* JADX INFO: renamed from: z */
    public final void mo11345z(AbstractC8989G.c provider) {
        C19981l.m26525g(provider, "provider");
        C24888j c24888j = this.f58518c;
        c24888j.f84717b.add(provider);
        c24888j.f84716a.run();
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        C19981l.m26525g(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    @InterfaceC8527d
    public final void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        C19981l.m26525g(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration newConfig) {
        C19981l.m26525g(newConfig, "newConfig");
        this.f58513M = true;
        try {
            super.onMultiWindowModeChanged(z10, newConfig);
            this.f58513M = false;
            Iterator<InterfaceC24286a<C19648h>> it = this.f58528y.iterator();
            while (it.hasNext()) {
                it.next().accept(new C19648h(z10));
            }
        } catch (Throwable th2) {
            this.f58513M = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10, Configuration newConfig) {
        C19981l.m26525g(newConfig, "newConfig");
        this.f58514Q = true;
        try {
            super.onPictureInPictureModeChanged(z10, newConfig);
            this.f58514Q = false;
            Iterator<InterfaceC24286a<C19661u>> it = this.f58511H.iterator();
            while (it.hasNext()) {
                it.next().accept(new C19661u(z10));
            }
        } catch (Throwable th2) {
            this.f58514Q = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m24214K();
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        this.f58521f.m24217a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m24214K();
        View decorView = getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        this.f58521f.m24217a(decorView);
        super.setContentView(view, layoutParams);
    }
}
