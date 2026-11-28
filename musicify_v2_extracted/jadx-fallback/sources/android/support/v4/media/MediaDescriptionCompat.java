package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaDescriptionCompat> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f29186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.CharSequence f29187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.CharSequence f29188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.CharSequence f29189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Bitmap f29190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.net.Uri f29191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f29192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.net.Uri f29193h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.media.MediaDescription f29194j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaDescriptionCompat createFromParcel(android.os.Parcel r1) {
                r0 = this;
                android.os.Parcelable$Creator r0 = android.media.MediaDescription.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r1)
                android.support.v4.media.MediaDescriptionCompat r0 = android.support.v4.media.MediaDescriptionCompat.a(r0)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaDescriptionCompat[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.MediaDescriptionCompat[] r0 = new android.support.v4.media.MediaDescriptionCompat[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static android.media.MediaDescription a(android.media.MediaDescription.Builder r0) {
                android.media.MediaDescription r0 = r0.build()
                return r0
        }

        public static android.media.MediaDescription.Builder b() {
                android.media.MediaDescription$Builder r0 = new android.media.MediaDescription$Builder
                r0.<init>()
                return r0
        }

        public static java.lang.CharSequence c(android.media.MediaDescription r0) {
                java.lang.CharSequence r0 = r0.getDescription()
                return r0
        }

        public static android.os.Bundle d(android.media.MediaDescription r0) {
                android.os.Bundle r0 = r0.getExtras()
                return r0
        }

        public static android.graphics.Bitmap e(android.media.MediaDescription r0) {
                android.graphics.Bitmap r0 = r0.getIconBitmap()
                return r0
        }

        public static android.net.Uri f(android.media.MediaDescription r0) {
                android.net.Uri r0 = r0.getIconUri()
                return r0
        }

        public static java.lang.String g(android.media.MediaDescription r0) {
                java.lang.String r0 = r0.getMediaId()
                return r0
        }

        public static java.lang.CharSequence h(android.media.MediaDescription r0) {
                java.lang.CharSequence r0 = r0.getSubtitle()
                return r0
        }

        public static java.lang.CharSequence i(android.media.MediaDescription r0) {
                java.lang.CharSequence r0 = r0.getTitle()
                return r0
        }

        public static void j(android.media.MediaDescription.Builder r0, java.lang.CharSequence r1) {
                r0.setDescription(r1)
                return
        }

        public static void k(android.media.MediaDescription.Builder r0, android.os.Bundle r1) {
                r0.setExtras(r1)
                return
        }

        public static void l(android.media.MediaDescription.Builder r0, android.graphics.Bitmap r1) {
                r0.setIconBitmap(r1)
                return
        }

        public static void m(android.media.MediaDescription.Builder r0, android.net.Uri r1) {
                r0.setIconUri(r1)
                return
        }

        public static void n(android.media.MediaDescription.Builder r0, java.lang.String r1) {
                r0.setMediaId(r1)
                return
        }

        public static void o(android.media.MediaDescription.Builder r0, java.lang.CharSequence r1) {
                r0.setSubtitle(r1)
                return
        }

        public static void p(android.media.MediaDescription.Builder r0, java.lang.CharSequence r1) {
                r0.setTitle(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static android.net.Uri a(android.media.MediaDescription r0) {
                android.net.Uri r0 = r0.getMediaUri()
                return r0
        }

        public static void b(android.media.MediaDescription.Builder r0, android.net.Uri r1) {
                r0.setMediaUri(r1)
                return
        }
    }

    static {
            android.support.v4.media.MediaDescriptionCompat$a r0 = new android.support.v4.media.MediaDescriptionCompat$a
            r0.<init>()
            android.support.v4.media.MediaDescriptionCompat.CREATOR = r0
            return
    }

    public MediaDescriptionCompat(java.lang.String r1, java.lang.CharSequence r2, java.lang.CharSequence r3, java.lang.CharSequence r4, android.graphics.Bitmap r5, android.net.Uri r6, android.os.Bundle r7, android.net.Uri r8) {
            r0 = this;
            r0.<init>()
            r0.f29186a = r1
            r0.f29187b = r2
            r0.f29188c = r3
            r0.f29189d = r4
            r0.f29190e = r5
            r0.f29191f = r6
            r0.f29192g = r7
            r0.f29193h = r8
            return
    }

    public static android.support.v4.media.MediaDescriptionCompat a(java.lang.Object r13) {
            r0 = 0
            if (r13 == 0) goto L60
            android.media.MediaDescription r13 = (android.media.MediaDescription) r13
            java.lang.String r2 = android.support.v4.media.MediaDescriptionCompat.b.g(r13)
            java.lang.CharSequence r3 = android.support.v4.media.MediaDescriptionCompat.b.i(r13)
            java.lang.CharSequence r4 = android.support.v4.media.MediaDescriptionCompat.b.h(r13)
            java.lang.CharSequence r5 = android.support.v4.media.MediaDescriptionCompat.b.c(r13)
            android.graphics.Bitmap r6 = android.support.v4.media.MediaDescriptionCompat.b.e(r13)
            android.net.Uri r7 = android.support.v4.media.MediaDescriptionCompat.b.f(r13)
            android.os.Bundle r1 = android.support.v4.media.MediaDescriptionCompat.b.d(r13)
            if (r1 == 0) goto L2b
            android.support.v4.media.session.MediaSessionCompat.a(r1)
            r1.isEmpty()     // Catch: android.os.BadParcelableException -> L2a
            goto L2b
        L2a:
            r1 = r0
        L2b:
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            if (r1 == 0) goto L36
            android.os.Parcelable r9 = r1.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            goto L37
        L36:
            r9 = r0
        L37:
            if (r9 == 0) goto L50
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r1.containsKey(r10)
            if (r11 == 0) goto L4a
            int r11 = r1.size()
            r12 = 2
            if (r11 != r12) goto L4a
            r8 = r0
            goto L51
        L4a:
            r1.remove(r8)
            r1.remove(r10)
        L50:
            r8 = r1
        L51:
            if (r9 == 0) goto L54
            goto L58
        L54:
            android.net.Uri r9 = android.support.v4.media.MediaDescriptionCompat.c.a(r13)
        L58:
            android.support.v4.media.MediaDescriptionCompat r1 = new android.support.v4.media.MediaDescriptionCompat
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.f29194j = r13
            return r1
        L60:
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
            java.lang.CharSequence r1 = r3.f29187b
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.CharSequence r2 = r3.f29188c
            r0.append(r2)
            r0.append(r1)
            java.lang.CharSequence r3 = r3.f29189d
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            android.media.MediaDescription r0 = r2.f29194j
            if (r0 != 0) goto L36
            android.media.MediaDescription$Builder r0 = android.support.v4.media.MediaDescriptionCompat.b.b()
            java.lang.String r1 = r2.f29186a
            android.support.v4.media.MediaDescriptionCompat.b.n(r0, r1)
            java.lang.CharSequence r1 = r2.f29187b
            android.support.v4.media.MediaDescriptionCompat.b.p(r0, r1)
            java.lang.CharSequence r1 = r2.f29188c
            android.support.v4.media.MediaDescriptionCompat.b.o(r0, r1)
            java.lang.CharSequence r1 = r2.f29189d
            android.support.v4.media.MediaDescriptionCompat.b.j(r0, r1)
            android.graphics.Bitmap r1 = r2.f29190e
            android.support.v4.media.MediaDescriptionCompat.b.l(r0, r1)
            android.net.Uri r1 = r2.f29191f
            android.support.v4.media.MediaDescriptionCompat.b.m(r0, r1)
            android.os.Bundle r1 = r2.f29192g
            android.support.v4.media.MediaDescriptionCompat.b.k(r0, r1)
            android.net.Uri r1 = r2.f29193h
            android.support.v4.media.MediaDescriptionCompat.c.b(r0, r1)
            android.media.MediaDescription r0 = android.support.v4.media.MediaDescriptionCompat.b.a(r0)
            r2.f29194j = r0
        L36:
            r0.writeToParcel(r3, r4)
            return
    }
}
