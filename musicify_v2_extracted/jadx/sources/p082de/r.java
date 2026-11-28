package p082de;

import com.google.android.gms.cast.MediaInfo;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3121j;
import p038be.C3124m;
import p146ge.C4992a;
import p146ge.p;
import p146ge.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3121j f56856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4929h f56857r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C4929h c4929h, C3121j c3121j) {
        super(c4929h, false);
        this.f56856q = c3121j;
        Objects.requireNonNull(c4929h);
        this.f56857r = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        q qVar = this.f56857r.f56834c;
        p146ge.r rVarM = m();
        qVar.getClass();
        C3121j c3121j = this.f56856q;
        MediaInfo mediaInfo = c3121j.f36007a;
        C3124m c3124m = c3121j.f36008b;
        if (mediaInfo == null && c3124m == null) {
            throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            MediaInfo mediaInfo2 = c3121j.f36007a;
            if (mediaInfo2 != null) {
                jSONObject.put("media", mediaInfo2.b0());
            }
            if (c3124m != null) {
                jSONObject.put("queueData", c3124m.a0());
            }
            jSONObject.putOpt("autoplay", c3121j.f36009c);
            long j10 = c3121j.f36010d;
            if (j10 != -1) {
                Pattern pattern = C4992a.f58768a;
                jSONObject.put("currentTime", j10 / 1000.0d);
            }
            jSONObject.put("playbackRate", c3121j.f36011e);
            jSONObject.putOpt("credentials", c3121j.f36015j);
            jSONObject.putOpt("credentialsType", c3121j.f36016k);
            jSONObject.putOpt("atvCredentials", c3121j.l);
            jSONObject.putOpt("atvCredentialsType", c3121j.f36017x);
            long[] jArr = c3121j.f36012f;
            if (jArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < jArr.length; i10++) {
                    jSONArray.put(i10, jArr[i10]);
                }
                jSONObject.put("activeTrackIds", jSONArray);
            }
            jSONObject.putOpt("customData", c3121j.f36014h);
            jSONObject.put("requestId", c3121j.f36018y);
        } catch (JSONException e10) {
            C3121j.f36006H.c("Error transforming MediaLoadRequestData into JSONObject", e10);
            jSONObject = new JSONObject();
        }
        long jC = qVar.c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "LOAD");
        } catch (JSONException unused) {
        }
        qVar.b(jC, jSONObject.toString());
        qVar.f58800j.a(jC, rVarM);
    }
}
