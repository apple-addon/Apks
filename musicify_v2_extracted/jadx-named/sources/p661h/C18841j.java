package p661h;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: h.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C18841j implements Parcelable {
    public static final Parcelable.Creator<C18841j> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final IntentSender f60529a;

    /* JADX INFO: renamed from: b */
    public final Intent f60530b;

    /* JADX INFO: renamed from: c */
    public final int f60531c;

    /* JADX INFO: renamed from: d */
    public final int f60532d;

    /* JADX INFO: renamed from: h.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C18841j> {
        @Override // android.os.Parcelable.Creator
        public final C18841j createFromParcel(Parcel inParcel) {
            C19981l.m26525g(inParcel, "inParcel");
            Parcelable parcelable = inParcel.readParcelable(IntentSender.class.getClassLoader());
            C19981l.m26522d(parcelable);
            return new C18841j((IntentSender) parcelable, (Intent) inParcel.readParcelable(Intent.class.getClassLoader()), inParcel.readInt(), inParcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C18841j[] newArray(int i10) {
            return new C18841j[i10];
        }
    }

    public C18841j(IntentSender intentSender, Intent intent, int i10, int i11) {
        C19981l.m26525g(intentSender, "intentSender");
        this.f60529a = intentSender;
        this.f60530b = intent;
        this.f60531c = i10;
        this.f60532d = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        C19981l.m26525g(dest, "dest");
        dest.writeParcelable(this.f60529a, i10);
        dest.writeParcelable(this.f60530b, i10);
        dest.writeInt(this.f60531c);
        dest.writeInt(this.f60532d);
    }
}
