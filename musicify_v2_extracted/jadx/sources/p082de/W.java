package p082de;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3127p;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4929h f56764q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(C4929h c4929h) {
        super(c4929h, false);
        Objects.requireNonNull(c4929h);
        this.f56764q = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56764q.f56834c;
        r rVarM = m();
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "GET_STATUS");
            C3127p c3127p = qVar.f58796f;
            if (c3127p != null) {
                jSONObject.put("mediaSessionId", c3127p.f36066b);
            }
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58806q.a(jC, rVarM);
    }
}
