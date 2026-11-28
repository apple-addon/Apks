package p371Re;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import p195J3.C2446B;
import se.C23192f;

/* JADX INFO: renamed from: Re.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5309l0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18196a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18197b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18198c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18199d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18200e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5315m0 f18201f;

    public RunnableC5309l0(C5315m0 c5315m0, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f18196a = i10;
        this.f18197b = str;
        this.f18198c = obj;
        this.f18199d = obj2;
        this.f18200e = obj3;
        this.f18201f = c5315m0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5381x0 c5381x0 = this.f18201f.f18376a.f17825h;
        C5198R0.m7583g(c5381x0);
        if (!c5381x0.f18443b) {
            Log.println(6, this.f18201f.m7798v(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C5315m0 c5315m0 = this.f18201f;
        if (c5315m0.f18221c == 0) {
            C5296j c5296j = c5315m0.f18376a.f17823g;
            if (c5296j.f18131e == null) {
                synchronized (c5296j) {
                    try {
                        if (c5296j.f18131e == null) {
                            ApplicationInfo applicationInfo = c5296j.f18376a.f17811a.getApplicationInfo();
                            String strM29490a = C23192f.m29490a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                c5296j.f18131e = Boolean.valueOf(str != null && str.equals(strM29490a));
                            }
                            if (c5296j.f18131e == null) {
                                c5296j.f18131e = Boolean.TRUE;
                                c5296j.mo7589j().f18224f.m7868b("My process not in the list of running processes");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (c5296j.f18131e.booleanValue()) {
                this.f18201f.f18221c = 'C';
            } else {
                this.f18201f.f18221c = 'c';
            }
        }
        C5315m0 c5315m1 = this.f18201f;
        if (c5315m1.f18222d < 0) {
            c5315m1.f18222d = 118003L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f18196a);
        C5315m0 c5315m2 = this.f18201f;
        char c10 = c5315m2.f18221c;
        long j10 = c5315m2.f18222d;
        String strM7791o = C5315m0.m7791o(true, this.f18197b, this.f18198c, this.f18199d, this.f18200e);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(cCharAt);
        sb2.append(c10);
        sb2.append(j10);
        String strM3847a = C2446B.m3847a(sb2, ":", strM7791o);
        if (strM3847a.length() > 1024) {
            strM3847a = this.f18197b.substring(0, 1024);
        }
        C5119B0 c5119b0 = c5381x0.f18435f;
        if (c5119b0 != null) {
            C5381x0 c5381x1 = c5119b0.f17403e;
            c5381x1.mo7517g();
            if (c5119b0.f17403e.m7989q().getLong(c5119b0.f17399a, 0L) == 0) {
                c5119b0.m7416a();
            }
            if (strM3847a == null) {
                strM3847a = "";
            }
            SharedPreferences sharedPreferencesM7989q = c5381x1.m7989q();
            String str2 = c5119b0.f17400b;
            long j11 = sharedPreferencesM7989q.getLong(str2, 0L);
            String str3 = c5119b0.f17401c;
            if (j11 <= 0) {
                SharedPreferences.Editor editorEdit = c5381x1.m7989q().edit();
                editorEdit.putString(str3, strM3847a);
                editorEdit.putLong(str2, 1L);
                editorEdit.apply();
                return;
            }
            long j12 = j11 + 1;
            boolean z10 = (c5381x1.m7965e().m7930v0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j12;
            SharedPreferences.Editor editorEdit2 = c5381x1.m7989q().edit();
            if (z10) {
                editorEdit2.putString(str3, strM3847a);
            }
            editorEdit2.putLong(str2, j12);
            editorEdit2.apply();
        }
    }
}
