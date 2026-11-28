package p152h;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f58969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f58970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58972d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<j> {
        @Override // android.os.Parcelable.Creator
        public final j createFromParcel(Parcel inParcel) {
            l.g(inParcel, "inParcel");
            Parcelable parcelable = inParcel.readParcelable(IntentSender.class.getClassLoader());
            l.d(parcelable);
            return new j((IntentSender) parcelable, (Intent) inParcel.readParcelable(Intent.class.getClassLoader()), inParcel.readInt(), inParcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(IntentSender intentSender, Intent intent, int i10, int i11) {
        l.g(intentSender, "intentSender");
        this.f58969a = intentSender;
        this.f58970b = intent;
        this.f58971c = i10;
        this.f58972d = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        l.g(dest, "dest");
        dest.writeParcelable(this.f58969a, i10);
        dest.writeParcelable(this.f58970b, i10);
        dest.writeInt(this.f58971c);
        dest.writeInt(this.f58972d);
    }
}
