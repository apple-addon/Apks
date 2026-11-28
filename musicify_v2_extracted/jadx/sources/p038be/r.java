package p038be;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p304oe.a;
import p384se.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends a {
    public static final Parcelable.Creator<r> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f36080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36087h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f36088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36089k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f36090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public JSONObject f36091y;

    public r() {
        this(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
    }

    public static final int b0(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static final String d0(int i10) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Integer.valueOf(Color.alpha(i10)));
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fontScale", this.f36080a);
            int i10 = this.f36081b;
            if (i10 != 0) {
                jSONObject.put("foregroundColor", d0(i10));
            }
            int i11 = this.f36082c;
            if (i11 != 0) {
                jSONObject.put(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, d0(i11));
            }
            int i12 = this.f36083d;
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
            int i13 = this.f36084e;
            if (i13 != 0) {
                jSONObject.put("edgeColor", d0(i13));
            }
            int i14 = this.f36085f;
            if (i14 == 0) {
                jSONObject.put("windowType", "NONE");
            } else if (i14 == 1) {
                jSONObject.put("windowType", "NORMAL");
            } else if (i14 == 2) {
                jSONObject.put("windowType", "ROUNDED_CORNERS");
            }
            int i15 = this.f36086g;
            if (i15 != 0) {
                jSONObject.put("windowColor", d0(i15));
            }
            if (this.f36085f == 2) {
                jSONObject.put("windowRoundedCornerRadius", this.f36087h);
            }
            String str = this.f36088j;
            if (str != null) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_FAMILY, str);
            }
            switch (this.f36089k) {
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
            int i16 = this.l;
            if (i16 == 0) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "NORMAL");
            } else if (i16 == 1) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "BOLD");
            } else if (i16 == 2) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "ITALIC");
            } else if (i16 == 3) {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_STYLE, "BOLD_ITALIC");
            }
            JSONObject jSONObject2 = this.f36091y;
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
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        JSONObject jSONObject = this.f36091y;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = rVar.f36091y;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || d.a(jSONObject, jSONObject2)) && this.f36080a == rVar.f36080a && this.f36081b == rVar.f36081b && this.f36082c == rVar.f36082c && this.f36083d == rVar.f36083d && this.f36084e == rVar.f36084e && this.f36085f == rVar.f36085f && this.f36086g == rVar.f36086g && this.f36087h == rVar.f36087h && C4992a.d(this.f36088j, rVar.f36088j) && this.f36089k == rVar.f36089k && this.l == rVar.l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f36080a), Integer.valueOf(this.f36081b), Integer.valueOf(this.f36082c), Integer.valueOf(this.f36083d), Integer.valueOf(this.f36084e), Integer.valueOf(this.f36085f), Integer.valueOf(this.f36086g), Integer.valueOf(this.f36087h), this.f36088j, Integer.valueOf(this.f36089k), Integer.valueOf(this.l), String.valueOf(this.f36091y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36091y;
        this.f36090x = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        float f10 = this.f36080a;
        C4609h0.w(parcel, 2, 4);
        parcel.writeFloat(f10);
        int i11 = this.f36081b;
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(i11);
        int i12 = this.f36082c;
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(i12);
        int i13 = this.f36083d;
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(i13);
        int i14 = this.f36084e;
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(i14);
        int i15 = this.f36085f;
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(i15);
        int i16 = this.f36086g;
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(i16);
        int i17 = this.f36087h;
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(i17);
        C4609h0.s(parcel, 10, this.f36088j);
        int i18 = this.f36089k;
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(i18);
        int i19 = this.l;
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(i19);
        C4609h0.s(parcel, 13, this.f36090x);
        C4609h0.y(parcel, iX);
    }

    public r(float f10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, String str, int i17, int i18, String str2) {
        this.f36080a = f10;
        this.f36081b = i10;
        this.f36082c = i11;
        this.f36083d = i12;
        this.f36084e = i13;
        this.f36085f = i14;
        this.f36086g = i15;
        this.f36087h = i16;
        this.f36088j = str;
        this.f36089k = i17;
        this.l = i18;
        this.f36090x = str2;
        if (str2 == null) {
            this.f36091y = null;
            return;
        }
        try {
            this.f36091y = new JSONObject(this.f36090x);
        } catch (JSONException unused) {
            this.f36091y = null;
            this.f36090x = null;
        }
    }
}
