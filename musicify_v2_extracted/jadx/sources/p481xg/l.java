package p481xg;

import Ck.q0;
import Kg.d;
import com.google.auto.value.AutoValue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f83891a;

    static {
        d dVar = new d();
        a aVar = a.f83847a;
        dVar.a(l.class, aVar);
        dVar.a(b.class, aVar);
        f83891a = new q0(dVar);
    }

    public static b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j10 = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new b(j10, string, string2, string3, string4);
    }

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract long e();

    public abstract String f();
}
