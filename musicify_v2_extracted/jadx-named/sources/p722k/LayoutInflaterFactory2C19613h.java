package p722k;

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
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C8604d;
import androidx.appcompat.view.menu.C8604d.a;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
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
import p041Bj.C0433a;
import p108F.C1202b0;
import p195J3.C2501h;
import p234L0.C3408a;
import p315P0.C4569o;
import p701j.C19253a;
import p725k2.C19649i;
import p784o.AbstractC20923b;
import p784o.C20925d;
import p784o.C20926e;
import p784o.C20927f;
import p784o.C20928g;
import p784o.WindowCallbackC20930i;
import p821q.C21675C;
import p821q.C21695X;
import p821q.C21703c0;
import p821q.C21709g;
import p821q.C21712j;
import p821q.C21713k;
import p821q.C21715m;
import p821q.C21717o;
import p821q.C21718p;
import p821q.C21721s;
import p821q.C21723u;
import p821q.C21726x;
import p821q.InterfaceC21676D;
import p843r2.C22905f;
import p843r2.C22907h;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.InterfaceC24885g;

/* JADX INFO: renamed from: k.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C19613h extends AbstractC19611f implements C8606f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: K0 */
    public static final C1202b0<String, Integer> f63164K0 = new C1202b0<>();

    /* JADX INFO: renamed from: L0 */
    public static final int[] f63165L0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: M0 */
    public static final boolean f63166M0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A0 */
    public i f63167A0;

    /* JADX INFO: renamed from: B0 */
    public boolean f63168B0;

    /* JADX INFO: renamed from: C0 */
    public int f63169C0;

    /* JADX INFO: renamed from: E0 */
    public boolean f63171E0;

    /* JADX INFO: renamed from: F0 */
    public Rect f63172F0;

    /* JADX INFO: renamed from: G0 */
    public Rect f63173G0;

    /* JADX INFO: renamed from: H */
    public final Object f63174H;

    /* JADX INFO: renamed from: H0 */
    public C19625t f63175H0;

    /* JADX INFO: renamed from: I0 */
    public OnBackInvokedDispatcher f63176I0;

    /* JADX INFO: renamed from: J0 */
    public OnBackInvokedCallback f63177J0;

    /* JADX INFO: renamed from: L */
    public AbstractC19606a f63178L;

    /* JADX INFO: renamed from: M */
    public C20928g f63179M;

    /* JADX INFO: renamed from: Q */
    public CharSequence f63180Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC21676D f63181T;

    /* JADX INFO: renamed from: U */
    public c f63182U;

    /* JADX INFO: renamed from: V */
    public n f63183V;

    /* JADX INFO: renamed from: W */
    public AbstractC20923b f63184W;

    /* JADX INFO: renamed from: X */
    public ActionBarContextView f63185X;

    /* JADX INFO: renamed from: Y */
    public PopupWindow f63186Y;

    /* JADX INFO: renamed from: Z */
    public RunnableC19616k f63187Z;

    /* JADX INFO: renamed from: c0 */
    public boolean f63190c0;

    /* JADX INFO: renamed from: d0 */
    public ViewGroup f63191d0;

    /* JADX INFO: renamed from: e0 */
    public TextView f63192e0;

    /* JADX INFO: renamed from: f0 */
    public View f63193f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f63194g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f63195h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f63196i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f63197j0;

    /* JADX INFO: renamed from: k */
    public final Object f63198k;

    /* JADX INFO: renamed from: k0 */
    public boolean f63199k0;

    /* JADX INFO: renamed from: l */
    public final Context f63200l;

    /* JADX INFO: renamed from: l0 */
    public boolean f63201l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f63202m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f63203n0;

    /* JADX INFO: renamed from: o0 */
    public m[] f63204o0;

    /* JADX INFO: renamed from: p0 */
    public m f63205p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f63206q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f63207r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f63208s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f63209t0;

    /* JADX INFO: renamed from: u0 */
    public Configuration f63210u0;

    /* JADX INFO: renamed from: v0 */
    public final int f63211v0;

    /* JADX INFO: renamed from: w0 */
    public int f63212w0;

    /* JADX INFO: renamed from: x */
    public Window f63213x;

    /* JADX INFO: renamed from: x0 */
    public int f63214x0;

    /* JADX INFO: renamed from: y */
    public h f63215y;

    /* JADX INFO: renamed from: y0 */
    public boolean f63216y0;

    /* JADX INFO: renamed from: z0 */
    public k f63217z0;

    /* JADX INFO: renamed from: a0 */
    public C24873Q f63188a0 = null;

    /* JADX INFO: renamed from: b0 */
    public final boolean f63189b0 = true;

    /* JADX INFO: renamed from: D0 */
    public final a f63170D0 = new a();

    /* JADX INFO: renamed from: k.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if ((layoutInflaterFactory2C19613h.f63169C0 & 1) != 0) {
                layoutInflaterFactory2C19613h.m26128B(0);
            }
            if ((layoutInflaterFactory2C19613h.f63169C0 & 4096) != 0) {
                layoutInflaterFactory2C19613h.m26128B(108);
            }
            layoutInflaterFactory2C19613h.f63168B0 = false;
            layoutInflaterFactory2C19613h.f63169C0 = 0;
        }
    }

    /* JADX INFO: renamed from: k.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: k.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC8610j.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: c */
        public final void mo11260c(C8606f c8606f, boolean z10) {
            LayoutInflaterFactory2C19613h.this.m26145x(c8606f);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: d */
        public final boolean mo11261d(C8606f c8606f) {
            Window.Callback callback = LayoutInflaterFactory2C19613h.this.f63213x.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, c8606f);
            return true;
        }
    }

    /* JADX INFO: renamed from: k.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements AbstractC20923b.a {

        /* JADX INFO: renamed from: a */
        public final AbstractC20923b.a f63221a;

        /* JADX INFO: renamed from: k.h$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends C4569o {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ d f63223b;

            public a(d dVar) {
                super(11);
                this.f63223b = dVar;
            }

            @Override // p943x2.InterfaceC24874S
            /* JADX INFO: renamed from: b */
            public final void mo11379b() {
                d dVar = this.f63223b;
                LayoutInflaterFactory2C19613h.this.f63185X.setVisibility(8);
                LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
                PopupWindow popupWindow = layoutInflaterFactory2C19613h.f63186Y;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C19613h.f63185X.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C19613h.f63185X.getParent();
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    C24861E.c.m30931b(view);
                }
                layoutInflaterFactory2C19613h.f63185X.m11276h();
                layoutInflaterFactory2C19613h.f63188a0.m30973d(null);
                layoutInflaterFactory2C19613h.f63188a0 = null;
                ViewGroup viewGroup = layoutInflaterFactory2C19613h.f63191d0;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                C24861E.c.m30931b(viewGroup);
            }
        }

        public d(AbstractC20923b.a aVar) {
            this.f63221a = aVar;
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: G */
        public final boolean mo18968G(AbstractC20923b abstractC20923b, C8606f c8606f) {
            return this.f63221a.mo18968G(abstractC20923b, c8606f);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, k.e] */
        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: M */
        public final void mo18969M(AbstractC20923b abstractC20923b) {
            this.f63221a.mo18969M(abstractC20923b);
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if (layoutInflaterFactory2C19613h.f63186Y != null) {
                layoutInflaterFactory2C19613h.f63213x.getDecorView().removeCallbacks(layoutInflaterFactory2C19613h.f63187Z);
            }
            if (layoutInflaterFactory2C19613h.f63185X != null) {
                C24873Q c24873q = layoutInflaterFactory2C19613h.f63188a0;
                if (c24873q != null) {
                    c24873q.m30971b();
                }
                C24873Q c24873qM30917b = C24861E.m30917b(layoutInflaterFactory2C19613h.f63185X);
                c24873qM30917b.m30970a(0.0f);
                layoutInflaterFactory2C19613h.f63188a0 = c24873qM30917b;
                c24873qM30917b.m30973d(new a(this));
            }
            ?? r10 = layoutInflaterFactory2C19613h.f63174H;
            if (r10 != 0) {
                r10.mo15816p(layoutInflaterFactory2C19613h.f63184W);
            }
            layoutInflaterFactory2C19613h.f63184W = null;
            ViewGroup viewGroup = layoutInflaterFactory2C19613h.f63191d0;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(viewGroup);
            layoutInflaterFactory2C19613h.m26141O();
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: x */
        public final boolean mo18976x(AbstractC20923b abstractC20923b, C8606f c8606f) {
            ViewGroup viewGroup = LayoutInflaterFactory2C19613h.this.f63191d0;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(viewGroup);
            return this.f63221a.mo18976x(abstractC20923b, c8606f);
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: z0 */
        public final boolean mo18977z0(AbstractC20923b abstractC20923b, MenuItem menuItem) {
            return this.f63221a.mo18977z0(abstractC20923b, menuItem);
        }
    }

    /* JADX INFO: renamed from: k.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static boolean m26147a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* JADX INFO: renamed from: b */
        public static String m26148b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: renamed from: k.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static void m26149a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* JADX INFO: renamed from: b */
        public static C22905f m26150b(Configuration configuration) {
            return C22905f.m29232a(configuration.getLocales().toLanguageTags());
        }

        /* JADX INFO: renamed from: c */
        public static void m26151c(C22905f c22905f) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c22905f.f76387a.f76389a.toLanguageTags()));
        }

        /* JADX INFO: renamed from: d */
        public static void m26152d(Configuration configuration, C22905f c22905f) {
            configuration.setLocales(LocaleList.forLanguageTags(c22905f.f76387a.f76389a.toLanguageTags()));
        }
    }

    /* JADX INFO: renamed from: k.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m26153a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.window.OnBackInvokedCallback, k.p] */
        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m26154b(Object obj, final LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h) {
            Objects.requireNonNull(layoutInflaterFactory2C19613h);
            ?? r10 = new OnBackInvokedCallback() { // from class: k.p
                public final void onBackInvoked() {
                    layoutInflaterFactory2C19613h.m26136J();
                }
            };
            C19619n.m26164a(obj).registerOnBackInvokedCallback(1000000, r10);
            return r10;
        }

        /* JADX INFO: renamed from: c */
        public static void m26155c(Object obj, Object obj2) {
            C19619n.m26164a(obj).unregisterOnBackInvokedCallback(C19618m.m26163b(obj2));
        }
    }

    /* JADX INFO: renamed from: k.h$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends j {

        /* JADX INFO: renamed from: c */
        public final PowerManager f63229c;

        public i(Context context) {
            super();
            this.f63229c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: b */
        public final IntentFilter mo26157b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: c */
        public final int mo26158c() {
            return e.m26147a(this.f63229c) ? 2 : 1;
        }

        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: d */
        public final void mo26159d() {
            LayoutInflaterFactory2C19613h.this.m26142t(true, true);
        }
    }

    /* JADX INFO: renamed from: k.h$j */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class j {

        /* JADX INFO: renamed from: a */
        public a f63231a;

        /* JADX INFO: renamed from: k.h$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                j.this.mo26159d();
            }
        }

        public j() {
        }

        /* JADX INFO: renamed from: a */
        public final void m26160a() {
            a aVar = this.f63231a;
            if (aVar != null) {
                try {
                    LayoutInflaterFactory2C19613h.this.f63200l.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f63231a = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract IntentFilter mo26157b();

        /* JADX INFO: renamed from: c */
        public abstract int mo26158c();

        /* JADX INFO: renamed from: d */
        public abstract void mo26159d();

        /* JADX INFO: renamed from: e */
        public final void m26161e() {
            m26160a();
            IntentFilter intentFilterMo26157b = mo26157b();
            if (intentFilterMo26157b.countActions() == 0) {
                return;
            }
            if (this.f63231a == null) {
                this.f63231a = new a();
            }
            LayoutInflaterFactory2C19613h.this.f63200l.registerReceiver(this.f63231a, intentFilterMo26157b);
        }
    }

    /* JADX INFO: renamed from: k.h$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k extends j {

        /* JADX INFO: renamed from: c */
        public final C19629x f63234c;

        public k(C19629x c19629x) {
            super();
            this.f63234c = c19629x;
        }

        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: b */
        public final IntentFilter mo26157b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002f  */
        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: c */
        public final int mo26158c() {
            Location lastKnownLocation;
            boolean z10;
            long j10;
            C19629x c19629x = this.f63234c;
            C19629x.a aVar = c19629x.f63294c;
            if (aVar.f63296b > System.currentTimeMillis()) {
                z10 = aVar.f63295a;
            } else {
                Context context = c19629x.f63292a;
                int iM5304i = C3408a.m5304i(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation2 = null;
                LocationManager locationManager = c19629x.f63293b;
                if (iM5304i == 0) {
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
                if (C3408a.m5304i(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                    if (C19628w.f63287d == null) {
                        C19628w.f63287d = new C19628w();
                    }
                    C19628w c19628w = C19628w.f63287d;
                    c19628w.m26174a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis - 86400000);
                    c19628w.m26174a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis);
                    z10 = c19628w.f63290c == 1;
                    long j11 = c19628w.f63289b;
                    long j12 = c19628w.f63288a;
                    c19628w.m26174a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis + 86400000);
                    long j13 = c19628w.f63289b;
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
                    aVar.f63295a = z10;
                    aVar.f63296b = j10;
                } else {
                    int i10 = Calendar.getInstance().get(11);
                    if (i10 < 6 || i10 >= 22) {
                        z10 = true;
                    }
                }
            }
            return z10 ? 2 : 1;
        }

        @Override // p722k.LayoutInflaterFactory2C19613h.j
        /* JADX INFO: renamed from: d */
        public final void mo26159d() {
            LayoutInflaterFactory2C19613h.this.m26142t(true, true);
        }
    }

    /* JADX INFO: renamed from: k.h$l */
    /* JADX INFO: compiled from: MusicApp */
    public class l extends ContentFrameLayout {
        public l(C20925d c20925d) {
            super(c20925d);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C19613h.this.m26127A(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                if (x10 < -5 || y10 < -5 || x10 > getWidth() + 5 || y10 > getHeight() + 5) {
                    LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
                    layoutInflaterFactory2C19613h.m26146y(layoutInflaterFactory2C19613h.m26132F(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i10) {
            setBackgroundDrawable(C0433a.m810f(getContext(), i10));
        }
    }

    /* JADX INFO: renamed from: k.h$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m {

        /* JADX INFO: renamed from: a */
        public int f63237a;

        /* JADX INFO: renamed from: b */
        public int f63238b;

        /* JADX INFO: renamed from: c */
        public int f63239c;

        /* JADX INFO: renamed from: d */
        public int f63240d;

        /* JADX INFO: renamed from: e */
        public l f63241e;

        /* JADX INFO: renamed from: f */
        public View f63242f;

        /* JADX INFO: renamed from: g */
        public View f63243g;

        /* JADX INFO: renamed from: h */
        public C8606f f63244h;

        /* JADX INFO: renamed from: i */
        public C8604d f63245i;

        /* JADX INFO: renamed from: j */
        public C20925d f63246j;

        /* JADX INFO: renamed from: k */
        public boolean f63247k;

        /* JADX INFO: renamed from: l */
        public boolean f63248l;

        /* JADX INFO: renamed from: m */
        public boolean f63249m;

        /* JADX INFO: renamed from: n */
        public boolean f63250n;

        /* JADX INFO: renamed from: o */
        public boolean f63251o;

        /* JADX INFO: renamed from: p */
        public Bundle f63252p;
    }

    /* JADX INFO: renamed from: k.h$n */
    /* JADX INFO: compiled from: MusicApp */
    public final class n implements InterfaceC8610j.a {
        public n() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: c */
        public final void mo11260c(C8606f c8606f, boolean z10) {
            m mVar;
            C8606f c8606fMo11243k = c8606f.mo11243k();
            int i10 = 0;
            boolean z11 = c8606fMo11243k != c8606f;
            if (z11) {
                c8606f = c8606fMo11243k;
            }
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            m[] mVarArr = layoutInflaterFactory2C19613h.f63204o0;
            int length = mVarArr != null ? mVarArr.length : 0;
            while (true) {
                if (i10 < length) {
                    mVar = mVarArr[i10];
                    if (mVar != null && mVar.f63244h == c8606f) {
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
                    layoutInflaterFactory2C19613h.m26146y(mVar, z10);
                } else {
                    layoutInflaterFactory2C19613h.m26144w(mVar.f63237a, mVar, c8606fMo11243k);
                    layoutInflaterFactory2C19613h.m26146y(mVar, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: d */
        public final boolean mo11261d(C8606f c8606f) {
            Window.Callback callback;
            if (c8606f != c8606f.mo11243k()) {
                return true;
            }
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if (!layoutInflaterFactory2C19613h.f63196i0 || (callback = layoutInflaterFactory2C19613h.f63213x.getCallback()) == null || layoutInflaterFactory2C19613h.f63209t0) {
                return true;
            }
            callback.onMenuOpened(108, c8606f);
            return true;
        }
    }

    public LayoutInflaterFactory2C19613h(Context context, Window window, InterfaceC19610e interfaceC19610e, Object obj) {
        C1202b0<String, Integer> c1202b0;
        Integer num;
        ActivityC19609d activityC19609d = null;
        this.f63211v0 = -100;
        this.f63200l = context;
        this.f63174H = interfaceC19610e;
        this.f63198k = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof ActivityC19609d)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    activityC19609d = (ActivityC19609d) context;
                    break;
                }
            }
            if (activityC19609d != null) {
                this.f63211v0 = ((LayoutInflaterFactory2C19613h) activityC19609d.m26101O()).f63211v0;
            }
        }
        if (this.f63211v0 == -100 && (num = (c1202b0 = f63164K0).get(this.f63198k.getClass().getName())) != null) {
            this.f63211v0 = num.intValue();
            c1202b0.remove(this.f63198k.getClass().getName());
        }
        if (window != null) {
            m26143u(window);
        }
        C21712j.m28408d();
    }

    /* JADX INFO: renamed from: v */
    public static C22905f m26125v(Context context) {
        C22905f c22905f;
        C22905f c22905f2;
        if (Build.VERSION.SDK_INT >= 33 || (c22905f = AbstractC19611f.f63151c) == null) {
            return null;
        }
        C22905f c22905fM26150b = f.m26150b(context.getApplicationContext().getResources().getConfiguration());
        LocaleList localeList = c22905f.f76387a.f76389a;
        if (localeList.isEmpty()) {
            c22905f2 = C22905f.f76386b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (i10 < c22905fM26150b.f76387a.f76389a.size() + localeList.size()) {
                Locale locale = i10 < localeList.size() ? localeList.get(i10) : c22905fM26150b.f76387a.f76389a.get(i10 - localeList.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i10++;
            }
            c22905f2 = new C22905f(new C22907h(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return c22905f2.f76387a.f76389a.isEmpty() ? c22905fM26150b : c22905f2;
    }

    /* JADX INFO: renamed from: z */
    public static Configuration m26126z(Context context, int i10, C22905f c22905f, Configuration configuration, boolean z10) {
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
        if (c22905f != null) {
            f.m26152d(configuration2, c22905f);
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
    /* JADX INFO: renamed from: A */
    public final boolean m26127A(KeyEvent keyEvent) {
        int keyCode;
        m mVarM26132F;
        InterfaceC21676D interfaceC21676D;
        boolean z10;
        boolean zMo11280c;
        boolean zM26139M;
        AudioManager audioManager;
        m mVarM26132F2;
        Object obj = this.f63198k;
        if (((obj instanceof InterfaceC24885g) || (obj instanceof DialogC19623r)) && this.f63213x.getDecorView() != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        }
        if (keyEvent.getKeyCode() == 82) {
            h hVar = this.f63215y;
            Window.Callback callback = this.f63213x.getCallback();
            hVar.getClass();
            try {
                hVar.f63226d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                hVar.f63226d = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.f63206q0 = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                mVarM26132F2 = m26132F(0);
                                if (!mVarM26132F2.f63249m) {
                                    m26139M(mVarM26132F2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.f63184W == null) {
                                mVarM26132F = m26132F(0);
                                interfaceC21676D = this.f63181T;
                                Context context = this.f63200l;
                                if (interfaceC21676D != null || !interfaceC21676D.mo11278a() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                    z10 = mVarM26132F.f63249m;
                                    if (!z10 || mVarM26132F.f63248l) {
                                        m26146y(mVarM26132F, true);
                                        zMo11280c = z10;
                                    } else if (mVarM26132F.f63247k) {
                                        if (mVarM26132F.f63251o) {
                                            mVarM26132F.f63247k = false;
                                            zM26139M = m26139M(mVarM26132F, keyEvent);
                                        } else {
                                            zM26139M = true;
                                        }
                                        if (zM26139M) {
                                            m26137K(mVarM26132F, keyEvent);
                                            zMo11280c = true;
                                        } else {
                                            zMo11280c = false;
                                        }
                                    } else {
                                        zMo11280c = false;
                                    }
                                } else if (this.f63181T.mo11282e()) {
                                    zMo11280c = this.f63181T.mo11280c();
                                } else if (this.f63209t0 || !m26139M(mVarM26132F, keyEvent)) {
                                    zMo11280c = false;
                                } else {
                                    zMo11280c = this.f63181T.mo11281d();
                                }
                                if (zMo11280c && (audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO)) != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (m26136J()) {
                        return false;
                    }
                }
            } catch (Throwable th2) {
                hVar.f63226d = false;
                throw th2;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.f63206q0 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        mVarM26132F2 = m26132F(0);
                        if (!mVarM26132F2.f63249m) {
                            m26139M(mVarM26132F2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f63184W == null) {
                        mVarM26132F = m26132F(0);
                        interfaceC21676D = this.f63181T;
                        Context context2 = this.f63200l;
                        if (interfaceC21676D != null) {
                            z10 = mVarM26132F.f63249m;
                            if (z10) {
                                m26146y(mVarM26132F, true);
                                zMo11280c = z10;
                            } else {
                                m26146y(mVarM26132F, true);
                                zMo11280c = z10;
                            }
                        } else {
                            z10 = mVarM26132F.f63249m;
                            if (z10) {
                                m26146y(mVarM26132F, true);
                                zMo11280c = z10;
                            } else {
                                m26146y(mVarM26132F, true);
                                zMo11280c = z10;
                            }
                        }
                        if (zMo11280c) {
                            audioManager.playSoundEffect(0);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (m26136J()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final void m26128B(int i10) {
        m mVarM26132F = m26132F(i10);
        if (mVarM26132F.f63244h != null) {
            Bundle bundle = new Bundle();
            mVarM26132F.f63244h.m11253u(bundle);
            if (bundle.size() > 0) {
                mVarM26132F.f63252p = bundle;
            }
            mVarM26132F.f63244h.m11257y();
            mVarM26132F.f63244h.clear();
        }
        mVarM26132F.f63251o = true;
        mVarM26132F.f63250n = true;
        if ((i10 == 108 || i10 == 0) && this.f63181T != null) {
            m mVarM26132F2 = m26132F(0);
            mVarM26132F2.f63247k = false;
            m26139M(mVarM26132F2, null);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m26129C() {
        ViewGroup viewGroup;
        if (this.f63190c0) {
            return;
        }
        int[] iArr = C19253a.f61521j;
        Context context = this.f63200l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(C13449BR.downloaded)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            mo26115n(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(C13449BR.downloaded, false)) {
            mo26115n(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C13449BR.drawableResId, false)) {
            mo26115n(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C13449BR.duration, false)) {
            mo26115n(10);
        }
        this.f63201l0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        m26130D();
        this.f63213x.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f63202m0) {
            viewGroup = this.f63199k0 ? (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f63201l0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.apple.android.music.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f63197j0 = false;
            this.f63196i0 = false;
        } else if (this.f63196i0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C20925d(context, typedValue.resourceId) : context).inflate(com.apple.android.music.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC21676D interfaceC21676D = (InterfaceC21676D) viewGroup.findViewById(com.apple.android.music.R.id.decor_content_parent);
            this.f63181T = interfaceC21676D;
            interfaceC21676D.setWindowCallback(this.f63213x.getCallback());
            if (this.f63197j0) {
                this.f63181T.mo11285h(109);
            }
            if (this.f63194g0) {
                this.f63181T.mo11285h(2);
            }
            if (this.f63195h0) {
                this.f63181T.mo11285h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb2.append(this.f63196i0);
            sb2.append(", windowActionBarOverlay: ");
            sb2.append(this.f63197j0);
            sb2.append(", android:windowIsFloating: ");
            sb2.append(this.f63201l0);
            sb2.append(", windowActionModeOverlay: ");
            sb2.append(this.f63199k0);
            sb2.append(", windowNoTitle: ");
            throw new IllegalArgumentException(C2501h.m3991b(sb2, this.f63202m0, " }"));
        }
        C19614i c19614i = new C19614i();
        c19614i.f63254a = this;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(viewGroup, c19614i);
        if (this.f63181T == null) {
            this.f63192e0 = (TextView) viewGroup.findViewById(com.apple.android.music.R.id.title);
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
        ViewGroup viewGroup2 = (ViewGroup) this.f63213x.findViewById(R.id.content);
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
        this.f63213x.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C19615j(this));
        this.f63191d0 = viewGroup;
        Object obj = this.f63198k;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f63180Q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC21676D interfaceC21676D2 = this.f63181T;
            if (interfaceC21676D2 != null) {
                interfaceC21676D2.setWindowTitle(title);
            } else {
                AbstractC19606a abstractC19606a = this.f63178L;
                if (abstractC19606a != null) {
                    abstractC19606a.mo26093w(title);
                } else {
                    TextView textView = this.f63192e0;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f63191d0.findViewById(R.id.content);
        View decorView = this.f63213x.getDecorView();
        contentFrameLayout2.f30034g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(C13449BR.elapsedTimeFormatted)) {
            typedArrayObtainStyledAttributes2.getValue(C13449BR.elapsedTimeFormatted, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f63190c0 = true;
        m mVarM26132F = m26132F(0);
        if (this.f63209t0 || mVarM26132F.f63244h != null) {
            return;
        }
        m26134H(108);
    }

    /* JADX INFO: renamed from: D */
    public final void m26130D() {
        if (this.f63213x == null) {
            Object obj = this.f63198k;
            if (obj instanceof Activity) {
                m26143u(((Activity) obj).getWindow());
            }
        }
        if (this.f63213x == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX INFO: renamed from: E */
    public final j m26131E(Context context) {
        if (this.f63217z0 == null) {
            if (C19629x.f63291d == null) {
                Context applicationContext = context.getApplicationContext();
                C19629x.f63291d = new C19629x(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f63217z0 = new k(C19629x.f63291d);
        }
        return this.f63217z0;
    }

    /* JADX INFO: renamed from: F */
    public final m m26132F(int i10) {
        m[] mVarArr = this.f63204o0;
        if (mVarArr == null || mVarArr.length <= i10) {
            m[] mVarArr2 = new m[i10 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.f63204o0 = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i10];
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m();
        mVar2.f63237a = i10;
        mVar2.f63250n = false;
        mVarArr[i10] = mVar2;
        return mVar2;
    }

    /* JADX INFO: renamed from: G */
    public final void m26133G() {
        m26129C();
        if (this.f63196i0 && this.f63178L == null) {
            Object obj = this.f63198k;
            if (obj instanceof Activity) {
                this.f63178L = new C19630y((Activity) obj, this.f63197j0);
            } else if (obj instanceof Dialog) {
                this.f63178L = new C19630y((Dialog) obj);
            }
            AbstractC19606a abstractC19606a = this.f63178L;
            if (abstractC19606a != null) {
                abstractC19606a.mo26082l(this.f63171E0);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m26134H(int i10) {
        this.f63169C0 = (1 << i10) | this.f63169C0;
        if (this.f63168B0) {
            return;
        }
        View decorView = this.f63213x.getDecorView();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        decorView.postOnAnimation(this.f63170D0);
        this.f63168B0 = true;
    }

    /* JADX INFO: renamed from: I */
    public final int m26135I(Context context, int i10) {
        if (i10 != -100) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f63167A0 == null) {
                            this.f63167A0 = new i(context);
                        }
                        return this.f63167A0.mo26158c();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m26131E(context).mo26158c();
                }
            }
            return i10;
        }
        return -1;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m26136J() {
        boolean z10 = this.f63206q0;
        this.f63206q0 = false;
        m mVarM26132F = m26132F(0);
        if (!mVarM26132F.f63249m) {
            AbstractC20923b abstractC20923b = this.f63184W;
            if (abstractC20923b != null) {
                abstractC20923b.mo26180c();
                return true;
            }
            m26133G();
            AbstractC19606a abstractC19606a = this.f63178L;
            if (abstractC19606a == null || !abstractC19606a.mo26072b()) {
                return false;
            }
        } else if (!z10) {
            m26146y(mVarM26132F, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        if (r3.f29842f.getCount() > 0) goto L88;
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m26137K(m mVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (mVar.f63249m || this.f63209t0) {
            return;
        }
        int i11 = mVar.f63237a;
        Context context = this.f63200l;
        if (i11 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f63213x.getCallback();
        if (callback != null && !callback.onMenuOpened(i11, mVar.f63244h)) {
            m26146y(mVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && m26139M(mVar, keyEvent)) {
            l lVar = mVar.f63241e;
            if (lVar != null && !mVar.f63250n) {
                View view = mVar.f63243g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                mVar.f63248l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = mVar.f63239c;
                layoutParams2.windowAnimations = mVar.f63240d;
                windowManager.addView(mVar.f63241e, layoutParams2);
                mVar.f63249m = true;
                if (i11 == 0) {
                    m26141O();
                }
            }
            if (lVar == null) {
                m26133G();
                AbstractC19606a abstractC19606a = this.f63178L;
                Context contextMo26075e = abstractC19606a != null ? abstractC19606a.mo26075e() : null;
                if (contextMo26075e != null) {
                    context = contextMo26075e;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.apple.android.music.R.attr.actionBarPopupTheme, typedValue, true);
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    themeNewTheme.applyStyle(i12, true);
                }
                themeNewTheme.resolveAttribute(com.apple.android.music.R.attr.panelMenuListTheme, typedValue, true);
                int i13 = typedValue.resourceId;
                if (i13 != 0) {
                    themeNewTheme.applyStyle(i13, true);
                } else {
                    themeNewTheme.applyStyle(com.apple.android.music.R.style.Theme_AppCompat_CompactMenu, true);
                }
                C20925d c20925d = new C20925d(context, 0);
                c20925d.getTheme().setTo(themeNewTheme);
                mVar.f63246j = c20925d;
                TypedArray typedArrayObtainStyledAttributes = c20925d.obtainStyledAttributes(C19253a.f61521j);
                mVar.f63238b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                mVar.f63240d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                mVar.f63241e = new l(mVar.f63246j);
                mVar.f63239c = 81;
            } else if (mVar.f63250n && lVar.getChildCount() > 0) {
                mVar.f63241e.removeAllViews();
            }
            View view2 = mVar.f63243g;
            if (view2 == null) {
                if (mVar.f63244h != null) {
                    if (this.f63183V == null) {
                        this.f63183V = new n();
                    }
                    n nVar = this.f63183V;
                    if (mVar.f63245i == null) {
                        C8604d c8604d = new C8604d(mVar.f63246j);
                        mVar.f63245i = c8604d;
                        c8604d.f29841e = nVar;
                        C8606f c8606f = mVar.f63244h;
                        c8606f.m11234b(c8604d, c8606f.f29852a);
                    }
                    C8604d c8604d2 = mVar.f63245i;
                    l lVar2 = mVar.f63241e;
                    if (c8604d2.f29840d == null) {
                        c8604d2.f29840d = (ExpandedMenuView) c8604d2.f29838b.inflate(com.apple.android.music.R.layout.abc_expanded_menu_layout, (ViewGroup) lVar2, false);
                        if (c8604d2.f29842f == null) {
                            c8604d2.f29842f = c8604d2.new a();
                        }
                        c8604d2.f29840d.setAdapter((ListAdapter) c8604d2.f29842f);
                        c8604d2.f29840d.setOnItemClickListener(c8604d2);
                    }
                    ExpandedMenuView expandedMenuView = c8604d2.f29840d;
                    mVar.f63242f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                }
                mVar.f63250n = true;
                return;
            }
            mVar.f63242f = view2;
            if (mVar.f63242f != null) {
                if (mVar.f63243g == null) {
                    C8604d c8604d3 = mVar.f63245i;
                    if (c8604d3.f29842f == null) {
                        c8604d3.f29842f = c8604d3.new a();
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = mVar.f63242f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                mVar.f63241e.setBackgroundResource(mVar.f63238b);
                ViewParent parent = mVar.f63242f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(mVar.f63242f);
                }
                mVar.f63241e.addView(mVar.f63242f, layoutParams3);
                if (!mVar.f63242f.hasFocus()) {
                    mVar.f63242f.requestFocus();
                }
            }
            mVar.f63250n = true;
            return;
            i10 = -2;
            mVar.f63248l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = mVar.f63239c;
            layoutParams4.windowAnimations = mVar.f63240d;
            windowManager.addView(mVar.f63241e, layoutParams4);
            mVar.f63249m = true;
            if (i11 == 0) {
                m26141O();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m26138L(m mVar, int i10, KeyEvent keyEvent) {
        C8606f c8606f;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mVar.f63247k || m26139M(mVar, keyEvent)) && (c8606f = mVar.f63244h) != null) {
            return c8606f.performShortcut(i10, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX INFO: renamed from: M */
    public final boolean m26139M(m mVar, KeyEvent keyEvent) {
        C8606f c8606f;
        InterfaceC21676D interfaceC21676D;
        InterfaceC21676D interfaceC21676D2;
        Resources.Theme themeNewTheme;
        InterfaceC21676D interfaceC21676D3;
        InterfaceC21676D interfaceC21676D4;
        if (!this.f63209t0) {
            if (mVar.f63247k) {
                return true;
            }
            m mVar2 = this.f63205p0;
            if (mVar2 != null && mVar2 != mVar) {
                m26146y(mVar2, false);
            }
            Window.Callback callback = this.f63213x.getCallback();
            int i10 = mVar.f63237a;
            if (callback != null) {
                mVar.f63243g = callback.onCreatePanelView(i10);
            }
            boolean z10 = i10 == 0 || i10 == 108;
            if (z10 && (interfaceC21676D4 = this.f63181T) != null) {
                interfaceC21676D4.mo11283f();
            }
            if (mVar.f63243g == null && (!z10 || !(this.f63178L instanceof C19627v))) {
                C8606f c8606f2 = mVar.f63244h;
                if (c8606f2 == null || mVar.f63251o) {
                    if (c8606f2 == null) {
                        Context context = this.f63200l;
                        if ((i10 == 0 || i10 == 108) && this.f63181T != null) {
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
                                C20925d c20925d = new C20925d(context, 0);
                                c20925d.getTheme().setTo(themeNewTheme);
                                context = c20925d;
                            }
                        }
                        C8606f c8606f3 = new C8606f(context);
                        c8606f3.f29856e = this;
                        C8606f c8606f4 = mVar.f63244h;
                        if (c8606f3 != c8606f4) {
                            if (c8606f4 != null) {
                                c8606f4.m11250r(mVar.f63245i);
                            }
                            mVar.f63244h = c8606f3;
                            C8604d c8604d = mVar.f63245i;
                            if (c8604d != null) {
                                c8606f3.m11234b(c8604d, c8606f3.f29852a);
                            }
                        }
                        if (mVar.f63244h != null) {
                            if (z10 && (interfaceC21676D2 = this.f63181T) != null) {
                                if (this.f63182U == null) {
                                    this.f63182U = new c();
                                }
                                interfaceC21676D2.mo11279b(mVar.f63244h, this.f63182U);
                            }
                            mVar.f63244h.m11257y();
                            if (callback.onCreatePanelMenu(i10, mVar.f63244h)) {
                                mVar.f63251o = false;
                            } else {
                                c8606f = mVar.f63244h;
                                if (c8606f != null) {
                                    if (c8606f != null) {
                                        c8606f.m11250r(mVar.f63245i);
                                    }
                                    mVar.f63244h = null;
                                }
                                if (z10 && (interfaceC21676D = this.f63181T) != null) {
                                    interfaceC21676D.mo11279b(null, this.f63182U);
                                }
                            }
                        }
                    } else {
                        if (z10) {
                            if (this.f63182U == null) {
                                this.f63182U = new c();
                            }
                            interfaceC21676D2.mo11279b(mVar.f63244h, this.f63182U);
                        }
                        mVar.f63244h.m11257y();
                        if (callback.onCreatePanelMenu(i10, mVar.f63244h)) {
                            c8606f = mVar.f63244h;
                            if (c8606f != null) {
                                if (c8606f != null) {
                                    c8606f.m11250r(mVar.f63245i);
                                }
                                mVar.f63244h = null;
                            }
                            if (z10) {
                                interfaceC21676D.mo11279b(null, this.f63182U);
                            }
                        } else {
                            mVar.f63251o = false;
                        }
                    }
                }
                mVar.f63244h.m11257y();
                Bundle bundle = mVar.f63252p;
                if (bundle != null) {
                    mVar.f63244h.m11251s(bundle);
                    mVar.f63252p = null;
                }
                if (!callback.onPreparePanel(0, mVar.f63243g, mVar.f63244h)) {
                    if (z10 && (interfaceC21676D3 = this.f63181T) != null) {
                        interfaceC21676D3.mo11279b(null, this.f63182U);
                    }
                    mVar.f63244h.m11256x();
                    return false;
                }
                mVar.f63244h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                mVar.f63244h.m11256x();
            }
            mVar.f63247k = true;
            mVar.f63248l = false;
            this.f63205p0 = mVar;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public final void m26140N() {
        if (this.f63190c0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m26141O() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z10 = false;
            if (this.f63176I0 != null && (m26132F(0).f63249m || this.f63184W != null)) {
                z10 = true;
            }
            if (z10 && this.f63177J0 == null) {
                this.f63177J0 = g.m26154b(this.f63176I0, this);
            } else {
                if (z10 || (onBackInvokedCallback = this.f63177J0) == null) {
                    return;
                }
                g.m26155c(this.f63176I0, onBackInvokedCallback);
                this.f63177J0 = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: a */
    public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
        m mVar;
        Window.Callback callback = this.f63213x.getCallback();
        if (callback != null && !this.f63209t0) {
            C8606f c8606fMo11243k = c8606f.mo11243k();
            m[] mVarArr = this.f63204o0;
            int length = mVarArr != null ? mVarArr.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                mVar = mVarArr[i10];
                if (mVar != null && mVar.f63244h == c8606fMo11243k) {
                    if (mVar != null) {
                        return callback.onMenuItemSelected(mVar.f63237a, menuItem);
                    }
                }
            }
            mVar = null;
            if (mVar != null) {
                return callback.onMenuItemSelected(mVar.f63237a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: b */
    public final void mo11259b(C8606f c8606f) {
        InterfaceC21676D interfaceC21676D = this.f63181T;
        if (interfaceC21676D == null || !interfaceC21676D.mo11278a() || (ViewConfiguration.get(this.f63200l).hasPermanentMenuKey() && !this.f63181T.mo11284g())) {
            m mVarM26132F = m26132F(0);
            mVarM26132F.f63250n = true;
            m26146y(mVarM26132F, false);
            m26137K(mVarM26132F, null);
            return;
        }
        Window.Callback callback = this.f63213x.getCallback();
        if (this.f63181T.mo11282e()) {
            this.f63181T.mo11280c();
            if (this.f63209t0) {
                return;
            }
            callback.onPanelClosed(108, m26132F(0).f63244h);
            return;
        }
        if (callback == null || this.f63209t0) {
            return;
        }
        if (this.f63168B0 && (1 & this.f63169C0) != 0) {
            View decorView = this.f63213x.getDecorView();
            a aVar = this.f63170D0;
            decorView.removeCallbacks(aVar);
            aVar.run();
        }
        m mVarM26132F2 = m26132F(0);
        C8606f c8606f2 = mVarM26132F2.f63244h;
        if (c8606f2 == null || mVarM26132F2.f63251o || !callback.onPreparePanel(0, mVarM26132F2.f63243g, c8606f2)) {
            return;
        }
        callback.onMenuOpened(108, mVarM26132F2.f63244h);
        this.f63181T.mo11281d();
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: c */
    public final void mo26106c(View view, ViewGroup.LayoutParams layoutParams) {
        m26129C();
        ((ViewGroup) this.f63191d0.findViewById(R.id.content)).addView(view, layoutParams);
        this.f63215y.m26156a(this.f63213x.getCallback());
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: d */
    public final boolean mo26107d() {
        return m26142t(true, true);
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: e */
    public final <T extends View> T mo26108e(int i10) {
        m26129C();
        return (T) this.f63213x.findViewById(i10);
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: f */
    public final Context mo26109f() {
        return this.f63200l;
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: g */
    public final void mo26110g() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f63200l);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            boolean z10 = layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C19613h;
        }
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: h */
    public final void mo26111h() {
        if (this.f63178L != null) {
            m26133G();
            if (this.f63178L.mo26076f()) {
                return;
            }
            m26134H(0);
        }
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: j */
    public final void mo26112j() {
        String strM26218c;
        this.f63207r0 = true;
        m26142t(false, true);
        m26130D();
        Object obj = this.f63198k;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM26218c = C19649i.m26218c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                strM26218c = null;
            }
            if (strM26218c != null) {
                AbstractC19606a abstractC19606a = this.f63178L;
                if (abstractC19606a == null) {
                    this.f63171E0 = true;
                } else {
                    abstractC19606a.mo26082l(true);
                }
            }
            synchronized (AbstractC19611f.f63156h) {
                AbstractC19611f.m26105m(this);
                AbstractC19611f.f63155g.add(new WeakReference<>(this));
            }
        }
        this.f63210u0 = new Configuration(this.f63200l.getResources().getConfiguration());
        this.f63208s0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: k */
    public final void mo26113k() {
        if (this.f63198k instanceof Activity) {
            synchronized (AbstractC19611f.f63156h) {
                AbstractC19611f.m26105m(this);
            }
        }
        if (this.f63168B0) {
            this.f63213x.getDecorView().removeCallbacks(this.f63170D0);
        }
        this.f63209t0 = true;
        if (this.f63211v0 != -100) {
            Object obj = this.f63198k;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f63164K0.put(this.f63198k.getClass().getName(), Integer.valueOf(this.f63211v0));
            } else {
                f63164K0.remove(this.f63198k.getClass().getName());
            }
        } else {
            f63164K0.remove(this.f63198k.getClass().getName());
        }
        AbstractC19606a abstractC19606a = this.f63178L;
        if (abstractC19606a != null) {
            abstractC19606a.mo26078h();
        }
        k kVar = this.f63217z0;
        if (kVar != null) {
            kVar.m26160a();
        }
        i iVar = this.f63167A0;
        if (iVar != null) {
            iVar.m26160a();
        }
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: l */
    public final void mo26114l() {
        m26133G();
        AbstractC19606a abstractC19606a = this.f63178L;
        if (abstractC19606a != null) {
            abstractC19606a.mo26091u(false);
        }
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: n */
    public final boolean mo26115n(int i10) {
        if (i10 == 8) {
            i10 = 108;
        } else if (i10 == 9) {
            i10 = 109;
        }
        if (this.f63202m0 && i10 == 108) {
            return false;
        }
        if (this.f63196i0 && i10 == 1) {
            this.f63196i0 = false;
        }
        if (i10 == 1) {
            m26140N();
            this.f63202m0 = true;
            return true;
        }
        if (i10 == 2) {
            m26140N();
            this.f63194g0 = true;
            return true;
        }
        if (i10 == 5) {
            m26140N();
            this.f63195h0 = true;
            return true;
        }
        if (i10 == 10) {
            m26140N();
            this.f63199k0 = true;
            return true;
        }
        if (i10 == 108) {
            m26140N();
            this.f63196i0 = true;
            return true;
        }
        if (i10 != 109) {
            return this.f63213x.requestFeature(i10);
        }
        m26140N();
        this.f63197j0 = true;
        return true;
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: o */
    public final void mo26116o(int i10) {
        m26129C();
        ViewGroup viewGroup = (ViewGroup) this.f63191d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f63200l).inflate(i10, viewGroup);
        this.f63215y.m26156a(this.f63213x.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c21721s;
        if (this.f63175H0 == null) {
            int[] iArr = C19253a.f61521j;
            Context context2 = this.f63200l;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(C13449BR.displayTextTitle);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f63175H0 = new C19625t();
            } else {
                try {
                    this.f63175H0 = (C19625t) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable unused) {
                    this.f63175H0 = new C19625t();
                }
            }
        }
        C19625t c19625t = this.f63175H0;
        int i10 = C21703c0.f70503a;
        c19625t.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C19253a.f61509A, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Context c20925d = (resourceId == 0 || ((context instanceof C20925d) && ((C20925d) context).f67909a == resourceId)) ? context : new C20925d(context, resourceId);
        str.getClass();
        View view2 = null;
        switch (str) {
            case "RatingBar":
                c21721s = new C21721s(c20925d, attributeSet);
                break;
            case "CheckedTextView":
                c21721s = new C21709g(c20925d, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                c21721s = new C21718p(c20925d, attributeSet);
                break;
            case "TextView":
                c21721s = c19625t.mo22581e(c20925d, attributeSet);
                break;
            case "ImageButton":
                c21721s = new C21715m(c20925d, attributeSet);
                break;
            case "SeekBar":
                c21721s = new C21723u(c20925d, attributeSet);
                break;
            case "Spinner":
                c21721s = new C21726x(c20925d, attributeSet);
                break;
            case "RadioButton":
                c21721s = c19625t.mo22580d(c20925d, attributeSet);
                break;
            case "ToggleButton":
                c21721s = new C21675C(c20925d, attributeSet);
                break;
            case "ImageView":
                c21721s = new C21717o(c20925d, attributeSet);
                break;
            case "AutoCompleteTextView":
                c21721s = c19625t.mo22577a(c20925d, attributeSet);
                break;
            case "CheckBox":
                c21721s = c19625t.mo22579c(c20925d, attributeSet);
                break;
            case "EditText":
                c21721s = new C21713k(c20925d, attributeSet);
                break;
            case "Button":
                c21721s = c19625t.mo22578b(c20925d, attributeSet);
                break;
            default:
                c21721s = null;
                break;
        }
        if (c21721s == null && context != c20925d) {
            Object[] objArr = c19625t.f63267a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c20925d;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i11 = 0;
                    while (true) {
                        String[] strArr = C19625t.f63265d;
                        if (i11 < 3) {
                            View viewM26170f = c19625t.m26170f(c20925d, str, strArr[i11]);
                            if (viewM26170f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewM26170f;
                            } else {
                                i11++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewM26170f2 = c19625t.m26170f(c20925d, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewM26170f2;
                }
            } catch (Exception unused2) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            c21721s = view2;
        }
        if (c21721s != null) {
            Context context3 = c21721s.getContext();
            if ((context3 instanceof ContextWrapper) && c21721s.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C19625t.f63264c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c21721s.setOnClickListener(new C19625t.a(c21721s, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return c21721s;
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: p */
    public final void mo26117p(View view) {
        m26129C();
        ViewGroup viewGroup = (ViewGroup) this.f63191d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f63215y.m26156a(this.f63213x.getCallback());
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: q */
    public final void mo26118q(View view, ViewGroup.LayoutParams layoutParams) {
        m26129C();
        ViewGroup viewGroup = (ViewGroup) this.f63191d0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f63215y.m26156a(this.f63213x.getCallback());
    }

    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: r */
    public final void mo26119r(CharSequence charSequence) {
        this.f63180Q = charSequence;
        InterfaceC21676D interfaceC21676D = this.f63181T;
        if (interfaceC21676D != null) {
            interfaceC21676D.setWindowTitle(charSequence);
            return;
        }
        AbstractC19606a abstractC19606a = this.f63178L;
        if (abstractC19606a != null) {
            abstractC19606a.mo26093w(charSequence);
            return;
        }
        TextView textView = this.f63192e0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, k.e] */
    @Override // p722k.AbstractC19611f
    /* JADX INFO: renamed from: s */
    public final AbstractC20923b mo26120s(AbstractC20923b.a aVar) {
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC20923b abstractC20923b = this.f63184W;
        if (abstractC20923b != null) {
            abstractC20923b.mo26180c();
        }
        d dVar = new d(aVar);
        m26133G();
        AbstractC19606a abstractC19606a = this.f63178L;
        ?? r10 = this.f63174H;
        if (abstractC19606a != null) {
            AbstractC20923b abstractC20923bMo26094x = abstractC19606a.mo26094x(dVar);
            this.f63184W = abstractC20923bMo26094x;
            if (abstractC20923bMo26094x != null && r10 != 0) {
                r10.mo15813g(abstractC20923bMo26094x);
            }
        }
        if (this.f63184W == null) {
            C24873Q c24873q = this.f63188a0;
            if (c24873q != null) {
                c24873q.m30971b();
            }
            AbstractC20923b abstractC20923b2 = this.f63184W;
            if (abstractC20923b2 != null) {
                abstractC20923b2.mo26180c();
            }
            if (r10 != 0) {
                boolean z10 = this.f63209t0;
            }
            if (this.f63185X == null) {
                boolean z11 = this.f63201l0;
                Context context = this.f63200l;
                if (z11) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(com.apple.android.music.R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        C20925d c20925d = new C20925d(context, 0);
                        c20925d.getTheme().setTo(themeNewTheme);
                        context = c20925d;
                    }
                    this.f63185X = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.apple.android.music.R.attr.actionModePopupWindowStyle);
                    this.f63186Y = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    this.f63186Y.setContentView(this.f63185X);
                    this.f63186Y.setWidth(-1);
                    context.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarSize, typedValue, true);
                    this.f63185X.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    this.f63186Y.setHeight(-2);
                    this.f63187Z = new RunnableC19616k(this);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f63191d0.findViewById(com.apple.android.music.R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        m26133G();
                        AbstractC19606a abstractC19606a2 = this.f63178L;
                        Context contextMo26075e = abstractC19606a2 != null ? abstractC19606a2.mo26075e() : null;
                        if (contextMo26075e != null) {
                            context = contextMo26075e;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        this.f63185X = (ActionBarContextView) viewStubCompat.m11350a();
                    }
                }
            }
            if (this.f63185X != null) {
                C24873Q c24873q2 = this.f63188a0;
                if (c24873q2 != null) {
                    c24873q2.m30971b();
                }
                this.f63185X.m11276h();
                Context context2 = this.f63185X.getContext();
                ActionBarContextView actionBarContextView = this.f63185X;
                C20926e c20926e = new C20926e();
                c20926e.f67914c = context2;
                c20926e.f67915d = actionBarContextView;
                c20926e.f67916e = dVar;
                C8606f c8606f = new C8606f(actionBarContextView.getContext());
                c8606f.f29863l = 1;
                c20926e.f67919h = c8606f;
                c8606f.f29856e = c20926e;
                if (dVar.f63221a.mo18968G(c20926e, c8606f)) {
                    c20926e.mo26186i();
                    this.f63185X.m11274f(c20926e);
                    this.f63184W = c20926e;
                    if (this.f63190c0 && (viewGroup = this.f63191d0) != null && viewGroup.isLaidOut()) {
                        this.f63185X.setAlpha(0.0f);
                        C24873Q c24873qM30917b = C24861E.m30917b(this.f63185X);
                        c24873qM30917b.m30970a(1.0f);
                        this.f63188a0 = c24873qM30917b;
                        c24873qM30917b.m30973d(new C19617l(this));
                    } else {
                        this.f63185X.setAlpha(1.0f);
                        this.f63185X.setVisibility(0);
                        if (this.f63185X.getParent() instanceof View) {
                            View view = (View) this.f63185X.getParent();
                            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                            C24861E.c.m30931b(view);
                        }
                    }
                    if (this.f63186Y != null) {
                        this.f63213x.getDecorView().post(this.f63187Z);
                    }
                } else {
                    this.f63184W = null;
                }
            }
            AbstractC20923b abstractC20923b3 = this.f63184W;
            if (abstractC20923b3 != null && r10 != 0) {
                r10.mo15813g(abstractC20923b3);
            }
            m26141O();
            this.f63184W = this.f63184W;
        }
        m26141O();
        return this.f63184W;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final boolean m26142t(boolean z10, boolean z11) {
        int i10;
        boolean z12;
        if (this.f63209t0) {
            return false;
        }
        int i11 = this.f63211v0;
        if (i11 == -100) {
            i11 = AbstractC19611f.f63150b;
        }
        Context context = this.f63200l;
        int iM26135I = m26135I(context, i11);
        C22905f c22905fM26125v = Build.VERSION.SDK_INT < 33 ? m26125v(context) : null;
        if (!z11 && c22905fM26125v != null) {
            c22905fM26125v = f.m26150b(context.getResources().getConfiguration());
        }
        Configuration configurationM26126z = m26126z(context, iM26135I, c22905fM26125v, null, false);
        boolean z13 = this.f63216y0;
        Object obj = this.f63198k;
        boolean z14 = true;
        if (z13 || !(obj instanceof Activity)) {
            this.f63216y0 = true;
            i10 = this.f63214x0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i10 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.f63214x0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.f63214x0 = 0;
                }
                this.f63216y0 = true;
                i10 = this.f63214x0;
            }
        }
        Configuration configuration = this.f63210u0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i12 = configuration.uiMode & 48;
        int i13 = configurationM26126z.uiMode & 48;
        C22905f c22905fM26150b = f.m26150b(configuration);
        C22905f c22905fM26150b2 = c22905fM26125v == null ? null : f.m26150b(configurationM26126z);
        int i14 = i12 != i13 ? 512 : 0;
        if (c22905fM26150b2 != null && !c22905fM26150b.equals(c22905fM26150b2)) {
            i14 |= 8196;
        }
        if (((~i10) & i14) != 0 && z10 && this.f63207r0 && ((f63166M0 || this.f63208s0) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z12 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i14 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationM26126z.getLayoutDirection());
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
            if (c22905fM26150b2 != null) {
                f.m26152d(configuration2, c22905fM26150b2);
            }
            resources.updateConfiguration(configuration2, null);
            int i15 = this.f63212w0;
            if (i15 != 0) {
                context.setTheme(i15);
                context.getTheme().applyStyle(this.f63212w0, true);
            }
            if (z15 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof InterfaceC9131C) {
                    if (((InterfaceC9131C) activity2).getLifecycle().mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f63208s0 && !this.f63209t0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z14 && (obj instanceof ActivityC19609d)) {
            if ((i14 & 512) != 0) {
                ((ActivityC19609d) obj).getClass();
            }
            if ((i14 & 4) != 0) {
                ((ActivityC19609d) obj).getClass();
            }
        }
        if (c22905fM26150b2 != null) {
            f.m26151c(f.m26150b(context.getResources().getConfiguration()));
        }
        if (i11 == 0) {
            m26131E(context).m26161e();
        } else {
            k kVar = this.f63217z0;
            if (kVar != null) {
                kVar.m26160a();
            }
        }
        if (i11 == 3) {
            if (this.f63167A0 == null) {
                this.f63167A0 = new i(context);
            }
            this.f63167A0.m26161e();
        } else {
            i iVar = this.f63167A0;
            if (iVar != null) {
                iVar.m26160a();
            }
        }
        return z14;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX INFO: renamed from: u */
    public final void m26143u(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f63213x != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof h) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        h hVar = new h(callback);
        this.f63215y = hVar;
        window.setCallback(hVar);
        C21695X c21695xM28379e = C21695X.m28379e(this.f63200l, null, f63165L0);
        Drawable drawableM28383c = c21695xM28379e.m28383c(0);
        if (drawableM28383c != null) {
            window.setBackgroundDrawable(drawableM28383c);
        }
        c21695xM28379e.m28385g();
        this.f63213x = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f63176I0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f63177J0) != null) {
            g.m26155c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f63177J0 = null;
        }
        Object obj = this.f63198k;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f63176I0 = g.m26153a(activity);
            } else {
                this.f63176I0 = null;
            }
        } else {
            this.f63176I0 = null;
        }
        m26141O();
    }

    /* JADX INFO: renamed from: w */
    public final void m26144w(int i10, m mVar, C8606f c8606f) {
        if (c8606f == null) {
            if (mVar == null && i10 >= 0) {
                m[] mVarArr = this.f63204o0;
                if (i10 < mVarArr.length) {
                    mVar = mVarArr[i10];
                }
            }
            if (mVar != null) {
                c8606f = mVar.f63244h;
            }
        }
        if ((mVar == null || mVar.f63249m) && !this.f63209t0) {
            h hVar = this.f63215y;
            Window.Callback callback = this.f63213x.getCallback();
            hVar.getClass();
            try {
                hVar.f63227e = true;
                callback.onPanelClosed(i10, c8606f);
            } finally {
                hVar.f63227e = false;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m26145x(C8606f c8606f) {
        if (this.f63203n0) {
            return;
        }
        this.f63203n0 = true;
        this.f63181T.mo11286l();
        Window.Callback callback = this.f63213x.getCallback();
        if (callback != null && !this.f63209t0) {
            callback.onPanelClosed(108, c8606f);
        }
        this.f63203n0 = false;
    }

    /* JADX INFO: renamed from: y */
    public final void m26146y(m mVar, boolean z10) {
        l lVar;
        InterfaceC21676D interfaceC21676D;
        if (z10 && mVar.f63237a == 0 && (interfaceC21676D = this.f63181T) != null && interfaceC21676D.mo11282e()) {
            m26145x(mVar.f63244h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f63200l.getSystemService("window");
        if (windowManager != null && mVar.f63249m && (lVar = mVar.f63241e) != null) {
            windowManager.removeView(lVar);
            if (z10) {
                m26144w(mVar.f63237a, mVar, null);
            }
        }
        mVar.f63247k = false;
        mVar.f63248l = false;
        mVar.f63249m = false;
        mVar.f63242f = null;
        mVar.f63250n = true;
        if (this.f63205p0 == mVar) {
            this.f63205p0 = null;
        }
        if (mVar.f63237a == 0) {
            m26141O();
        }
    }

    /* JADX INFO: renamed from: k.h$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends WindowCallbackC20930i {

        /* JADX INFO: renamed from: b */
        public C19627v.e f63224b;

        /* JADX INFO: renamed from: c */
        public boolean f63225c;

        /* JADX INFO: renamed from: d */
        public boolean f63226d;

        /* JADX INFO: renamed from: e */
        public boolean f63227e;

        public h(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: renamed from: a */
        public final void m26156a(Window.Callback callback) {
            try {
                this.f63225c = true;
                callback.onContentChanged();
            } finally {
                this.f63225c = false;
            }
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z10 = this.f63226d;
            Window.Callback callback = this.f67975a;
            if (z10) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            return LayoutInflaterFactory2C19613h.this.m26127A(keyEvent) || callback.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!this.f67975a.dispatchKeyShortcutEvent(keyEvent)) {
                int keyCode = keyEvent.getKeyCode();
                LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
                layoutInflaterFactory2C19613h.m26133G();
                AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
                if (abstractC19606a == null || !abstractC19606a.mo26079i(keyCode, keyEvent)) {
                    m mVar = layoutInflaterFactory2C19613h.f63205p0;
                    if (mVar == null || !layoutInflaterFactory2C19613h.m26138L(mVar, keyEvent.getKeyCode(), keyEvent)) {
                        if (layoutInflaterFactory2C19613h.f63205p0 == null) {
                            m mVarM26132F = layoutInflaterFactory2C19613h.m26132F(0);
                            layoutInflaterFactory2C19613h.m26139M(mVarM26132F, keyEvent);
                            boolean zM26138L = layoutInflaterFactory2C19613h.m26138L(mVarM26132F, keyEvent.getKeyCode(), keyEvent);
                            mVarM26132F.f63247k = false;
                            if (zM26138L) {
                            }
                        }
                        return false;
                    }
                    m mVar2 = layoutInflaterFactory2C19613h.f63205p0;
                    if (mVar2 != null) {
                        mVar2.f63248l = true;
                        return true;
                    }
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
            if (this.f63225c) {
                this.f67975a.onContentChanged();
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof C8606f)) {
                return this.f67975a.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public final View onCreatePanelView(int i10) {
            C19627v.e eVar = this.f63224b;
            if (eVar != null) {
                View view = i10 == 0 ? new View(C19627v.this.f63273a.f30264a.getContext()) : null;
                if (view != null) {
                    return view;
                }
            }
            return this.f67975a.onCreatePanelView(i10);
        }

        @Override // p784o.WindowCallbackC20930i, android.view.Window.Callback
        public final boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if (i10 == 108) {
                layoutInflaterFactory2C19613h.m26133G();
                AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
                if (abstractC19606a != null) {
                    abstractC19606a.mo26073c(true);
                }
            } else {
                layoutInflaterFactory2C19613h.getClass();
            }
            return true;
        }

        @Override // p784o.WindowCallbackC20930i, android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            if (this.f63227e) {
                this.f67975a.onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if (i10 == 108) {
                layoutInflaterFactory2C19613h.m26133G();
                AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
                if (abstractC19606a != null) {
                    abstractC19606a.mo26073c(false);
                    return;
                }
                return;
            }
            if (i10 != 0) {
                layoutInflaterFactory2C19613h.getClass();
                return;
            }
            m mVarM26132F = layoutInflaterFactory2C19613h.m26132F(i10);
            if (mVarM26132F.f63249m) {
                layoutInflaterFactory2C19613h.m26146y(mVarM26132F, false);
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            C8606f c8606f = menu instanceof C8606f ? (C8606f) menu : null;
            if (i10 == 0 && c8606f == null) {
                return false;
            }
            if (c8606f != null) {
                c8606f.f29875x = true;
            }
            C19627v.e eVar = this.f63224b;
            if (eVar != null && i10 == 0) {
                C19627v c19627v = C19627v.this;
                if (!c19627v.f63276d) {
                    c19627v.f63273a.f30275l = true;
                    c19627v.f63276d = true;
                }
            }
            boolean zOnPreparePanel = this.f67975a.onPreparePanel(i10, view, menu);
            if (c8606f != null) {
                c8606f.f29875x = false;
            }
            return zOnPreparePanel;
        }

        @Override // p784o.WindowCallbackC20930i, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            C8606f c8606f = LayoutInflaterFactory2C19613h.this.m26132F(0).f63244h;
            if (c8606f != null) {
                super.onProvideKeyboardShortcuts(list, c8606f, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = LayoutInflaterFactory2C19613h.this;
            if (!layoutInflaterFactory2C19613h.f63189b0 || i10 != 0) {
                return WindowCallbackC20930i.a.m27514b(this.f67975a, callback, i10);
            }
            C20927f.a aVar = new C20927f.a(layoutInflaterFactory2C19613h.f63200l, callback);
            AbstractC20923b abstractC20923bMo26120s = layoutInflaterFactory2C19613h.mo26120s(aVar);
            if (abstractC20923bMo26120s != null) {
                return aVar.m27506a(abstractC20923bMo26120s);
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
