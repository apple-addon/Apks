package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class I implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.I> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList<java.lang.String> f30930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList<java.lang.String> f30931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.fragment.app.C2854b[] f30932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f30934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.ArrayList<java.lang.String> f30935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList<androidx.fragment.app.C2855c> f30936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.ArrayList<androidx.fragment.app.G.n> f30937h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.fragment.app.I> {
        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.I createFromParcel(android.os.Parcel r2) {
                r1 = this;
                androidx.fragment.app.I r1 = new androidx.fragment.app.I
                r1.<init>()
                r0 = 0
                r1.f30934e = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f30935f = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f30936g = r0
                java.util.ArrayList r0 = r2.createStringArrayList()
                r1.f30930a = r0
                java.util.ArrayList r0 = r2.createStringArrayList()
                r1.f30931b = r0
                android.os.Parcelable$Creator<androidx.fragment.app.b> r0 = androidx.fragment.app.C2854b.CREATOR
                java.lang.Object[] r0 = r2.createTypedArray(r0)
                androidx.fragment.app.b[] r0 = (androidx.fragment.app.C2854b[]) r0
                r1.f30932c = r0
                int r0 = r2.readInt()
                r1.f30933d = r0
                java.lang.String r0 = r2.readString()
                r1.f30934e = r0
                java.util.ArrayList r0 = r2.createStringArrayList()
                r1.f30935f = r0
                android.os.Parcelable$Creator<androidx.fragment.app.c> r0 = androidx.fragment.app.C2855c.CREATOR
                java.util.ArrayList r0 = r2.createTypedArrayList(r0)
                r1.f30936g = r0
                android.os.Parcelable$Creator<androidx.fragment.app.G$n> r0 = androidx.fragment.app.G.n.CREATOR
                java.util.ArrayList r2 = r2.createTypedArrayList(r0)
                r1.f30937h = r2
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.I[] newArray(int r1) {
                r0 = this;
                androidx.fragment.app.I[] r0 = new androidx.fragment.app.I[r1]
                return r0
        }
    }

    static {
            androidx.fragment.app.I$a r0 = new androidx.fragment.app.I$a
            r0.<init>()
            androidx.fragment.app.I.CREATOR = r0
            return
    }

    public I() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f30934e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30935f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30936g = r0
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.util.ArrayList<java.lang.String> r0 = r1.f30930a
            r2.writeStringList(r0)
            java.util.ArrayList<java.lang.String> r0 = r1.f30931b
            r2.writeStringList(r0)
            androidx.fragment.app.b[] r0 = r1.f30932c
            r2.writeTypedArray(r0, r3)
            int r3 = r1.f30933d
            r2.writeInt(r3)
            java.lang.String r3 = r1.f30934e
            r2.writeString(r3)
            java.util.ArrayList<java.lang.String> r3 = r1.f30935f
            r2.writeStringList(r3)
            java.util.ArrayList<androidx.fragment.app.c> r3 = r1.f30936g
            r2.writeTypedList(r3)
            java.util.ArrayList<androidx.fragment.app.G$n> r1 = r1.f30937h
            r2.writeTypedList(r1)
            return
    }
}
