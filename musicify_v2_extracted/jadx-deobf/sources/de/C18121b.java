package de;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: de.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18121b extends AbstractC21206a {
    public static final Parcelable.Creator<C18121b> CREATOR = new C18109M();

    /* JADX INFO: renamed from: a */
    public final int f58282a;

    /* JADX INFO: renamed from: b */
    public final int f58283b;

    /* JADX INFO: renamed from: c */
    public final int f58284c;

    public C18121b(int i10, int i11, int i12) {
        this.f58282a = i10;
        this.f58283b = i11;
        this.f58284c = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f58282a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f58283b);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f58284c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
