package p412Te;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C17167h0;
import ke.InterfaceC19930k;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Te.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6448b extends AbstractC21206a implements InterfaceC19930k {
    public static final Parcelable.Creator<C6448b> CREATOR = new C6449c();

    /* JADX INFO: renamed from: a */
    public final int f21725a;

    /* JADX INFO: renamed from: b */
    public final int f21726b;

    /* JADX INFO: renamed from: c */
    public final Intent f21727c;

    public C6448b() {
        this(2, 0, null);
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this.f21726b == 0 ? Status.f54256e : Status.f54260j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f21725a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f21726b);
        C17167h0.m21490r(parcel, 3, this.f21727c, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C6448b(int i10, int i11, Intent intent) {
        this.f21725a = i10;
        this.f21726b = i11;
        this.f21727c = intent;
    }
}
