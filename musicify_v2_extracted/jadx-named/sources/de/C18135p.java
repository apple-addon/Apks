package de;

import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: de.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18135p extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C18127h f58362q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18135p(C18127h c18127h) {
        super(c18127h, true);
        Objects.requireNonNull(c18127h);
        this.f58362q = c18127h;
    }

    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        C18747q c18747q = this.f58362q.f58342c;
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        c18747q.getClass();
        JSONObject jSONObject = new JSONObject();
        long jM24880c = c18747q.m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "QUEUE_GET_ITEM_IDS");
            jSONObject.put("mediaSessionId", c18747q.m24863e());
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60370v.m24872a(jM24880c, interfaceC18748rM24084m);
    }
}
