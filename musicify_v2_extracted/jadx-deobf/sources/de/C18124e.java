package de;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: de.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18124e extends AbstractC21206a {
    public static final Parcelable.Creator<C18124e> CREATOR = new C18116U();

    /* JADX INFO: renamed from: a */
    public final String f58299a;

    /* JADX INFO: renamed from: b */
    public final int f58300b;

    /* JADX INFO: renamed from: c */
    public final String f58301c;

    public C18124e(String str, int i10, String str2) {
        this.f58299a = str;
        this.f58300b = i10;
        this.f58301c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f58299a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f58300b);
        C17167h0.m21491s(parcel, 4, this.f58301c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
