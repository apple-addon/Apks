package F9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<M6.d> f4108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f4102h = new a(new b());
    public static final Parcelable.Creator<a> CREATOR = new C0047a();

    /* JADX INFO: renamed from: F9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0047a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4110a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4111b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4112c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f4113d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4114e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<M6.d> f4115f = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4116g = false;
    }

    public a(b bVar) {
        List list = Collections.EMPTY_LIST;
        this.f4103a = bVar.f4110a;
        this.f4104b = bVar.f4111b;
        this.f4105c = bVar.f4112c;
        this.f4106d = bVar.f4113d;
        this.f4107e = bVar.f4114e;
        this.f4108f = bVar.f4115f;
        this.f4109g = bVar.f4116g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.f4103a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f4104b);
        parcel.writeInt(this.f4105c);
        parcel.writeLong(this.f4106d);
        parcel.writeByte(this.f4107e ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f4108f);
        parcel.writeByte(this.f4109g ? (byte) 1 : (byte) 0);
    }

    public a(Parcel parcel) {
        List<M6.d> list = Collections.EMPTY_LIST;
        this.f4108f = list;
        this.f4103a = parcel.readByte() != 0;
        this.f4104b = parcel.readInt();
        this.f4105c = parcel.readInt();
        this.f4106d = parcel.readLong();
        this.f4107e = parcel.readByte() != 0;
        parcel.readList(list, M6.d.class.getClassLoader());
        this.f4109g = parcel.readByte() != 0;
    }
}
