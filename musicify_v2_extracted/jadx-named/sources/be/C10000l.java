package be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import ne.C20854l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p675he.C18957a;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10000l extends AbstractC21206a {
    public static final Parcelable.Creator<C10000l> CREATOR = new C9976Y();

    /* JADX INFO: renamed from: a */
    public int f36583a;

    /* JADX INFO: renamed from: b */
    public String f36584b;

    /* JADX INFO: renamed from: c */
    public ArrayList f36585c;

    /* JADX INFO: renamed from: d */
    public ArrayList f36586d;

    /* JADX INFO: renamed from: e */
    public double f36587e;

    public C10000l() {
        throw null;
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14244a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i10 = this.f36583a;
            if (i10 == 0) {
                jSONObject.put("containerType", "GENERIC_CONTAINER");
            } else if (i10 == 1) {
                jSONObject.put("containerType", "AUDIOBOOK_CONTAINER");
            }
            if (!TextUtils.isEmpty(this.f36584b)) {
                jSONObject.put("title", this.f36584b);
            }
            ArrayList arrayList = this.f36585c;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f36585c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C9998k) it.next()).m14238d0());
                }
                jSONObject.put("sections", jSONArray);
            }
            ArrayList arrayList2 = this.f36586d;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                jSONObject.put("containerImages", C18957a.m25148b(this.f36586d));
            }
            jSONObject.put("containerDuration", this.f36587e);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10000l)) {
            return false;
        }
        C10000l c10000l = (C10000l) obj;
        return this.f36583a == c10000l.f36583a && TextUtils.equals(this.f36584b, c10000l.f36584b) && C20854l.m27418a(this.f36585c, c10000l.f36585c) && C20854l.m27418a(this.f36586d, c10000l.f36586d) && this.f36587e == c10000l.f36587e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f36583a), this.f36584b, this.f36585c, this.f36586d, Double.valueOf(this.f36587e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        int i11 = this.f36583a;
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(i11);
        C17167h0.m21491s(parcel, 3, this.f36584b);
        ArrayList arrayList = this.f36585c;
        C17167h0.m21494v(parcel, 4, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f36586d;
        C17167h0.m21494v(parcel, 5, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        double d10 = this.f36587e;
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeDouble(d10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
