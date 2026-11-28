package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.cast.AbstractC4394f1;
import com.google.android.gms.internal.cast.C4378d1;
import com.google.android.gms.internal.cast.C4450m1;
import com.google.android.gms.internal.cast.E2;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3112a;
import p038be.C3113b;
import p038be.C3122k;
import p038be.C3129s;
import p038be.U;
import p038be.r;
import p146ge.C4992a;
import p384se.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaInfo extends p304oe.a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f52767H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final String f52768L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f52769M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final String f52770Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final JSONObject f52771T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3122k f52775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f52776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f52777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f52778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f52779h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f52780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f52781k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C3129s f52782x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f52783y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f52784a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f52786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C3122k f52787d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f52789f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52785b = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f52788e = -1;

        public a(String str) {
            this.f52784a = str;
        }
    }

    static {
        Pattern pattern = C4992a.f58768a;
        CREATOR = new U();
    }

    public MediaInfo(String str, int i10, String str2, C3122k c3122k, long j10, ArrayList arrayList, r rVar, String str3, ArrayList arrayList2, ArrayList arrayList3, String str4, C3129s c3129s, long j11, String str5, String str6, String str7, String str8) {
        this.f52772a = str;
        this.f52773b = i10;
        this.f52774c = str2;
        this.f52775d = c3122k;
        this.f52776e = j10;
        this.f52777f = arrayList;
        this.f52778g = rVar;
        this.f52779h = str3;
        if (str3 != null) {
            try {
                this.f52771T = new JSONObject(this.f52779h);
            } catch (JSONException unused) {
                this.f52771T = null;
                this.f52779h = null;
            }
        } else {
            this.f52771T = null;
        }
        this.f52780j = arrayList2;
        this.f52781k = arrayList3;
        this.l = str4;
        this.f52782x = c3129s;
        this.f52783y = j11;
        this.f52767H = str5;
        this.f52768L = str6;
        this.f52769M = str7;
        this.f52770Q = str8;
        if (this.f52772a == null && str6 == null && str4 == null) {
            throw new IllegalArgumentException("Either contentID or contentUrl or entity should be set");
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[LOOP:0: B:5:0x0024->B:33:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ad A[SYNTHETIC] */
    public final void a0(JSONObject jSONObject) throws JSONException {
        long j10;
        C3112a c3112a;
        C3113b c3113b;
        long j11 = 1000;
        if (jSONObject.has("breaks")) {
            JSONArray jSONArray = jSONObject.getJSONArray("breaks");
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int i10 = 0;
            while (true) {
                if (i10 >= jSONArray.length()) {
                    j10 = j11;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2 != null && jSONObject2.has("id") && jSONObject2.has("position")) {
                    try {
                        String string = jSONObject2.getString("id");
                        long j12 = jSONObject2.getLong("position");
                        Pattern pattern = C4992a.f58768a;
                        long j13 = j12 * j11;
                        boolean zOptBoolean = jSONObject2.optBoolean("isWatched");
                        long jOptLong = jSONObject2.optLong("duration") * j11;
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("breakClipIds");
                        String[] strArr = new String[0];
                        if (jSONArrayOptJSONArray != null) {
                            strArr = new String[jSONArrayOptJSONArray.length()];
                            j10 = j11;
                            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                try {
                                    strArr[i11] = jSONArrayOptJSONArray.getString(i11);
                                } catch (JSONException e10) {
                                    e = e10;
                                    e.getMessage();
                                    Locale locale = Locale.ROOT;
                                    c3113b = null;
                                }
                            }
                        } else {
                            j10 = j11;
                        }
                        c3113b = new C3113b(j13, string, jOptLong, zOptBoolean, strArr, jSONObject2.optBoolean("isEmbedded"), jSONObject2.optBoolean(EditorialElement.DisplayStyle.EXPANDED));
                    } catch (JSONException e11) {
                        e = e11;
                        j10 = j11;
                    }
                    if (c3113b != null) {
                        arrayList.clear();
                        break;
                    } else {
                        arrayList.add(c3113b);
                        i10++;
                        j11 = j10;
                    }
                } else {
                    j10 = j11;
                }
                c3113b = null;
                if (c3113b != null) {
                    arrayList.clear();
                    break;
                } else {
                    arrayList.add(c3113b);
                    i10++;
                    j11 = j10;
                }
            }
            this.f52780j = new ArrayList(arrayList);
        } else {
            j10 = 1000;
        }
        if (jSONObject.has("breakClips")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("breakClips");
            ArrayList arrayList2 = new ArrayList(jSONArray2.length());
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i12);
                if (jSONObject3 != null && jSONObject3.has("id")) {
                    try {
                        String string2 = jSONObject3.getString("id");
                        long jOptLong2 = jSONObject3.optLong("duration") * j10;
                        String strB = C4992a.b(jSONObject3, "clickThroughUrl");
                        String strB2 = C4992a.b(jSONObject3, "contentUrl");
                        String strB3 = C4992a.b(jSONObject3, "mimeType");
                        if (strB3 == null) {
                            strB3 = C4992a.b(jSONObject3, "contentType");
                        }
                        String str = strB3;
                        String strB4 = C4992a.b(jSONObject3, "title");
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("customData");
                        String strB5 = C4992a.b(jSONObject3, "contentId");
                        String strB6 = C4992a.b(jSONObject3, "posterUrl");
                        long jIntValue = jSONObject3.has("whenSkippable") ? ((long) ((Integer) jSONObject3.get("whenSkippable")).intValue()) * j10 : -1L;
                        String strB7 = C4992a.b(jSONObject3, "hlsSegmentFormat");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("vastAdsRequest");
                        c3112a = new C3112a(string2, strB4, jOptLong2, strB2, str, strB, (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) ? null : jSONObjectOptJSONObject.toString(), strB5, strB6, jIntValue, strB7, jSONObjectOptJSONObject2 == null ? null : new C3129s(C4992a.b(jSONObjectOptJSONObject2, "adTagUrl"), C4992a.b(jSONObjectOptJSONObject2, "adsResponse")));
                    } catch (JSONException e12) {
                        e12.getMessage();
                        Locale locale2 = Locale.ROOT;
                        c3112a = null;
                    }
                } else {
                    c3112a = null;
                }
                if (c3112a == null) {
                    arrayList2.clear();
                    break;
                }
                arrayList2.add(c3112a);
            }
            this.f52781k = new ArrayList(arrayList2);
        }
    }

    public final JSONObject b0() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentId", this.f52772a);
            jSONObject.putOpt("contentUrl", this.f52768L);
            int i10 = this.f52773b;
            if (i10 != 1) {
                str = i10 != 2 ? "NONE" : "LIVE";
            } else {
                str = "BUFFERED";
            }
            jSONObject.put("streamType", str);
            String str2 = this.f52774c;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            C3122k c3122k = this.f52775d;
            if (c3122k != null) {
                jSONObject.put(TtmlNode.TAG_METADATA, c3122k.d0());
            }
            long j10 = this.f52776e;
            if (j10 <= -1) {
                jSONObject.put("duration", JSONObject.NULL);
            } else {
                Pattern pattern = C4992a.f58768a;
                jSONObject.put("duration", j10 / 1000.0d);
            }
            ArrayList arrayList = this.f52777f;
            if (arrayList != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((MediaTrack) it.next()).a0());
                }
                jSONObject.put("tracks", jSONArray);
            }
            r rVar = this.f52778g;
            if (rVar != null) {
                jSONObject.put("textTrackStyle", rVar.a0());
            }
            JSONObject jSONObject2 = this.f52771T;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str3 = this.l;
            if (str3 != null) {
                jSONObject.put("entity", str3);
            }
            if (this.f52780j != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = this.f52780j.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(((C3113b) it2.next()).a0());
                }
                jSONObject.put("breaks", jSONArray2);
            }
            if (this.f52781k != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = this.f52781k.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((C3112a) it3.next()).a0());
                }
                jSONObject.put("breakClips", jSONArray3);
            }
            C3129s c3129s = this.f52782x;
            if (c3129s != null) {
                jSONObject.put("vmapAdsRequest", c3129s.a0());
            }
            long j11 = this.f52783y;
            if (j11 != -1) {
                Pattern pattern2 = C4992a.f58768a;
                jSONObject.put("startAbsoluteTime", j11 / 1000.0d);
            }
            jSONObject.putOpt("atvEntity", this.f52767H);
            String str4 = this.f52769M;
            if (str4 != null) {
                jSONObject.put("hlsSegmentFormat", str4);
            }
            String str5 = this.f52770Q;
            if (str5 != null) {
                jSONObject.put("hlsVideoSegmentFormat", str5);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaInfo) {
                MediaInfo mediaInfo = (MediaInfo) obj;
                JSONObject jSONObject = this.f52771T;
                boolean z10 = jSONObject == null;
                JSONObject jSONObject2 = mediaInfo.f52771T;
                if (z10 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || d.a(jSONObject, jSONObject2)) && C4992a.d(this.f52772a, mediaInfo.f52772a) && this.f52773b == mediaInfo.f52773b && C4992a.d(this.f52774c, mediaInfo.f52774c) && C4992a.d(this.f52775d, mediaInfo.f52775d) && this.f52776e == mediaInfo.f52776e && C4992a.d(this.f52777f, mediaInfo.f52777f) && C4992a.d(this.f52778g, mediaInfo.f52778g) && C4992a.d(this.f52780j, mediaInfo.f52780j) && C4992a.d(this.f52781k, mediaInfo.f52781k) && C4992a.d(this.l, mediaInfo.l) && C4992a.d(this.f52782x, mediaInfo.f52782x) && this.f52783y == mediaInfo.f52783y && C4992a.d(this.f52767H, mediaInfo.f52767H) && C4992a.d(this.f52768L, mediaInfo.f52768L) && C4992a.d(this.f52769M, mediaInfo.f52769M) && C4992a.d(this.f52770Q, mediaInfo.f52770Q))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f52772a, Integer.valueOf(this.f52773b), this.f52774c, this.f52775d, Long.valueOf(this.f52776e), String.valueOf(this.f52771T), this.f52777f, this.f52778g, this.f52780j, this.f52781k, this.l, this.f52782x, Long.valueOf(this.f52783y), this.f52767H, this.f52769M, this.f52770Q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f52771T;
        this.f52779h = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        String str = this.f52772a;
        if (str == null) {
            str = "";
        }
        C4609h0.s(parcel, 2, str);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f52773b);
        C4609h0.s(parcel, 4, this.f52774c);
        C4609h0.r(parcel, 5, this.f52775d, i10);
        C4609h0.w(parcel, 6, 8);
        parcel.writeLong(this.f52776e);
        C4609h0.v(parcel, 7, this.f52777f);
        C4609h0.r(parcel, 8, this.f52778g, i10);
        C4609h0.s(parcel, 9, this.f52779h);
        ArrayList arrayList = this.f52780j;
        C4609h0.v(parcel, 10, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f52781k;
        C4609h0.v(parcel, 11, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        C4609h0.s(parcel, 12, this.l);
        C4609h0.r(parcel, 13, this.f52782x, i10);
        C4609h0.w(parcel, 14, 8);
        parcel.writeLong(this.f52783y);
        C4609h0.s(parcel, 15, this.f52767H);
        C4609h0.s(parcel, 16, this.f52768L);
        C4609h0.s(parcel, 17, this.f52769M);
        C4609h0.s(parcel, 18, this.f52770Q);
        C4609h0.y(parcel, iX);
    }

    public MediaInfo(JSONObject jSONObject) throws JSONException {
        int i10;
        C3129s c3129s;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C4450m1 c4450m1Q;
        this(jSONObject.optString("contentId"), -1, null, null, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null);
        String strOptString = jSONObject.optString("streamType", "NONE");
        int i19 = 2;
        int i20 = 1;
        int i21 = 0;
        if ("NONE".equals(strOptString)) {
            this.f52773b = 0;
        } else if ("BUFFERED".equals(strOptString)) {
            this.f52773b = 1;
        } else if ("LIVE".equals(strOptString)) {
            this.f52773b = 2;
        } else {
            this.f52773b = -1;
        }
        this.f52774c = C4992a.b(jSONObject, "contentType");
        if (jSONObject.has(TtmlNode.TAG_METADATA)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(TtmlNode.TAG_METADATA);
            C3122k c3122k = new C3122k(jSONObject2.getInt("metadataType"));
            this.f52775d = c3122k;
            c3122k.f0(jSONObject2);
        }
        this.f52776e = -1L;
        if (this.f52773b != 2 && jSONObject.has("duration") && !jSONObject.isNull("duration")) {
            double dOptDouble = jSONObject.optDouble("duration", 0.0d);
            if (!Double.isNaN(dOptDouble) && !Double.isInfinite(dOptDouble) && dOptDouble >= 0.0d) {
                this.f52776e = (long) (dOptDouble * 1000.0d);
            }
        }
        int i22 = 4;
        if (jSONObject.has("tracks")) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("tracks");
            int i23 = 0;
            while (i23 < jSONArray.length()) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i23);
                long j10 = jSONObject3.getLong("trackId");
                String strOptString2 = jSONObject3.optString("type");
                if ("TEXT".equals(strOptString2)) {
                    i16 = i20;
                } else {
                    i16 = "AUDIO".equals(strOptString2) ? i19 : "VIDEO".equals(strOptString2) ? 3 : i21;
                }
                String strB = C4992a.b(jSONObject3, "trackContentId");
                String strB2 = C4992a.b(jSONObject3, "trackContentType");
                String strB3 = C4992a.b(jSONObject3, "name");
                String strB4 = C4992a.b(jSONObject3, "language");
                if (jSONObject3.has("subtype")) {
                    String string = jSONObject3.getString("subtype");
                    if ("SUBTITLES".equals(string)) {
                        i17 = i20;
                    } else {
                        i17 = "CAPTIONS".equals(string) ? i19 : "DESCRIPTIONS".equals(string) ? 3 : "CHAPTERS".equals(string) ? i22 : "METADATA".equals(string) ? 5 : -1;
                    }
                } else {
                    i17 = i21;
                }
                if (jSONObject3.has("roles")) {
                    C4378d1 c4378d1 = AbstractC4394f1.f53123b;
                    Object[] objArrCopyOf = new Object[i22];
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("roles");
                    int i24 = i21;
                    int i25 = i24;
                    while (i24 < jSONArray2.length()) {
                        String strOptString3 = jSONArray2.optString(i24);
                        strOptString3.getClass();
                        int i26 = i20;
                        int length = objArrCopyOf.length;
                        int i27 = i25 + 1;
                        int iA = E2.a(length, i27);
                        if (iA > length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iA);
                        }
                        objArrCopyOf[i25] = strOptString3;
                        i24++;
                        i25 = i27;
                        i20 = i26;
                    }
                    i18 = i20;
                    c4450m1Q = AbstractC4394f1.q(i25, objArrCopyOf);
                } else {
                    i18 = i20;
                    c4450m1Q = null;
                }
                arrayList.add(new MediaTrack(j10, i16, strB, strB2, strB3, strB4, i17, c4450m1Q, jSONObject3.optJSONObject("customData")));
                i23++;
                i20 = i18;
                i22 = 4;
                i19 = 2;
                i21 = 0;
            }
            i10 = i20;
            this.f52777f = new ArrayList(arrayList);
        } else {
            i10 = 1;
            this.f52777f = null;
        }
        if (jSONObject.has("textTrackStyle")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("textTrackStyle");
            r rVar = new r();
            rVar.f36080a = (float) jSONObject4.optDouble("fontScale", 1.0d);
            rVar.f36081b = r.b0(jSONObject4.optString("foregroundColor"));
            rVar.f36082c = r.b0(jSONObject4.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR));
            if (jSONObject4.has("edgeType")) {
                String string2 = jSONObject4.getString("edgeType");
                if ("NONE".equals(string2)) {
                    rVar.f36083d = 0;
                } else {
                    if ("OUTLINE".equals(string2)) {
                        i15 = i10;
                    } else if ("DROP_SHADOW".equals(string2)) {
                        i15 = 2;
                    } else if ("RAISED".equals(string2)) {
                        i15 = 3;
                    } else if ("DEPRESSED".equals(string2)) {
                        rVar.f36083d = 4;
                    }
                    rVar.f36083d = i15;
                }
            }
            rVar.f36084e = r.b0(jSONObject4.optString("edgeColor"));
            if (jSONObject4.has("windowType")) {
                String string3 = jSONObject4.getString("windowType");
                if ("NONE".equals(string3)) {
                    rVar.f36085f = 0;
                } else if ("NORMAL".equals(string3)) {
                    rVar.f36085f = 1;
                } else if ("ROUNDED_CORNERS".equals(string3)) {
                    i11 = 2;
                    rVar.f36085f = 2;
                }
                i11 = 2;
            } else {
                i11 = 2;
            }
            rVar.f36086g = r.b0(jSONObject4.optString("windowColor"));
            if (rVar.f36085f == i11) {
                rVar.f36087h = jSONObject4.optInt("windowRoundedCornerRadius", 0);
            }
            rVar.f36088j = C4992a.b(jSONObject4, TtmlNode.ATTR_TTS_FONT_FAMILY);
            if (jSONObject4.has("fontGenericFamily")) {
                String string4 = jSONObject4.getString("fontGenericFamily");
                if ("SANS_SERIF".equals(string4)) {
                    rVar.f36089k = 0;
                } else {
                    if ("MONOSPACED_SANS_SERIF".equals(string4)) {
                        i14 = 1;
                    } else if ("SERIF".equals(string4)) {
                        i14 = 2;
                    } else if ("MONOSPACED_SERIF".equals(string4)) {
                        i14 = 3;
                    } else {
                        if ("CASUAL".equals(string4)) {
                            i13 = 4;
                        } else if ("CURSIVE".equals(string4)) {
                            i13 = 5;
                        } else if ("SMALL_CAPITALS".equals(string4)) {
                            rVar.f36089k = 6;
                        }
                        rVar.f36089k = i13;
                    }
                    rVar.f36089k = i14;
                }
            }
            if (jSONObject4.has(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                String string5 = jSONObject4.getString(TtmlNode.ATTR_TTS_FONT_STYLE);
                if ("NORMAL".equals(string5)) {
                    rVar.l = 0;
                } else {
                    if ("BOLD".equals(string5)) {
                        i12 = 1;
                    } else if ("ITALIC".equals(string5)) {
                        i12 = 2;
                    } else if ("BOLD_ITALIC".equals(string5)) {
                        i12 = 3;
                    }
                    rVar.l = i12;
                }
            }
            rVar.f36091y = jSONObject4.optJSONObject("customData");
            this.f52778g = rVar;
            c3129s = null;
        } else {
            c3129s = null;
            this.f52778g = null;
        }
        a0(jSONObject);
        this.f52771T = jSONObject.optJSONObject("customData");
        this.l = C4992a.b(jSONObject, "entity");
        this.f52767H = C4992a.b(jSONObject, "atvEntity");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vmapAdsRequest");
        this.f52782x = jSONObjectOptJSONObject == null ? c3129s : new C3129s(C4992a.b(jSONObjectOptJSONObject, "adTagUrl"), C4992a.b(jSONObjectOptJSONObject, "adsResponse"));
        if (jSONObject.has("startAbsoluteTime") && !jSONObject.isNull("startAbsoluteTime")) {
            double dOptDouble2 = jSONObject.optDouble("startAbsoluteTime");
            if (!Double.isNaN(dOptDouble2) && !Double.isInfinite(dOptDouble2) && dOptDouble2 >= 0) {
                this.f52783y = (long) (dOptDouble2 * 1000.0d);
            }
        }
        if (jSONObject.has("contentUrl")) {
            this.f52768L = jSONObject.optString("contentUrl");
        }
        this.f52769M = C4992a.b(jSONObject, "hlsSegmentFormat");
        this.f52770Q = C4992a.b(jSONObject, "hlsVideoSegmentFormat");
    }
}
