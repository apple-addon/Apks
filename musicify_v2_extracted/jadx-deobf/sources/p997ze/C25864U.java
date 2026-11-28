package p997ze;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25864U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return EnumC25874c.m32247a(parcel.readString());
        } catch (EnumC25874c.a e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new EnumC25874c[i10];
    }
}
