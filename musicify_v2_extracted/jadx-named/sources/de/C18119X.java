package de;

import be.C10004n;
import ge.C18745o;
import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: de.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18119X extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C10004n[] f58271q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f58272r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ JSONObject f58273s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C18127h f58274t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18119X(C18127h c18127h, C10004n[] c10004nArr, int i10, JSONObject jSONObject) {
        super(c18127h, false);
        this.f58271q = c10004nArr;
        this.f58272r = i10;
        this.f58273s = jSONObject;
        Objects.requireNonNull(c18127h);
        this.f58274t = c18127h;
    }

    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        C18747q c18747q = this.f58274t.f58342c;
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        c18747q.getClass();
        C10004n[] c10004nArr = this.f58271q;
        if (c10004nArr.length == 0) {
            throw new IllegalArgumentException("itemsToInsert must not be null or empty.");
        }
        JSONObject jSONObject = new JSONObject();
        long jM24880c = c18747q.m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "QUEUE_INSERT");
            jSONObject.put("mediaSessionId", c18747q.m24863e());
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < c10004nArr.length; i10++) {
                jSONArray.put(i10, c10004nArr[i10].m14249b0());
            }
            jSONObject.put("items", jSONArray);
            int i11 = this.f58272r;
            if (i11 != 0) {
                jSONObject.put("insertBefore", i11);
            }
            JSONObject jSONObject2 = this.f58273s;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            int i12 = c18747q.f60357i;
            if (i12 != -1) {
                jSONObject.put("sequenceNumber", i12);
            }
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60366r.m24872a(jM24880c, new C18745o(c18747q, interfaceC18748rM24084m));
    }
}
