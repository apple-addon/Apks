package de;

import ge.C18745o;
import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: de.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18132m extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f58355q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C18127h f58356r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18132m(C18127h c18127h, int i10) {
        super(c18127h, false);
        this.f58355q = i10;
        this.f58356r = c18127h;
    }

    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        int[] iArr = {this.f58355q};
        C18747q c18747q = this.f58356r.f58342c;
        c18747q.getClass();
        JSONObject jSONObject = new JSONObject();
        long jM24880c = c18747q.m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "QUEUE_REMOVE");
            jSONObject.put("mediaSessionId", c18747q.m24863e());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, iArr[0]);
            jSONObject.put("itemIds", jSONArray);
            int i10 = c18747q.f60357i;
            if (i10 != -1) {
                jSONObject.put("sequenceNumber", i10);
            }
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60368t.m24872a(jM24880c, new C18745o(c18747q, interfaceC18748rM24084m));
    }
}
