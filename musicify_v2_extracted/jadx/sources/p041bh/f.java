package p041bh;

import K2.C1574b;
import K2.InterfaceC1581i;
import N2.c;
import O2.e;
import Qg.g;
import Zg.C2810b;
import Zg.s;
import Zg.x;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.z;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f36181c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f36182d = Eg.b.e(s.f28541b, new L2.b(a.f36185a), null, 12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dg.a f36183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p041bh.b f36184b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<C1574b, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36185a = new a(1);

        @Override // p308oi.l
        public final e invoke(C1574b c1574b) {
            C1574b ex = c1574b;
            kotlin.jvm.internal.l.g(ex, "ex");
            if (Build.VERSION.SDK_INT >= 33) {
                kotlin.jvm.internal.l.f(Process.myProcessName(), "myProcessName()");
            } else if (Application.getProcessName() == null) {
                p384se.f.a();
            }
            return O2.f.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<Object>[] f36186a = {G.f62970a.h(new z("dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", b.class))};
    }

    public f(p229kg.f fVar, p108ei.e eVar, p108ei.e eVar2, g gVar) throws PackageManager.NameNotFoundException {
        fVar.a();
        Context context = fVar.f62893a;
        kotlin.jvm.internal.l.f(context, "firebaseApp.applicationContext");
        x.f28575a.getClass();
        C2810b c2810bA = x.a(fVar);
        Dg.a aVar = new Dg.a(context);
        d dVar = new d(c2810bA, eVar);
        f36181c.getClass();
        p041bh.b bVar = new p041bh.b(eVar2, gVar, c2810bA, dVar, (InterfaceC1581i) f36182d.a(context, b.f36186a[0]));
        this.f36183a = aVar;
        this.f36184b = bVar;
    }

    public final double a() {
        Bundle bundle = (Bundle) this.f36183a.f2865a;
        Double dValueOf = bundle.containsKey("firebase_sessions_sampling_rate") ? Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate")) : null;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        e eVar = this.f36184b.b().f36197b;
        if (eVar == null) {
            kotlin.jvm.internal.l.m("sessionConfigs");
            throw null;
        }
        Double d10 = eVar.f36177b;
        if (d10 != null) {
            double dDoubleValue2 = d10.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r5.d(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(p150gi.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p041bh.g
            if (r0 == 0) goto L13
            r0 = r6
            bh.g r0 = (p041bh.g) r0
            int r1 = r0.f36190d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36190d = r1
            goto L18
        L13:
            bh.g r0 = new bh.g
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f36188b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36190d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L57
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            bh.f r5 = r0.f36187a
            p020ai.r.b(r6)
            goto L49
        L38:
            p020ai.r.b(r6)
            r0.f36187a = r5
            r0.f36190d = r4
            Dg.a r6 = r5.f36183a
            r6.getClass()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            if (r6 != r1) goto L49
            goto L56
        L49:
            bh.b r5 = r5.f36184b
            r6 = 0
            r0.f36187a = r6
            r0.f36190d = r3
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L57
        L56:
            return r1
        L57:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p041bh.f.b(gi.c):java.lang.Object");
    }
}
