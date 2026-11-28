package G2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public abstract class a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<G2.a> CREATOR = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G2.a.C0052a f4541b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Parcelable f4542a;

    /* JADX INFO: renamed from: G2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0052a extends G2.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.os.Parcelable.ClassLoaderCreator<G2.a> {
        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(android.os.Parcel r1) {
                r0 = this;
                r0 = 0
                android.os.Parcelable r0 = r1.readParcelable(r0)
                if (r0 != 0) goto La
                G2.a$a r0 = G2.a.f4541b
                return r0
            La:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "superState must be null"
                r0.<init>(r1)
                throw r0
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final G2.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                android.os.Parcelable r0 = r1.readParcelable(r2)
                if (r0 != 0) goto L9
                G2.a$a r0 = G2.a.f4541b
                return r0
            L9:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "superState must be null"
                r0.<init>(r1)
                throw r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object[] newArray(int r1) {
                r0 = this;
                G2.a[] r0 = new G2.a[r1]
                return r0
        }
    }

    static {
            G2.a$a r0 = new G2.a$a
            r0.<init>()
            G2.a.f4541b = r0
            G2.a$b r0 = new G2.a$b
            r0.<init>()
            G2.a.CREATOR = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f4542a = r0
            return
    }

    public a(android.os.Parcel r1, java.lang.ClassLoader r2) {
            r0 = this;
            r0.<init>()
            android.os.Parcelable r1 = r1.readParcelable(r2)
            if (r1 == 0) goto La
            goto Lc
        La:
            G2.a$a r1 = G2.a.f4541b
        Lc:
            r0.f4542a = r1
            return
    }

    public a(android.os.Parcelable r2) {
            r1 = this;
            r1.<init>()
            if (r2 == 0) goto Le
            G2.a$a r0 = G2.a.f4541b
            if (r2 == r0) goto La
            goto Lb
        La:
            r2 = 0
        Lb:
            r1.f4542a = r2
            return
        Le:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "superState must not be null"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            android.os.Parcelable r0 = r0.f4542a
            r1.writeParcelable(r0, r2)
            return
    }
}
