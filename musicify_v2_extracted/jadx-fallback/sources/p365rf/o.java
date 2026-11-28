package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends android.util.SparseArray<android.os.Parcelable> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p365rf.o> CREATOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.ClassLoaderCreator<p365rf.o> {
        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                r1 = this;
                rf.o r1 = new rf.o
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final p365rf.o createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                rf.o r0 = new rf.o
                r0.<init>(r1, r2)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object[] newArray(int r1) {
                r0 = this;
                rf.o[] r0 = new p365rf.o[r1]
                return r0
        }
    }

    static {
            rf.o$a r0 = new rf.o$a
            r0.<init>()
            p365rf.o.CREATOR = r0
            return
    }

    public o() {
            r0 = this;
            r0.<init>()
            return
    }

    public o(android.os.Parcel r5, java.lang.ClassLoader r6) {
            r4 = this;
            r4.<init>()
            int r0 = r5.readInt()
            int[] r1 = new int[r0]
            r5.readIntArray(r1)
            android.os.Parcelable[] r5 = r5.readParcelableArray(r6)
            r6 = 0
        L11:
            if (r6 >= r0) goto L1d
            r2 = r1[r6]
            r3 = r5[r6]
            r4.put(r2, r3)
            int r6 = r6 + 1
            goto L11
        L1d:
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            int r0 = r5.size()
            int[] r1 = new int[r0]
            android.os.Parcelable[] r2 = new android.os.Parcelable[r0]
            r3 = 0
        L9:
            if (r3 >= r0) goto L1c
            int r4 = r5.keyAt(r3)
            r1[r3] = r4
            java.lang.Object r4 = r5.valueAt(r3)
            android.os.Parcelable r4 = (android.os.Parcelable) r4
            r2[r3] = r4
            int r3 = r3 + 1
            goto L9
        L1c:
            r6.writeInt(r0)
            r6.writeIntArray(r1)
            r6.writeParcelableArray(r2, r7)
            return
    }
}
