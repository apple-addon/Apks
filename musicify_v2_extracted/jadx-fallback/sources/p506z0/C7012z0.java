package p506z0;

/* JADX INFO: renamed from: z0.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C7012z0 extends p506z0.p1 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p506z0.C7012z0> CREATOR = null;

    /* JADX INFO: renamed from: z0.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<p506z0.C7012z0> {
        @Override // android.os.Parcelable.Creator
        public final p506z0.C7012z0 createFromParcel(android.os.Parcel r1) {
                r0 = this;
                z0.z0 r0 = new z0.z0
                float r1 = r1.readFloat()
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p506z0.C7012z0[] newArray(int r1) {
                r0 = this;
                z0.z0[] r0 = new p506z0.C7012z0[r1]
                return r0
        }
    }

    static {
            z0.z0$a r0 = new z0.z0$a
            r0.<init>()
            p506z0.C7012z0.CREATOR = r0
            return
    }

    public C7012z0(float r5) {
            r4 = this;
            r4.<init>()
            M0.g r0 = M0.n.j()
            z0.p1$a r1 = new z0.p1$a
            long r2 = r0.g()
            r1.<init>(r2, r5)
            boolean r0 = r0 instanceof M0.C1639a
            if (r0 != 0) goto L1d
            z0.p1$a r0 = new z0.p1$a
            r2 = 1
            long r2 = (long) r2
            r0.<init>(r2, r5)
            r1.f11956b = r0
        L1d:
            r4.f86119b = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            float r0 = r0.a()
            r1.writeFloat(r0)
            return
    }
}
