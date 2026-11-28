package p997ze;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ze.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25862S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return C25897s.a.m32253a(parcel.readString());
        } catch (C25897s.b e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25897s.a[i10];
    }
}
