package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class MediaMetadataCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaMetadataCompat> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F.C1093a<java.lang.String, java.lang.Integer> f29195d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String[] f29196e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String[] f29197f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String[] f29198g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f29199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.media.MediaMetadata f29200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.support.v4.media.MediaDescriptionCompat f29201c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.MediaMetadataCompat> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaMetadataCompat createFromParcel(android.os.Parcel r1) {
                r0 = this;
                android.support.v4.media.MediaMetadataCompat r0 = new android.support.v4.media.MediaMetadataCompat
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaMetadataCompat[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.MediaMetadataCompat[] r0 = new android.support.v4.media.MediaMetadataCompat[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f29202a;

        public b() {
                r1 = this;
                r1.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                r1.f29202a = r0
                return
        }

        public b(android.support.v4.media.MediaMetadataCompat r2) {
                r1 = this;
                r1.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                android.os.Bundle r2 = r2.f29199a
                r0.<init>(r2)
                r1.f29202a = r0
                android.support.v4.media.session.MediaSessionCompat.a(r0)
                return
        }

        public final void a(java.lang.String r3, java.lang.String r4) {
                r2 = this;
                F.a<java.lang.String, java.lang.Integer> r0 = android.support.v4.media.MediaMetadataCompat.f29195d
                boolean r1 = r0.containsKey(r3)
                if (r1 == 0) goto L24
                java.lang.Object r0 = r0.get(r3)
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L16
                goto L24
            L16:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "The "
                java.lang.String r0 = " key cannot be used to put a String"
                java.lang.String r3 = F9.j.c(r4, r3, r0)
                r2.<init>(r3)
                throw r2
            L24:
                android.os.Bundle r2 = r2.f29202a
                r2.putCharSequence(r3, r4)
                return
        }
    }

    static {
            F.a r0 = new F.a
            r0.<init>()
            android.support.v4.media.MediaMetadataCompat.f29195d = r0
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
            java.lang.String r5 = "android.media.metadata.ART_URI"
            r0.put(r5, r1)
            java.lang.String r6 = "android.media.metadata.ALBUM_ART"
            r0.put(r6, r3)
            java.lang.String r7 = "android.media.metadata.ALBUM_ART_URI"
            r0.put(r7, r1)
            r8 = 3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r9 = "android.media.metadata.USER_RATING"
            r0.put(r9, r8)
            java.lang.String r9 = "android.media.metadata.RATING"
            r0.put(r9, r8)
            java.lang.String r8 = "android.media.metadata.DISPLAY_TITLE"
            r0.put(r8, r1)
            java.lang.String r8 = "android.media.metadata.DISPLAY_SUBTITLE"
            r0.put(r8, r1)
            java.lang.String r8 = "android.media.metadata.DISPLAY_DESCRIPTION"
            r0.put(r8, r1)
            java.lang.String r8 = "android.media.metadata.DISPLAY_ICON"
            r0.put(r8, r3)
            java.lang.String r3 = "android.media.metadata.DISPLAY_ICON_URI"
            r0.put(r3, r1)
            java.lang.String r9 = "android.media.metadata.MEDIA_ID"
            r0.put(r9, r1)
            java.lang.String r9 = "android.media.metadata.BT_FOLDER_TYPE"
            r0.put(r9, r2)
            java.lang.String r9 = "android.media.metadata.MEDIA_URI"
            r0.put(r9, r1)
            java.lang.String r1 = "android.media.metadata.ADVERTISEMENT"
            r0.put(r1, r2)
            java.lang.String r1 = "android.media.metadata.DOWNLOAD_STATUS"
            r0.put(r1, r2)
            java.lang.String r14 = "android.media.metadata.AUTHOR"
            java.lang.String r15 = "android.media.metadata.COMPOSER"
            java.lang.String r9 = "android.media.metadata.TITLE"
            java.lang.String r10 = "android.media.metadata.ARTIST"
            java.lang.String r11 = "android.media.metadata.ALBUM"
            java.lang.String r12 = "android.media.metadata.ALBUM_ARTIST"
            java.lang.String r13 = "android.media.metadata.WRITER"
            java.lang.String[] r0 = new java.lang.String[]{r9, r10, r11, r12, r13, r14, r15}
            android.support.v4.media.MediaMetadataCompat.f29196e = r0
            java.lang.String[] r0 = new java.lang.String[]{r8, r4, r6}
            android.support.v4.media.MediaMetadataCompat.f29197f = r0
            java.lang.String[] r0 = new java.lang.String[]{r3, r5, r7}
            android.support.v4.media.MediaMetadataCompat.f29198g = r0
            android.support.v4.media.MediaMetadataCompat$a r0 = new android.support.v4.media.MediaMetadataCompat$a
            r0.<init>()
            android.support.v4.media.MediaMetadataCompat.CREATOR = r0
            return
    }

    public MediaMetadataCompat(android.os.Bundle r2) {
            r1 = this;
            r1.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r2)
            r1.f29199a = r0
            android.support.v4.media.session.MediaSessionCompat.a(r0)
            return
    }

    public MediaMetadataCompat(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.Class<android.support.v4.media.session.MediaSessionCompat> r0 = android.support.v4.media.session.MediaSessionCompat.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Bundle r2 = r2.readBundle(r0)
            r1.f29199a = r2
            return
    }

    public final android.support.v4.media.MediaDescriptionCompat a() {
            r15 = this;
            android.support.v4.media.MediaDescriptionCompat r0 = r15.f29201c
            if (r0 == 0) goto L5
            return r0
        L5:
            android.os.Bundle r0 = r15.f29199a
            java.lang.String r1 = "android.media.metadata.MEDIA_ID"
            java.lang.CharSequence r1 = r0.getCharSequence(r1)
            r2 = 0
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.toString()
            r4 = r1
            goto L17
        L16:
            r4 = r2
        L17:
            r1 = 3
            java.lang.CharSequence[] r3 = new java.lang.CharSequence[r1]
            java.lang.String r5 = "android.media.metadata.DISPLAY_TITLE"
            java.lang.CharSequence r5 = r0.getCharSequence(r5)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            r7 = 1
            r8 = 2
            r9 = 0
            if (r6 != 0) goto L3c
            r3[r9] = r5
            java.lang.String r1 = "android.media.metadata.DISPLAY_SUBTITLE"
            java.lang.CharSequence r1 = r0.getCharSequence(r1)
            r3[r7] = r1
            java.lang.String r1 = "android.media.metadata.DISPLAY_DESCRIPTION"
            java.lang.CharSequence r1 = r0.getCharSequence(r1)
            r3[r8] = r1
            goto L5a
        L3c:
            r5 = r9
            r6 = r5
        L3e:
            if (r5 >= r1) goto L5a
            java.lang.String[] r10 = android.support.v4.media.MediaMetadataCompat.f29196e
            int r11 = r10.length
            if (r6 >= r11) goto L5a
            int r11 = r6 + 1
            r6 = r10[r6]
            java.lang.CharSequence r6 = r0.getCharSequence(r6)
            boolean r10 = android.text.TextUtils.isEmpty(r6)
            if (r10 != 0) goto L58
            int r10 = r5 + 1
            r3[r5] = r6
            r5 = r10
        L58:
            r6 = r11
            goto L3e
        L5a:
            r1 = r9
        L5b:
            java.lang.String[] r5 = android.support.v4.media.MediaMetadataCompat.f29197f
            int r6 = r5.length
            if (r1 >= r6) goto L70
            r5 = r5[r1]
            android.os.Parcelable r5 = r0.getParcelable(r5)     // Catch: java.lang.Exception -> L69
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5     // Catch: java.lang.Exception -> L69
            goto L6a
        L69:
            r5 = r2
        L6a:
            if (r5 == 0) goto L6d
            goto L71
        L6d:
            int r1 = r1 + 1
            goto L5b
        L70:
            r5 = r2
        L71:
            r1 = r9
        L72:
            java.lang.String[] r6 = android.support.v4.media.MediaMetadataCompat.f29198g
            int r10 = r6.length
            if (r1 >= r10) goto L93
            r6 = r6[r1]
            java.lang.CharSequence r6 = r0.getCharSequence(r6)
            if (r6 == 0) goto L84
            java.lang.String r6 = r6.toString()
            goto L85
        L84:
            r6 = r2
        L85:
            boolean r10 = android.text.TextUtils.isEmpty(r6)
            if (r10 != 0) goto L90
            android.net.Uri r1 = android.net.Uri.parse(r6)
            goto L94
        L90:
            int r1 = r1 + 1
            goto L72
        L93:
            r1 = r2
        L94:
            java.lang.String r6 = "android.media.metadata.MEDIA_URI"
            java.lang.CharSequence r6 = r0.getCharSequence(r6)
            if (r6 == 0) goto La1
            java.lang.String r6 = r6.toString()
            goto La2
        La1:
            r6 = r2
        La2:
            boolean r10 = android.text.TextUtils.isEmpty(r6)
            if (r10 != 0) goto Lae
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r11 = r6
            goto Laf
        Lae:
            r11 = r2
        Laf:
            r6 = r3[r9]
            r7 = r3[r7]
            r3 = r3[r8]
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r9 = "android.media.metadata.BT_FOLDER_TYPE"
            boolean r10 = r0.containsKey(r9)
            r12 = 0
            if (r10 == 0) goto Lcd
            long r9 = r0.getLong(r9, r12)
            java.lang.String r14 = "android.media.extra.BT_FOLDER_TYPE"
            r8.putLong(r14, r9)
        Lcd:
            java.lang.String r9 = "android.media.metadata.DOWNLOAD_STATUS"
            boolean r10 = r0.containsKey(r9)
            if (r10 == 0) goto Lde
            long r9 = r0.getLong(r9, r12)
            java.lang.String r0 = "android.media.extra.DOWNLOAD_STATUS"
            r8.putLong(r0, r9)
        Lde:
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto Lea
            r10 = r8
        Le5:
            r8 = r5
            r5 = r6
            r6 = r7
            r7 = r3
            goto Lec
        Lea:
            r10 = r2
            goto Le5
        Lec:
            android.support.v4.media.MediaDescriptionCompat r3 = new android.support.v4.media.MediaDescriptionCompat
            r9 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r15.f29201c = r3
            return r3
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
            android.os.Bundle r0 = r0.f29199a
            r1.writeBundle(r0)
            return
    }
}
