package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import je.C19512b;
import ke.C19923d;
import ke.C19938s;
import ke.InterfaceC19930k;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Status extends AbstractC21206a implements InterfaceC19930k, ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;

    /* JADX INFO: renamed from: e */
    public static final Status f54256e;

    /* JADX INFO: renamed from: f */
    public static final Status f54257f;

    /* JADX INFO: renamed from: g */
    public static final Status f54258g;

    /* JADX INFO: renamed from: h */
    public static final Status f54259h;

    /* JADX INFO: renamed from: j */
    public static final Status f54260j;

    /* JADX INFO: renamed from: a */
    public final int f54261a;

    /* JADX INFO: renamed from: b */
    public final String f54262b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f54263c;

    /* JADX INFO: renamed from: d */
    public final C19512b f54264d;

    static {
        new Status(-1, null, null, null);
        f54256e = new Status(0, null, null, null);
        f54257f = new Status(14, null, null, null);
        f54258g = new Status(8, null, null, null);
        f54259h = new Status(15, null, null, null);
        f54260j = new Status(16, null, null, null);
        new Status(17, null, null, null);
        new Status(18, null, null, null);
        CREATOR = new C19938s();
    }

    public Status(int i10, String str, PendingIntent pendingIntent, C19512b c19512b) {
        this.f54261a = i10;
        this.f54262b = str;
        this.f54263c = pendingIntent;
        this.f54264d = c19512b;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m20342a0() {
        return this.f54261a <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f54261a == status.f54261a && C20854l.m27418a(this.f54262b, status.f54262b) && C20854l.m27418a(this.f54263c, status.f54263c) && C20854l.m27418a(this.f54264d, status.f54264d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f54261a), this.f54262b, this.f54263c, this.f54264d});
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        String strM26400a = this.f54262b;
        if (strM26400a == null) {
            strM26400a = C19923d.m26400a(this.f54261a);
        }
        aVar.m27419a(strM26400a, AMSException.ErrorStatusCode);
        aVar.m27419a(this.f54263c, "resolution");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f54261a);
        C17167h0.m21491s(parcel, 2, this.f54262b);
        C17167h0.m21490r(parcel, 3, this.f54263c, i10);
        C17167h0.m21490r(parcel, 4, this.f54264d, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this;
    }
}
