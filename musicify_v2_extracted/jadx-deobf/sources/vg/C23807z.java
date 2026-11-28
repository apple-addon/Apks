package vg;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import kg.C19945f;
import p038Bg.C0402g;
import p082Dg.C0864h;
import p138G8.C1595p;
import p196J4.C2615P0;
import p371Re.C5127C3;
import p452Ve.C7202l;
import p935wg.C24705i;
import sg.C23199c;
import sg.C23204h;
import ug.InterfaceC23526a;

/* JADX INFO: renamed from: vg.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23807z {

    /* JADX INFO: renamed from: a */
    public final Context f79628a;

    /* JADX INFO: renamed from: b */
    public final C23767E f79629b;

    /* JADX INFO: renamed from: c */
    public final C5127C3 f79630c;

    /* JADX INFO: renamed from: d */
    public final long f79631d;

    /* JADX INFO: renamed from: e */
    public C23763A f79632e;

    /* JADX INFO: renamed from: f */
    public C23763A f79633f;

    /* JADX INFO: renamed from: g */
    public boolean f79634g;

    /* JADX INFO: renamed from: h */
    public C23802u f79635h;

    /* JADX INFO: renamed from: i */
    public final C23773K f79636i;

    /* JADX INFO: renamed from: j */
    public final C0402g f79637j;

    /* JADX INFO: renamed from: k */
    public final C1595p f79638k;

    /* JADX INFO: renamed from: l */
    public final C2615P0 f79639l;

    /* JADX INFO: renamed from: m */
    public final C23793l f79640m;

    /* JADX INFO: renamed from: n */
    public final C23199c f79641n;

    /* JADX INFO: renamed from: o */
    public final C23204h f79642o;

    /* JADX INFO: renamed from: p */
    public final C24705i f79643p;

    public C23807z(C19945f c19945f, C23773K c23773k, C23199c c23199c, C23767E c23767e, C1595p c1595p, C2615P0 c2615p0, C0402g c0402g, C23793l c23793l, C23204h c23204h, C24705i c24705i) {
        this.f79629b = c23767e;
        c19945f.m26416a();
        this.f79628a = c19945f.f64510a;
        this.f79636i = c23773k;
        this.f79641n = c23199c;
        this.f79638k = c1595p;
        this.f79639l = c2615p0;
        this.f79637j = c0402g;
        this.f79640m = c23793l;
        this.f79642o = c23204h;
        this.f79643p = c24705i;
        this.f79631d = System.currentTimeMillis();
        this.f79630c = new C5127C3();
    }

    /* JADX INFO: renamed from: a */
    public final void m30168a(C0864h c0864h) {
        File file;
        C24705i.m30704a();
        C24705i.m30704a();
        C23763A c23763a = this.f79632e;
        c23763a.getClass();
        try {
            String str = c23763a.f79505a;
            C0402g c0402g = c23763a.f79506b;
            c0402g.getClass();
            new File(c0402g.f1424c, str).createNewFile();
        } catch (IOException unused) {
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        try {
            try {
                try {
                    this.f79638k.mo2678a(new InterfaceC23526a() { // from class: vg.y
                        @Override // ug.InterfaceC23526a
                        /* JADX INFO: renamed from: a */
                        public final void mo29852a(String str2) {
                            C23807z c23807z = this.f79627a;
                            c23807z.getClass();
                            c23807z.f79643p.f84182a.m30703a(new RunnableC23805x(c23807z, System.currentTimeMillis() - c23807z.f79631d, str2));
                        }
                    });
                    this.f79635h.m30166f();
                    if (!c0864h.m1525b().f2870b.f2875a) {
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                    }
                    C23802u c23802u = this.f79635h;
                    c23802u.getClass();
                    C24705i.m30704a();
                    C23766D c23766d = c23802u.f79613n;
                    if (!(c23766d != null && c23766d.f79518e.get())) {
                        Log.isLoggable("FirebaseCrashlytics", 2);
                        try {
                            c23802u.m30162b(true, c0864h, true);
                            Log.isLoggable("FirebaseCrashlytics", 2);
                        } catch (Exception unused2) {
                        }
                    }
                    this.f79635h.m30167g(c0864h.f2890i.get().f24506a);
                    C24705i.m30704a();
                    C23763A c23763a2 = this.f79632e;
                    String str2 = c23763a2.f79505a;
                    C0402g c0402g2 = c23763a2.f79506b;
                    c0402g2.getClass();
                    file = new File(c0402g2.f1424c, str2);
                    file.delete();
                } catch (Exception unused3) {
                }
            } catch (Throwable th2) {
                C24705i.m30704a();
                try {
                    C23763A c23763a3 = this.f79632e;
                    String str3 = c23763a3.f79505a;
                    C0402g c0402g3 = c23763a3.f79506b;
                    c0402g3.getClass();
                    new File(c0402g3.f1424c, str3).delete();
                } catch (Exception unused4) {
                }
                throw th2;
            }
        } catch (Exception unused5) {
            C24705i.m30704a();
            C23763A c23763a4 = this.f79632e;
            String str4 = c23763a4.f79505a;
            C0402g c0402g4 = c23763a4.f79506b;
            c0402g4.getClass();
            file = new File(c0402g4.f1424c, str4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30169b(Boolean bool) {
        Boolean boolM30126a;
        C23767E c23767e = this.f79629b;
        synchronized (c23767e) {
            if (bool != null) {
                boolM30126a = bool;
            } else {
                C19945f c19945f = c23767e.f79520b;
                c19945f.m26416a();
                boolM30126a = c23767e.m30126a(c19945f.f64510a);
            }
            c23767e.f79524f = boolM30126a;
            SharedPreferences.Editor editorEdit = c23767e.f79519a.edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (c23767e.f79521c) {
                try {
                    if (c23767e.m30127b()) {
                        if (!c23767e.f79523e) {
                            c23767e.f79522d.m9688d(null);
                            c23767e.f79523e = true;
                        }
                    } else if (c23767e.f79523e) {
                        c23767e.f79522d = new C7202l<>();
                        c23767e.f79523e = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30170c(final String str, final String str2) {
        this.f79643p.f84182a.m30703a(new Runnable() { // from class: vg.v
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                String str4 = str2;
                C23802u c23802u = this.f79618a.f79635h;
                c23802u.getClass();
                try {
                    c23802u.f79603d.f85758d.m31282b(str3, str4);
                } catch (IllegalArgumentException e10) {
                    Context context = c23802u.f79600a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e10;
                    }
                }
            }
        });
    }
}
