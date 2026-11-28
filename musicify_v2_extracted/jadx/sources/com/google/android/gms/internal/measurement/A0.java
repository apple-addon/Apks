package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends p304oe.a {
    public static final Parcelable.Creator<A0> CREATOR = new D0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f53385c;

    public A0(int i10, String str, Intent intent) {
        this.f53383a = i10;
        this.f53384b = str;
        this.f53385c = intent;
    }

    public static A0 a0(Activity activity) {
        return new A0(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a10 = (A0) obj;
        return this.f53383a == a10.f53383a && Objects.equals(this.f53384b, a10.f53384b) && Objects.equals(this.f53385c, a10.f53385c);
    }

    public final int hashCode() {
        return this.f53383a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f53383a);
        C4609h0.s(parcel, 2, this.f53384b);
        C4609h0.r(parcel, 3, this.f53385c, i10);
        C4609h0.y(parcel, iX);
    }
}
