package p984z0;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p253M0.AbstractC3574g;
import p253M0.C3568a;
import p253M0.C3581n;

/* JADX INFO: renamed from: z0.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C25506A0 extends C25615q1 implements Parcelable {
    public static final Parcelable.Creator<C25506A0> CREATOR = new a();

    /* JADX INFO: renamed from: z0.A0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C25506A0> {
        @Override // android.os.Parcelable.Creator
        public final C25506A0 createFromParcel(Parcel parcel) {
            return new C25506A0(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C25506A0[] newArray(int i10) {
            return new C25506A0[i10];
        }
    }

    public C25506A0(int i10) {
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        C25615q1.a aVar = new C25615q1.a(abstractC3574gM5537j.mo5487g(), i10);
        if (!(abstractC3574gM5537j instanceof C3568a)) {
            aVar.f12097b = new C25615q1.a(1, i10);
        }
        this.f88089b = aVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(mo31950p());
    }
}
