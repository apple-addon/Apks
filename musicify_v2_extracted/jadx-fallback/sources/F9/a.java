package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<F9.a> CREATOR = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F9.a f4102h = null;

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
    public final java.util.List<M6.d> f4108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4109g;

    /* JADX INFO: renamed from: F9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0047a implements android.os.Parcelable.Creator<F9.a> {
        @Override // android.os.Parcelable.Creator
        public final F9.a createFromParcel(android.os.Parcel r1) {
                r0 = this;
                F9.a r0 = new F9.a
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final F9.a[] newArray(int r1) {
                r0 = this;
                F9.a[] r0 = new F9.a[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f4113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.List<M6.d> f4115f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4116g;

        public b() {
                r3 = this;
                r3.<init>()
                r0 = 0
                r3.f4110a = r0
                r3.f4111b = r0
                r3.f4112c = r0
                r1 = 0
                r3.f4113d = r1
                r3.f4114e = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.f4115f = r1
                r3.f4116g = r0
                return
        }
    }

    static {
            F9.a r0 = new F9.a
            F9.a$b r1 = new F9.a$b
            r1.<init>()
            r0.<init>(r1)
            F9.a.f4102h = r0
            F9.a$a r0 = new F9.a$a
            r0.<init>()
            F9.a.CREATOR = r0
            return
    }

    public a(F9.a.b r3) {
            r2 = this;
            r2.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            boolean r0 = r3.f4110a
            r2.f4103a = r0
            int r0 = r3.f4111b
            r2.f4104b = r0
            int r0 = r3.f4112c
            r2.f4105c = r0
            long r0 = r3.f4113d
            r2.f4106d = r0
            boolean r0 = r3.f4114e
            r2.f4107e = r0
            java.util.List<M6.d> r0 = r3.f4115f
            r2.f4108f = r0
            boolean r3 = r3.f4116g
            r2.f4109g = r3
            return
    }

    public a(android.os.Parcel r7) {
            r6 = this;
            r6.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r6.f4108f = r0
            byte r1 = r7.readByte()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L11
            r1 = r3
            goto L12
        L11:
            r1 = r2
        L12:
            r6.f4103a = r1
            int r1 = r7.readInt()
            r6.f4104b = r1
            int r1 = r7.readInt()
            r6.f4105c = r1
            long r4 = r7.readLong()
            r6.f4106d = r4
            byte r1 = r7.readByte()
            if (r1 == 0) goto L2e
            r1 = r3
            goto L2f
        L2e:
            r1 = r2
        L2f:
            r6.f4107e = r1
            java.lang.Class<M6.d> r1 = M6.d.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r7.readList(r0, r1)
            byte r7 = r7.readByte()
            if (r7 == 0) goto L41
            r2 = r3
        L41:
            r6.f4109g = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            boolean r4 = r2.f4103a
            byte r4 = (byte) r4
            r3.writeByte(r4)
            int r4 = r2.f4104b
            r3.writeInt(r4)
            int r4 = r2.f4105c
            r3.writeInt(r4)
            long r0 = r2.f4106d
            r3.writeLong(r0)
            boolean r4 = r2.f4107e
            byte r4 = (byte) r4
            r3.writeByte(r4)
            java.util.List<M6.d> r4 = r2.f4108f
            r3.writeList(r4)
            boolean r2 = r2.f4109g
            byte r2 = (byte) r2
            r3.writeByte(r2)
            return
    }
}
