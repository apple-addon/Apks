package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16931A0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16931A0> CREATOR = new C16952D0();

    /* JADX INFO: renamed from: a */
    public final int f54824a;

    /* JADX INFO: renamed from: b */
    public final String f54825b;

    /* JADX INFO: renamed from: c */
    public final Intent f54826c;

    public C16931A0(int i10, String str, Intent intent) {
        this.f54824a = i10;
        this.f54825b = str;
        this.f54826c = intent;
    }

    /* JADX INFO: renamed from: a0 */
    public static C16931A0 m20731a0(Activity activity) {
        return new C16931A0(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16931A0)) {
            return false;
        }
        C16931A0 c16931a0 = (C16931A0) obj;
        return this.f54824a == c16931a0.f54824a && Objects.equals(this.f54825b, c16931a0.f54825b) && Objects.equals(this.f54826c, c16931a0.f54826c);
    }

    public final int hashCode() {
        return this.f54824a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f54824a);
        C17167h0.m21491s(parcel, 2, this.f54825b);
        C17167h0.m21490r(parcel, 3, this.f54826c, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
