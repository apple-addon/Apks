package p212k;

import F.b0;
import J3.C1340h;
import P0.o;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import p330q.C;
import p330q.C5728g;
import p330q.C5731j;
import p330q.C5732k;
import p330q.C5734m;
import p330q.C5736o;
import p330q.C5737p;
import p330q.C5739s;
import p330q.C5741u;
import p330q.C5744x;
import p330q.D;
import p330q.X;
import p330q.c0;
import p468x2.E;
import p468x2.InterfaceC6763g;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p212k.f implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final b0<String, Integer> f61566K0 = new b0<>();

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final int[] f61567L0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final boolean f61568M0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public i f61569A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f61570B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f61571C0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f61573E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public Rect f61574F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public Rect f61575G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Object f61576H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public t f61577H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public OnBackInvokedDispatcher f61578I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public OnBackInvokedCallback f61579J0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p212k.a f61580L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p289o.g f61581M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public CharSequence f61582Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public D f61583T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public c f61584U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public n f61585V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p289o.b f61586W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ActionBarContextView f61587X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public PopupWindow f61588Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p212k.k f61589Z;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f61592c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ViewGroup f61593d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public TextView f61594e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f61595f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f61596g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f61597h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f61598i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f61599j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f61600k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f61601k0;
    public final Context l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f61602l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f61603m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f61604n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public m[] f61605o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public m f61606p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f61607q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f61608r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f61609s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f61610t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public Configuration f61611u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final int f61612v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f61613w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Window f61614x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f61615x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0735h f61616y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f61617y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public k f61618z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Q f61590a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f61591b0 = true;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final a f61572D0 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h hVar = h.this;
            if ((hVar.f61571C0 & 1) != 0) {
                hVar.B(0);
            }
            if ((hVar.f61571C0 & 4096) != 0) {
                hVar.B(108);
            }
            hVar.f61570B0 = false;
            hVar.f61571C0 = 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements androidx.appcompat.view.menu.j.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
            h.this.x(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback = h.this.f61614x.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements o.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o.b.a f61622a;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends o {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f61624b;

            public a(d dVar) {
                super(11);
                this.f61624b = dVar;
            }

            @Override // p468x2.S
            public final void b() {
                d dVar = this.f61624b;
                h.this.f61587X.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f61588Y;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f61587X.getParent() instanceof View) {
                    View view = (View) hVar.f61587X.getParent();
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    E.c.b(view);
                }
                hVar.f61587X.h();
                hVar.f61590a0.d(null);
                hVar.f61590a0 = null;
                ViewGroup viewGroup = hVar.f61593d0;
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                E.c.b(viewGroup);
            }
        }

        public d(o.b.a aVar) {
            this.f61622a = aVar;
        }

        @Override // o.b.a
        public final boolean G(p289o.b bVar, androidx.appcompat.view.menu.f fVar) {
            return this.f61622a.G(bVar, fVar);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, k.e] */
        @Override // o.b.a
        public final void M(p289o.b bVar) {
            this.f61622a.M(bVar);
            h hVar = h.this;
            if (hVar.f61588Y != null) {
                hVar.f61614x.getDecorView().removeCallbacks(hVar.f61589Z);
            }
            if (hVar.f61587X != null) {
                Q q2 = hVar.f61590a0;
                if (q2 != null) {
                    q2.b();
                }
                Q qB = E.b(hVar.f61587X);
                qB.a(0.0f);
                hVar.f61590a0 = qB;
                qB.d(new a(this));
            }
            ?? r10 = hVar.f61576H;
            if (r10 != 0) {
                r10.p(hVar.f61586W);
            }
            hVar.f61586W = null;
            ViewGroup viewGroup = hVar.f61593d0;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.c.b(viewGroup);
            hVar.O();
        }

        @Override // o.b.a
        public final boolean x(p289o.b bVar, androidx.appcompat.view.menu.f fVar) {
            ViewGroup viewGroup = h.this.f61593d0;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.c.b(viewGroup);
            return this.f61622a.x(bVar, fVar);
        }

        @Override // o.b.a
        public final boolean z0(p289o.b bVar, MenuItem menuItem) {
            return this.f61622a.z0(bVar, menuItem);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static p352r2.f b(Configuration configuration) {
            return p352r2.f.a(configuration.getLocales().toLanguageTags());
        }

        public static void c(p352r2.f fVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(fVar.f74669a.f74671a.toLanguageTags()));
        }

        public static void d(Configuration configuration, p352r2.f fVar) {
            configuration.setLocales(LocaleList.forLanguageTags(fVar.f74669a.f74671a.toLanguageTags()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.window.OnBackInvokedCallback, k.p] */
        public static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            ?? r10 = new OnBackInvokedCallback() { // from class: k.p
                public final void onBackInvoked() {
                    hVar.J();
                }
            };
            p212k.n.a(obj).registerOnBackInvokedCallback(1000000, r10);
            return r10;
        }

        public static void c(Object obj, Object obj2) {
            p212k.n.a(obj).unregisterOnBackInvokedCallback(p212k.m.b(obj2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f61630c;

        public i(Context context) {
            super();
            this.f61630c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // k.h.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // k.h.j
        public final int c() {
            return e.a(this.f61630c) ? 2 : 1;
        }

        @Override // k.h.j
        public final void d() {
            h.this.t(true, true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f61632a;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                j.this.d();
            }
        }

        public j() {
        }

        public final void a() {
            a aVar = this.f61632a;
            if (aVar != null) {
                try {
                    h.this.l.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f61632a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f61632a == null) {
                this.f61632a = new a();
            }
            h.this.l.registerReceiver(this.f61632a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final x f61635c;

        public k(x xVar) {
            super();
            this.f61635c = xVar;
        }

        @Override // k.h.j
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002f  */
        @Override // k.h.j
        public final int c() {
            Location lastKnownLocation;
            boolean z10;
            long j10;
            x xVar = this.f61635c;
            x.a aVar = xVar.f61694c;
            if (aVar.f61696b > System.currentTimeMillis()) {
                z10 = aVar.f61695a;
            } else {
                Context context = xVar.f61692a;
                int i10 = L0.a.i(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation2 = null;
                LocationManager locationManager = xVar.f61693b;
                if (i10 == 0) {
                    try {
                        if (locationManager.isProviderEnabled("network")) {
                            lastKnownLocation = locationManager.getLastKnownLocation("network");
                        } else {
                            lastKnownLocation = null;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    lastKnownLocation = null;
                }
                if (L0.a.i(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (lastKnownLocation2 == null || lastKnownLocation == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > lastKnownLocation.getTime()) {
                    lastKnownLocation = lastKnownLocation2;
                }
                z10 = false;
                if (lastKnownLocation != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (w.f61687d == null) {
                        w.f61687d = new w();
                    }
                    w wVar = w.f61687d;
                    wVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis - 86400000);
                    wVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis);
                    z10 = wVar.f61690c == 1;
                    long j11 = wVar.f61689b;
                    long j12 = wVar.f61688a;
                    wVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis + 86400000);
                    long j13 = wVar.f61689b;
                    if (j11 == -1 || j12 == -1) {
                        j10 = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis > j12) {
                            j11 = j13;
                        } else if (jCurrentTimeMillis > j11) {
                            j11 = j12;
                        }
                        j10 = j11 + DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
                    }
                    aVar.f61695a = z10;
                    aVar.f61696b = j10;
                } else {
                    int i11 = Calendar.getInstance().get(11);
                    if (i11 < 6 || i11 >= 22) {
                        z10 = true;
                    }
                }
            }
            return z10 ? 2 : 1;
        }

        @Override // k.h.j
        public final void d() {
            h.this.t(true, true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l extends ContentFrameLayout {
        public l(p289o.d dVar) {
            super(dVar);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.A(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                if (x10 < -5 || y10 < -5 || x10 > getWidth() + 5 || y10 > getHeight() + 5) {
                    h hVar = h.this;
                    hVar.y(hVar.F(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i10) {
            setBackgroundDrawable(Bj.a.f(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l f61642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f61643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f61644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f61645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.d f61646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p289o.d f61647j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f61648k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f61649m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f61650n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f61651o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f61652p;
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class n implements androidx.appcompat.view.menu.j.a {
        public n() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
            m mVar;
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            int i10 = 0;
            boolean z11 = fVarK != fVar;
            if (z11) {
                fVar = fVarK;
            }
            h hVar = h.this;
            m[] mVarArr = hVar.f61605o0;
            int length = mVarArr != null ? mVarArr.length : 0;
            while (true) {
                if (i10 < length) {
                    mVar = mVarArr[i10];
                    if (mVar != null && mVar.f61645h == fVar) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    mVar = null;
                    break;
                }
            }
            if (mVar != null) {
                if (!z11) {
                    hVar.y(mVar, z10);
                } else {
                    hVar.w(mVar.f61638a, mVar, fVarK);
                    hVar.y(mVar, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback;
            if (fVar != fVar.k()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.f61598i0 || (callback = hVar.f61614x.getCallback()) == null || hVar.f61610t0) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    public h(Context context, Window window, p212k.e eVar, Object obj) {
        b0<String, Integer> b0Var;
        Integer num;
        p212k.d dVar = null;
        this.f61612v0 = -100;
        this.l = context;
        this.f61576H = eVar;
        this.f61600k = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof p212k.d)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    dVar = (p212k.d) context;
                    break;
                }
            }
            if (dVar != null) {
                this.f61612v0 = ((h) dVar.O()).f61612v0;
            }
        }
        if (this.f61612v0 == -100 && (num = (b0Var = f61566K0).get(this.f61600k.getClass().getName())) != null) {
            this.f61612v0 = num.intValue();
            b0Var.remove(this.f61600k.getClass().getName());
        }
        if (window != null) {
            u(window);
        }
        C5731j.d();
    }

    public static p352r2.f v(Context context) {
        p352r2.f fVar;
        p352r2.f fVar2;
        if (Build.VERSION.SDK_INT >= 33 || (fVar = p212k.f.f61553c) == null) {
            return null;
        }
        p352r2.f fVarB = f.b(context.getApplicationContext().getResources().getConfiguration());
        LocaleList localeList = fVar.f74669a.f74671a;
        if (localeList.isEmpty()) {
            fVar2 = p352r2.f.f74668b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (i10 < fVarB.f74669a.f74671a.size() + localeList.size()) {
                Locale locale = i10 < localeList.size() ? localeList.get(i10) : fVarB.f74669a.f74671a.get(i10 - localeList.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i10++;
            }
            fVar2 = new p352r2.f(new p352r2.h(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return fVar2.f74669a.f74671a.isEmpty() ? fVarB : fVar2;
    }

    public static Configuration z(Context context, int i10, p352r2.f fVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (fVar != null) {
            f.d(configuration2, fVar);
        }
        return configuration2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0 A[RETURN] */
    public final boolean A(KeyEvent keyEvent) {
        int keyCode;
        m mVarF;
        D d10;
        boolean z10;
        boolean zC;
        boolean zM;
        AudioManager audioManager;
        m mVarF2;
        Object obj = this.f61600k;
        if (((obj instanceof InterfaceC6763g) || (obj instanceof r)) && this.f61614x.getDecorView() != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
        }
        if (keyEvent.getKeyCode() == 82) {
            C0735h c0735h = this.f61616y;
            Window.Callback callback = this.f61614x.getCallback();
            c0735h.getClass();
            try {
                c0735h.f61627d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                c0735h.f61627d = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.f61607q0 = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                mVarF2 = F(0);
                                if (!mVarF2.f61649m) {
                                    M(mVarF2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.f61586W == null) {
                                mVarF = F(0);
                                d10 = this.f61583T;
                                Context context = this.l;
                                if (d10 != null || !d10.a() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                    z10 = mVarF.f61649m;
                                    if (!z10 || mVarF.l) {
                                        y(mVarF, true);
                                        zC = z10;
                                    } else if (mVarF.f61648k) {
                                        if (mVarF.f61651o) {
                                            mVarF.f61648k = false;
                                            zM = M(mVarF, keyEvent);
                                        } else {
                                            zM = true;
                                        }
                                        if (zM) {
                                            K(mVarF, keyEvent);
                                            zC = true;
                                        } else {
                                            zC = false;
                                        }
                                    } else {
                                        zC = false;
                                    }
                                } else if (this.f61583T.e()) {
                                    zC = this.f61583T.c();
                                } else if (this.f61610t0 || !M(mVarF, keyEvent)) {
                                    zC = false;
                                } else {
                                    zC = this.f61583T.d();
                                }
                                if (zC && (audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO)) != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (J()) {
                        return false;
                    }
                }
            } catch (Throwable th2) {
                c0735h.f61627d = false;
                throw th2;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.f61607q0 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        mVarF2 = F(0);
                        if (!mVarF2.f61649m) {
                            M(mVarF2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f61586W == null) {
                        mVarF = F(0);
                        d10 = this.f61583T;
                        Context context2 = this.l;
                        if (d10 != null) {
                            z10 = mVarF.f61649m;
                            if (z10) {
                                y(mVarF, true);
                                zC = z10;
                            } else {
                                y(mVarF, true);
                                zC = z10;
                            }
                        } else {
                            z10 = mVarF.f61649m;
                            if (z10) {
                                y(mVarF, true);
                                zC = z10;
                            } else {
                                y(mVarF, true);
                                zC = z10;
                            }
                        }
                        if (zC) {
                            audioManager.playSoundEffect(0);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (J()) {
                return false;
            }
        }
        return true;
    }

    public final void B(int i10) {
        m mVarF = F(i10);
        if (mVarF.f61645h != null) {
            Bundle bundle = new Bundle();
            mVarF.f61645h.u(bundle);
            if (bundle.size() > 0) {
                mVarF.f61652p = bundle;
            }
            mVarF.f61645h.y();
            mVarF.f61645h.clear();
        }
        mVarF.f61651o = true;
        mVarF.f61650n = true;
        if ((i10 == 108 || i10 == 0) && this.f61583T != null) {
            m mVarF2 = F(0);
            mVarF2.f61648k = false;
            M(mVarF2, null);
        }
    }

    public final void C() {
        ViewGroup viewGroup;
        if (this.f61592c0) {
            return;
        }
        int[] iArr = p191j.a.f59953j;
        Context context = this.l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(BR.downloaded)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            n(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(BR.downloaded, false)) {
            n(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(BR.drawableResId, false)) {
            n(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(BR.duration, false)) {
            n(10);
        }
        this.f61602l0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        D();
        this.f61614x.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f61603m0) {
            viewGroup = this.f61601k0 ? (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f61602l0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f61599j0 = false;
            this.f61598i0 = false;
        } else if (this.f61598i0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new p289o.d(context, typedValue.resourceId) : context).inflate(com.apple.android.music.R.layout.abc_screen_toolbar, (ViewGroup) null);
            D d10 = (D) viewGroup.findViewById(com.apple.android.music.R.id.decor_content_parent);
            this.f61583T = d10;
            d10.setWindowCallback(this.f61614x.getCallback());
            if (this.f61599j0) {
                this.f61583T.h(109);
            }
            if (this.f61596g0) {
                this.f61583T.h(2);
            }
            if (this.f61597h0) {
                this.f61583T.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb2.append(this.f61598i0);
            sb2.append(", windowActionBarOverlay: ");
            sb2.append(this.f61599j0);
            sb2.append(", android:windowIsFloating: ");
            sb2.append(this.f61602l0);
            sb2.append(", windowActionModeOverlay: ");
            sb2.append(this.f61601k0);
            sb2.append(", windowNoTitle: ");
            throw new IllegalArgumentException(C1340h.b(sb2, this.f61603m0, " }"));
        }
        p212k.i iVar = new p212k.i();
        iVar.f61654a = this;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(viewGroup, iVar);
        if (this.f61583T == null) {
            this.f61594e0 = (TextView) viewGroup.findViewById(com.apple.android.music.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.apple.android.music.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f61614x.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f61614x.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new p212k.j(this));
        this.f61593d0 = viewGroup;
        Object obj = this.f61600k;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f61582Q;
        if (!TextUtils.isEmpty(title)) {
            D d11 = this.f61583T;
            if (d11 != null) {
                d11.setWindowTitle(title);
            } else {
                p212k.a aVar = this.f61580L;
                if (aVar != null) {
                    aVar.w(title);
                } else {
                    TextView textView = this.f61594e0;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f61593d0.findViewById(R.id.content);
        View decorView = this.f61614x.getDecorView();
        contentFrameLayout2.f29604g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(BR.elapsedTimeFormatted)) {
            typedArrayObtainStyledAttributes2.getValue(BR.elapsedTimeFormatted, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f61592c0 = true;
        m mVarF = F(0);
        if (this.f61610t0 || mVarF.f61645h != null) {
            return;
        }
        H(108);
    }

    public final void D() {
        if (this.f61614x == null) {
            Object obj = this.f61600k;
            if (obj instanceof Activity) {
                u(((Activity) obj).getWindow());
            }
        }
        if (this.f61614x == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final j E(Context context) {
        if (this.f61618z0 == null) {
            if (x.f61691d == null) {
                Context applicationContext = context.getApplicationContext();
                x.f61691d = new x(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f61618z0 = new k(x.f61691d);
        }
        return this.f61618z0;
    }

    public final m F(int i10) {
        m[] mVarArr = this.f61605o0;
        if (mVarArr == null || mVarArr.length <= i10) {
            m[] mVarArr2 = new m[i10 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.f61605o0 = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i10];
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m();
        mVar2.f61638a = i10;
        mVar2.f61650n = false;
        mVarArr[i10] = mVar2;
        return mVar2;
    }

    public final void G() {
        C();
        if (this.f61598i0 && this.f61580L == null) {
            Object obj = this.f61600k;
            if (obj instanceof Activity) {
                this.f61580L = new y((Activity) obj, this.f61599j0);
            } else if (obj instanceof Dialog) {
                this.f61580L = new y((Dialog) obj);
            }
            p212k.a aVar = this.f61580L;
            if (aVar != null) {
                aVar.l(this.f61573E0);
            }
        }
    }

    public final void H(int i10) {
        this.f61571C0 = (1 << i10) | this.f61571C0;
        if (this.f61570B0) {
            return;
        }
        View decorView = this.f61614x.getDecorView();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        decorView.postOnAnimation(this.f61572D0);
        this.f61570B0 = true;
    }

    public final int I(Context context, int i10) {
        if (i10 != -100) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f61569A0 == null) {
                            this.f61569A0 = new i(context);
                        }
                        return this.f61569A0.c();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return E(context).c();
                }
            }
            return i10;
        }
        return -1;
    }

    public final boolean J() {
        boolean z10 = this.f61607q0;
        this.f61607q0 = false;
        m mVarF = F(0);
        if (!mVarF.f61649m) {
            p289o.b bVar = this.f61586W;
            if (bVar != null) {
                bVar.c();
                return true;
            }
            G();
            p212k.a aVar = this.f61580L;
            if (aVar == null || !aVar.b()) {
                return false;
            }
        } else if (!z10) {
            y(mVarF, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        if (r3.f29419f.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(k.h.m r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p212k.h.K(k.h$m, android.view.KeyEvent):void");
    }

    public final boolean L(m mVar, int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mVar.f61648k || M(mVar, keyEvent)) && (fVar = mVar.f61645h) != null) {
            return fVar.performShortcut(i10, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    public final boolean M(m mVar, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        D d10;
        D d11;
        Resources.Theme themeNewTheme;
        D d12;
        D d13;
        if (!this.f61610t0) {
            if (mVar.f61648k) {
                return true;
            }
            m mVar2 = this.f61606p0;
            if (mVar2 != null && mVar2 != mVar) {
                y(mVar2, false);
            }
            Window.Callback callback = this.f61614x.getCallback();
            int i10 = mVar.f61638a;
            if (callback != null) {
                mVar.f61644g = callback.onCreatePanelView(i10);
            }
            boolean z10 = i10 == 0 || i10 == 108;
            if (z10 && (d13 = this.f61583T) != null) {
                d13.f();
            }
            if (mVar.f61644g == null && (!z10 || !(this.f61580L instanceof v))) {
                androidx.appcompat.view.menu.f fVar2 = mVar.f61645h;
                if (fVar2 == null || mVar.f61651o) {
                    if (fVar2 == null) {
                        Context context = this.l;
                        if ((i10 == 0 || i10 == 108) && this.f61583T != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.apple.android.music.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.apple.android.music.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.apple.android.music.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                p289o.d dVar = new p289o.d(context, 0);
                                dVar.getTheme().setTo(themeNewTheme);
                                context = dVar;
                            }
                        }
                        androidx.appcompat.view.menu.f fVar3 = new androidx.appcompat.view.menu.f(context);
                        fVar3.f29433e = this;
                        androidx.appcompat.view.menu.f fVar4 = mVar.f61645h;
                        if (fVar3 != fVar4) {
                            if (fVar4 != null) {
                                fVar4.r(mVar.f61646i);
                            }
                            mVar.f61645h = fVar3;
                            androidx.appcompat.view.menu.d dVar2 = mVar.f61646i;
                            if (dVar2 != null) {
                                fVar3.b(dVar2, fVar3.f29429a);
                            }
                        }
                        if (mVar.f61645h != null) {
                            if (z10 && (d11 = this.f61583T) != null) {
                                if (this.f61584U == null) {
                                    this.f61584U = new c();
                                }
                                d11.b(mVar.f61645h, this.f61584U);
                            }
                            mVar.f61645h.y();
                            if (callback.onCreatePanelMenu(i10, mVar.f61645h)) {
                                mVar.f61651o = false;
                            } else {
                                fVar = mVar.f61645h;
                                if (fVar != null) {
                                    if (fVar != null) {
                                        fVar.r(mVar.f61646i);
                                    }
                                    mVar.f61645h = null;
                                }
                                if (z10 && (d10 = this.f61583T) != null) {
                                    d10.b(null, this.f61584U);
                                }
                            }
                        }
                    } else {
                        if (z10) {
                            if (this.f61584U == null) {
                                this.f61584U = new c();
                            }
                            d11.b(mVar.f61645h, this.f61584U);
                        }
                        mVar.f61645h.y();
                        if (callback.onCreatePanelMenu(i10, mVar.f61645h)) {
                            fVar = mVar.f61645h;
                            if (fVar != null) {
                                if (fVar != null) {
                                    fVar.r(mVar.f61646i);
                                }
                                mVar.f61645h = null;
                            }
                            if (z10) {
                                d10.b(null, this.f61584U);
                            }
                        } else {
                            mVar.f61651o = false;
                        }
                    }
                }
                mVar.f61645h.y();
                Bundle bundle = mVar.f61652p;
                if (bundle != null) {
                    mVar.f61645h.s(bundle);
                    mVar.f61652p = null;
                }
                if (!callback.onPreparePanel(0, mVar.f61644g, mVar.f61645h)) {
                    if (z10 && (d12 = this.f61583T) != null) {
                        d12.b(null, this.f61584U);
                    }
                    mVar.f61645h.x();
                    return false;
                }
                mVar.f61645h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                mVar.f61645h.x();
            }
            mVar.f61648k = true;
            mVar.l = false;
            this.f61606p0 = mVar;
            return true;
        }
        return false;
    }

    public final void N() {
        if (this.f61592c0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void O() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z10 = false;
            if (this.f61578I0 != null && (F(0).f61649m || this.f61586W != null)) {
                z10 = true;
            }
            if (z10 && this.f61579J0 == null) {
                this.f61579J0 = g.b(this.f61578I0, this);
            } else {
                if (z10 || (onBackInvokedCallback = this.f61579J0) == null) {
                    return;
                }
                g.c(this.f61578I0, onBackInvokedCallback);
                this.f61579J0 = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        m mVar;
        Window.Callback callback = this.f61614x.getCallback();
        if (callback != null && !this.f61610t0) {
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            m[] mVarArr = this.f61605o0;
            int length = mVarArr != null ? mVarArr.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                mVar = mVarArr[i10];
                if (mVar != null && mVar.f61645h == fVarK) {
                    if (mVar != null) {
                        return callback.onMenuItemSelected(mVar.f61638a, menuItem);
                    }
                }
            }
            mVar = null;
            if (mVar != null) {
                return callback.onMenuItemSelected(mVar.f61638a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        D d10 = this.f61583T;
        if (d10 == null || !d10.a() || (ViewConfiguration.get(this.l).hasPermanentMenuKey() && !this.f61583T.g())) {
            m mVarF = F(0);
            mVarF.f61650n = true;
            y(mVarF, false);
            K(mVarF, null);
            return;
        }
        Window.Callback callback = this.f61614x.getCallback();
        if (this.f61583T.e()) {
            this.f61583T.c();
            if (this.f61610t0) {
                return;
            }
            callback.onPanelClosed(108, F(0).f61645h);
            return;
        }
        if (callback == null || this.f61610t0) {
            return;
        }
        if (this.f61570B0 && (1 & this.f61571C0) != 0) {
            View decorView = this.f61614x.getDecorView();
            a aVar = this.f61572D0;
            decorView.removeCallbacks(aVar);
            aVar.run();
        }
        m mVarF2 = F(0);
        androidx.appcompat.view.menu.f fVar2 = mVarF2.f61645h;
        if (fVar2 == null || mVarF2.f61651o || !callback.onPreparePanel(0, mVarF2.f61644g, fVar2)) {
            return;
        }
        callback.onMenuOpened(108, mVarF2.f61645h);
        this.f61583T.d();
    }

    @Override // p212k.f
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        ((ViewGroup) this.f61593d0.findViewById(R.id.content)).addView(view, layoutParams);
        this.f61616y.a(this.f61614x.getCallback());
    }

    @Override // p212k.f
    public final boolean d() {
        return t(true, true);
    }

    @Override // p212k.f
    public final <T extends View> T e(int i10) {
        C();
        return (T) this.f61614x.findViewById(i10);
    }

    @Override // p212k.f
    public final Context f() {
        return this.l;
    }

    @Override // p212k.f
    public final void g() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.l);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            boolean z10 = layoutInflaterFrom.getFactory2() instanceof h;
        }
    }

    @Override // p212k.f
    public final void h() {
        if (this.f61580L != null) {
            G();
            if (this.f61580L.f()) {
                return;
            }
            H(0);
        }
    }

    @Override // p212k.f
    public final void j() {
        String strC;
        this.f61608r0 = true;
        t(false, true);
        D();
        Object obj = this.f61600k;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = p215k2.i.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                p212k.a aVar = this.f61580L;
                if (aVar == null) {
                    this.f61573E0 = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (p212k.f.f61558h) {
                p212k.f.m(this);
                p212k.f.f61557g.add(new WeakReference<>(this));
            }
        }
        this.f61611u0 = new Configuration(this.l.getResources().getConfiguration());
        this.f61609s0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p212k.f
    public final void k() {
        if (this.f61600k instanceof Activity) {
            synchronized (p212k.f.f61558h) {
                p212k.f.m(this);
            }
        }
        if (this.f61570B0) {
            this.f61614x.getDecorView().removeCallbacks(this.f61572D0);
        }
        this.f61610t0 = true;
        if (this.f61612v0 != -100) {
            Object obj = this.f61600k;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f61566K0.put(this.f61600k.getClass().getName(), Integer.valueOf(this.f61612v0));
            } else {
                f61566K0.remove(this.f61600k.getClass().getName());
            }
        } else {
            f61566K0.remove(this.f61600k.getClass().getName());
        }
        p212k.a aVar = this.f61580L;
        if (aVar != null) {
            aVar.h();
        }
        k kVar = this.f61618z0;
        if (kVar != null) {
            kVar.a();
        }
        i iVar = this.f61569A0;
        if (iVar != null) {
            iVar.a();
        }
    }

    @Override // p212k.f
    public final void l() {
        G();
        p212k.a aVar = this.f61580L;
        if (aVar != null) {
            aVar.u(false);
        }
    }

    @Override // p212k.f
    public final boolean n(int i10) {
        if (i10 == 8) {
            i10 = 108;
        } else if (i10 == 9) {
            i10 = 109;
        }
        if (this.f61603m0 && i10 == 108) {
            return false;
        }
        if (this.f61598i0 && i10 == 1) {
            this.f61598i0 = false;
        }
        if (i10 == 1) {
            N();
            this.f61603m0 = true;
            return true;
        }
        if (i10 == 2) {
            N();
            this.f61596g0 = true;
            return true;
        }
        if (i10 == 5) {
            N();
            this.f61597h0 = true;
            return true;
        }
        if (i10 == 10) {
            N();
            this.f61601k0 = true;
            return true;
        }
        if (i10 == 108) {
            N();
            this.f61598i0 = true;
            return true;
        }
        if (i10 != 109) {
            return this.f61614x.requestFeature(i10);
        }
        N();
        this.f61599j0 = true;
        return true;
    }

    @Override // p212k.f
    public final void o(int i10) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.f61593d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.l).inflate(i10, viewGroup);
        this.f61616y.a(this.f61614x.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c5739s;
        if (this.f61577H0 == null) {
            int[] iArr = p191j.a.f59953j;
            Context context2 = this.l;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(BR.displayTextTitle);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f61577H0 = new t();
            } else {
                try {
                    this.f61577H0 = (t) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable unused) {
                    this.f61577H0 = new t();
                }
            }
        }
        t tVar = this.f61577H0;
        int i10 = c0.f68808a;
        tVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p191j.a.f59941A, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Context dVar = (resourceId == 0 || ((context instanceof p289o.d) && ((p289o.d) context).f66246a == resourceId)) ? context : new p289o.d(context, resourceId);
        str.getClass();
        View view2 = null;
        switch (str) {
            case "RatingBar":
                c5739s = new C5739s(dVar, attributeSet);
                break;
            case "CheckedTextView":
                c5739s = new C5728g(dVar, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                c5739s = new C5737p(dVar, attributeSet);
                break;
            case "TextView":
                c5739s = tVar.e(dVar, attributeSet);
                break;
            case "ImageButton":
                c5739s = new C5734m(dVar, attributeSet);
                break;
            case "SeekBar":
                c5739s = new C5741u(dVar, attributeSet);
                break;
            case "Spinner":
                c5739s = new C5744x(dVar, attributeSet);
                break;
            case "RadioButton":
                c5739s = tVar.d(dVar, attributeSet);
                break;
            case "ToggleButton":
                c5739s = new C(dVar, attributeSet);
                break;
            case "ImageView":
                c5739s = new C5736o(dVar, attributeSet);
                break;
            case "AutoCompleteTextView":
                c5739s = tVar.a(dVar, attributeSet);
                break;
            case "CheckBox":
                c5739s = tVar.c(dVar, attributeSet);
                break;
            case "EditText":
                c5739s = new C5732k(dVar, attributeSet);
                break;
            case "Button":
                c5739s = tVar.b(dVar, attributeSet);
                break;
            default:
                c5739s = null;
                break;
        }
        if (c5739s == null && context != dVar) {
            Object[] objArr = tVar.f61667a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = dVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr = t.f61665d;
                        if (i11 < 3) {
                            View viewF = tVar.f(dVar, str, strArr[i11]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i11++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = tVar.f(dVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused2) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            c5739s = view2;
        }
        if (c5739s != null) {
            Context context3 = c5739s.getContext();
            if ((context3 instanceof ContextWrapper) && c5739s.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, t.f61664c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c5739s.setOnClickListener(new t.a(c5739s, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return c5739s;
    }

    @Override // p212k.f
    public final void p(View view) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.f61593d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f61616y.a(this.f61614x.getCallback());
    }

    @Override // p212k.f
    public final void q(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        ViewGroup viewGroup = (ViewGroup) this.f61593d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f61616y.a(this.f61614x.getCallback());
    }

    @Override // p212k.f
    public final void r(CharSequence charSequence) {
        this.f61582Q = charSequence;
        D d10 = this.f61583T;
        if (d10 != null) {
            d10.setWindowTitle(charSequence);
            return;
        }
        p212k.a aVar = this.f61580L;
        if (aVar != null) {
            aVar.w(charSequence);
            return;
        }
        TextView textView = this.f61594e0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, k.e] */
    @Override // p212k.f
    public final p289o.b s(o.b.a aVar) {
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        p289o.b bVar = this.f61586W;
        if (bVar != null) {
            bVar.c();
        }
        d dVar = new d(aVar);
        G();
        p212k.a aVar2 = this.f61580L;
        ?? r10 = this.f61576H;
        if (aVar2 != null) {
            p289o.b bVarX = aVar2.x(dVar);
            this.f61586W = bVarX;
            if (bVarX != null && r10 != 0) {
                r10.g(bVarX);
            }
        }
        if (this.f61586W == null) {
            Q q2 = this.f61590a0;
            if (q2 != null) {
                q2.b();
            }
            p289o.b bVar2 = this.f61586W;
            if (bVar2 != null) {
                bVar2.c();
            }
            if (r10 != 0) {
                boolean z10 = this.f61610t0;
            }
            if (this.f61587X == null) {
                boolean z11 = this.f61602l0;
                Context context = this.l;
                if (z11) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(com.apple.android.music.R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        p289o.d dVar2 = new p289o.d(context, 0);
                        dVar2.getTheme().setTo(themeNewTheme);
                        context = dVar2;
                    }
                    this.f61587X = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.apple.android.music.R.attr.actionModePopupWindowStyle);
                    this.f61588Y = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    this.f61588Y.setContentView(this.f61587X);
                    this.f61588Y.setWidth(-1);
                    context.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarSize, typedValue, true);
                    this.f61587X.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    this.f61588Y.setHeight(-2);
                    this.f61589Z = new p212k.k(this);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f61593d0.findViewById(com.apple.android.music.R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        G();
                        p212k.a aVar3 = this.f61580L;
                        Context contextE = aVar3 != null ? aVar3.e() : null;
                        if (contextE != null) {
                            context = contextE;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        this.f61587X = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f61587X != null) {
                Q q10 = this.f61590a0;
                if (q10 != null) {
                    q10.b();
                }
                this.f61587X.h();
                Context context2 = this.f61587X.getContext();
                ActionBarContextView actionBarContextView = this.f61587X;
                p289o.e eVar = new p289o.e();
                eVar.f66251c = context2;
                eVar.f66252d = actionBarContextView;
                eVar.f66253e = dVar;
                androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(actionBarContextView.getContext());
                fVar.l = 1;
                eVar.f66256h = fVar;
                fVar.f29433e = eVar;
                if (dVar.f61622a.G(eVar, fVar)) {
                    eVar.i();
                    this.f61587X.f(eVar);
                    this.f61586W = eVar;
                    if (this.f61592c0 && (viewGroup = this.f61593d0) != null && viewGroup.isLaidOut()) {
                        this.f61587X.setAlpha(0.0f);
                        Q qB = E.b(this.f61587X);
                        qB.a(1.0f);
                        this.f61590a0 = qB;
                        qB.d(new p212k.l(this));
                    } else {
                        this.f61587X.setAlpha(1.0f);
                        this.f61587X.setVisibility(0);
                        if (this.f61587X.getParent() instanceof View) {
                            View view = (View) this.f61587X.getParent();
                            WeakHashMap<View, Q> weakHashMap = E.f82782a;
                            E.c.b(view);
                        }
                    }
                    if (this.f61588Y != null) {
                        this.f61614x.getDecorView().post(this.f61589Z);
                    }
                } else {
                    this.f61586W = null;
                }
            }
            p289o.b bVar3 = this.f61586W;
            if (bVar3 != null && r10 != 0) {
                r10.g(bVar3);
            }
            O();
            this.f61586W = this.f61586W;
        }
        O();
        return this.f61586W;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t(boolean z10, boolean z11) {
        int i10;
        boolean z12;
        if (this.f61610t0) {
            return false;
        }
        int i11 = this.f61612v0;
        if (i11 == -100) {
            i11 = p212k.f.f61552b;
        }
        Context context = this.l;
        int I10 = I(context, i11);
        p352r2.f fVarV = Build.VERSION.SDK_INT < 33 ? v(context) : null;
        if (!z11 && fVarV != null) {
            fVarV = f.b(context.getResources().getConfiguration());
        }
        Configuration configurationZ = z(context, I10, fVarV, null, false);
        boolean z13 = this.f61617y0;
        Object obj = this.f61600k;
        boolean z14 = true;
        if (z13 || !(obj instanceof Activity)) {
            this.f61617y0 = true;
            i10 = this.f61615x0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i10 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.f61615x0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.f61615x0 = 0;
                }
                this.f61617y0 = true;
                i10 = this.f61615x0;
            }
        }
        Configuration configuration = this.f61611u0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i12 = configuration.uiMode & 48;
        int i13 = configurationZ.uiMode & 48;
        p352r2.f fVarB = f.b(configuration);
        p352r2.f fVarB2 = fVarV == null ? null : f.b(configurationZ);
        int i14 = i12 != i13 ? 512 : 0;
        if (fVarB2 != null && !fVarB.equals(fVarB2)) {
            i14 |= 8196;
        }
        if (((~i10) & i14) != 0 && z10 && this.f61608r0 && ((f61568M0 || this.f61609s0) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z12 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i14 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationZ.getLayoutDirection());
                }
                activity.recreate();
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12 || i14 == 0) {
            z14 = z12;
        } else {
            boolean z15 = (i14 & i10) == i14;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i13;
            if (fVarB2 != null) {
                f.d(configuration2, fVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i15 = this.f61613w0;
            if (i15 != 0) {
                context.setTheme(i15);
                context.getTheme().applyStyle(this.f61613w0, true);
            }
            if (z15 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof androidx.lifecycle.C) {
                    if (((androidx.lifecycle.C) activity2).getLifecycle().b().a(AbstractC2922u.b.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f61609s0 && !this.f61610t0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z14 && (obj instanceof p212k.d)) {
            if ((i14 & 512) != 0) {
                ((p212k.d) obj).getClass();
            }
            if ((i14 & 4) != 0) {
                ((p212k.d) obj).getClass();
            }
        }
        if (fVarB2 != null) {
            f.c(f.b(context.getResources().getConfiguration()));
        }
        if (i11 == 0) {
            E(context).e();
        } else {
            k kVar = this.f61618z0;
            if (kVar != null) {
                kVar.a();
            }
        }
        if (i11 == 3) {
            if (this.f61569A0 == null) {
                this.f61569A0 = new i(context);
            }
            this.f61569A0.e();
        } else {
            i iVar = this.f61569A0;
            if (iVar != null) {
                iVar.a();
            }
        }
        return z14;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void u(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f61614x != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C0735h) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C0735h c0735h = new C0735h(callback);
        this.f61616y = c0735h;
        window.setCallback(c0735h);
        X xE = X.e(this.l, null, f61567L0);
        Drawable drawableC = xE.c(0);
        if (drawableC != null) {
            window.setBackgroundDrawable(drawableC);
        }
        xE.g();
        this.f61614x = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f61578I0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f61579J0) != null) {
            g.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f61579J0 = null;
        }
        Object obj = this.f61600k;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f61578I0 = g.a(activity);
            } else {
                this.f61578I0 = null;
            }
        } else {
            this.f61578I0 = null;
        }
        O();
    }

    public final void w(int i10, m mVar, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (mVar == null && i10 >= 0) {
                m[] mVarArr = this.f61605o0;
                if (i10 < mVarArr.length) {
                    mVar = mVarArr[i10];
                }
            }
            if (mVar != null) {
                fVar = mVar.f61645h;
            }
        }
        if ((mVar == null || mVar.f61649m) && !this.f61610t0) {
            C0735h c0735h = this.f61616y;
            Window.Callback callback = this.f61614x.getCallback();
            c0735h.getClass();
            try {
                c0735h.f61628e = true;
                callback.onPanelClosed(i10, fVar);
            } finally {
                c0735h.f61628e = false;
            }
        }
    }

    public final void x(androidx.appcompat.view.menu.f fVar) {
        if (this.f61604n0) {
            return;
        }
        this.f61604n0 = true;
        this.f61583T.l();
        Window.Callback callback = this.f61614x.getCallback();
        if (callback != null && !this.f61610t0) {
            callback.onPanelClosed(108, fVar);
        }
        this.f61604n0 = false;
    }

    public final void y(m mVar, boolean z10) {
        l lVar;
        D d10;
        if (z10 && mVar.f61638a == 0 && (d10 = this.f61583T) != null && d10.e()) {
            x(mVar.f61645h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.l.getSystemService("window");
        if (windowManager != null && mVar.f61649m && (lVar = mVar.f61642e) != null) {
            windowManager.removeView(lVar);
            if (z10) {
                w(mVar.f61638a, mVar, null);
            }
        }
        mVar.f61648k = false;
        mVar.l = false;
        mVar.f61649m = false;
        mVar.f61643f = null;
        mVar.f61650n = true;
        if (this.f61606p0 == mVar) {
            this.f61606p0 = null;
        }
        if (mVar.f61638a == 0) {
            O();
        }
    }

    /* JADX INFO: renamed from: k.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0735h extends p289o.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public v.e f61625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f61626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f61628e;

        public C0735h(Window.Callback callback) {
            super(callback);
        }

        public final void a(Window.Callback callback) {
            try {
                this.f61626c = true;
                callback.onContentChanged();
            } finally {
                this.f61626c = false;
            }
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z10 = this.f61627d;
            Window.Callback callback = this.f66310a;
            if (z10) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            return h.this.A(keyEvent) || callback.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!this.f66310a.dispatchKeyShortcutEvent(keyEvent)) {
                int keyCode = keyEvent.getKeyCode();
                h hVar = h.this;
                hVar.G();
                p212k.a aVar = hVar.f61580L;
                if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                    m mVar = hVar.f61606p0;
                    if (mVar == null || !hVar.L(mVar, keyEvent.getKeyCode(), keyEvent)) {
                        if (hVar.f61606p0 == null) {
                            m mVarF = hVar.F(0);
                            hVar.M(mVarF, keyEvent);
                            boolean zL = hVar.L(mVarF, keyEvent.getKeyCode(), keyEvent);
                            mVarF.f61648k = false;
                            if (zL) {
                            }
                        }
                        return false;
                    }
                    m mVar2 = hVar.f61606p0;
                    if (mVar2 != null) {
                        mVar2.l = true;
                        return true;
                    }
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
            if (this.f61626c) {
                this.f66310a.onContentChanged();
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return this.f66310a.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public final View onCreatePanelView(int i10) {
            v.e eVar = this.f61625b;
            if (eVar != null) {
                View view = i10 == 0 ? new View(v.this.f61673a.f29828a.getContext()) : null;
                if (view != null) {
                    return view;
                }
            }
            return this.f66310a.onCreatePanelView(i10);
        }

        @Override // p289o.i, android.view.Window.Callback
        public final boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h hVar = h.this;
            if (i10 == 108) {
                hVar.G();
                p212k.a aVar = hVar.f61580L;
                if (aVar != null) {
                    aVar.c(true);
                }
            } else {
                hVar.getClass();
            }
            return true;
        }

        @Override // p289o.i, android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            if (this.f61628e) {
                this.f66310a.onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            h hVar = h.this;
            if (i10 == 108) {
                hVar.G();
                p212k.a aVar = hVar.f61580L;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i10 != 0) {
                hVar.getClass();
                return;
            }
            m mVarF = hVar.F(i10);
            if (mVarF.f61649m) {
                hVar.y(mVarF, false);
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i10 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.f29450x = true;
            }
            v.e eVar = this.f61625b;
            if (eVar != null && i10 == 0) {
                v vVar = v.this;
                if (!vVar.f61676d) {
                    vVar.f61673a.l = true;
                    vVar.f61676d = true;
                }
            }
            boolean zOnPreparePanel = this.f66310a.onPreparePanel(i10, view, menu);
            if (fVar != null) {
                fVar.f29450x = false;
            }
            return zOnPreparePanel;
        }

        @Override // p289o.i, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.f fVar = h.this.F(0).f61645h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            h hVar = h.this;
            if (!hVar.f61591b0 || i10 != 0) {
                return o.i.a.b(this.f66310a, callback, i10);
            }
            o.f.a aVar = new o.f.a(hVar.l, callback);
            p289o.b bVarS = hVar.s(aVar);
            if (bVarS != null) {
                return aVar.a(bVarS);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
