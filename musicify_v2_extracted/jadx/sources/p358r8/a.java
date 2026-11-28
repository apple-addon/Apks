package p358r8;

import D1.v;
import F9.h;
import Gj.B;
import Gj.C1150b;
import Nj.C1699g;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.S0;
import Nj.Y;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p366rg.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74842a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static InterfaceC1721r0 f74843b;

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0819a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f74844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f74846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f74847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f74848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f74849f;

        public C0819a(long j10, long j11, long j12, long j13, long j14, String str) {
            this.f74844a = j10;
            this.f74845b = j11;
            this.f74846c = j12;
            this.f74847d = j13;
            this.f74848e = j14;
            this.f74849f = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0819a)) {
                return false;
            }
            C0819a c0819a = (C0819a) obj;
            return this.f74844a == c0819a.f74844a && this.f74845b == c0819a.f74845b && this.f74846c == c0819a.f74846c && this.f74847d == c0819a.f74847d && this.f74848e == c0819a.f74848e && l.c(this.f74849f, c0819a.f74849f);
        }

        public final int hashCode() {
            return this.f74849f.hashCode() + h.b(h.b(h.b(h.b(Long.hashCode(this.f74844a) * 31, 31, this.f74845b), 31, this.f74846c), 31, this.f74847d), 31, this.f74848e);
        }

        public final String toString() {
            return "total=" + this.f74844a + " ok=" + this.f74845b + " fail=" + this.f74846c + " consecFail=" + this.f74847d + " everOk=" + (this.f74848e > 0) + " history=" + this.f74849f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105 A[Catch: Exception -> 0x0100, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:30:0x00b9, B:40:0x0105), top: B:48:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object a(a aVar, Context context, String str, c cVar) throws Throwable {
        e eVar;
        Context context2;
        String str2;
        a aVar2;
        Object obj;
        String str3;
        long jElapsedRealtime;
        Exception exc;
        String str4;
        a aVar3;
        String str5;
        long j10;
        String str6;
        Context context3;
        Context context4;
        String str7;
        String str8;
        String str9;
        byte[] bArr;
        long jElapsedRealtime2;
        aVar.getClass();
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f74863j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f74863j = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(aVar, cVar);
            }
        } else {
            eVar = new e(aVar, cVar);
        }
        Object obj2 = eVar.f74861g;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f74863j;
        try {
            if (i11 == 0) {
                r.b(obj2);
                eVar.f74855a = aVar;
                context2 = context;
                eVar.f74856b = context2;
                str2 = str;
                eVar.f74857c = str2;
                eVar.f74863j = 1;
                Object objC = aVar.c(eVar);
                if (objC != aVar4) {
                    aVar2 = aVar;
                    obj = objC;
                }
                return aVar4;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = eVar.f74860f;
                str8 = eVar.f74859e;
                String str10 = eVar.f74858d;
                str9 = eVar.f74857c;
                context3 = eVar.f74856b;
                aVar3 = eVar.f74855a;
                try {
                    r.b(obj2);
                    str7 = str10;
                    context4 = context3;
                    try {
                        bArr = (byte[]) obj2;
                        jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                        if (bArr == null) {
                            try {
                                Exception exc2 = v.e().h().f64314e.f67250f;
                                C0819a c0819aD = aVar3.d(context4, false);
                                b.a aVarB = b("sign_returned_null", str9, jElapsedRealtime2, exc2, c0819aD, str7);
                                FirebaseCrashlytics.getInstance().setCustomKeys(new b(aVarB));
                                FPDILicenseRequest.INSTANCE.recordNonFatal(context4, new IllegalStateException("FPDI full sign returned null", exc2), aVarB);
                                c0819aD.toString();
                                Objects.toString(exc2);
                            } catch (Exception e10) {
                                exc = e10;
                                str6 = "sign_returned_null";
                                str5 = str7;
                                context3 = context4;
                                str4 = str9;
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j10;
                                C0819a c0819aD2 = aVar3.d(context3, false);
                                b.a aVarB2 = b(str6, str4, jElapsedRealtime3, exc, c0819aD2, str5);
                                FirebaseCrashlytics.getInstance().setCustomKeys(new b(aVarB2));
                                FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarB2);
                                c0819aD2.toString();
                            }
                        } else {
                            C0819a c0819aD3 = aVar3.d(context4, true);
                            FirebaseCrashlytics.getInstance().setCustomKeys(new b(b("ok", str9, jElapsedRealtime2, null, c0819aD3, str7)));
                            c0819aD3.toString();
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        str6 = str8;
                    }
                } catch (Exception e12) {
                    exc = e12;
                    str6 = str8;
                    str5 = str10;
                    str4 = str9;
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime() - j10;
                    C0819a c0819aD4 = aVar3.d(context3, false);
                    b.a aVarB3 = b(str6, str4, jElapsedRealtime4, exc, c0819aD4, str5);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new b(aVarB3));
                    FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarB3);
                    c0819aD4.toString();
                    return Unit.f62964a;
                }
                return Unit.f62964a;
            }
            String str11 = eVar.f74857c;
            Context context5 = eVar.f74856b;
            aVar2 = eVar.f74855a;
            r.b(obj2);
            str2 = str11;
            obj = obj2;
            context2 = context5;
            p301ob.b bVar = v.e().h().f64314e;
            byte[] bytes = "FPDI_HEALTH_PROBE".getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            eVar.f74855a = aVar2;
            eVar.f74856b = context2;
            eVar.f74857c = str2;
            eVar.f74858d = str3;
            eVar.f74859e = "establish_or_sign";
            eVar.f74860f = jElapsedRealtime;
            eVar.f74863j = 2;
            Serializable serializableB = bVar.b(bytes, eVar);
            if (serializableB != aVar4) {
                context4 = context2;
                aVar3 = aVar2;
                str7 = str3;
                str8 = "establish_or_sign";
                obj2 = serializableB;
                str9 = str2;
                j10 = jElapsedRealtime;
                bArr = (byte[]) obj2;
                jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                if (bArr == null) {
                    Exception exc3 = v.e().h().f64314e.f67250f;
                    C0819a c0819aD5 = aVar3.d(context4, false);
                    b.a aVarB4 = b("sign_returned_null", str9, jElapsedRealtime2, exc3, c0819aD5, str7);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new b(aVarB4));
                    FPDILicenseRequest.INSTANCE.recordNonFatal(context4, new IllegalStateException("FPDI full sign returned null", exc3), aVarB4);
                    c0819aD5.toString();
                    Objects.toString(exc3);
                } else {
                    C0819a c0819aD6 = aVar3.d(context4, true);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new b(b("ok", str9, jElapsedRealtime2, null, c0819aD6, str7)));
                    c0819aD6.toString();
                }
                return Unit.f62964a;
            }
            return aVar4;
        } catch (Exception e13) {
            exc = e13;
            str4 = str2;
            aVar3 = aVar2;
            str5 = str3;
            j10 = jElapsedRealtime;
            str6 = "establish_or_sign";
            context3 = context2;
            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - j10;
            C0819a c0819aD7 = aVar3.d(context3, false);
            b.a aVarB5 = b(str6, str4, jElapsedRealtime5, exc, c0819aD7, str5);
            FirebaseCrashlytics.getInstance().setCustomKeys(new b(aVarB5));
            FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarB5);
            c0819aD7.toString();
        }
        str3 = (String) obj;
        jElapsedRealtime = SystemClock.elapsedRealtime();
    }

    public static b.a b(String str, String str2, long j10, Exception exc, C0819a c0819a, String str3) {
        String simpleName;
        b.a aVar = new b.a();
        aVar.c("probe_step", str);
        aVar.c("probe_key_attestation", str3);
        aVar.c("probe_trigger", str2);
        aVar.b("probe_time_to_fail_ms", j10);
        if (exc != null) {
            simpleName = exc.getClass().getSimpleName();
        } else {
            simpleName = l.c(str, "ok") ? "none" : "null_result";
        }
        aVar.c("probe_failure_reason", simpleName);
        aVar.b("probe_app_version", 1626L);
        aVar.b("probe_total", c0819a.f74844a);
        aVar.b("probe_success", c0819a.f74845b);
        aVar.b("probe_failure", c0819a.f74846c);
        aVar.b("probe_consecutive_failures", c0819a.f74847d);
        aVar.a("probe_ever_succeeded", c0819a.f74848e > 0);
        aVar.c("probe_history", c0819a.f74849f);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f74852c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f74852c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objD = bVar.f74850a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f74852c;
        if (i11 == 0) {
            r.b(objD);
            Xj.c cVar2 = Y.f13596a;
            c cVar3 = new c(C1699g.a(H.a(Xj.b.f26480b), null, null, new d(2, null), 3), null);
            bVar.f74852c = 1;
            objD = S0.d(3000L, cVar3, bVar);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objD);
        }
        String str = (String) objD;
        return str == null ? "timeout" : str;
    }

    public final synchronized C0819a d(Context context, boolean z10) {
        C0819a c0819a;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("fpdi_probe_stats", 0);
            long j10 = sharedPreferences.getLong("total", 0L) + 1;
            long j11 = sharedPreferences.getLong(BaseResponse.SUCCESS, 0L) + (z10 ? 1L : 0L);
            long j12 = sharedPreferences.getLong("failure", 0L) + (z10 ? 0L : 1L);
            long j13 = z10 ? 0L : sharedPreferences.getLong("consecutive_failures", 0L) + 1;
            long jCurrentTimeMillis = z10 ? System.currentTimeMillis() : sharedPreferences.getLong("last_success_at", 0L);
            String string = sharedPreferences.getString("history", "");
            if (string == null) {
                string = "";
            }
            String strR0 = B.r0(50, string.concat(z10 ? "1" : "0"));
            long j14 = jCurrentTimeMillis;
            long j15 = j13;
            c0819a = new C0819a(j10, j11, j12, j15, j14, strR0);
            sharedPreferences.edit().putLong("total", j10).putLong(BaseResponse.SUCCESS, j11).putLong("failure", j12).putLong("consecutive_failures", j15).putLong("last_success_at", j14).putString("history", strR0).apply();
        } catch (Throwable th2) {
            throw th2;
        }
        return c0819a;
    }
}
