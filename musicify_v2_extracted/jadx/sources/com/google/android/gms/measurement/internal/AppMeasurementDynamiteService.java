package com.google.android.gms.measurement.internal;

import F.C1093a;
import Nj.I0;
import Re.C1;
import Re.C1892b0;
import Re.C1906e;
import Re.C1931j;
import Re.C1947m0;
import Re.C1973r2;
import Re.C1995w;
import Re.C1998w2;
import Re.C2;
import Re.D2;
import Re.E1;
import Re.F;
import Re.F2;
import Re.G;
import Re.H1;
import Re.I;
import Re.I1;
import Re.M0;
import Re.M1;
import Re.N1;
import Re.O0;
import Re.P1;
import Re.Q1;
import Re.R0;
import Re.R3;
import Re.RunnableC1894b2;
import Re.RunnableC1903d1;
import Re.RunnableC1909e2;
import Re.RunnableC1929i2;
import Re.RunnableC1944l2;
import Re.RunnableC1954n2;
import Re.RunnableC1959o2;
import Re.RunnableC1979s3;
import Re.RunnableC1993v2;
import Re.RunnableC2008y2;
import Re.S;
import Re.S1;
import Re.T0;
import Re.T1;
import Re.U2;
import Re.W3;
import Re.Z1;
import Re.o4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.AbstractBinderC4651n0;
import com.google.android.gms.internal.measurement.C4720x0;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.internal.measurement.InterfaceC4672q0;
import com.google.android.gms.internal.measurement.InterfaceC4699u0;
import com.google.android.gms.internal.measurement.InterfaceC4706v0;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC4651n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R0 f54212f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1093a f54213g = new C1093a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements H1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC4699u0 f54214a;

        public a(InterfaceC4699u0 interfaceC4699u0) {
            this.f54214a = interfaceC4699u0;
        }

        @Override // Re.H1
        public final void a(long j10, Bundle bundle, String str, String str2) {
            try {
                this.f54214a.m1(j10, bundle, str, str2);
            } catch (RemoteException e10) {
                R0 r10 = AppMeasurementDynamiteService.this.f54212f;
                if (r10 != null) {
                    C1947m0 c1947m0 = r10.f17600j;
                    R0.h(c1947m0);
                    c1947m0.f17994j.a(e10, "Event listener threw exception");
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements E1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC4699u0 f54216a;

        public b(InterfaceC4699u0 interfaceC4699u0) {
            this.f54216a = interfaceC4699u0;
        }
    }

    public static void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4672q0 interfaceC4672q0) {
        try {
            interfaceC4672q0.k1();
        } catch (RemoteException e10) {
            R0 r10 = appMeasurementDynamiteService.f54212f;
            C5538m.h(r10);
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    public final void A() {
        if (this.f54212f == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void beginAdUnitExposure(String str, long j10) throws RemoteException {
        A();
        C1995w c1995w = this.f54212f.f17575Q;
        R0.d(c1995w);
        c1995w.o(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.z(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void clearMeasurementEnabled(long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.n();
        i10.k().r(new RunnableC1959o2(i10, (Boolean) null));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void endAdUnitExposure(String str, long j10) throws RemoteException {
        A();
        C1995w c1995w = this.f54212f.f17575Q;
        R0.d(c1995w);
        c1995w.r(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void generateEventId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        o4 o4Var = this.f54212f.f17602x;
        R0.g(o4Var);
        long jR0 = o4Var.r0();
        A();
        o4 o4Var2 = this.f54212f.f17602x;
        R0.g(o4Var2);
        o4Var2.G(interfaceC4665p0, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getAppInstanceId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        o10.r(new C1(this, 0, interfaceC4665p0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCachedAppInstanceId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        j1(i10.f17429g.get(), interfaceC4665p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getConditionalUserProperties(String str, String str2, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        o10.r(new RunnableC1979s3(this, interfaceC4665p0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCurrentScreenClass(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        F2 f10 = i10.f18141a.f17573L;
        R0.e(f10);
        D2 d10 = f10.f17247c;
        j1(d10 != null ? d10.f17226b : null, interfaceC4665p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getCurrentScreenName(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        F2 f10 = i10.f18141a.f17573L;
        R0.e(f10);
        D2 d10 = f10.f17247c;
        j1(d10 != null ? d10.f17225a : null, interfaceC4665p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getGmpAppId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        R0 r10 = i10.f18141a;
        String string = r10.f17585b;
        if (string == null) {
            string = null;
            try {
                Context context = r10.f17583a;
                String strA = r10.f17577U;
                C5538m.h(context);
                Resources resources = context.getResources();
                if (TextUtils.isEmpty(strA)) {
                    strA = M0.a(context);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", strA);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e10) {
                C1947m0 c1947m0 = r10.f17600j;
                R0.h(c1947m0);
                c1947m0.f17991f.a(e10, "getGoogleAppId failed with exception");
            }
        }
        j1(string, interfaceC4665p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getMaxUserProperties(String str, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        R0.e(this.f54212f.f17574M);
        C5538m.e(str);
        A();
        o4 o4Var = this.f54212f.f17602x;
        R0.g(o4Var);
        o4Var.F(interfaceC4665p0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getSessionId(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.k().r(new RunnableC1944l2(i10, interfaceC4665p0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getTestFlag(InterfaceC4665p0 interfaceC4665p0, int i10) throws RemoteException {
        A();
        if (i10 == 0) {
            o4 o4Var = this.f54212f.f17602x;
            R0.g(o4Var);
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            AtomicReference atomicReference = new AtomicReference();
            o4Var.M((String) i11.k().n(atomicReference, 15000L, "String test flag value", new RunnableC1909e2(i11, atomicReference)), interfaceC4665p0);
            return;
        }
        if (i10 == 1) {
            o4 o4Var2 = this.f54212f.f17602x;
            R0.g(o4Var2);
            I1 i12 = this.f54212f.f17574M;
            R0.e(i12);
            AtomicReference atomicReference2 = new AtomicReference();
            o4Var2.G(interfaceC4665p0, ((Long) i12.k().n(atomicReference2, 15000L, "long test flag value", new T0(i12, atomicReference2, 1))).longValue());
            return;
        }
        if (i10 == 2) {
            o4 o4Var3 = this.f54212f.f17602x;
            R0.g(o4Var3);
            I1 i13 = this.f54212f.f17574M;
            R0.e(i13);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) i13.k().n(atomicReference3, 15000L, "double test flag value", new I0(i13, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                interfaceC4665p0.o(bundle);
                return;
            } catch (RemoteException e10) {
                C1947m0 c1947m0 = o4Var3.f18141a.f17600j;
                R0.h(c1947m0);
                c1947m0.f17994j.a(e10, "Error returning double value to wrapper");
                return;
            }
        }
        if (i10 == 3) {
            o4 o4Var4 = this.f54212f.f17602x;
            R0.g(o4Var4);
            I1 i14 = this.f54212f.f17574M;
            R0.e(i14);
            AtomicReference atomicReference4 = new AtomicReference();
            o4Var4.F(interfaceC4665p0, ((Integer) i14.k().n(atomicReference4, 15000L, "int test flag value", new RunnableC1954n2(i14, atomicReference4))).intValue());
            return;
        }
        if (i10 != 4) {
            return;
        }
        o4 o4Var5 = this.f54212f.f17602x;
        R0.g(o4Var5);
        I1 i15 = this.f54212f.f17574M;
        R0.e(i15);
        AtomicReference atomicReference5 = new AtomicReference();
        o4Var5.J(interfaceC4665p0, ((Boolean) i15.k().n(atomicReference5, 15000L, "boolean test flag value", new T1(i15, 0, atomicReference5))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void getUserProperties(String str, String str2, boolean z10, InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        o10.r(new RunnableC1993v2(this, interfaceC4665p0, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void initForTests(Map map) throws RemoteException {
        A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void initialize(p441ve.a aVar, C4720x0 c4720x0, long j10) throws RemoteException {
        R0 r10 = this.f54212f;
        if (r10 == null) {
            Context context = (Context) p441ve.b.j1(aVar);
            C5538m.h(context);
            this.f54212f = R0.c(context, c4720x0, Long.valueOf(j10));
        } else {
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.b("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void isDataCollectionEnabled(InterfaceC4665p0 interfaceC4665p0) throws RemoteException {
        A();
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        o10.r(new U2(this, interfaceC4665p0));
    }

    public final void j1(String str, InterfaceC4665p0 interfaceC4665p0) {
        A();
        o4 o4Var = this.f54212f.f17602x;
        R0.g(o4Var);
        o4Var.M(str, interfaceC4665p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.A(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException {
        A();
        C5538m.e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        G g10 = new G(str2, new F(bundle), "app", j10);
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        o10.r(new RunnableC1903d1(this, interfaceC4665p0, g10, str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void logHealthData(int i10, String str, p441ve.a aVar, p441ve.a aVar2, p441ve.a aVar3) throws RemoteException {
        A();
        Object objJ1 = aVar == null ? null : p441ve.b.j1(aVar);
        Object objJ2 = aVar2 == null ? null : p441ve.b.j1(aVar2);
        Object objJ3 = aVar3 != null ? p441ve.b.j1(aVar3) : null;
        C1947m0 c1947m0 = this.f54212f.f17600j;
        R0.h(c1947m0);
        c1947m0.p(i10, true, false, str, objJ1, objJ2, objJ3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityCreated(p441ve.a aVar, Bundle bundle, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityCreatedByScionActivityInfo(A0.a0(activity), bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityCreatedByScionActivityInfo(A0 a10, Bundle bundle, long j10) {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        C1973r2 c1973r2 = i10.f17425c;
        if (c1973r2 != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
            c1973r2.b(a10, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityDestroyed(p441ve.a aVar, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityDestroyedByScionActivityInfo(A0.a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityDestroyedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        C1973r2 c1973r2 = i10.f17425c;
        if (c1973r2 != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
            c1973r2.a(a10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityPaused(p441ve.a aVar, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityPausedByScionActivityInfo(A0.a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityPausedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        C1973r2 c1973r2 = i10.f17425c;
        if (c1973r2 != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
            c1973r2.c(a10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityResumed(p441ve.a aVar, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityResumedByScionActivityInfo(A0.a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityResumedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        C1973r2 c1973r2 = i10.f17425c;
        if (c1973r2 != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
            c1973r2.e(a10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivitySaveInstanceState(p441ve.a aVar, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(A0.a0(activity), interfaceC4665p0, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivitySaveInstanceStateByScionActivityInfo(A0 a10, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        C1973r2 c1973r2 = i10.f17425c;
        Bundle bundle = new Bundle();
        if (c1973r2 != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
            c1973r2.d(a10, bundle);
        }
        try {
            interfaceC4665p0.o(bundle);
        } catch (RemoteException e10) {
            C1947m0 c1947m0 = this.f54212f.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.a(e10, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStarted(p441ve.a aVar, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityStartedByScionActivityInfo(A0.a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStartedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        if (i10.f17425c != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStopped(p441ve.a aVar, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        onActivityStoppedByScionActivityInfo(A0.a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void onActivityStoppedByScionActivityInfo(A0 a10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        if (i10.f17425c != null) {
            I1 i11 = this.f54212f.f17574M;
            R0.e(i11);
            i11.E();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void performAction(Bundle bundle, InterfaceC4665p0 interfaceC4665p0, long j10) throws RemoteException {
        A();
        interfaceC4665p0.o(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void registerOnMeasurementEventListener(InterfaceC4699u0 interfaceC4699u0) throws RemoteException {
        Object aVar;
        A();
        synchronized (this.f54213g) {
            try {
                aVar = (H1) this.f54213g.get(Integer.valueOf(interfaceC4699u0.a()));
                if (aVar == null) {
                    aVar = new a(interfaceC4699u0);
                    this.f54213g.put(Integer.valueOf(interfaceC4699u0.a()), aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.n();
        if (i10.f17427e.add(aVar)) {
            return;
        }
        i10.j().f17994j.b("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void resetAnalyticsData(long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.J(null);
        i10.k().r(new RunnableC1929i2(i10, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void retrieveAndUploadBatches(InterfaceC4672q0 interfaceC4672q0) {
        C2 c10;
        A();
        C1931j c1931j = this.f54212f.f17595g;
        S<Boolean> s10 = I.f17329Q0;
        if (c1931j.r(null, s10)) {
            I1 i10 = this.f54212f.f17574M;
            R0.e(i10);
            if (i10.f18141a.f17595g.r(null, s10)) {
                i10.n();
                if (i10.k().t()) {
                    i10.j().f17991f.b("Cannot retrieve and upload batches from analytics worker thread");
                    return;
                }
                if (Thread.currentThread() == i10.k().f17491d) {
                    i10.j().f17991f.b("Cannot retrieve and upload batches from analytics network thread");
                    return;
                }
                if (C1906e.g()) {
                    i10.j().f17991f.b("Cannot retrieve and upload batches from main thread");
                    return;
                }
                i10.j().f17987H.b("[sgtm] Started client-side batch upload work.");
                int i11 = 0;
                boolean z10 = false;
                int i12 = 0;
                while (!z10) {
                    i10.j().f17987H.b("[sgtm] Getting upload batches from service (FE)");
                    AtomicReference atomicReference = new AtomicReference();
                    O0 o0K = i10.k();
                    Q1 q2 = new Q1();
                    q2.f17565b = i10;
                    q2.f17566c = atomicReference;
                    o0K.n(atomicReference, 10000L, "[sgtm] Getting upload batches", q2);
                    W3 w10 = (W3) atomicReference.get();
                    if (w10 == null || w10.f17669a.isEmpty()) {
                        break;
                    }
                    i10.j().f17987H.a(Integer.valueOf(w10.f17669a.size()), "[sgtm] Retrieved upload batches. count");
                    int size = w10.f17669a.size() + i11;
                    for (R3 r10 : w10.f17669a) {
                        try {
                            URL url = new URI(r10.f17611c).toURL();
                            AtomicReference atomicReference2 = new AtomicReference();
                            C1892b0 c1892b0O = i10.f18141a.o();
                            c1892b0O.n();
                            C5538m.h(c1892b0O.f17719g);
                            String str = c1892b0O.f17719g;
                            i10.j().f17987H.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", Long.valueOf(r10.f17609a), r10.f17611c, Integer.valueOf(r10.f17610b.length));
                            if (!TextUtils.isEmpty(r10.f17615g)) {
                                i10.j().f17987H.c("[sgtm] Uploading data from app. row_id", Long.valueOf(r10.f17609a), r10.f17615g);
                            }
                            HashMap map = new HashMap();
                            for (String str2 : r10.f17612d.keySet()) {
                                String string = r10.f17612d.getString(str2);
                                if (!TextUtils.isEmpty(string)) {
                                    map.put(str2, string);
                                }
                            }
                            C1998w2 c1998w2 = i10.f18141a.f17576T;
                            R0.h(c1998w2);
                            byte[] bArr = r10.f17610b;
                            S1 s11 = new S1();
                            s11.f17626a = i10;
                            s11.f17627b = atomicReference2;
                            s11.f17628c = r10;
                            c1998w2.h();
                            C5538m.h(url);
                            C5538m.h(bArr);
                            c1998w2.k().p(new RunnableC2008y2(c1998w2, str, url, bArr, map, s11));
                            try {
                                o4 o4VarE = i10.e();
                                o4VarE.f18141a.f17572H.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j10 = jCurrentTimeMillis + DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
                                synchronized (atomicReference2) {
                                    for (long jCurrentTimeMillis2 = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = j10 - System.currentTimeMillis()) {
                                        try {
                                            atomicReference2.wait(jCurrentTimeMillis2);
                                            o4VarE.f18141a.f17572H.getClass();
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } catch (InterruptedException unused) {
                                i10.j().f17994j.b("[sgtm] Interrupted waiting for uploading batch");
                            }
                            c10 = atomicReference2.get() == null ? C2.UNKNOWN : (C2) atomicReference2.get();
                        } catch (MalformedURLException | URISyntaxException e10) {
                            i10.j().f17991f.d("[sgtm] Bad upload url for row_id", r10.f17611c, Long.valueOf(r10.f17609a), e10);
                            c10 = C2.FAILURE;
                        }
                        if (c10 != C2.SUCCESS) {
                            if (c10 == C2.BACKOFF) {
                                z10 = true;
                                break;
                            }
                        } else {
                            i12++;
                        }
                    }
                    i11 = size;
                }
                i10.j().f17987H.c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i11), Integer.valueOf(i12));
                $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(this, interfaceC4672q0);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        A();
        if (bundle == null) {
            C1947m0 c1947m0 = this.f54212f.f17600j;
            R0.h(c1947m0);
            c1947m0.f17991f.b("Conditional user property must not be null");
        } else {
            I1 i10 = this.f54212f.f17574M;
            R0.e(i10);
            i10.w(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConsent(Bundle bundle, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        O0 o0K = i10.k();
        P1 p8 = new P1();
        p8.f17555a = i10;
        p8.f17556b = bundle;
        p8.f17557c = j10;
        o0K.s(p8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.v(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setCurrentScreen(p441ve.a aVar, String str, String str2, long j10) throws RemoteException {
        A();
        Activity activity = (Activity) p441ve.b.j1(aVar);
        C5538m.h(activity);
        setCurrentScreenByScionActivityInfo(A0.a0(activity), str, str2, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        if (r7 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r7 > 500) goto L34;
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.A0 r3, java.lang.String r4, java.lang.String r5, long r6) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.A0, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setDataCollectionEnabled(boolean z10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.n();
        i10.k().r(new Z1(i10, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setDefaultEventParameters(Bundle bundle) {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        O0 o0K = i10.k();
        N1 n10 = new N1();
        n10.f17487b = i10;
        n10.f17488c = bundle2;
        o0K.r(n10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setEventInterceptor(InterfaceC4699u0 interfaceC4699u0) throws RemoteException {
        A();
        b bVar = new b(interfaceC4699u0);
        O0 o10 = this.f54212f.f17601k;
        R0.h(o10);
        if (!o10.t()) {
            O0 o11 = this.f54212f.f17601k;
            R0.h(o11);
            o11.r(new com.google.android.gms.measurement.internal.a(this, bVar));
            return;
        }
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.g();
        i10.n();
        E1 e10 = i10.f17426d;
        if (bVar != e10) {
            C5538m.j("EventInterceptor already set.", e10 == null);
        }
        i10.f17426d = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setInstanceIdProvider(InterfaceC4706v0 interfaceC4706v0) throws RemoteException {
        A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setMeasurementEnabled(boolean z10, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        Boolean boolValueOf = Boolean.valueOf(z10);
        i10.n();
        i10.k().r(new RunnableC1959o2(i10, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setMinimumSessionDuration(long j10) throws RemoteException {
        A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setSessionTimeoutDuration(long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.k().r(new RunnableC1894b2(i10, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        Uri data = intent.getData();
        if (data == null) {
            i10.j().f17996x.b("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        R0 r10 = i10.f18141a;
        if (queryParameter == null || !queryParameter.equals("1")) {
            i10.j().f17996x.b("[sgtm] Preview Mode was not enabled.");
            r10.f17595g.f17897c = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        i10.j().f17996x.a(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        r10.f17595g.f17897c = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setUserId(String str, long j10) throws RemoteException {
        A();
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        if (str != null && TextUtils.isEmpty(str)) {
            C1947m0 c1947m0 = i10.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.b("User ID must be non-empty or null");
        } else {
            O0 o0K = i10.k();
            M1 m10 = new M1();
            m10.f17477a = i10;
            m10.f17478b = str;
            o0K.r(m10);
            i10.B(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void setUserProperty(String str, String str2, p441ve.a aVar, boolean z10, long j10) throws RemoteException {
        A();
        Object objJ1 = p441ve.b.j1(aVar);
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.B(str, str2, objJ1, z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4630k0
    public void unregisterOnMeasurementEventListener(InterfaceC4699u0 interfaceC4699u0) throws RemoteException {
        Object aVar;
        A();
        synchronized (this.f54213g) {
            aVar = (H1) this.f54213g.remove(Integer.valueOf(interfaceC4699u0.a()));
        }
        if (aVar == null) {
            aVar = new a(interfaceC4699u0);
        }
        I1 i10 = this.f54212f.f17574M;
        R0.e(i10);
        i10.n();
        if (i10.f17427e.remove(aVar)) {
            return;
        }
        i10.j().f17994j.b("OnEventListener had not been registered");
    }
}
