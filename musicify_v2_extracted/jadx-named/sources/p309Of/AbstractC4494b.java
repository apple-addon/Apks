package p309Of;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Of.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public abstract class AbstractC4494b implements Parcelable {
    public static final Parcelable.Creator<AbstractC4494b> CREATOR = new C4496d();

    /* JADX INFO: renamed from: a */
    public abstract PendingIntent mo6825a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo6826b();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(mo6825a(), 0);
        parcel.writeInt(mo6826b() ? 1 : 0);
    }
}
