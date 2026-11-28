package p849r8;

import ai.C8541r;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1362h;
import p149Gj.C1709B;
import p149Gj.C1711b;
import p292Nj.C4054H;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p796ob.C21169b;
import p856rg.C22988b;

/* JADX INFO: renamed from: r8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22923a {

    /* JADX INFO: renamed from: a */
    public static final C22923a f76564a = new C22923a();

    /* JADX INFO: renamed from: b */
    public static InterfaceC4124r0 f76565b;

    /* JADX INFO: renamed from: r8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f76566a;

        /* JADX INFO: renamed from: b */
        public final long f76567b;

        /* JADX INFO: renamed from: c */
        public final long f76568c;

        /* JADX INFO: renamed from: d */
        public final long f76569d;

        /* JADX INFO: renamed from: e */
        public final long f76570e;

        /* JADX INFO: renamed from: f */
        public final String f76571f;

        public a(long j10, long j11, long j12, long j13, long j14, String str) {
            this.f76566a = j10;
            this.f76567b = j11;
            this.f76568c = j12;
            this.f76569d = j13;
            this.f76570e = j14;
            this.f76571f = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f76566a == aVar.f76566a && this.f76567b == aVar.f76567b && this.f76568c == aVar.f76568c && this.f76569d == aVar.f76569d && this.f76570e == aVar.f76570e && C19981l.m26521c(this.f76571f, aVar.f76571f);
        }

        public final int hashCode() {
            return this.f76571f.hashCode() + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f76566a) * 31, 31, this.f76567b), 31, this.f76568c), 31, this.f76569d), 31, this.f76570e);
        }

        public final String toString() {
            return "total=" + this.f76566a + " ok=" + this.f76567b + " fail=" + this.f76568c + " consecFail=" + this.f76569d + " everOk=" + (this.f76570e > 0) + " history=" + this.f76571f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105 A[Catch: Exception -> 0x0100, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:30:0x00b9, B:40:0x0105), top: B:48:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: a */
    public static final Object m29259a(C22923a c22923a, Context context, String str, AbstractC18775c abstractC18775c) throws Throwable {
        C22927e c22927e;
        Context context2;
        String str2;
        C22923a c22923a2;
        Object obj;
        String str3;
        long jElapsedRealtime;
        Exception exc;
        String str4;
        C22923a c22923a3;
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
        c22923a.getClass();
        if (abstractC18775c instanceof C22927e) {
            c22927e = (C22927e) abstractC18775c;
            int i10 = c22927e.f76585j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22927e.f76585j = i10 - Integer.MIN_VALUE;
            } else {
                c22927e = new C22927e(c22923a, abstractC18775c);
            }
        } else {
            c22927e = new C22927e(c22923a, abstractC18775c);
        }
        Object obj2 = c22927e.f76583g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22927e.f76585j;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                c22927e.f76577a = c22923a;
                context2 = context;
                c22927e.f76578b = context2;
                str2 = str;
                c22927e.f76579c = str2;
                c22927e.f76585j = 1;
                Object objM29261c = c22923a.m29261c(c22927e);
                if (objM29261c != enumC18475a) {
                    c22923a2 = c22923a;
                    obj = objM29261c;
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = c22927e.f76582f;
                str8 = c22927e.f76581e;
                String str10 = c22927e.f76580d;
                str9 = c22927e.f76579c;
                context3 = c22927e.f76578b;
                c22923a3 = c22927e.f76577a;
                try {
                    C8541r.m11034b(obj2);
                    str7 = str10;
                    context4 = context3;
                    try {
                        bArr = (byte[]) obj2;
                        jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                        if (bArr == null) {
                            try {
                                Exception exc2 = C0767v.m1394e().m26796h().f65956e.f68925f;
                                a aVarM29262d = c22923a3.m29262d(context4, false);
                                C22988b.a aVarM29260b = m29260b("sign_returned_null", str9, jElapsedRealtime2, exc2, aVarM29262d, str7);
                                FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(aVarM29260b));
                                FPDILicenseRequest.INSTANCE.recordNonFatal(context4, new IllegalStateException("FPDI full sign returned null", exc2), aVarM29260b);
                                aVarM29262d.toString();
                                Objects.toString(exc2);
                            } catch (Exception e10) {
                                exc = e10;
                                str6 = "sign_returned_null";
                                str5 = str7;
                                context3 = context4;
                                str4 = str9;
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j10;
                                a aVarM29262d2 = c22923a3.m29262d(context3, false);
                                C22988b.a aVarM29260b2 = m29260b(str6, str4, jElapsedRealtime3, exc, aVarM29262d2, str5);
                                FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(aVarM29260b2));
                                FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarM29260b2);
                                aVarM29262d2.toString();
                            }
                        } else {
                            a aVarM29262d3 = c22923a3.m29262d(context4, true);
                            FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(m29260b("ok", str9, jElapsedRealtime2, null, aVarM29262d3, str7)));
                            aVarM29262d3.toString();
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
                    a aVarM29262d4 = c22923a3.m29262d(context3, false);
                    C22988b.a aVarM29260b3 = m29260b(str6, str4, jElapsedRealtime4, exc, aVarM29262d4, str5);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(aVarM29260b3));
                    FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarM29260b3);
                    aVarM29262d4.toString();
                    return Unit.f64582a;
                }
                return Unit.f64582a;
            }
            String str11 = c22927e.f76579c;
            Context context5 = c22927e.f76578b;
            c22923a2 = c22927e.f76577a;
            C8541r.m11034b(obj2);
            str2 = str11;
            obj = obj2;
            context2 = context5;
            C21169b c21169b = C0767v.m1394e().m26796h().f65956e;
            byte[] bytes = "FPDI_HEALTH_PROBE".getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            c22927e.f76577a = c22923a2;
            c22927e.f76578b = context2;
            c22927e.f76579c = str2;
            c22927e.f76580d = str3;
            c22927e.f76581e = "establish_or_sign";
            c22927e.f76582f = jElapsedRealtime;
            c22927e.f76585j = 2;
            Serializable serializableM27864b = c21169b.m27864b(bytes, c22927e);
            if (serializableM27864b != enumC18475a) {
                context4 = context2;
                c22923a3 = c22923a2;
                str7 = str3;
                str8 = "establish_or_sign";
                obj2 = serializableM27864b;
                str9 = str2;
                j10 = jElapsedRealtime;
                bArr = (byte[]) obj2;
                jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                if (bArr == null) {
                    Exception exc3 = C0767v.m1394e().m26796h().f65956e.f68925f;
                    a aVarM29262d5 = c22923a3.m29262d(context4, false);
                    C22988b.a aVarM29260b4 = m29260b("sign_returned_null", str9, jElapsedRealtime2, exc3, aVarM29262d5, str7);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(aVarM29260b4));
                    FPDILicenseRequest.INSTANCE.recordNonFatal(context4, new IllegalStateException("FPDI full sign returned null", exc3), aVarM29260b4);
                    aVarM29262d5.toString();
                    Objects.toString(exc3);
                } else {
                    a aVarM29262d6 = c22923a3.m29262d(context4, true);
                    FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(m29260b("ok", str9, jElapsedRealtime2, null, aVarM29262d6, str7)));
                    aVarM29262d6.toString();
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Exception e13) {
            exc = e13;
            str4 = str2;
            c22923a3 = c22923a2;
            str5 = str3;
            j10 = jElapsedRealtime;
            str6 = "establish_or_sign";
            context3 = context2;
            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - j10;
            a aVarM29262d7 = c22923a3.m29262d(context3, false);
            C22988b.a aVarM29260b5 = m29260b(str6, str4, jElapsedRealtime5, exc, aVarM29262d7, str5);
            FirebaseCrashlytics.getInstance().setCustomKeys(new C22988b(aVarM29260b5));
            FPDILicenseRequest.INSTANCE.recordNonFatal(context3, exc, aVarM29260b5);
            aVarM29262d7.toString();
        }
        str3 = (String) obj;
        jElapsedRealtime = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: b */
    public static C22988b.a m29260b(String str, String str2, long j10, Exception exc, a aVar, String str3) {
        String simpleName;
        C22988b.a aVar2 = new C22988b.a();
        aVar2.m29325c("probe_step", str);
        aVar2.m29325c("probe_key_attestation", str3);
        aVar2.m29325c("probe_trigger", str2);
        aVar2.m29324b("probe_time_to_fail_ms", j10);
        if (exc != null) {
            simpleName = exc.getClass().getSimpleName();
        } else {
            simpleName = C19981l.m26521c(str, "ok") ? "none" : "null_result";
        }
        aVar2.m29325c("probe_failure_reason", simpleName);
        aVar2.m29324b("probe_app_version", 1626L);
        aVar2.m29324b("probe_total", aVar.f76566a);
        aVar2.m29324b("probe_success", aVar.f76567b);
        aVar2.m29324b("probe_failure", aVar.f76568c);
        aVar2.m29324b("probe_consecutive_failures", aVar.f76569d);
        aVar2.m29323a("probe_ever_succeeded", aVar.f76570e > 0);
        aVar2.m29325c("probe_history", aVar.f76571f);
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m29261c(AbstractC18775c abstractC18775c) {
        C22924b c22924b;
        if (abstractC18775c instanceof C22924b) {
            c22924b = (C22924b) abstractC18775c;
            int i10 = c22924b.f76574c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22924b.f76574c = i10 - Integer.MIN_VALUE;
            } else {
                c22924b = new C22924b(this, abstractC18775c);
            }
        } else {
            c22924b = new C22924b(this, abstractC18775c);
        }
        Object objM6185d = c22924b.f76572a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22924b.f76574c;
        if (i11 == 0) {
            C8541r.m11034b(objM6185d);
            C7858c c7858c = C4087Y.f13770a;
            C22925c c22925c = new C22925c(C4101g.m6219a(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C22926d(2, null), 3), null);
            c22924b.f76574c = 1;
            objM6185d = C4076S0.m6185d(3000L, c22925c, c22924b);
            if (objM6185d == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6185d);
        }
        String str = (String) objM6185d;
        return str == null ? "timeout" : str;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized a m29262d(Context context, boolean z10) {
        a aVar;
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
            String strM2887r0 = C1709B.m2887r0(50, string.concat(z10 ? "1" : "0"));
            long j14 = jCurrentTimeMillis;
            long j15 = j13;
            aVar = new a(j10, j11, j12, j15, j14, strM2887r0);
            sharedPreferences.edit().putLong("total", j10).putLong(BaseResponse.SUCCESS, j11).putLong("failure", j12).putLong("consecutive_failures", j15).putLong("last_success_at", j14).putString("history", strM2887r0).apply();
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar;
    }
}
