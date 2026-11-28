package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p946x5.C24912c;
import p946x5.InterfaceC24913d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C9514a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC24913d f34404a;

    /* JADX INFO: renamed from: androidx.versionedparcelable.ParcelImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9514a implements Parcelable.Creator<ParcelImpl> {
        @Override // android.os.Parcelable.Creator
        public final ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelImpl[] newArray(int i10) {
            return new ParcelImpl[i10];
        }
    }

    public ParcelImpl(InterfaceC24913d interfaceC24913d) {
        this.f34404a = interfaceC24913d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        new C24912c(parcel).m31102v(this.f34404a);
    }

    public ParcelImpl(Parcel parcel) {
        this.f34404a = new C24912c(parcel).m31093m();
    }
}
