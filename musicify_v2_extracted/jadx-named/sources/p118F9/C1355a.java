package p118F9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;
import p259M6.C3651d;

/* JADX INFO: renamed from: F9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1355a implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final boolean f4118a;

    /* JADX INFO: renamed from: b */
    public final int f4119b;

    /* JADX INFO: renamed from: c */
    public final int f4120c;

    /* JADX INFO: renamed from: d */
    public final long f4121d;

    /* JADX INFO: renamed from: e */
    public final boolean f4122e;

    /* JADX INFO: renamed from: f */
    public final List<C3651d> f4123f;

    /* JADX INFO: renamed from: g */
    public final boolean f4124g;

    /* JADX INFO: renamed from: h */
    public static final C1355a f4117h = new C1355a(new b());
    public static final Parcelable.Creator<C1355a> CREATOR = new a();

    /* JADX INFO: renamed from: F9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C1355a> {
        @Override // android.os.Parcelable.Creator
        public final C1355a createFromParcel(Parcel parcel) {
            return new C1355a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C1355a[] newArray(int i10) {
            return new C1355a[i10];
        }
    }

    /* JADX INFO: renamed from: F9.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f4125a = false;

        /* JADX INFO: renamed from: b */
        public int f4126b = 0;

        /* JADX INFO: renamed from: c */
        public int f4127c = 0;

        /* JADX INFO: renamed from: d */
        public long f4128d = 0;

        /* JADX INFO: renamed from: e */
        public boolean f4129e = false;

        /* JADX INFO: renamed from: f */
        public List<C3651d> f4130f = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: g */
        public boolean f4131g = false;
    }

    public C1355a(b bVar) {
        List list = Collections.EMPTY_LIST;
        this.f4118a = bVar.f4125a;
        this.f4119b = bVar.f4126b;
        this.f4120c = bVar.f4127c;
        this.f4121d = bVar.f4128d;
        this.f4122e = bVar.f4129e;
        this.f4123f = bVar.f4130f;
        this.f4124g = bVar.f4131g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.f4118a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f4119b);
        parcel.writeInt(this.f4120c);
        parcel.writeLong(this.f4121d);
        parcel.writeByte(this.f4122e ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f4123f);
        parcel.writeByte(this.f4124g ? (byte) 1 : (byte) 0);
    }

    public C1355a(Parcel parcel) {
        List<C3651d> list = Collections.EMPTY_LIST;
        this.f4123f = list;
        this.f4118a = parcel.readByte() != 0;
        this.f4119b = parcel.readInt();
        this.f4120c = parcel.readInt();
        this.f4121d = parcel.readLong();
        this.f4122e = parcel.readByte() != 0;
        parcel.readList(list, C3651d.class.getClassLoader());
        this.f4124g = parcel.readByte() != 0;
    }
}
