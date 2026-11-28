package Re;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;

/* JADX INFO: renamed from: Re.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1942l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f17966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1947m0 f17968f;

    public RunnableC1942l0(C1947m0 c1947m0, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f17963a = i10;
        this.f17964b = str;
        this.f17965c = obj;
        this.f17966d = obj2;
        this.f17967e = obj3;
        this.f17968f = c1947m0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2001x0 c2001x0 = this.f17968f.f18141a.f17597h;
        R0.g(c2001x0);
        if (!c2001x0.f18207b) {
            Log.println(6, this.f17968f.v(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C1947m0 c1947m0 = this.f17968f;
        if (c1947m0.f17988c == 0) {
            C1931j c1931j = c1947m0.f18141a.f17595g;
            if (c1931j.f17899e == null) {
                synchronized (c1931j) {
                    try {
                        if (c1931j.f17899e == null) {
                            ApplicationInfo applicationInfo = c1931j.f18141a.f17583a.getApplicationInfo();
                            String strA = p384se.f.a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                c1931j.f17899e = Boolean.valueOf(str != null && str.equals(strA));
                            }
                            if (c1931j.f17899e == null) {
                                c1931j.f17899e = Boolean.TRUE;
                                c1931j.j().f17991f.b("My process not in the list of running processes");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (c1931j.f17899e.booleanValue()) {
                this.f17968f.f17988c = 'C';
            } else {
                this.f17968f.f17988c = 'c';
            }
        }
        C1947m0 c1947m1 = this.f17968f;
        if (c1947m1.f17989d < 0) {
            c1947m1.f17989d = 118003L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f17963a);
        C1947m0 c1947m2 = this.f17968f;
        char c10 = c1947m2.f17988c;
        long j10 = c1947m2.f17989d;
        String strO = C1947m0.o(true, this.f17964b, this.f17965c, this.f17966d, this.f17967e);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(cCharAt);
        sb2.append(c10);
        sb2.append(j10);
        String strA2 = J3.B.a(sb2, ":", strO);
        if (strA2.length() > 1024) {
            strA2 = this.f17964b.substring(0, 1024);
        }
        B0 b10 = c2001x0.f18200f;
        if (b10 != null) {
            C2001x0 c2001x1 = b10.f17184e;
            c2001x1.g();
            if (b10.f17184e.q().getLong(b10.f17180a, 0L) == 0) {
                b10.a();
            }
            if (strA2 == null) {
                strA2 = "";
            }
            SharedPreferences sharedPreferencesQ = c2001x1.q();
            String str2 = b10.f17181b;
            long j11 = sharedPreferencesQ.getLong(str2, 0L);
            String str3 = b10.f17182c;
            if (j11 <= 0) {
                SharedPreferences.Editor editorEdit = c2001x1.q().edit();
                editorEdit.putString(str3, strA2);
                editorEdit.putLong(str2, 1L);
                editorEdit.apply();
                return;
            }
            long j12 = j11 + 1;
            boolean z10 = (c2001x1.e().v0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j12;
            SharedPreferences.Editor editorEdit2 = c2001x1.q().edit();
            if (z10) {
                editorEdit2.putString(str3, strA2);
            }
            editorEdit2.putLong(str2, j12);
            editorEdit2.apply();
        }
    }
}
