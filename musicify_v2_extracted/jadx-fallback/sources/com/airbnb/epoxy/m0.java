package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends F.C1112u<com.airbnb.epoxy.m0.b> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.airbnb.epoxy.m0> CREATOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<com.airbnb.epoxy.m0> {
        @Override // android.os.Parcelable.Creator
        public final com.airbnb.epoxy.m0 createFromParcel(android.os.Parcel r6) {
                r5 = this;
                int r5 = r6.readInt()
                com.airbnb.epoxy.m0 r0 = new com.airbnb.epoxy.m0
                r0.<init>(r5)
                r1 = 0
            La:
                if (r1 >= r5) goto L22
                long r2 = r6.readLong()
                java.lang.Class<com.airbnb.epoxy.m0$b> r4 = com.airbnb.epoxy.m0.b.class
                java.lang.ClassLoader r4 = r4.getClassLoader()
                android.os.Parcelable r4 = r6.readParcelable(r4)
                com.airbnb.epoxy.m0$b r4 = (com.airbnb.epoxy.m0.b) r4
                r0.i(r2, r4)
                int r1 = r1 + 1
                goto La
            L22:
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final com.airbnb.epoxy.m0[] newArray(int r1) {
                r0 = this;
                com.airbnb.epoxy.m0[] r0 = new com.airbnb.epoxy.m0[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.util.SparseArray<android.os.Parcelable> implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.airbnb.epoxy.m0.b> CREATOR = null;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.airbnb.epoxy.m0.b> {
            public static com.airbnb.epoxy.m0.b a(android.os.Parcel r5, java.lang.ClassLoader r6) {
                    int r0 = r5.readInt()
                    int[] r1 = new int[r0]
                    r5.readIntArray(r1)
                    android.os.Parcelable[] r5 = r5.readParcelableArray(r6)
                    com.airbnb.epoxy.m0$b r6 = new com.airbnb.epoxy.m0$b
                    r6.<init>(r0)
                    r2 = 0
                L13:
                    if (r2 >= r0) goto L1f
                    r3 = r1[r2]
                    r4 = r5[r2]
                    r6.put(r3, r4)
                    int r2 = r2 + 1
                    goto L13
                L1f:
                    return r6
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    r0 = 0
                    com.airbnb.epoxy.m0$b r0 = a(r1, r0)
                    return r0
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* bridge */ /* synthetic */ com.airbnb.epoxy.m0.b createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.airbnb.epoxy.m0$b r0 = a(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.airbnb.epoxy.m0$b[] r0 = new com.airbnb.epoxy.m0.b[r1]
                    return r0
            }
        }

        static {
                com.airbnb.epoxy.m0$b$a r0 = new com.airbnb.epoxy.m0$b$a
                r0.<init>()
                com.airbnb.epoxy.m0.b.CREATOR = r0
                return
        }

        public b() {
                r0 = this;
                r0.<init>()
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

    static {
            com.airbnb.epoxy.m0$a r0 = new com.airbnb.epoxy.m0$a
            r0.<init>()
            com.airbnb.epoxy.m0.CREATOR = r0
            return
    }

    public m0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void m(com.airbnb.epoxy.J r6) {
            r5 = this;
            r6.s()
            com.airbnb.epoxy.w r0 = r6.f37401u
            boolean r0 = r0.y()
            if (r0 != 0) goto Lc
            return
        Lc:
            long r0 = r6.f33219e
            java.lang.Object r0 = r5.b(r0)
            com.airbnb.epoxy.m0$b r0 = (com.airbnb.epoxy.m0.b) r0
            if (r0 != 0) goto L1b
            com.airbnb.epoxy.m0$b r0 = new com.airbnb.epoxy.m0$b
            r0.<init>()
        L1b:
            android.view.View r1 = r6.f33215a
            int r2 = r1.getId()
            int r3 = r1.getId()
            r4 = -1
            if (r3 != r4) goto L2e
            r3 = 2131364696(0x7f0a0b58, float:1.8349236E38)
            r1.setId(r3)
        L2e:
            r1.saveHierarchyState(r0)
            r1.setId(r2)
            long r1 = r6.f33219e
            r5.i(r1, r0)
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            int r6 = r4.k()
            r5.writeInt(r6)
            r0 = 0
            r1 = r0
        L9:
            if (r1 >= r6) goto L1e
            long r2 = r4.h(r1)
            r5.writeLong(r2)
            java.lang.Object r2 = r4.l(r1)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            r5.writeParcelable(r2, r0)
            int r1 = r1 + 1
            goto L9
        L1e:
            return
    }
}
