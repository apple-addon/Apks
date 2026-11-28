package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C8991I implements Parcelable {
    public static final Parcelable.Creator<C8991I> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public ArrayList<String> f31389a;

    /* JADX INFO: renamed from: b */
    public ArrayList<String> f31390b;

    /* JADX INFO: renamed from: c */
    public C9010b[] f31391c;

    /* JADX INFO: renamed from: d */
    public int f31392d;

    /* JADX INFO: renamed from: e */
    public String f31393e = null;

    /* JADX INFO: renamed from: f */
    public ArrayList<String> f31394f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<C9012c> f31395g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public ArrayList<AbstractC8989G.n> f31396h;

    /* JADX INFO: renamed from: androidx.fragment.app.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C8991I> {
        @Override // android.os.Parcelable.Creator
        public final C8991I createFromParcel(Parcel parcel) {
            C8991I c8991i = new C8991I();
            c8991i.f31393e = null;
            c8991i.f31394f = new ArrayList<>();
            c8991i.f31395g = new ArrayList<>();
            c8991i.f31389a = parcel.createStringArrayList();
            c8991i.f31390b = parcel.createStringArrayList();
            c8991i.f31391c = (C9010b[]) parcel.createTypedArray(C9010b.CREATOR);
            c8991i.f31392d = parcel.readInt();
            c8991i.f31393e = parcel.readString();
            c8991i.f31394f = parcel.createStringArrayList();
            c8991i.f31395g = parcel.createTypedArrayList(C9012c.CREATOR);
            c8991i.f31396h = parcel.createTypedArrayList(AbstractC8989G.n.CREATOR);
            return c8991i;
        }

        @Override // android.os.Parcelable.Creator
        public final C8991I[] newArray(int i10) {
            return new C8991I[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f31389a);
        parcel.writeStringList(this.f31390b);
        parcel.writeTypedArray(this.f31391c, i10);
        parcel.writeInt(this.f31392d);
        parcel.writeString(this.f31393e);
        parcel.writeStringList(this.f31394f);
        parcel.writeTypedList(this.f31395g);
        parcel.writeTypedList(this.f31396h);
    }
}
