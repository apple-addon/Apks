package p443vg;

import Bg.g;
import G8.p;
import J4.P0;
import Re.C3;
import Ve.l;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p229kg.f;
import p385sg.c;
import p385sg.h;
import p462wg.i;
import ug.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f77865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f77866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3 f77867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f77868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A f77869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public A f77870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u f77872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f77873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f77874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f77875k;
    public final P0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C6357l f77876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f77877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f77878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f77879p;

    public z(f fVar, K k10, c cVar, E e10, p pVar, P0 p8, g gVar, C6357l c6357l, h hVar, i iVar) {
        this.f77866b = e10;
        fVar.a();
        this.f77865a = fVar.f62893a;
        this.f77873i = k10;
        this.f77877n = cVar;
        this.f77875k = pVar;
        this.l = p8;
        this.f77874j = gVar;
        this.f77876m = c6357l;
        this.f77878o = hVar;
        this.f77879p = iVar;
        this.f77868d = System.currentTimeMillis();
        this.f77867c = new C3();
    }

    public final void a(Dg.h hVar) {
        File file;
        i.a();
        i.a();
        A a10 = this.f77869e;
        a10.getClass();
        try {
            String str = a10.f77743a;
            g gVar = a10.f77744b;
            gVar.getClass();
            new File(gVar.f1436c, str).createNewFile();
        } catch (IOException unused) {
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        try {
            try {
                try {
                    this.f77875k.a(new a() { // from class: vg.y
                        @Override // ug.a
                        public final void a(String str2) {
                            z zVar = this.f77864a;
                            zVar.getClass();
                            zVar.f77879p.f82338a.a(new x(zVar, System.currentTimeMillis() - zVar.f77868d, str2));
                        }
                    });
                    this.f77872h.f();
                    if (!hVar.b().f2868b.f2873a) {
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                    }
                    u uVar = this.f77872h;
                    uVar.getClass();
                    i.a();
                    D d10 = uVar.f77850n;
                    if (!(d10 != null && d10.f77756e.get())) {
                        Log.isLoggable("FirebaseCrashlytics", 2);
                        try {
                            uVar.b(true, hVar, true);
                            Log.isLoggable("FirebaseCrashlytics", 2);
                        } catch (Exception unused2) {
                        }
                    }
                    this.f77872h.g(hVar.f2888i.get().f24187a);
                    i.a();
                    A a11 = this.f77869e;
                    String str2 = a11.f77743a;
                    g gVar2 = a11.f77744b;
                    gVar2.getClass();
                    file = new File(gVar2.f1436c, str2);
                    file.delete();
                } catch (Exception unused3) {
                }
            } catch (Throwable th2) {
                i.a();
                try {
                    A a12 = this.f77869e;
                    String str3 = a12.f77743a;
                    g gVar3 = a12.f77744b;
                    gVar3.getClass();
                    new File(gVar3.f1436c, str3).delete();
                } catch (Exception unused4) {
                }
                throw th2;
            }
        } catch (Exception unused5) {
            i.a();
            A a13 = this.f77869e;
            String str4 = a13.f77743a;
            g gVar4 = a13.f77744b;
            gVar4.getClass();
            file = new File(gVar4.f1436c, str4);
        }
    }

    public final void b(Boolean bool) {
        Boolean boolA;
        E e10 = this.f77866b;
        synchronized (e10) {
            if (bool != null) {
                boolA = bool;
            } else {
                f fVar = e10.f77758b;
                fVar.a();
                boolA = e10.a(fVar.f62893a);
            }
            e10.f77762f = boolA;
            SharedPreferences.Editor editorEdit = e10.f77757a.edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (e10.f77759c) {
                try {
                    if (e10.b()) {
                        if (!e10.f77761e) {
                            e10.f77760d.d(null);
                            e10.f77761e = true;
                        }
                    } else if (e10.f77761e) {
                        e10.f77760d = new l<>();
                        e10.f77761e = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void c(final String str, final String str2) {
        this.f77879p.f82338a.a(new Runnable() { // from class: vg.v
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                String str4 = str2;
                u uVar = this.f77855a.f77872h;
                uVar.getClass();
                try {
                    uVar.f77841d.f83901d.b(str3, str4);
                } catch (IllegalArgumentException e10) {
                    Context context = uVar.f77838a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e10;
                    }
                }
            }
        });
    }
}
