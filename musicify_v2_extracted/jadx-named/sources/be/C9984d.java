package be;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p134G4.C1505A;
import p195J3.C2446B;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9984d extends AbstractC21206a {
    public static final Parcelable.Creator<C9984d> CREATOR = new C9987e0();

    /* JADX INFO: renamed from: a */
    public final String f36535a;

    /* JADX INFO: renamed from: b */
    public final String f36536b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f36537c;

    /* JADX INFO: renamed from: d */
    public final String f36538d;

    /* JADX INFO: renamed from: e */
    public final Uri f36539e;

    /* JADX INFO: renamed from: f */
    public final String f36540f;

    /* JADX INFO: renamed from: g */
    public final String f36541g;

    /* JADX INFO: renamed from: h */
    public final Boolean f36542h;

    /* JADX INFO: renamed from: j */
    public final Boolean f36543j;

    /* JADX INFO: renamed from: k */
    public final int f36544k;

    public C9984d() {
        this.f36537c = new ArrayList();
        this.f36544k = 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9984d)) {
            return false;
        }
        C9984d c9984d = (C9984d) obj;
        return C18731a.m24853d(this.f36535a, c9984d.f36535a) && C18731a.m24853d(this.f36536b, c9984d.f36536b) && C18731a.m24853d(this.f36537c, c9984d.f36537c) && C18731a.m24853d(this.f36538d, c9984d.f36538d) && C18731a.m24853d(this.f36539e, c9984d.f36539e) && C18731a.m24853d(this.f36540f, c9984d.f36540f) && C18731a.m24853d(this.f36541g, c9984d.f36541g) && this.f36544k == c9984d.f36544k;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f36544k);
        return Arrays.hashCode(new Object[]{this.f36535a, this.f36536b, this.f36537c, this.f36538d, this.f36539e, this.f36540f, numValueOf});
    }

    public final String toString() {
        ArrayList arrayList = this.f36537c;
        int size = arrayList == null ? 0 : arrayList.size();
        String strValueOf = String.valueOf(this.f36539e);
        String str = this.f36535a;
        int length = String.valueOf(str).length();
        String str2 = this.f36536b;
        int length2 = String.valueOf(str2).length() + length + 23;
        int length3 = String.valueOf(size).length();
        String str3 = this.f36538d;
        int length4 = String.valueOf(str3).length() + length2 + 20 + length3 + 23 + 22;
        int length5 = strValueOf.length();
        String str4 = this.f36540f;
        int i10 = length4 + length5 + 11;
        int length6 = String.valueOf(str4).length();
        String str5 = this.f36541g;
        StringBuilder sb2 = new StringBuilder(i10 + length6 + 8 + String.valueOf(str5).length());
        C1505A.m2596c(sb2, "applicationId: ", str, ", name: ", str2);
        sb2.append(", namespaces.count: ");
        sb2.append(size);
        sb2.append(", senderAppIdentifier: ");
        sb2.append(str3);
        C1505A.m2596c(sb2, ", senderAppLaunchUrl: ", strValueOf, ", iconUrl: ", str4);
        return C2446B.m3847a(sb2, ", type: ", str5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f36535a);
        C17167h0.m21491s(parcel, 3, this.f36536b);
        C17167h0.m21492t(parcel, 5, Collections.unmodifiableList(this.f36537c));
        C17167h0.m21491s(parcel, 6, this.f36538d);
        C17167h0.m21490r(parcel, 7, this.f36539e, i10);
        C17167h0.m21491s(parcel, 8, this.f36540f);
        C17167h0.m21491s(parcel, 9, this.f36541g);
        C17167h0.m21482j(parcel, 10, this.f36542h);
        C17167h0.m21482j(parcel, 11, this.f36543j);
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(this.f36544k);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C9984d(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2, int i10) {
        this.f36535a = str;
        this.f36536b = str2;
        this.f36537c = arrayList;
        this.f36538d = str3;
        this.f36539e = uri;
        this.f36540f = str4;
        this.f36541g = str5;
        this.f36542h = bool;
        this.f36543j = bool2;
        this.f36544k = i10;
    }
}
