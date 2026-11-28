package com.google.android.gms.measurement.internal;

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
import com.google.android.gms.internal.measurement.AbstractBinderC17209n0;
import com.google.android.gms.internal.measurement.C16931A0;
import com.google.android.gms.internal.measurement.C17279x0;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.internal.measurement.InterfaceC17230q0;
import com.google.android.gms.internal.measurement.InterfaceC17258u0;
import com.google.android.gms.internal.measurement.InterfaceC17265v0;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;
import p108F.C1199a;
import p292Nj.RunnableC4057I0;
import p371Re.C5131D2;
import p371Re.C5138F;
import p371Re.C5141F2;
import p371Re.C5143G;
import p371Re.C5153I;
import p371Re.C5155I1;
import p371Re.C5174M0;
import p371Re.C5184O0;
import p371Re.C5198R0;
import p371Re.C5201R3;
import p371Re.C5202S;
import p371Re.C5204S1;
import p371Re.C5226W3;
import p371Re.C5249b0;
import p371Re.C5266e;
import p371Re.C5296j;
import p371Re.C5315m0;
import p371Re.C5331o4;
import p371Re.C5347r2;
import p371Re.C5374w;
import p371Re.C5377w2;
import p371Re.EnumC5126C2;
import p371Re.InterfaceC5135E1;
import p371Re.InterfaceC5150H1;
import p371Re.RunnableC5125C1;
import p371Re.RunnableC5175M1;
import p371Re.RunnableC5180N1;
import p371Re.RunnableC5190P1;
import p371Re.RunnableC5195Q1;
import p371Re.RunnableC5208T0;
import p371Re.RunnableC5209T1;
import p371Re.RunnableC5215U2;
import p371Re.RunnableC5239Z1;
import p371Re.RunnableC5251b2;
import p371Re.RunnableC5262d1;
import p371Re.RunnableC5269e2;
import p371Re.RunnableC5293i2;
import p371Re.RunnableC5311l2;
import p371Re.RunnableC5323n2;
import p371Re.RunnableC5329o2;
import p371Re.RunnableC5354s3;
import p371Re.RunnableC5371v2;
import p371Re.RunnableC5388y2;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC17209n0 {

    /* JADX INFO: renamed from: f */
    public C5198R0 f55657f = null;

    /* JADX INFO: renamed from: g */
    public final C1199a f55658g = new C1199a();

    /* JADX INFO: renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17527a implements InterfaceC5150H1 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17258u0 f55659a;

        public C17527a(InterfaceC17258u0 interfaceC17258u0) {
            this.f55659a = interfaceC17258u0;
        }

        @Override // p371Re.InterfaceC5150H1
        /* JADX INFO: renamed from: a */
        public final void mo7455a(long j10, Bundle bundle, String str, String str2) {
            try {
                this.f55659a.mo20752m1(j10, bundle, str, str2);
            } catch (RemoteException e10) {
                C5198R0 c5198r0 = AppMeasurementDynamiteService.this.f55657f;
                if (c5198r0 != null) {
                    C5315m0 c5315m0 = c5198r0.f17828j;
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18227j.m7867a(e10, "Event listener threw exception");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17528b implements InterfaceC5135E1 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17258u0 f55661a;

        public C17528b(InterfaceC17258u0 interfaceC17258u0) {
            this.f55661a = interfaceC17258u0;
        }
    }

    public static void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC17230q0 interfaceC17230q0) {
        try {
            interfaceC17230q0.mo20992k1();
        } catch (RemoteException e10) {
            C5198R0 c5198r0 = appMeasurementDynamiteService.f55657f;
            C20856m.m27427h(c5198r0);
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m22184A() {
        if (this.f55657f == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void beginAdUnitExposure(String str, long j10) throws RemoteException {
        m22184A();
        C5374w c5374w = this.f55657f.f17803Q;
        C5198R0.m7581d(c5374w);
        c5374w.m7974o(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7479z(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void clearMeasurementEnabled(long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7749n();
        c5155i1.mo7590k().m7526r(new RunnableC5329o2(c5155i1, (Boolean) null));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void endAdUnitExposure(String str, long j10) throws RemoteException {
        m22184A();
        C5374w c5374w = this.f55657f.f17803Q;
        C5198R0.m7581d(c5374w);
        c5374w.m7977r(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void generateEventId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5331o4 c5331o4 = this.f55657f.f17831x;
        C5198R0.m7583g(c5331o4);
        long jM7924r0 = c5331o4.m7924r0();
        m22184A();
        C5331o4 c5331o5 = this.f55657f.f17831x;
        C5198R0.m7583g(c5331o5);
        c5331o5.m7896G(interfaceC17223p0, jM7924r0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getAppInstanceId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7526r(new RunnableC5125C1(this, 0, interfaceC17223p0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getCachedAppInstanceId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        m22185j1(c5155i1.f17652g.get(), interfaceC17223p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getConditionalUserProperties(String str, String str2, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7526r(new RunnableC5354s3(this, interfaceC17223p0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getCurrentScreenClass(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5141F2 c5141f2 = c5155i1.f18376a.f17801L;
        C5198R0.m7582e(c5141f2);
        C5131D2 c5131d2 = c5141f2.f17466c;
        m22185j1(c5131d2 != null ? c5131d2.f17445b : null, interfaceC17223p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getCurrentScreenName(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5141F2 c5141f2 = c5155i1.f18376a.f17801L;
        C5198R0.m7582e(c5141f2);
        C5131D2 c5131d2 = c5141f2.f17466c;
        m22185j1(c5131d2 != null ? c5131d2.f17444a : null, interfaceC17223p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getGmpAppId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5198R0 c5198r0 = c5155i1.f18376a;
        String string = c5198r0.f17813b;
        if (string == null) {
            string = null;
            try {
                Context context = c5198r0.f17811a;
                String strM7516a = c5198r0.f17805U;
                C20856m.m27427h(context);
                Resources resources = context.getResources();
                if (TextUtils.isEmpty(strM7516a)) {
                    strM7516a = C5174M0.m7516a(context);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", strM7516a);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e10) {
                C5315m0 c5315m0 = c5198r0.f17828j;
                C5198R0.m7584h(c5315m0);
                c5315m0.f18224f.m7867a(e10, "getGoogleAppId failed with exception");
            }
        }
        m22185j1(string, interfaceC17223p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getMaxUserProperties(String str, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5198R0.m7582e(this.f55657f.f17802M);
        C20856m.m27424e(str);
        m22184A();
        C5331o4 c5331o4 = this.f55657f.f17831x;
        C5198R0.m7583g(c5331o4);
        c5331o4.m7895F(interfaceC17223p0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getSessionId(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.mo7590k().m7526r(new RunnableC5311l2(c5155i1, interfaceC17223p0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getTestFlag(InterfaceC17223p0 interfaceC17223p0, int i10) throws RemoteException {
        m22184A();
        if (i10 == 0) {
            C5331o4 c5331o4 = this.f55657f.f17831x;
            C5198R0.m7583g(c5331o4);
            C5155I1 c5155i1 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i1);
            AtomicReference atomicReference = new AtomicReference();
            c5331o4.m7902M((String) c5155i1.mo7590k().m7522n(atomicReference, 15000L, "String test flag value", new RunnableC5269e2(c5155i1, atomicReference)), interfaceC17223p0);
            return;
        }
        if (i10 == 1) {
            C5331o4 c5331o5 = this.f55657f.f17831x;
            C5198R0.m7583g(c5331o5);
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            AtomicReference atomicReference2 = new AtomicReference();
            c5331o5.m7896G(interfaceC17223p0, ((Long) c5155i2.mo7590k().m7522n(atomicReference2, 15000L, "long test flag value", new RunnableC5208T0(c5155i2, atomicReference2, 1))).longValue());
            return;
        }
        if (i10 == 2) {
            C5331o4 c5331o6 = this.f55657f.f17831x;
            C5198R0.m7583g(c5331o6);
            C5155I1 c5155i3 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) c5155i3.mo7590k().m7522n(atomicReference3, 15000L, "double test flag value", new RunnableC4057I0(c5155i3, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                interfaceC17223p0.mo21572o(bundle);
                return;
            } catch (RemoteException e10) {
                C5315m0 c5315m0 = c5331o6.f18376a.f17828j;
                C5198R0.m7584h(c5315m0);
                c5315m0.f18227j.m7867a(e10, "Error returning double value to wrapper");
                return;
            }
        }
        if (i10 == 3) {
            C5331o4 c5331o7 = this.f55657f.f17831x;
            C5198R0.m7583g(c5331o7);
            C5155I1 c5155i4 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i4);
            AtomicReference atomicReference4 = new AtomicReference();
            c5331o7.m7895F(interfaceC17223p0, ((Integer) c5155i4.mo7590k().m7522n(atomicReference4, 15000L, "int test flag value", new RunnableC5323n2(c5155i4, atomicReference4))).intValue());
            return;
        }
        if (i10 != 4) {
            return;
        }
        C5331o4 c5331o8 = this.f55657f.f17831x;
        C5198R0.m7583g(c5331o8);
        C5155I1 c5155i5 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i5);
        AtomicReference atomicReference5 = new AtomicReference();
        c5331o8.m7899J(interfaceC17223p0, ((Boolean) c5155i5.mo7590k().m7522n(atomicReference5, 15000L, "boolean test flag value", new RunnableC5209T1(c5155i5, 0, atomicReference5))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void getUserProperties(String str, String str2, boolean z10, InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7526r(new RunnableC5371v2(this, interfaceC17223p0, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void initForTests(Map map) throws RemoteException {
        m22184A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void initialize(InterfaceC23743a interfaceC23743a, C17279x0 c17279x0, long j10) throws RemoteException {
        C5198R0 c5198r0 = this.f55657f;
        if (c5198r0 == null) {
            Context context = (Context) BinderC23744b.m30098j1(interfaceC23743a);
            C20856m.m27427h(context);
            this.f55657f = C5198R0.m7580c(context, c17279x0, Long.valueOf(j10));
        } else {
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7868b("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void isDataCollectionEnabled(InterfaceC17223p0 interfaceC17223p0) throws RemoteException {
        m22184A();
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7526r(new RunnableC5215U2(this, interfaceC17223p0));
    }

    /* JADX INFO: renamed from: j1 */
    public final void m22185j1(String str, InterfaceC17223p0 interfaceC17223p0) {
        m22184A();
        C5331o4 c5331o4 = this.f55657f.f17831x;
        C5198R0.m7583g(c5331o4);
        c5331o4.m7902M(str, interfaceC17223p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7459A(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException {
        m22184A();
        C20856m.m27424e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        C5143G c5143g = new C5143G(str2, new C5138F(bundle), "app", j10);
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7526r(new RunnableC5262d1(this, interfaceC17223p0, c5143g, str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void logHealthData(int i10, String str, InterfaceC23743a interfaceC23743a, InterfaceC23743a interfaceC23743a2, InterfaceC23743a interfaceC23743a3) throws RemoteException {
        m22184A();
        Object objM30098j1 = interfaceC23743a == null ? null : BinderC23744b.m30098j1(interfaceC23743a);
        Object objM30098j2 = interfaceC23743a2 == null ? null : BinderC23744b.m30098j1(interfaceC23743a2);
        Object objM30098j3 = interfaceC23743a3 != null ? BinderC23744b.m30098j1(interfaceC23743a3) : null;
        C5315m0 c5315m0 = this.f55657f.f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.m7792p(i10, true, false, str, objM30098j1, objM30098j2, objM30098j3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityCreated(InterfaceC23743a interfaceC23743a, Bundle bundle, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityCreatedByScionActivityInfo(C16931A0.m20731a0(activity), bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityCreatedByScionActivityInfo(C16931A0 c16931a0, Bundle bundle, long j10) {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5347r2 c5347r2 = c5155i1.f17648c;
        if (c5347r2 != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
            c5347r2.m7939b(c16931a0, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityDestroyed(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityDestroyedByScionActivityInfo(C16931A0.m20731a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityDestroyedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5347r2 c5347r2 = c5155i1.f17648c;
        if (c5347r2 != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
            c5347r2.m7938a(c16931a0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityPaused(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityPausedByScionActivityInfo(C16931A0.m20731a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityPausedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5347r2 c5347r2 = c5155i1.f17648c;
        if (c5347r2 != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
            c5347r2.m7940c(c16931a0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityResumed(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityResumedByScionActivityInfo(C16931A0.m20731a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityResumedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5347r2 c5347r2 = c5155i1.f17648c;
        if (c5347r2 != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
            c5347r2.m7942e(c16931a0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivitySaveInstanceState(InterfaceC23743a interfaceC23743a, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(C16931A0.m20731a0(activity), interfaceC17223p0, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivitySaveInstanceStateByScionActivityInfo(C16931A0 c16931a0, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5347r2 c5347r2 = c5155i1.f17648c;
        Bundle bundle = new Bundle();
        if (c5347r2 != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
            c5347r2.m7941d(c16931a0, bundle);
        }
        try {
            interfaceC17223p0.mo21572o(bundle);
        } catch (RemoteException e10) {
            C5315m0 c5315m0 = this.f55657f.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7867a(e10, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityStarted(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityStartedByScionActivityInfo(C16931A0.m20731a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityStartedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        if (c5155i1.f17648c != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityStopped(InterfaceC23743a interfaceC23743a, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        onActivityStoppedByScionActivityInfo(C16931A0.m20731a0(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void onActivityStoppedByScionActivityInfo(C16931A0 c16931a0, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        if (c5155i1.f17648c != null) {
            C5155I1 c5155i2 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i2);
            c5155i2.m7463E();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void performAction(Bundle bundle, InterfaceC17223p0 interfaceC17223p0, long j10) throws RemoteException {
        m22184A();
        interfaceC17223p0.mo21572o(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void registerOnMeasurementEventListener(InterfaceC17258u0 interfaceC17258u0) throws RemoteException {
        Object c17527a;
        m22184A();
        synchronized (this.f55658g) {
            try {
                c17527a = (InterfaceC5150H1) this.f55658g.get(Integer.valueOf(interfaceC17258u0.mo20751a()));
                if (c17527a == null) {
                    c17527a = new C17527a(interfaceC17258u0);
                    this.f55658g.put(Integer.valueOf(interfaceC17258u0.mo20751a()), c17527a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7749n();
        if (c5155i1.f17650e.add(c17527a)) {
            return;
        }
        c5155i1.mo7589j().f18227j.m7868b("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void resetAnalyticsData(long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7468J(null);
        c5155i1.mo7590k().m7526r(new RunnableC5293i2(c5155i1, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void retrieveAndUploadBatches(InterfaceC17230q0 interfaceC17230q0) {
        EnumC5126C2 enumC5126C2;
        m22184A();
        C5296j c5296j = this.f55657f.f17823g;
        C5202S<Boolean> c5202s = C5153I.f17550Q0;
        if (c5296j.m7745r(null, c5202s)) {
            C5155I1 c5155i1 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i1);
            if (c5155i1.f18376a.f17823g.m7745r(null, c5202s)) {
                c5155i1.m7749n();
                if (c5155i1.mo7590k().m7528t()) {
                    c5155i1.mo7589j().f18224f.m7868b("Cannot retrieve and upload batches from analytics worker thread");
                    return;
                }
                if (Thread.currentThread() == c5155i1.mo7590k().f17717d) {
                    c5155i1.mo7589j().f18224f.m7868b("Cannot retrieve and upload batches from analytics network thread");
                    return;
                }
                if (C5266e.m7722g()) {
                    c5155i1.mo7589j().f18224f.m7868b("Cannot retrieve and upload batches from main thread");
                    return;
                }
                c5155i1.mo7589j().f18220H.m7868b("[sgtm] Started client-side batch upload work.");
                int i10 = 0;
                boolean z10 = false;
                int i11 = 0;
                while (!z10) {
                    c5155i1.mo7589j().f18220H.m7868b("[sgtm] Getting upload batches from service (FE)");
                    AtomicReference atomicReference = new AtomicReference();
                    C5184O0 c5184o0Mo7590k = c5155i1.mo7590k();
                    RunnableC5195Q1 runnableC5195Q1 = new RunnableC5195Q1();
                    runnableC5195Q1.f17793b = c5155i1;
                    runnableC5195Q1.f17794c = atomicReference;
                    c5184o0Mo7590k.m7522n(atomicReference, 10000L, "[sgtm] Getting upload batches", runnableC5195Q1);
                    C5226W3 c5226w3 = (C5226W3) atomicReference.get();
                    if (c5226w3 == null || c5226w3.f17898a.isEmpty()) {
                        break;
                    }
                    c5155i1.mo7589j().f18220H.m7867a(Integer.valueOf(c5226w3.f17898a.size()), "[sgtm] Retrieved upload batches. count");
                    int size = c5226w3.f17898a.size() + i10;
                    for (C5201R3 c5201r3 : c5226w3.f17898a) {
                        try {
                            URL url = new URI(c5201r3.f17840c).toURL();
                            AtomicReference atomicReference2 = new AtomicReference();
                            C5249b0 c5249b0M7594o = c5155i1.f18376a.m7594o();
                            c5249b0M7594o.m7749n();
                            C20856m.m27427h(c5249b0M7594o.f17948g);
                            String str = c5249b0M7594o.f17948g;
                            c5155i1.mo7589j().f18220H.m7870d("[sgtm] Uploading data from app. row_id, url, uncompressed size", Long.valueOf(c5201r3.f17838a), c5201r3.f17840c, Integer.valueOf(c5201r3.f17839b.length));
                            if (!TextUtils.isEmpty(c5201r3.f17844g)) {
                                c5155i1.mo7589j().f18220H.m7869c("[sgtm] Uploading data from app. row_id", Long.valueOf(c5201r3.f17838a), c5201r3.f17844g);
                            }
                            HashMap map = new HashMap();
                            for (String str2 : c5201r3.f17841d.keySet()) {
                                String string = c5201r3.f17841d.getString(str2);
                                if (!TextUtils.isEmpty(string)) {
                                    map.put(str2, string);
                                }
                            }
                            C5377w2 c5377w2 = c5155i1.f18376a.f17804T;
                            C5198R0.m7584h(c5377w2);
                            byte[] bArr = c5201r3.f17839b;
                            C5204S1 c5204s1 = new C5204S1();
                            c5204s1.f17855a = c5155i1;
                            c5204s1.f17856b = atomicReference2;
                            c5204s1.f17857c = c5201r3;
                            c5377w2.m7992h();
                            C20856m.m27427h(url);
                            C20856m.m27427h(bArr);
                            c5377w2.mo7590k().m7524p(new RunnableC5388y2(c5377w2, str, url, bArr, map, c5204s1));
                            try {
                                C5331o4 c5331o4M7965e = c5155i1.m7965e();
                                c5331o4M7965e.f18376a.f17800H.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j10 = jCurrentTimeMillis + DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
                                synchronized (atomicReference2) {
                                    for (long jCurrentTimeMillis2 = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = j10 - System.currentTimeMillis()) {
                                        try {
                                            atomicReference2.wait(jCurrentTimeMillis2);
                                            c5331o4M7965e.f18376a.f17800H.getClass();
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } catch (InterruptedException unused) {
                                c5155i1.mo7589j().f18227j.m7868b("[sgtm] Interrupted waiting for uploading batch");
                            }
                            enumC5126C2 = atomicReference2.get() == null ? EnumC5126C2.UNKNOWN : (EnumC5126C2) atomicReference2.get();
                        } catch (MalformedURLException | URISyntaxException e10) {
                            c5155i1.mo7589j().f18224f.m7870d("[sgtm] Bad upload url for row_id", c5201r3.f17840c, Long.valueOf(c5201r3.f17838a), e10);
                            enumC5126C2 = EnumC5126C2.FAILURE;
                        }
                        if (enumC5126C2 != EnumC5126C2.SUCCESS) {
                            if (enumC5126C2 == EnumC5126C2.BACKOFF) {
                                z10 = true;
                                break;
                            }
                        } else {
                            i11++;
                        }
                    }
                    i10 = size;
                }
                c5155i1.mo7589j().f18220H.m7869c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i10), Integer.valueOf(i11));
                $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(this, interfaceC17230q0);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        m22184A();
        if (bundle == null) {
            C5315m0 c5315m0 = this.f55657f.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18224f.m7868b("Conditional user property must not be null");
        } else {
            C5155I1 c5155i1 = this.f55657f.f17802M;
            C5198R0.m7582e(c5155i1);
            c5155i1.m7476w(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setConsent(Bundle bundle, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        C5184O0 c5184o0Mo7590k = c5155i1.mo7590k();
        RunnableC5190P1 runnableC5190P1 = new RunnableC5190P1();
        runnableC5190P1.f17783a = c5155i1;
        runnableC5190P1.f17784b = bundle;
        runnableC5190P1.f17785c = j10;
        c5184o0Mo7590k.m7527s(runnableC5190P1);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7475v(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setCurrentScreen(InterfaceC23743a interfaceC23743a, String str, String str2, long j10) throws RemoteException {
        m22184A();
        Activity activity = (Activity) BinderC23744b.m30098j1(interfaceC23743a);
        C20856m.m27427h(activity);
        setCurrentScreenByScionActivityInfo(C16931A0.m20731a0(activity), str, str2, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        if (r7 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r7 > 500) goto L34;
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setCurrentScreenByScionActivityInfo(C16931A0 c16931a0, String str, String str2, long j10) throws RemoteException {
        m22184A();
        C5141F2 c5141f2 = this.f55657f.f17801L;
        C5198R0.m7582e(c5141f2);
        if (!c5141f2.f18376a.f17823g.m7747t()) {
            c5141f2.mo7589j().f18229l.m7868b("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        C5131D2 c5131d2 = c5141f2.f17466c;
        if (c5131d2 == null) {
            c5141f2.mo7589j().f18229l.m7868b("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (c5141f2.f17469f.get(Integer.valueOf(c16931a0.f54824a)) == null) {
            c5141f2.mo7589j().f18229l.m7868b("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = c5141f2.m7433u(c16931a0.f54825b);
        }
        boolean zEquals = Objects.equals(c5131d2.f17445b, str2);
        boolean zEquals2 = Objects.equals(c5131d2.f17444a, str);
        if (zEquals && zEquals2) {
            c5141f2.mo7589j().f18229l.m7868b("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null) {
            if (str.length() > 0) {
                int length = str.length();
                c5141f2.f18376a.f17823g.getClass();
            }
            c5141f2.mo7589j().f18229l.m7867a(Integer.valueOf(str.length()), "Invalid screen name length in setCurrentScreen. Length");
            return;
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                int length2 = str2.length();
                c5141f2.f18376a.f17823g.getClass();
            }
            c5141f2.mo7589j().f18229l.m7867a(Integer.valueOf(str2.length()), "Invalid class name length in setCurrentScreen. Length");
            return;
        }
        c5141f2.mo7589j().f18220H.m7869c("Setting current screen to name, class", str == null ? "null" : str, str2);
        C5131D2 c5131d3 = new C5131D2(str, str2, c5141f2.m7965e().m7924r0());
        c5141f2.f17469f.put(Integer.valueOf(c16931a0.f54824a), c5131d3);
        c5141f2.m7432t(c16931a0.f54825b, c5131d3, true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setDataCollectionEnabled(boolean z10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7749n();
        c5155i1.mo7590k().m7526r(new RunnableC5239Z1(c5155i1, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setDefaultEventParameters(Bundle bundle) {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C5184O0 c5184o0Mo7590k = c5155i1.mo7590k();
        RunnableC5180N1 runnableC5180N1 = new RunnableC5180N1();
        runnableC5180N1.f17712b = c5155i1;
        runnableC5180N1.f17713c = bundle2;
        c5184o0Mo7590k.m7526r(runnableC5180N1);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setEventInterceptor(InterfaceC17258u0 interfaceC17258u0) throws RemoteException {
        m22184A();
        C17528b c17528b = new C17528b(interfaceC17258u0);
        C5184O0 c5184o0 = this.f55657f.f17829k;
        C5198R0.m7584h(c5184o0);
        if (!c5184o0.m7528t()) {
            C5184O0 c5184o1 = this.f55657f.f17829k;
            C5198R0.m7584h(c5184o1);
            c5184o1.m7526r(new RunnableC17529a(this, c17528b));
            return;
        }
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.mo7517g();
        c5155i1.m7749n();
        InterfaceC5135E1 interfaceC5135E1 = c5155i1.f17649d;
        if (c17528b != interfaceC5135E1) {
            C20856m.m27429j("EventInterceptor already set.", interfaceC5135E1 == null);
        }
        c5155i1.f17649d = c17528b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setInstanceIdProvider(InterfaceC17265v0 interfaceC17265v0) throws RemoteException {
        m22184A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setMeasurementEnabled(boolean z10, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        Boolean boolValueOf = Boolean.valueOf(z10);
        c5155i1.m7749n();
        c5155i1.mo7590k().m7526r(new RunnableC5329o2(c5155i1, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setMinimumSessionDuration(long j10) throws RemoteException {
        m22184A();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setSessionTimeoutDuration(long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.mo7590k().m7526r(new RunnableC5251b2(c5155i1, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        Uri data = intent.getData();
        if (data == null) {
            c5155i1.mo7589j().f18230x.m7868b("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        C5198R0 c5198r0 = c5155i1.f18376a;
        if (queryParameter == null || !queryParameter.equals("1")) {
            c5155i1.mo7589j().f18230x.m7868b("[sgtm] Preview Mode was not enabled.");
            c5198r0.f17823g.f18129c = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        c5155i1.mo7589j().f18230x.m7867a(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        c5198r0.f17823g.f18129c = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setUserId(String str, long j10) throws RemoteException {
        m22184A();
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        if (str != null && TextUtils.isEmpty(str)) {
            C5315m0 c5315m0 = c5155i1.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7868b("User ID must be non-empty or null");
        } else {
            C5184O0 c5184o0Mo7590k = c5155i1.mo7590k();
            RunnableC5175M1 runnableC5175M1 = new RunnableC5175M1();
            runnableC5175M1.f17702a = c5155i1;
            runnableC5175M1.f17703b = str;
            c5184o0Mo7590k.m7526r(runnableC5175M1);
            c5155i1.m7460B(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void setUserProperty(String str, String str2, InterfaceC23743a interfaceC23743a, boolean z10, long j10) throws RemoteException {
        m22184A();
        Object objM30098j1 = BinderC23744b.m30098j1(interfaceC23743a);
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7460B(str, str2, objM30098j1, z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17188k0
    public void unregisterOnMeasurementEventListener(InterfaceC17258u0 interfaceC17258u0) throws RemoteException {
        Object c17527a;
        m22184A();
        synchronized (this.f55658g) {
            c17527a = (InterfaceC5150H1) this.f55658g.remove(Integer.valueOf(interfaceC17258u0.mo20751a()));
        }
        if (c17527a == null) {
            c17527a = new C17527a(interfaceC17258u0);
        }
        C5155I1 c5155i1 = this.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7749n();
        if (c5155i1.f17650e.remove(c17527a)) {
            return;
        }
        c5155i1.mo7589j().f18227j.m7868b("OnEventListener had not been registered");
    }
}
