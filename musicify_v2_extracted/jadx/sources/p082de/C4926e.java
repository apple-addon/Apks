package p082de;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: de.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4926e extends a {
    public static final Parcelable.Creator<C4926e> CREATOR = new U();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56794c;

    public C4926e(String str, int i10, String str2) {
        this.f56792a = str;
        this.f56793b = i10;
        this.f56794c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f56792a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f56793b);
        C4609h0.s(parcel, 4, this.f56794c);
        C4609h0.y(parcel, iX);
    }
}
