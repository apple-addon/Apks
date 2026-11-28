package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f30930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<String> f30931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2854b[] f30932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30934e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<String> f30935f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<C2855c> f30936g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<G.n> f30937h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<I> {
        @Override // android.os.Parcelable.Creator
        public final I createFromParcel(Parcel parcel) {
            I i10 = new I();
            i10.f30934e = null;
            i10.f30935f = new ArrayList<>();
            i10.f30936g = new ArrayList<>();
            i10.f30930a = parcel.createStringArrayList();
            i10.f30931b = parcel.createStringArrayList();
            i10.f30932c = (C2854b[]) parcel.createTypedArray(C2854b.CREATOR);
            i10.f30933d = parcel.readInt();
            i10.f30934e = parcel.readString();
            i10.f30935f = parcel.createStringArrayList();
            i10.f30936g = parcel.createTypedArrayList(C2855c.CREATOR);
            i10.f30937h = parcel.createTypedArrayList(G.n.CREATOR);
            return i10;
        }

        @Override // android.os.Parcelable.Creator
        public final I[] newArray(int i10) {
            return new I[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f30930a);
        parcel.writeStringList(this.f30931b);
        parcel.writeTypedArray(this.f30932c, i10);
        parcel.writeInt(this.f30933d);
        parcel.writeString(this.f30934e);
        parcel.writeStringList(this.f30935f);
        parcel.writeTypedList(this.f30936g);
        parcel.writeTypedList(this.f30937h);
    }
}
