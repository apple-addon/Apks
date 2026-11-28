package p661h;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: h.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C18832a implements Parcelable {
    public static final Parcelable.Creator<C18832a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f60505a;

    /* JADX INFO: renamed from: b */
    public final Intent f60506b;

    /* JADX INFO: renamed from: h.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C18832a> {
        @Override // android.os.Parcelable.Creator
        public final C18832a createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new C18832a(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final C18832a[] newArray(int i10) {
            return new C18832a[i10];
        }
    }

    public C18832a(int i10, Intent intent) {
        this.f60505a = i10;
        this.f60506b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder("ActivityResult{resultCode=");
        int i10 = this.f60505a;
        if (i10 != -1) {
            strValueOf = i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb2.append(strValueOf);
        sb2.append(", data=");
        sb2.append(this.f60506b);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        C19981l.m26525g(dest, "dest");
        dest.writeInt(this.f60505a);
        Intent intent = this.f60506b;
        dest.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(dest, i10);
        }
    }
}
