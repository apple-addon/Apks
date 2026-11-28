package p082de;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.o;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: renamed from: de.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4934m extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f56846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4929h f56847r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4934m(C4929h c4929h, int i10) {
        super(c4929h, false);
        this.f56846q = i10;
        this.f56847r = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        r rVarM = m();
        int[] iArr = {this.f56846q};
        q qVar = this.f56847r.f56834c;
        qVar.getClass();
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "QUEUE_REMOVE");
            jSONObject.put("mediaSessionId", qVar.e());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, iArr[0]);
            jSONObject.put("itemIds", jSONArray);
            int i10 = qVar.f58799i;
            if (i10 != -1) {
                jSONObject.put("sequenceNumber", i10);
            }
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58809t.a(jC, new o(qVar, rVarM));
    }
}
