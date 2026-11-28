package p082de;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: de.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4923b extends a {
    public static final Parcelable.Creator<C4923b> CREATOR = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56778c;

    public C4923b(int i10, int i11, int i12) {
        this.f56776a = i10;
        this.f56777b = i11;
        this.f56778c = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f56776a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f56777b);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f56778c);
        C4609h0.y(parcel, iX);
    }
}
