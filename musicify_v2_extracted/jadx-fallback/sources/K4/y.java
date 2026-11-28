package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class y implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<K4.y> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f10672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.CharSequence f10673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.CharSequence f10674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.CharSequence f10675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Bitmap f10676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f10677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.net.Uri f10678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.os.Bundle f10679h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.net.Uri f10680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.media.MediaDescription f10681k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<K4.y> {
        @Override // android.os.Parcelable.Creator
        public final K4.y createFromParcel(android.os.Parcel r1) {
                r0 = this;
                android.os.Parcelable$Creator r0 = android.media.MediaDescription.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r1)
                android.media.MediaDescription r0 = (android.media.MediaDescription) r0
                K4.y r0 = K4.y.a(r0)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final K4.y[] newArray(int r1) {
                r0 = this;
                K4.y[] r0 = new K4.y[r1]
                return r0
        }
    }

    static {
            K4.y$a r0 = new K4.y$a
            r0.<init>()
            K4.y.CREATOR = r0
            return
    }

    public y(java.lang.String r1, java.lang.CharSequence r2, java.lang.CharSequence r3, java.lang.CharSequence r4, android.graphics.Bitmap r5, android.net.Uri r6, android.os.Bundle r7, android.net.Uri r8) {
            r0 = this;
            r0.<init>()
            r0.f10672a = r1
            r0.f10673b = r2
            r0.f10674c = r3
            r0.f10675d = r4
            r0.f10676e = r5
            r0.f10678g = r6
            r0.f10679h = r7
            r0.f10680j = r8
            return
    }

    public static K4.y a(android.media.MediaDescription r13) {
            java.lang.String r1 = r13.getMediaId()
            java.lang.CharSequence r2 = r13.getTitle()
            java.lang.CharSequence r3 = r13.getSubtitle()
            java.lang.CharSequence r4 = r13.getDescription()
            android.graphics.Bitmap r5 = r13.getIconBitmap()
            android.net.Uri r6 = r13.getIconUri()
            android.os.Bundle r0 = r13.getExtras()
            android.os.Bundle r0 = C3.d0.n(r0)
            if (r0 == 0) goto L28
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r0)
            r0 = r7
        L28:
            r7 = 0
            if (r0 == 0) goto L4d
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            android.os.Parcelable r9 = r0.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            if (r9 == 0) goto L4b
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r0.containsKey(r10)
            if (r11 == 0) goto L45
            int r11 = r0.size()
            r12 = 2
            if (r11 != r12) goto L45
            goto L4f
        L45:
            r0.remove(r8)
            r0.remove(r10)
        L4b:
            r7 = r0
            goto L4f
        L4d:
            r9 = r7
            goto L4b
        L4f:
            if (r9 == 0) goto L53
        L51:
            r8 = r9
            goto L58
        L53:
            android.net.Uri r9 = r13.getMediaUri()
            goto L51
        L58:
            K4.y r0 = new K4.y
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.f10681k = r13
            return r0
    }

    public final android.media.MediaDescription b() {
            r2 = this;
            android.media.MediaDescription r0 = r2.f10681k
            if (r0 == 0) goto L5
            return r0
        L5:
            android.media.MediaDescription$Builder r0 = new android.media.MediaDescription$Builder
            r0.<init>()
            java.lang.String r1 = r2.f10672a
            r0.setMediaId(r1)
            java.lang.CharSequence r1 = r2.f10673b
            r0.setTitle(r1)
            java.lang.CharSequence r1 = r2.f10674c
            r0.setSubtitle(r1)
            java.lang.CharSequence r1 = r2.f10675d
            r0.setDescription(r1)
            android.graphics.Bitmap r1 = r2.f10676e
            r0.setIconBitmap(r1)
            android.net.Uri r1 = r2.f10678g
            r0.setIconUri(r1)
            android.os.Bundle r1 = r2.f10679h
            r0.setExtras(r1)
            android.net.Uri r1 = r2.f10680j
            r0.setMediaUri(r1)
            android.media.MediaDescription r0 = r0.build()
            r2.f10681k = r0
            return r0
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
            r0.<init>()
            java.lang.CharSequence r1 = r3.f10673b
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.CharSequence r2 = r3.f10674c
            r0.append(r2)
            r0.append(r1)
            java.lang.CharSequence r3 = r3.f10675d
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            android.media.MediaDescription r0 = r0.b()
            r0.writeToParcel(r1, r2)
            return
    }
}
