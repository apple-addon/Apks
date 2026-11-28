package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p206je.C5155b;
import p227ke.d;
import p227ke.k;
import p227ke.s;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Status extends a implements k, ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f52822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f52823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f52824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f52825h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Status f52826j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f52829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C5155b f52830d;

    static {
        new Status(-1, null, null, null);
        f52822e = new Status(0, null, null, null);
        f52823f = new Status(14, null, null, null);
        f52824g = new Status(8, null, null, null);
        f52825h = new Status(15, null, null, null);
        f52826j = new Status(16, null, null, null);
        new Status(17, null, null, null);
        new Status(18, null, null, null);
        CREATOR = new s();
    }

    public Status(int i10, String str, PendingIntent pendingIntent, C5155b c5155b) {
        this.f52827a = i10;
        this.f52828b = str;
        this.f52829c = pendingIntent;
        this.f52830d = c5155b;
    }

    public final boolean a0() {
        return this.f52827a <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f52827a == status.f52827a && C5537l.a(this.f52828b, status.f52828b) && C5537l.a(this.f52829c, status.f52829c) && C5537l.a(this.f52830d, status.f52830d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f52827a), this.f52828b, this.f52829c, this.f52830d});
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        String strA = this.f52828b;
        if (strA == null) {
            strA = d.a(this.f52827a);
        }
        aVar.a(strA, AMSException.ErrorStatusCode);
        aVar.a(this.f52829c, "resolution");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f52827a);
        C4609h0.s(parcel, 2, this.f52828b);
        C4609h0.r(parcel, 3, this.f52829c, i10);
        C4609h0.r(parcel, 4, this.f52830d, i10);
        C4609h0.y(parcel, iX);
    }

    @Override // p227ke.k
    public final Status d() {
        return this;
    }
}
