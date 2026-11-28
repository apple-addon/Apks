package Ef;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends G2.a {
    public static final android.os.Parcelable.Creator<Ef.a> CREATOR = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.b0<java.lang.String, android.os.Bundle> f3387c;

    /* JADX INFO: renamed from: Ef.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0041a implements android.os.Parcelable.ClassLoaderCreator<Ef.a> {
        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                r1 = this;
                Ef.a r1 = new Ef.a
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final Ef.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                Ef.a r0 = new Ef.a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object[] newArray(int r1) {
                r0 = this;
                Ef.a[] r0 = new Ef.a[r1]
                return r0
        }
    }

    static {
            Ef.a$a r0 = new Ef.a$a
            r0.<init>()
            Ef.a.CREATOR = r0
            return
    }

    public a(android.os.Parcel r6, java.lang.ClassLoader r7) {
            r5 = this;
            r5.<init>(r6, r7)
            int r7 = r6.readInt()
            java.lang.String[] r0 = new java.lang.String[r7]
            r6.readStringArray(r0)
            android.os.Bundle[] r1 = new android.os.Bundle[r7]
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            r6.readTypedArray(r1, r2)
            F.b0 r6 = new F.b0
            r6.<init>(r7)
            r5.f3387c = r6
            r6 = 0
        L1b:
            if (r6 >= r7) goto L29
            F.b0<java.lang.String, android.os.Bundle> r2 = r5.f3387c
            r3 = r0[r6]
            r4 = r1[r6]
            r2.put(r3, r4)
            int r6 = r6 + 1
            goto L1b
        L29:
            return
    }

    public a(android.os.Parcelable r1) {
            r0 = this;
            r0.<init>(r1)
            F.b0 r1 = new F.b0
            r1.<init>()
            r0.f3387c = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExtendableSavedState{"
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " states="
            r0.append(r1)
            F.b0<java.lang.String, android.os.Bundle> r2 = r2.f3387c
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // G2.a, android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            super.writeToParcel(r6, r7)
            F.b0<java.lang.String, android.os.Bundle> r5 = r5.f3387c
            int r7 = r5.f3590c
            r6.writeInt(r7)
            java.lang.String[] r0 = new java.lang.String[r7]
            android.os.Bundle[] r1 = new android.os.Bundle[r7]
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r7) goto L25
            java.lang.Object r4 = r5.h(r3)
            java.lang.String r4 = (java.lang.String) r4
            r0[r3] = r4
            java.lang.Object r4 = r5.l(r3)
            android.os.Bundle r4 = (android.os.Bundle) r4
            r1[r3] = r4
            int r3 = r3 + 1
            goto L10
        L25:
            r6.writeStringArray(r0)
            r6.writeTypedArray(r1, r2)
            return
    }
}
