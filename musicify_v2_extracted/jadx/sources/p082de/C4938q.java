package p082de;

import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: renamed from: de.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4938q extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int[] f56854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4929h f56855r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4938q(C4929h c4929h, int[] iArr) {
        super(c4929h, true);
        this.f56854q = iArr;
        Objects.requireNonNull(c4929h);
        this.f56855r = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56855r.f56834c;
        r rVarM = m();
        int[] iArr = this.f56854q;
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "QUEUE_GET_ITEMS");
            jSONObject.put("mediaSessionId", qVar.e());
            JSONArray jSONArray = new JSONArray();
            for (int i10 : iArr) {
                jSONArray.put(i10);
            }
            jSONObject.put("itemIds", jSONArray);
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.w.a(jC, rVarM);
    }
}
