package p082de;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: renamed from: de.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4941u extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4929h f56860q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4941u(C4929h c4929h) {
        super(c4929h, false);
        Objects.requireNonNull(c4929h);
        this.f56860q = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56860q.f56834c;
        r rVarM = m();
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "PLAY");
            jSONObject.put("mediaSessionId", qVar.e());
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.l.a(jC, rVarM);
    }
}
