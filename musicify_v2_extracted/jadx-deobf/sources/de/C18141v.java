package de;

import be.C10005o;
import ge.C18731a;
import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p352Qg.C4791b;

/* JADX INFO: renamed from: de.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18141v extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C10005o f58370q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C18127h f58371r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18141v(C18127h c18127h, C10005o c10005o) {
        super(c18127h, false);
        this.f58370q = c10005o;
        Objects.requireNonNull(c18127h);
        this.f58371r = c18127h;
    }

    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        C18747q c18747q = this.f58371r.f58342c;
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        c18747q.getClass();
        JSONObject jSONObject = new JSONObject();
        long jM24880c = c18747q.m24880c();
        long j10 = this.f58370q.f36612a;
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "SEEK");
            jSONObject.put("mediaSessionId", c18747q.m24863e());
            Pattern pattern = C18731a.f60326a;
            jSONObject.put("currentTime", j10 / 1000.0d);
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60355g = Long.valueOf(j10);
        c18747q.f60362n.m24872a(jM24880c, new C4791b(c18747q, interfaceC18748rM24084m));
    }
}
