package p082de;

import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3125n;
import p146ge.o;
import p146ge.p;
import p146ge.q;
import p146ge.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3125n[] f56765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f56766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ JSONObject f56767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C4929h f56768t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(C4929h c4929h, C3125n[] c3125nArr, int i10, JSONObject jSONObject) {
        super(c4929h, false);
        this.f56765q = c3125nArr;
        this.f56766r = i10;
        this.f56767s = jSONObject;
        Objects.requireNonNull(c4929h);
        this.f56768t = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56768t.f56834c;
        r rVarM = m();
        qVar.getClass();
        C3125n[] c3125nArr = this.f56765q;
        if (c3125nArr.length == 0) {
            throw new IllegalArgumentException("itemsToInsert must not be null or empty.");
        }
        JSONObject jSONObject = new JSONObject();
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "QUEUE_INSERT");
            jSONObject.put("mediaSessionId", qVar.e());
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < c3125nArr.length; i10++) {
                jSONArray.put(i10, c3125nArr[i10].b0());
            }
            jSONObject.put("items", jSONArray);
            int i11 = this.f56766r;
            if (i11 != 0) {
                jSONObject.put("insertBefore", i11);
            }
            JSONObject jSONObject2 = this.f56767s;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            int i12 = qVar.f58799i;
            if (i12 != -1) {
                jSONObject.put("sequenceNumber", i12);
            }
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58807r.a(jC, new o(qVar, rVarM));
    }
}
