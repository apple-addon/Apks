package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C0<T> extends p506z0.s1<T> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p506z0.C0<java.lang.Object>> CREATOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.ClassLoaderCreator<p506z0.C0<java.lang.Object>> {
        public static p506z0.C0 a(android.os.Parcel r2, java.lang.ClassLoader r3) {
                if (r3 != 0) goto L8
                java.lang.Class<z0.C0$a> r3 = z0.C0.a.class
                java.lang.ClassLoader r3 = r3.getClassLoader()
            L8:
                java.lang.Object r3 = r2.readValue(r3)
                int r2 = r2.readInt()
                z0.C0 r0 = new z0.C0
                if (r2 == 0) goto L2e
                r1 = 1
                if (r2 == r1) goto L2b
                r1 = 2
                if (r2 != r1) goto L1d
                z0.a1 r2 = p506z0.C6955a1.f85997a
                goto L30
            L1d:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "Unsupported MutableState policy "
                java.lang.String r1 = " was restored"
                java.lang.String r2 = J3.C1358q.d(r2, r0, r1)
                r3.<init>(r2)
                throw r3
            L2b:
                z0.G1 r2 = p506z0.G1.f85886a
                goto L30
            L2e:
                z0.v0 r2 = p506z0.C7004v0.f86196a
            L30:
                r0.<init>(r3, r2)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(android.os.Parcel r1) {
                r0 = this;
                r0 = 0
                z0.C0 r0 = a(r1, r0)
                return r0
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ p506z0.C0<java.lang.Object> createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                z0.C0 r0 = a(r1, r2)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object[] newArray(int r1) {
                r0 = this;
                z0.C0[] r0 = new p506z0.C0[r1]
                return r0
        }
    }

    static {
            z0.C0$a r0 = new z0.C0$a
            r0.<init>()
            p506z0.C0.CREATOR = r0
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
            java.lang.Object r2 = r0.getValue()
            r1.writeValue(r2)
            z0.v0 r2 = p506z0.C7004v0.f86196a
            z0.t1<T> r0 = r0.f86179b
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L13
            r0 = 0
            goto L26
        L13:
            z0.G1 r2 = p506z0.G1.f85886a
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L1d
            r0 = 1
            goto L26
        L1d:
            z0.a1 r2 = p506z0.C6955a1.f85997a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L2a
            r0 = 2
        L26:
            r1.writeInt(r0)
            return
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only known types of MutableState's SnapshotMutationPolicy are supported"
            r0.<init>(r1)
            throw r0
    }
}
