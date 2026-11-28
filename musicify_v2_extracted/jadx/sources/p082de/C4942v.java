package p082de;

import Qg.b;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3126o;
import p146ge.C4992a;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: renamed from: de.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4942v extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3126o f56861q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4929h f56862r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4942v(C4929h c4929h, C3126o c3126o) {
        super(c4929h, false);
        this.f56861q = c3126o;
        Objects.requireNonNull(c4929h);
        this.f56862r = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56862r.f56834c;
        r rVarM = m();
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        long j10 = this.f56861q.f36053a;
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "SEEK");
            jSONObject.put("mediaSessionId", qVar.e());
            Pattern pattern = C4992a.f58768a;
            jSONObject.put("currentTime", j10 / 1000.0d);
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58797g = Long.valueOf(j10);
        qVar.f58803n.a(jC, new b(qVar, rVarM));
    }
}
