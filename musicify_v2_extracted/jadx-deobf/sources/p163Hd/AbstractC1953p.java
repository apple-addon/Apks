package p163Hd;

import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Hd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC1953p {

    /* JADX INFO: renamed from: Hd.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public final void m3263a(String str, String str2) {
            HashMap map = ((C1947j.a) this).f6317f;
            if (map == null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m3260a(String str) {
        String str2 = mo3238b().get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public abstract Map<String, String> mo3238b();

    /* JADX INFO: renamed from: c */
    public abstract Integer mo3239c();

    /* JADX INFO: renamed from: d */
    public abstract C1952o mo3240d();

    /* JADX INFO: renamed from: e */
    public abstract long mo3241e();

    /* JADX INFO: renamed from: f */
    public abstract byte[] mo3242f();

    /* JADX INFO: renamed from: g */
    public abstract byte[] mo3243g();

    /* JADX INFO: renamed from: h */
    public final int m3261h(String str) {
        String str2 = mo3238b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: i */
    public abstract Integer mo3244i();

    /* JADX INFO: renamed from: j */
    public abstract String mo3245j();

    /* JADX INFO: renamed from: k */
    public abstract String mo3246k();

    /* JADX INFO: renamed from: l */
    public abstract long mo3247l();

    /* JADX INFO: renamed from: m */
    public final C1947j.a m3262m() {
        C1947j.a aVar = new C1947j.a();
        String strMo3246k = mo3246k();
        if (strMo3246k == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar.f6312a = strMo3246k;
        aVar.f6313b = mo3239c();
        aVar.f6318g = mo3244i();
        aVar.f6319h = mo3245j();
        aVar.f6320i = mo3242f();
        aVar.f6321j = mo3243g();
        C1952o c1952oMo3240d = mo3240d();
        if (c1952oMo3240d == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        aVar.f6314c = c1952oMo3240d;
        aVar.f6315d = Long.valueOf(mo3241e());
        aVar.f6316e = Long.valueOf(mo3247l());
        aVar.f6317f = new HashMap(mo3238b());
        return aVar;
    }
}
