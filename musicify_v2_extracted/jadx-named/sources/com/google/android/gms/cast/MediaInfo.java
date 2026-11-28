package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import be.C10008r;
import be.C10009s;
import be.C9972U;
import be.C9978a;
import be.C9980b;
import be.C9998k;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.cast.AbstractC16745f1;
import com.google.android.gms.internal.cast.C16526E2;
import com.google.android.gms.internal.cast.C16727d1;
import com.google.android.gms.internal.cast.C16808m1;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaInfo extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR;

    /* JADX INFO: renamed from: H */
    public final String f54200H;

    /* JADX INFO: renamed from: L */
    public final String f54201L;

    /* JADX INFO: renamed from: M */
    public final String f54202M;

    /* JADX INFO: renamed from: Q */
    public final String f54203Q;

    /* JADX INFO: renamed from: T */
    public final JSONObject f54204T;

    /* JADX INFO: renamed from: a */
    public final String f54205a;

    /* JADX INFO: renamed from: b */
    public final int f54206b;

    /* JADX INFO: renamed from: c */
    public final String f54207c;

    /* JADX INFO: renamed from: d */
    public final C9998k f54208d;

    /* JADX INFO: renamed from: e */
    public final long f54209e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f54210f;

    /* JADX INFO: renamed from: g */
    public final C10008r f54211g;

    /* JADX INFO: renamed from: h */
    public String f54212h;

    /* JADX INFO: renamed from: j */
    public ArrayList f54213j;

    /* JADX INFO: renamed from: k */
    public ArrayList f54214k;

    /* JADX INFO: renamed from: l */
    public final String f54215l;

    /* JADX INFO: renamed from: x */
    public final C10009s f54216x;

    /* JADX INFO: renamed from: y */
    public final long f54217y;

    /* JADX INFO: renamed from: com.google.android.gms.cast.MediaInfo$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16479a {

        /* JADX INFO: renamed from: a */
        public final String f54218a;

        /* JADX INFO: renamed from: c */
        public String f54220c;

        /* JADX INFO: renamed from: d */
        public C9998k f54221d;

        /* JADX INFO: renamed from: f */
        public String f54223f;

        /* JADX INFO: renamed from: b */
        public int f54219b = -1;

        /* JADX INFO: renamed from: e */
        public long f54222e = -1;

        public C16479a(String str) {
            this.f54218a = str;
        }
    }

    static {
        Pattern pattern = C18731a.f60326a;
        CREATOR = new C9972U();
    }

    public MediaInfo(String str, int i10, String str2, C9998k c9998k, long j10, ArrayList arrayList, C10008r c10008r, String str3, ArrayList arrayList2, ArrayList arrayList3, String str4, C10009s c10009s, long j11, String str5, String str6, String str7, String str8) {
        this.f54205a = str;
        this.f54206b = i10;
        this.f54207c = str2;
        this.f54208d = c9998k;
        this.f54209e = j10;
        this.f54210f = arrayList;
        this.f54211g = c10008r;
        this.f54212h = str3;
        if (str3 != null) {
            try {
                this.f54204T = new JSONObject(this.f54212h);
            } catch (JSONException unused) {
                this.f54204T = null;
                this.f54212h = null;
            }
        } else {
            this.f54204T = null;
        }
        this.f54213j = arrayList2;
        this.f54214k = arrayList3;
        this.f54215l = str4;
        this.f54216x = c10009s;
        this.f54217y = j11;
        this.f54200H = str5;
        this.f54201L = str6;
        this.f54202M = str7;
        this.f54203Q = str8;
        if (this.f54205a == null && str6 == null && str4 == null) {
            throw new IllegalArgumentException("Either contentID or contentUrl or entity should be set");
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[LOOP:0: B:5:0x0024->B:33:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ad A[SYNTHETIC] */
    /* JADX INFO: renamed from: a0 */
    public final void m20338a0(JSONObject jSONObject) throws JSONException {
        long j10;
        C9978a c9978a;
        C9980b c9980b;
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
                        Pattern pattern = C18731a.f60326a;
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
                                    c9980b = null;
                                }
                            }
                        } else {
                            j10 = j11;
                        }
                        c9980b = new C9980b(j13, string, jOptLong, zOptBoolean, strArr, jSONObject2.optBoolean("isEmbedded"), jSONObject2.optBoolean(EditorialElement.DisplayStyle.EXPANDED));
                    } catch (JSONException e11) {
                        e = e11;
                        j10 = j11;
                    }
                    if (c9980b != null) {
                        arrayList.clear();
                        break;
                    } else {
                        arrayList.add(c9980b);
                        i10++;
                        j11 = j10;
                    }
                } else {
                    j10 = j11;
                }
                c9980b = null;
                if (c9980b != null) {
                    arrayList.clear();
                    break;
                } else {
                    arrayList.add(c9980b);
                    i10++;
                    j11 = j10;
                }
            }
            this.f54213j = new ArrayList(arrayList);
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
                        String strM24851b = C18731a.m24851b(jSONObject3, "clickThroughUrl");
                        String strM24851b2 = C18731a.m24851b(jSONObject3, "contentUrl");
                        String strM24851b3 = C18731a.m24851b(jSONObject3, "mimeType");
                        if (strM24851b3 == null) {
                            strM24851b3 = C18731a.m24851b(jSONObject3, "contentType");
                        }
                        String str = strM24851b3;
                        String strM24851b4 = C18731a.m24851b(jSONObject3, "title");
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("customData");
                        String strM24851b5 = C18731a.m24851b(jSONObject3, "contentId");
                        String strM24851b6 = C18731a.m24851b(jSONObject3, "posterUrl");
                        long jIntValue = jSONObject3.has("whenSkippable") ? ((long) ((Integer) jSONObject3.get("whenSkippable")).intValue()) * j10 : -1L;
                        String strM24851b7 = C18731a.m24851b(jSONObject3, "hlsSegmentFormat");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("vastAdsRequest");
                        c9978a = new C9978a(string2, strM24851b4, jOptLong2, strM24851b2, str, strM24851b, (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) ? null : jSONObjectOptJSONObject.toString(), strM24851b5, strM24851b6, jIntValue, strM24851b7, jSONObjectOptJSONObject2 == null ? null : new C10009s(C18731a.m24851b(jSONObjectOptJSONObject2, "adTagUrl"), C18731a.m24851b(jSONObjectOptJSONObject2, "adsResponse")));
                    } catch (JSONException e12) {
                        e12.getMessage();
                        Locale locale2 = Locale.ROOT;
                        c9978a = null;
                    }
                } else {
                    c9978a = null;
                }
                if (c9978a == null) {
                    arrayList2.clear();
                    break;
                }
                arrayList2.add(c9978a);
            }
            this.f54214k = new ArrayList(arrayList2);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final JSONObject m20339b0() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentId", this.f54205a);
            jSONObject.putOpt("contentUrl", this.f54201L);
            int i10 = this.f54206b;
            if (i10 != 1) {
                str = i10 != 2 ? "NONE" : "LIVE";
            } else {
                str = "BUFFERED";
            }
            jSONObject.put("streamType", str);
            String str2 = this.f54207c;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            C9998k c9998k = this.f54208d;
            if (c9998k != null) {
                jSONObject.put(TtmlNode.TAG_METADATA, c9998k.m14238d0());
            }
            long j10 = this.f54209e;
            if (j10 <= -1) {
                jSONObject.put("duration", JSONObject.NULL);
            } else {
                Pattern pattern = C18731a.f60326a;
                jSONObject.put("duration", j10 / 1000.0d);
            }
            ArrayList arrayList = this.f54210f;
            if (arrayList != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((MediaTrack) it.next()).m20340a0());
                }
                jSONObject.put("tracks", jSONArray);
            }
            C10008r c10008r = this.f54211g;
            if (c10008r != null) {
                jSONObject.put("textTrackStyle", c10008r.m14256a0());
            }
            JSONObject jSONObject2 = this.f54204T;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str3 = this.f54215l;
            if (str3 != null) {
                jSONObject.put("entity", str3);
            }
            if (this.f54213j != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = this.f54213j.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(((C9980b) it2.next()).m14229a0());
                }
                jSONObject.put("breaks", jSONArray2);
            }
            if (this.f54214k != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = this.f54214k.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((C9978a) it3.next()).m14228a0());
                }
                jSONObject.put("breakClips", jSONArray3);
            }
            C10009s c10009s = this.f54216x;
            if (c10009s != null) {
                jSONObject.put("vmapAdsRequest", c10009s.m14257a0());
            }
            long j11 = this.f54217y;
            if (j11 != -1) {
                Pattern pattern2 = C18731a.f60326a;
                jSONObject.put("startAbsoluteTime", j11 / 1000.0d);
            }
            jSONObject.putOpt("atvEntity", this.f54200H);
            String str4 = this.f54202M;
            if (str4 != null) {
                jSONObject.put("hlsSegmentFormat", str4);
            }
            String str5 = this.f54203Q;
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
                JSONObject jSONObject = this.f54204T;
                boolean z10 = jSONObject == null;
                JSONObject jSONObject2 = mediaInfo.f54204T;
                if (z10 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || C23190d.m29489a(jSONObject, jSONObject2)) && C18731a.m24853d(this.f54205a, mediaInfo.f54205a) && this.f54206b == mediaInfo.f54206b && C18731a.m24853d(this.f54207c, mediaInfo.f54207c) && C18731a.m24853d(this.f54208d, mediaInfo.f54208d) && this.f54209e == mediaInfo.f54209e && C18731a.m24853d(this.f54210f, mediaInfo.f54210f) && C18731a.m24853d(this.f54211g, mediaInfo.f54211g) && C18731a.m24853d(this.f54213j, mediaInfo.f54213j) && C18731a.m24853d(this.f54214k, mediaInfo.f54214k) && C18731a.m24853d(this.f54215l, mediaInfo.f54215l) && C18731a.m24853d(this.f54216x, mediaInfo.f54216x) && this.f54217y == mediaInfo.f54217y && C18731a.m24853d(this.f54200H, mediaInfo.f54200H) && C18731a.m24853d(this.f54201L, mediaInfo.f54201L) && C18731a.m24853d(this.f54202M, mediaInfo.f54202M) && C18731a.m24853d(this.f54203Q, mediaInfo.f54203Q))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f54205a, Integer.valueOf(this.f54206b), this.f54207c, this.f54208d, Long.valueOf(this.f54209e), String.valueOf(this.f54204T), this.f54210f, this.f54211g, this.f54213j, this.f54214k, this.f54215l, this.f54216x, Long.valueOf(this.f54217y), this.f54200H, this.f54202M, this.f54203Q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f54204T;
        this.f54212h = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        String str = this.f54205a;
        if (str == null) {
            str = "";
        }
        C17167h0.m21491s(parcel, 2, str);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54206b);
        C17167h0.m21491s(parcel, 4, this.f54207c);
        C17167h0.m21490r(parcel, 5, this.f54208d, i10);
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeLong(this.f54209e);
        C17167h0.m21494v(parcel, 7, this.f54210f);
        C17167h0.m21490r(parcel, 8, this.f54211g, i10);
        C17167h0.m21491s(parcel, 9, this.f54212h);
        ArrayList arrayList = this.f54213j;
        C17167h0.m21494v(parcel, 10, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f54214k;
        C17167h0.m21494v(parcel, 11, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        C17167h0.m21491s(parcel, 12, this.f54215l);
        C17167h0.m21490r(parcel, 13, this.f54216x, i10);
        C17167h0.m21495w(parcel, 14, 8);
        parcel.writeLong(this.f54217y);
        C17167h0.m21491s(parcel, 15, this.f54200H);
        C17167h0.m21491s(parcel, 16, this.f54201L);
        C17167h0.m21491s(parcel, 17, this.f54202M);
        C17167h0.m21491s(parcel, 18, this.f54203Q);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public MediaInfo(JSONObject jSONObject) throws JSONException {
        int i10;
        C10009s c10009s;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C16808m1 c16808m1M20533q;
        this(jSONObject.optString("contentId"), -1, null, null, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null);
        String strOptString = jSONObject.optString("streamType", "NONE");
        int i19 = 2;
        int i20 = 1;
        int i21 = 0;
        if ("NONE".equals(strOptString)) {
            this.f54206b = 0;
        } else if ("BUFFERED".equals(strOptString)) {
            this.f54206b = 1;
        } else if ("LIVE".equals(strOptString)) {
            this.f54206b = 2;
        } else {
            this.f54206b = -1;
        }
        this.f54207c = C18731a.m24851b(jSONObject, "contentType");
        if (jSONObject.has(TtmlNode.TAG_METADATA)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(TtmlNode.TAG_METADATA);
            C9998k c9998k = new C9998k(jSONObject2.getInt("metadataType"));
            this.f54208d = c9998k;
            c9998k.m14239f0(jSONObject2);
        }
        this.f54209e = -1L;
        if (this.f54206b != 2 && jSONObject.has("duration") && !jSONObject.isNull("duration")) {
            double dOptDouble = jSONObject.optDouble("duration", 0.0d);
            if (!Double.isNaN(dOptDouble) && !Double.isInfinite(dOptDouble) && dOptDouble >= 0.0d) {
                this.f54209e = (long) (dOptDouble * 1000.0d);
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
                String strM24851b = C18731a.m24851b(jSONObject3, "trackContentId");
                String strM24851b2 = C18731a.m24851b(jSONObject3, "trackContentType");
                String strM24851b3 = C18731a.m24851b(jSONObject3, "name");
                String strM24851b4 = C18731a.m24851b(jSONObject3, "language");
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
                    C16727d1 c16727d1 = AbstractC16745f1.f54562b;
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
                        int iM20382a = C16526E2.m20382a(length, i27);
                        if (iM20382a > length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM20382a);
                        }
                        objArrCopyOf[i25] = strOptString3;
                        i24++;
                        i25 = i27;
                        i20 = i26;
                    }
                    i18 = i20;
                    c16808m1M20533q = AbstractC16745f1.m20533q(i25, objArrCopyOf);
                } else {
                    i18 = i20;
                    c16808m1M20533q = null;
                }
                arrayList.add(new MediaTrack(j10, i16, strM24851b, strM24851b2, strM24851b3, strM24851b4, i17, c16808m1M20533q, jSONObject3.optJSONObject("customData")));
                i23++;
                i20 = i18;
                i22 = 4;
                i19 = 2;
                i21 = 0;
            }
            i10 = i20;
            this.f54210f = new ArrayList(arrayList);
        } else {
            i10 = 1;
            this.f54210f = null;
        }
        if (jSONObject.has("textTrackStyle")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("textTrackStyle");
            C10008r c10008r = new C10008r();
            c10008r.f36640a = (float) jSONObject4.optDouble("fontScale", 1.0d);
            c10008r.f36641b = C10008r.m14254b0(jSONObject4.optString("foregroundColor"));
            c10008r.f36642c = C10008r.m14254b0(jSONObject4.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR));
            if (jSONObject4.has("edgeType")) {
                String string2 = jSONObject4.getString("edgeType");
                if ("NONE".equals(string2)) {
                    c10008r.f36643d = 0;
                } else {
                    if ("OUTLINE".equals(string2)) {
                        i15 = i10;
                    } else if ("DROP_SHADOW".equals(string2)) {
                        i15 = 2;
                    } else if ("RAISED".equals(string2)) {
                        i15 = 3;
                    } else if ("DEPRESSED".equals(string2)) {
                        c10008r.f36643d = 4;
                    }
                    c10008r.f36643d = i15;
                }
            }
            c10008r.f36644e = C10008r.m14254b0(jSONObject4.optString("edgeColor"));
            if (jSONObject4.has("windowType")) {
                String string3 = jSONObject4.getString("windowType");
                if ("NONE".equals(string3)) {
                    c10008r.f36645f = 0;
                } else if ("NORMAL".equals(string3)) {
                    c10008r.f36645f = 1;
                } else if ("ROUNDED_CORNERS".equals(string3)) {
                    i11 = 2;
                    c10008r.f36645f = 2;
                }
                i11 = 2;
            } else {
                i11 = 2;
            }
            c10008r.f36646g = C10008r.m14254b0(jSONObject4.optString("windowColor"));
            if (c10008r.f36645f == i11) {
                c10008r.f36647h = jSONObject4.optInt("windowRoundedCornerRadius", 0);
            }
            c10008r.f36648j = C18731a.m24851b(jSONObject4, TtmlNode.ATTR_TTS_FONT_FAMILY);
            if (jSONObject4.has("fontGenericFamily")) {
                String string4 = jSONObject4.getString("fontGenericFamily");
                if ("SANS_SERIF".equals(string4)) {
                    c10008r.f36649k = 0;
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
                            c10008r.f36649k = 6;
                        }
                        c10008r.f36649k = i13;
                    }
                    c10008r.f36649k = i14;
                }
            }
            if (jSONObject4.has(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                String string5 = jSONObject4.getString(TtmlNode.ATTR_TTS_FONT_STYLE);
                if ("NORMAL".equals(string5)) {
                    c10008r.f36650l = 0;
                } else {
                    if ("BOLD".equals(string5)) {
                        i12 = 1;
                    } else if ("ITALIC".equals(string5)) {
                        i12 = 2;
                    } else if ("BOLD_ITALIC".equals(string5)) {
                        i12 = 3;
                    }
                    c10008r.f36650l = i12;
                }
            }
            c10008r.f36652y = jSONObject4.optJSONObject("customData");
            this.f54211g = c10008r;
            c10009s = null;
        } else {
            c10009s = null;
            this.f54211g = null;
        }
        m20338a0(jSONObject);
        this.f54204T = jSONObject.optJSONObject("customData");
        this.f54215l = C18731a.m24851b(jSONObject, "entity");
        this.f54200H = C18731a.m24851b(jSONObject, "atvEntity");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vmapAdsRequest");
        this.f54216x = jSONObjectOptJSONObject == null ? c10009s : new C10009s(C18731a.m24851b(jSONObjectOptJSONObject, "adTagUrl"), C18731a.m24851b(jSONObjectOptJSONObject, "adsResponse"));
        if (jSONObject.has("startAbsoluteTime") && !jSONObject.isNull("startAbsoluteTime")) {
            double dOptDouble2 = jSONObject.optDouble("startAbsoluteTime");
            if (!Double.isNaN(dOptDouble2) && !Double.isInfinite(dOptDouble2) && dOptDouble2 >= 0) {
                this.f54217y = (long) (dOptDouble2 * 1000.0d);
            }
        }
        if (jSONObject.has("contentUrl")) {
            this.f54201L = jSONObject.optString("contentUrl");
        }
        this.f54202M = C18731a.m24851b(jSONObject, "hlsSegmentFormat");
        this.f54203Q = C18731a.m24851b(jSONObject, "hlsVideoSegmentFormat");
    }
}
