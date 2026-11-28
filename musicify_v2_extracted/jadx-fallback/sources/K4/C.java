package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<K4.C> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.CharSequence f10513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10514h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.AbstractCollection f10515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f10516k;
    public final android.os.Bundle l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.media.session.PlaybackState f10517x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<K4.C> {
        @Override // android.os.Parcelable.Creator
        public final K4.C createFromParcel(android.os.Parcel r1) {
                r0 = this;
                K4.C r0 = new K4.C
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final K4.C[] newArray(int r1) {
                r0 = this;
                K4.C[] r0 = new K4.C[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<K4.C.b> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f10518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.CharSequence f10519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Bundle f10521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.media.session.PlaybackState.CustomAction f10522e;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<K4.C.b> {
            @Override // android.os.Parcelable.Creator
            public final K4.C.b createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    K4.C$b r0 = new K4.C$b
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final K4.C.b[] newArray(int r1) {
                    r0 = this;
                    K4.C$b[] r0 = new K4.C.b[r1]
                    return r0
            }
        }

        static {
                K4.C$b$a r0 = new K4.C$b$a
                r0.<init>()
                K4.C.b.CREATOR = r0
                return
        }

        public b(android.os.Parcel r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.readString()
                r0.getClass()
                r1.f10518a = r0
                android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
                java.lang.Object r0 = r0.createFromParcel(r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r0.getClass()
                r1.f10519b = r0
                int r0 = r2.readInt()
                r1.f10520c = r0
                java.lang.Class<K4.A> r0 = K4.A.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                android.os.Bundle r2 = r2.readBundle(r0)
                r1.f10521d = r2
                return
        }

        public b(java.lang.String r1, java.lang.CharSequence r2, int r3, android.os.Bundle r4) {
                r0 = this;
                r0.<init>()
                r0.f10518a = r1
                r0.f10519b = r2
                r0.f10520c = r3
                r0.f10521d = r4
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Action:mName='"
                r0.<init>(r1)
                java.lang.CharSequence r1 = r2.f10519b
                r0.append(r1)
                java.lang.String r1 = ", mIcon="
                r0.append(r1)
                int r1 = r2.f10520c
                r0.append(r1)
                java.lang.String r1 = ", mExtras="
                r0.append(r1)
                android.os.Bundle r2 = r2.f10521d
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                java.lang.String r0 = r1.f10518a
                r2.writeString(r0)
                java.lang.CharSequence r0 = r1.f10519b
                android.text.TextUtils.writeToParcel(r0, r2, r3)
                int r3 = r1.f10520c
                r2.writeInt(r3)
                android.os.Bundle r1 = r1.f10521d
                r2.writeBundle(r1)
                return
        }
    }

    static {
            K4.C$a r0 = new K4.C$a
            r0.<init>()
            K4.C.CREATOR = r0
            return
    }

    public C(int r1, long r2, long r4, float r6, long r7, int r9, java.lang.CharSequence r10, long r11, java.util.ArrayList r13, long r14, android.os.Bundle r16) {
            r0 = this;
            r0.<init>()
            r0.f10507a = r1
            r0.f10508b = r2
            r0.f10509c = r4
            r0.f10510d = r6
            r0.f10511e = r7
            r0.f10512f = r9
            r0.f10513g = r10
            r0.f10514h = r11
            if (r13 != 0) goto L1a
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            goto L1f
        L1a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r13)
        L1f:
            r0.f10515j = r1
            r1 = r14
            r0.f10516k = r1
            r1 = r16
            r0.l = r1
            return
    }

    public C(android.os.Parcel r3) {
            r2 = this;
            r2.<init>()
            int r0 = r3.readInt()
            r2.f10507a = r0
            long r0 = r3.readLong()
            r2.f10508b = r0
            float r0 = r3.readFloat()
            r2.f10510d = r0
            long r0 = r3.readLong()
            r2.f10514h = r0
            long r0 = r3.readLong()
            r2.f10509c = r0
            long r0 = r3.readLong()
            r2.f10511e = r0
            android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
            java.lang.Object r0 = r0.createFromParcel(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.f10513g = r0
            android.os.Parcelable$Creator<K4.C$b> r0 = K4.C.b.CREATOR
            java.util.ArrayList r0 = r3.createTypedArrayList(r0)
            if (r0 != 0) goto L3d
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
        L3d:
            r2.f10515j = r0
            long r0 = r3.readLong()
            r2.f10516k = r0
            java.lang.Class<K4.A> r0 = K4.A.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Bundle r0 = r3.readBundle(r0)
            r2.l = r0
            int r3 = r3.readInt()
            r2.f10512f = r3
            return
    }

    public static K4.C a(android.media.session.PlaybackState r26) {
            r0 = r26
            r1 = 0
            if (r0 == 0) goto L7a
            java.util.List r2 = r0.getCustomActions()
            if (r2 == 0) goto L46
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r2.size()
            r1.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L46
            java.lang.Object r3 = r2.next()
            android.media.session.PlaybackState$CustomAction r3 = (android.media.session.PlaybackState.CustomAction) r3
            if (r3 != 0) goto L27
            goto L18
        L27:
            android.os.Bundle r4 = r3.getExtras()
            android.os.Bundle r4 = C3.d0.n(r4)
            K4.C$b r5 = new K4.C$b
            java.lang.String r6 = r3.getAction()
            java.lang.CharSequence r7 = r3.getName()
            int r8 = r3.getIcon()
            r5.<init>(r6, r7, r8, r4)
            r5.f10522e = r3
            r1.add(r5)
            goto L18
        L46:
            r22 = r1
            android.os.Bundle r1 = r0.getExtras()
            android.os.Bundle r25 = C3.d0.n(r1)
            K4.C r9 = new K4.C
            int r10 = r0.getState()
            long r11 = r0.getPosition()
            long r13 = r0.getBufferedPosition()
            float r15 = r0.getPlaybackSpeed()
            long r16 = r0.getActions()
            java.lang.CharSequence r19 = r0.getErrorMessage()
            long r20 = r0.getLastPositionUpdateTime()
            long r23 = r0.getActiveQueueItemId()
            r18 = 0
            r9.<init>(r10, r11, r13, r15, r16, r18, r19, r20, r22, r23, r25)
            r9.f10517x = r0
            return r9
        L7a:
            return r1
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaybackState {state="
            r0.<init>(r1)
            int r1 = r3.f10507a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f10508b
            r0.append(r1)
            java.lang.String r1 = ", buffered position="
            r0.append(r1)
            long r1 = r3.f10509c
            r0.append(r1)
            java.lang.String r1 = ", speed="
            r0.append(r1)
            float r1 = r3.f10510d
            r0.append(r1)
            java.lang.String r1 = ", updated="
            r0.append(r1)
            long r1 = r3.f10514h
            r0.append(r1)
            java.lang.String r1 = ", actions="
            r0.append(r1)
            long r1 = r3.f10511e
            r0.append(r1)
            java.lang.String r1 = ", error code="
            r0.append(r1)
            int r1 = r3.f10512f
            r0.append(r1)
            java.lang.String r1 = ", error message="
            r0.append(r1)
            java.lang.CharSequence r1 = r3.f10513g
            r0.append(r1)
            java.lang.String r1 = ", custom actions="
            r0.append(r1)
            java.util.AbstractCollection r1 = r3.f10515j
            r0.append(r1)
            java.lang.String r1 = ", active item id="
            r0.append(r1)
            long r1 = r3.f10516k
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            int r0 = r2.f10507a
            r3.writeInt(r0)
            long r0 = r2.f10508b
            r3.writeLong(r0)
            float r0 = r2.f10510d
            r3.writeFloat(r0)
            long r0 = r2.f10514h
            r3.writeLong(r0)
            long r0 = r2.f10509c
            r3.writeLong(r0)
            long r0 = r2.f10511e
            r3.writeLong(r0)
            java.lang.CharSequence r0 = r2.f10513g
            android.text.TextUtils.writeToParcel(r0, r3, r4)
            java.util.AbstractCollection r4 = r2.f10515j
            r3.writeTypedList(r4)
            long r0 = r2.f10516k
            r3.writeLong(r0)
            android.os.Bundle r4 = r2.l
            r3.writeBundle(r4)
            int r2 = r2.f10512f
            r3.writeInt(r2)
            return
    }
}
