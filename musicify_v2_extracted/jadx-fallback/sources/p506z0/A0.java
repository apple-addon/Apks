package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class A0 extends p506z0.q1 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p506z0.A0> CREATOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<p506z0.A0> {
        @Override // android.os.Parcelable.Creator
        public final p506z0.A0 createFromParcel(android.os.Parcel r1) {
                r0 = this;
                z0.A0 r0 = new z0.A0
                int r1 = r1.readInt()
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p506z0.A0[] newArray(int r1) {
                r0 = this;
                z0.A0[] r0 = new p506z0.A0[r1]
                return r0
        }
    }

    static {
            z0.A0$a r0 = new z0.A0$a
            r0.<init>()
            p506z0.A0.CREATOR = r0
            return
    }

    public A0(int r5) {
            r4 = this;
            r4.<init>()
            M0.g r0 = M0.n.j()
            z0.q1$a r1 = new z0.q1$a
            long r2 = r0.g()
            r1.<init>(r2, r5)
            boolean r0 = r0 instanceof M0.C1639a
            if (r0 != 0) goto L1d
            z0.q1$a r0 = new z0.q1$a
            r2 = 1
            long r2 = (long) r2
            r0.<init>(r2, r5)
            r1.f11956b = r0
        L1d:
            r4.f86174b = r1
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
            int r0 = r0.p()
            r1.writeInt(r0)
            return
    }
}
