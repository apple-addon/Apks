package de;

import be.C10002m;
import be.C9996j;
import com.google.android.gms.cast.MediaInfo;
import ge.C18731a;
import ge.C18746p;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: de.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18137r extends AbstractC18100D {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C9996j f58365q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C18127h f58366r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18137r(C18127h c18127h, C9996j c9996j) {
        super(c18127h, false);
        this.f58365q = c9996j;
        Objects.requireNonNull(c18127h);
        this.f58366r = c18127h;
    }

    @Override // de.AbstractC18100D
    /* JADX INFO: renamed from: l */
    public final void mo24083l() throws C18746p {
        C18747q c18747q = this.f58366r.f58342c;
        InterfaceC18748r interfaceC18748rM24084m = m24084m();
        c18747q.getClass();
        C9996j c9996j = this.f58365q;
        MediaInfo mediaInfo = c9996j.f36565a;
        C10002m c10002m = c9996j.f36566b;
        if (mediaInfo == null && c10002m == null) {
            throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            MediaInfo mediaInfo2 = c9996j.f36565a;
            if (mediaInfo2 != null) {
                jSONObject.put("media", mediaInfo2.m20339b0());
            }
            if (c10002m != null) {
                jSONObject.put("queueData", c10002m.m14245a0());
            }
            jSONObject.putOpt("autoplay", c9996j.f36567c);
            long j10 = c9996j.f36568d;
            if (j10 != -1) {
                Pattern pattern = C18731a.f60326a;
                jSONObject.put("currentTime", j10 / 1000.0d);
            }
            jSONObject.put("playbackRate", c9996j.f36569e);
            jSONObject.putOpt("credentials", c9996j.f36573j);
            jSONObject.putOpt("credentialsType", c9996j.f36574k);
            jSONObject.putOpt("atvCredentials", c9996j.f36575l);
            jSONObject.putOpt("atvCredentialsType", c9996j.f36576x);
            long[] jArr = c9996j.f36570f;
            if (jArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < jArr.length; i10++) {
                    jSONArray.put(i10, jArr[i10]);
                }
                jSONObject.put("activeTrackIds", jSONArray);
            }
            jSONObject.putOpt("customData", c9996j.f36572h);
            jSONObject.put("requestId", c9996j.f36577y);
        } catch (JSONException e10) {
            C9996j.f36564H.m24858c("Error transforming MediaLoadRequestData into JSONObject", e10);
            jSONObject = new JSONObject();
        }
        long jM24880c = c18747q.m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "LOAD");
        } catch (JSONException unused) {
        }
        c18747q.m24879b(jM24880c, jSONObject.toString());
        c18747q.f60358j.m24872a(jM24880c, interfaceC18748rM24084m);
    }
}
