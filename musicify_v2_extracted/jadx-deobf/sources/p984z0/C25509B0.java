package p984z0;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p253M0.AbstractC3574g;
import p253M0.C3568a;
import p253M0.C3581n;

/* JADX INFO: renamed from: z0.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C25509B0 extends C25618r1 implements Parcelable {
    public static final Parcelable.Creator<C25509B0> CREATOR = new a();

    /* JADX INFO: renamed from: z0.B0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C25509B0> {
        @Override // android.os.Parcelable.Creator
        public final C25509B0 createFromParcel(Parcel parcel) {
            return new C25509B0(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final C25509B0[] newArray(int i10) {
            return new C25509B0[i10];
        }
    }

    public C25509B0(long j10) {
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        C25618r1.a aVar = new C25618r1.a(abstractC3574gM5537j.mo5487g(), j10);
        if (!(abstractC3574gM5537j instanceof C3568a)) {
            aVar.f12097b = new C25618r1.a(1, j10);
        }
        this.f88092b = aVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(mo31952m());
    }
}
