package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class z implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<K4.z> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F.C1093a<java.lang.String, java.lang.Integer> f10682d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String[] f10683e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f10684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.media.MediaMetadata f10685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f10686c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<K4.z> {
        @Override // android.os.Parcelable.Creator
        public final K4.z createFromParcel(android.os.Parcel r1) {
                r0 = this;
                K4.z r0 = new K4.z
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final K4.z[] newArray(int r1) {
                r0 = this;
                K4.z[] r0 = new K4.z[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f10687a;

        public b() {
                r1 = this;
                r1.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                r1.f10687a = r0
                return
        }

        public final void a(java.lang.String r3, android.graphics.Bitmap r4) {
                r2 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                java.lang.Object r0 = r0.get(r3)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L20
                int r0 = r0.intValue()
                r1 = 2
                if (r0 != r1) goto L12
                goto L20
            L12:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "The "
                java.lang.String r0 = " key cannot be used to put a Bitmap"
                java.lang.String r3 = F9.j.c(r4, r3, r0)
                r2.<init>(r3)
                throw r2
            L20:
                android.os.Bundle r2 = r2.f10687a
                r2.putParcelable(r3, r4)
                return
        }

        public final void b(java.lang.String r2, long r3) {
                r1 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                java.lang.Object r0 = r0.get(r2)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L1f
                int r0 = r0.intValue()
                if (r0 != 0) goto L11
                goto L1f
            L11:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "The "
                java.lang.String r4 = " key cannot be used to put a long"
                java.lang.String r2 = F9.j.c(r3, r2, r4)
                r1.<init>(r2)
                throw r1
            L1f:
                android.os.Bundle r1 = r1.f10687a
                r1.putLong(r2, r3)
                return
        }

        public final void c(java.lang.String r7, K4.D r8) {
                r6 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                java.lang.Object r0 = r0.get(r7)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L20
                int r0 = r0.intValue()
                r1 = 3
                if (r0 != r1) goto L12
                goto L20
            L12:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r8 = "The "
                java.lang.String r0 = " key cannot be used to put a Rating"
                java.lang.String r7 = F9.j.c(r8, r7, r0)
                r6.<init>(r7)
                throw r6
            L20:
                android.os.Parcelable r0 = r8.f10525c
                if (r0 != 0) goto L79
                boolean r0 = r8.c()
                int r1 = r8.f10523a
                if (r0 == 0) goto L73
                r0 = 1
                r2 = 1065353216(0x3f800000, float:1.0)
                r3 = 0
                float r4 = r8.f10524b
                switch(r1) {
                    case 1: goto L64;
                    case 2: goto L54;
                    case 3: goto L49;
                    case 4: goto L49;
                    case 5: goto L49;
                    case 6: goto L37;
                    default: goto L35;
                }
            L35:
                r8 = 0
                goto L7b
            L37:
                r0 = 6
                if (r1 != r0) goto L40
                boolean r0 = r8.c()
                if (r0 != 0) goto L42
            L40:
                r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            L42:
                android.media.Rating r0 = android.media.Rating.newPercentageRating(r4)
                r8.f10525c = r0
                goto L79
            L49:
                float r0 = r8.b()
                android.media.Rating r0 = android.media.Rating.newStarRating(r1, r0)
                r8.f10525c = r0
                goto L79
            L54:
                r5 = 2
                if (r1 == r5) goto L59
            L57:
                r0 = r3
                goto L5d
            L59:
                int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r1 != 0) goto L57
            L5d:
                android.media.Rating r0 = android.media.Rating.newThumbRating(r0)
                r8.f10525c = r0
                goto L79
            L64:
                if (r1 == r0) goto L68
            L66:
                r0 = r3
                goto L6c
            L68:
                int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r1 != 0) goto L66
            L6c:
                android.media.Rating r0 = android.media.Rating.newHeartRating(r0)
                r8.f10525c = r0
                goto L79
            L73:
                android.media.Rating r0 = android.media.Rating.newUnratedRating(r1)
                r8.f10525c = r0
            L79:
                android.os.Parcelable r8 = r8.f10525c
            L7b:
                android.os.Bundle r6 = r6.f10687a
                r6.putParcelable(r7, r8)
                return
        }

        public final void d(java.lang.String r3, java.lang.String r4) {
                r2 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                java.lang.Object r0 = r0.get(r3)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L20
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L12
                goto L20
            L12:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "The "
                java.lang.String r0 = " key cannot be used to put a String"
                java.lang.String r3 = F9.j.c(r4, r3, r0)
                r2.<init>(r3)
                throw r2
            L20:
                android.os.Bundle r2 = r2.f10687a
                r2.putCharSequence(r3, r4)
                return
        }

        public final void e(java.lang.CharSequence r3, java.lang.String r4) {
                r2 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                java.lang.Object r0 = r0.get(r4)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L20
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L12
                goto L20
            L12:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "The "
                java.lang.String r0 = " key cannot be used to put a CharSequence"
                java.lang.String r3 = F9.j.c(r3, r4, r0)
                r2.<init>(r3)
                throw r2
            L20:
                android.os.Bundle r2 = r2.f10687a
                r2.putCharSequence(r4, r3)
                return
        }
    }

    static {
            F.a r0 = new F.a
            r0.<init>()
            K4.z.f10682d = r0
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "android.media.metadata.TITLE"
            r0.put(r2, r1)
            java.lang.String r2 = "android.media.metadata.ARTIST"
            r0.put(r2, r1)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "android.media.metadata.DURATION"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.ALBUM"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.AUTHOR"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.WRITER"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.COMPOSER"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.COMPILATION"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.DATE"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.YEAR"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.GENRE"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.TRACK_NUMBER"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.NUM_TRACKS"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.DISC_NUMBER"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.ALBUM_ARTIST"
            r0.put(r3, r1)
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "android.media.metadata.ART"
            r0.put(r4, r3)
            java.lang.String r4 = "android.media.metadata.ART_URI"
            r0.put(r4, r1)
            java.lang.String r4 = "android.media.metadata.ALBUM_ART"
            r0.put(r4, r3)
            java.lang.String r4 = "android.media.metadata.ALBUM_ART_URI"
            r0.put(r4, r1)
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "android.media.metadata.USER_RATING"
            r0.put(r5, r4)
            java.lang.String r5 = "android.media.metadata.RATING"
            r0.put(r5, r4)
            java.lang.String r4 = "android.media.metadata.DISPLAY_TITLE"
            r0.put(r4, r1)
            java.lang.String r4 = "android.media.metadata.DISPLAY_SUBTITLE"
            r0.put(r4, r1)
            java.lang.String r4 = "android.media.metadata.DISPLAY_DESCRIPTION"
            r0.put(r4, r1)
            java.lang.String r4 = "android.media.metadata.DISPLAY_ICON"
            r0.put(r4, r3)
            java.lang.String r3 = "android.media.metadata.DISPLAY_ICON_URI"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.MEDIA_ID"
            r0.put(r3, r1)
            java.lang.String r3 = "android.media.metadata.BT_FOLDER_TYPE"
            r0.put(r3, r2)
            java.lang.String r3 = "android.media.metadata.MEDIA_URI"
            r0.put(r3, r1)
            java.lang.String r1 = "android.media.metadata.ADVERTISEMENT"
            r0.put(r1, r2)
            java.lang.String r1 = "android.media.metadata.DOWNLOAD_STATUS"
            r0.put(r1, r2)
            java.lang.String r10 = "android.media.metadata.DISPLAY_SUBTITLE"
            java.lang.String r11 = "android.media.metadata.DISPLAY_DESCRIPTION"
            java.lang.String r3 = "android.media.metadata.TITLE"
            java.lang.String r4 = "android.media.metadata.ARTIST"
            java.lang.String r5 = "android.media.metadata.ALBUM"
            java.lang.String r6 = "android.media.metadata.ALBUM_ARTIST"
            java.lang.String r7 = "android.media.metadata.WRITER"
            java.lang.String r8 = "android.media.metadata.AUTHOR"
            java.lang.String r9 = "android.media.metadata.COMPOSER"
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11}
            K4.z.f10683e = r0
            K4.z$a r0 = new K4.z$a
            r0.<init>()
            K4.z.CREATOR = r0
            return
    }

    public z(android.os.Bundle r2) {
            r1 = this;
            r1.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r2)
            r1.f10684a = r0
            java.lang.Class<K4.A> r1 = K4.A.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r1.getClass()
            r0.setClassLoader(r1)
            return
    }

    public z(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.Class<K4.A> r0 = K4.A.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Bundle r2 = r2.readBundle(r0)
            r2.getClass()
            r1.f10684a = r2
            return
    }

    public final long a(java.lang.String r3) {
            r2 = this;
            android.os.Bundle r2 = r2.f10684a
            r0 = 0
            long r2 = r2.getLong(r3, r0)
            return r2
    }

    public final android.graphics.Bitmap b() {
            r5 = this;
            java.lang.String r0 = "android.media.metadata.ART"
            java.lang.String r1 = "android.media.metadata.DISPLAY_ICON"
            java.lang.String r2 = "android.media.metadata.ALBUM_ART"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            r1 = 0
        Lb:
            r2 = 3
            if (r1 >= r2) goto L29
            r2 = r0[r1]
            android.os.Bundle r3 = r5.f10684a
            boolean r4 = r3.containsKey(r2)
            if (r4 == 0) goto L26
            android.os.Parcelable r5 = r3.getParcelable(r2)     // Catch: java.lang.Exception -> L1f
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5     // Catch: java.lang.Exception -> L1f
            return r5
        L1f:
            r5 = move-exception
            java.lang.String r0 = "Failed to retrieve a key as Bitmap."
            C3.C1005x.h(r0, r5)
            goto L29
        L26:
            int r1 = r1 + 1
            goto Lb
        L29:
            r5 = 0
            return r5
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
            android.os.Bundle r0 = r0.f10684a
            r1.writeBundle(r0)
            return
    }
}
