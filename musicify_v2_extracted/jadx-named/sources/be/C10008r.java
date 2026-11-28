package be;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: renamed from: be.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10008r extends AbstractC21206a {
    public static final Parcelable.Creator<C10008r> CREATOR = new C9991g0();

    /* JADX INFO: renamed from: a */
    public float f36640a;

    /* JADX INFO: renamed from: b */
    public int f36641b;

    /* JADX INFO: renamed from: c */
    public int f36642c;

    /* JADX INFO: renamed from: d */
    public int f36643d;

    /* JADX INFO: renamed from: e */
    public int f36644e;

    /* JADX INFO: renamed from: f */
    public int f36645f;

    /* JADX INFO: renamed from: g */
    public int f36646g;

    /* JADX INFO: renamed from: h */
    public int f36647h;

    /* JADX INFO: renamed from: j */
    public String f36648j;

    /* JADX INFO: renamed from: k */
    public int f36649k;

    /* JADX INFO: renamed from: l */
    public int f36650l;

    /* JADX INFO: renamed from: x */
    public String f36651x;

    /* JADX INFO: renamed from: y */
    public JSONObject f36652y;

    public C10008r() {
        this(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
    }

    /* JADX INFO: renamed from: b0 */
    public static final int m14254b0(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public static final String m14255d0(int i10) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Integer.valueOf(Color.alpha(i10)));
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14256a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fontScale", this.f36640a);
            int i10 = this.f36641b;
            if (i10 != 0) {
                jSONObject.put("foregroundColor", m14255d0(i10));
            }
            int i11 = this.f36642c;
            if (i11 != 0) {
                jSONObject.put(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, m14255d0(i11));
            }
            int i12 = this.f36643d;
            if (i12 == 0) {
                jSONObject.put("edgeType", "NONE");
            } else if (i12 == 1) {
                jSONObject.put("edgeType", "OUTLINE");
            } else if (i12 == 2) {
                jSONObject.put("edgeType", "DROP_SHADOW");
            } else if (i12 == 3) {
                jSONObject.put("edgeType", "RAISED");
            } else if (i12 == 4) {
                jSONObject.put("edgeType", "DEPRESSED");
            }
            int i13 = this.f36644e;
            if (i13 != 0) {
                jSONObject.put("edgeColor", m14255d0(i13));
            }
            int i14 = this.f36645f;
            if (i14 == 0) {
                jSONObject.put("windowType", "NONE");
            } else if (i14 == 1) {
                jSONObject.put("windowType", "NORMAL");
            } else if (i14 == 2) {
                jSONObject.put("windowType", "ROUNDED_CORNERS");
            }
            int i15 = this.f36646g;
            if (i15 != 0) {
                jSONObject.put("windowColor", m14255d0(i15));
            }
            if (this.f36645f == 2) {
                jSONObject.put("windowRoundedCornerRadius", this.f36647h);
            }
            String str = this.f36648j;
            if (str != null) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_FAMILY, str);
            }
            switch (this.f36649k) {
                case 0:
                    jSONObject.put("fontGenericFamily", "SANS_SERIF");
                    break;
                case 1:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SANS_SERIF");
                    break;
                case 2:
                    jSONObject.put("fontGenericFamily", "SERIF");
                    break;
                case 3:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SERIF");
                    break;
                case 4:
                    jSONObject.put("fontGenericFamily", "CASUAL");
                    break;
                case 5:
                    jSONObject.put("fontGenericFamily", "CURSIVE");
                    break;
                case 6:
                    jSONObject.put("fontGenericFamily", "SMALL_CAPITALS");
                    break;
            }
            int i16 = this.f36650l;
            if (i16 == 0) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "NORMAL");
            } else if (i16 == 1) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "BOLD");
            } else if (i16 == 2) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "ITALIC");
            } else if (i16 == 3) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "BOLD_ITALIC");
            }
            JSONObject jSONObject2 = this.f36652y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10008r)) {
            return false;
        }
        C10008r c10008r = (C10008r) obj;
        JSONObject jSONObject = this.f36652y;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = c10008r.f36652y;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || C23190d.m29489a(jSONObject, jSONObject2)) && this.f36640a == c10008r.f36640a && this.f36641b == c10008r.f36641b && this.f36642c == c10008r.f36642c && this.f36643d == c10008r.f36643d && this.f36644e == c10008r.f36644e && this.f36645f == c10008r.f36645f && this.f36646g == c10008r.f36646g && this.f36647h == c10008r.f36647h && C18731a.m24853d(this.f36648j, c10008r.f36648j) && this.f36649k == c10008r.f36649k && this.f36650l == c10008r.f36650l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f36640a), Integer.valueOf(this.f36641b), Integer.valueOf(this.f36642c), Integer.valueOf(this.f36643d), Integer.valueOf(this.f36644e), Integer.valueOf(this.f36645f), Integer.valueOf(this.f36646g), Integer.valueOf(this.f36647h), this.f36648j, Integer.valueOf(this.f36649k), Integer.valueOf(this.f36650l), String.valueOf(this.f36652y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36652y;
        this.f36651x = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        float f10 = this.f36640a;
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeFloat(f10);
        int i11 = this.f36641b;
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(i11);
        int i12 = this.f36642c;
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(i12);
        int i13 = this.f36643d;
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(i13);
        int i14 = this.f36644e;
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(i14);
        int i15 = this.f36645f;
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(i15);
        int i16 = this.f36646g;
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(i16);
        int i17 = this.f36647h;
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(i17);
        C17167h0.m21491s(parcel, 10, this.f36648j);
        int i18 = this.f36649k;
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(i18);
        int i19 = this.f36650l;
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(i19);
        C17167h0.m21491s(parcel, 13, this.f36651x);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C10008r(float f10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, String str, int i17, int i18, String str2) {
        this.f36640a = f10;
        this.f36641b = i10;
        this.f36642c = i11;
        this.f36643d = i12;
        this.f36644e = i13;
        this.f36645f = i14;
        this.f36646g = i15;
        this.f36647h = i16;
        this.f36648j = str;
        this.f36649k = i17;
        this.f36650l = i18;
        this.f36651x = str2;
        if (str2 == null) {
            this.f36652y = null;
            return;
        }
        try {
            this.f36652y = new JSONObject(this.f36651x);
        } catch (JSONException unused) {
            this.f36652y = null;
            this.f36651x = null;
        }
    }
}
