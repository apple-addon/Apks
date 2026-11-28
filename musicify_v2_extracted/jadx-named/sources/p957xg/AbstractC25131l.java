package p957xg;

import com.google.auto.value.AutoValue;
import org.json.JSONException;
import org.json.JSONObject;
import p064Ck.C0711q0;
import p229Kg.C3317d;

/* JADX INFO: renamed from: xg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class AbstractC25131l {

    /* JADX INFO: renamed from: a */
    public static final C0711q0 f85748a;

    static {
        C3317d c3317d = new C3317d();
        C25120a c25120a = C25120a.f85704a;
        c3317d.mo4746a(AbstractC25131l.class, c25120a);
        c3317d.mo4746a(C25121b.class, c25120a);
        f85748a = new C0711q0(c3317d);
    }

    /* JADX INFO: renamed from: a */
    public static C25121b m31280a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j10 = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new C25121b(j10, string, string2, string3, string4);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo31245b();

    /* JADX INFO: renamed from: c */
    public abstract String mo31246c();

    /* JADX INFO: renamed from: d */
    public abstract String mo31247d();

    /* JADX INFO: renamed from: e */
    public abstract long mo31248e();

    /* JADX INFO: renamed from: f */
    public abstract String mo31249f();
}
