package p038be;

import G4.A;
import J3.B;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3115d extends a {
    public static final Parcelable.Creator<C3115d> CREATOR = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f35979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f35981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f35984h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f35985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f35986k;

    public C3115d() {
        this.f35979c = new ArrayList();
        this.f35986k = 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3115d)) {
            return false;
        }
        C3115d c3115d = (C3115d) obj;
        return C4992a.d(this.f35977a, c3115d.f35977a) && C4992a.d(this.f35978b, c3115d.f35978b) && C4992a.d(this.f35979c, c3115d.f35979c) && C4992a.d(this.f35980d, c3115d.f35980d) && C4992a.d(this.f35981e, c3115d.f35981e) && C4992a.d(this.f35982f, c3115d.f35982f) && C4992a.d(this.f35983g, c3115d.f35983g) && this.f35986k == c3115d.f35986k;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f35986k);
        return Arrays.hashCode(new Object[]{this.f35977a, this.f35978b, this.f35979c, this.f35980d, this.f35981e, this.f35982f, numValueOf});
    }

    public final String toString() {
        ArrayList arrayList = this.f35979c;
        int size = arrayList == null ? 0 : arrayList.size();
        String strValueOf = String.valueOf(this.f35981e);
        String str = this.f35977a;
        int length = String.valueOf(str).length();
        String str2 = this.f35978b;
        int length2 = String.valueOf(str2).length() + length + 23;
        int length3 = String.valueOf(size).length();
        String str3 = this.f35980d;
        int length4 = String.valueOf(str3).length() + length2 + 20 + length3 + 23 + 22;
        int length5 = strValueOf.length();
        String str4 = this.f35982f;
        int i10 = length4 + length5 + 11;
        int length6 = String.valueOf(str4).length();
        String str5 = this.f35983g;
        StringBuilder sb2 = new StringBuilder(i10 + length6 + 8 + String.valueOf(str5).length());
        A.c(sb2, "applicationId: ", str, ", name: ", str2);
        sb2.append(", namespaces.count: ");
        sb2.append(size);
        sb2.append(", senderAppIdentifier: ");
        sb2.append(str3);
        A.c(sb2, ", senderAppLaunchUrl: ", strValueOf, ", iconUrl: ", str4);
        return B.a(sb2, ", type: ", str5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f35977a);
        C4609h0.s(parcel, 3, this.f35978b);
        C4609h0.t(parcel, 5, Collections.unmodifiableList(this.f35979c));
        C4609h0.s(parcel, 6, this.f35980d);
        C4609h0.r(parcel, 7, this.f35981e, i10);
        C4609h0.s(parcel, 8, this.f35982f);
        C4609h0.s(parcel, 9, this.f35983g);
        C4609h0.j(parcel, 10, this.f35984h);
        C4609h0.j(parcel, 11, this.f35985j);
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(this.f35986k);
        C4609h0.y(parcel, iX);
    }

    public C3115d(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2, int i10) {
        this.f35977a = str;
        this.f35978b = str2;
        this.f35979c = arrayList;
        this.f35980d = str3;
        this.f35981e = uri;
        this.f35982f = str4;
        this.f35983g = str5;
        this.f35984h = bool;
        this.f35985j = bool2;
        this.f35986k = i10;
    }
}
