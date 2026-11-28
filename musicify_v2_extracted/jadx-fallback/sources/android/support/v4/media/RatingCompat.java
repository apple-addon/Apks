package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.RatingCompat> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29204b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.RatingCompat createFromParcel(android.os.Parcel r2) {
                r1 = this;
                android.support.v4.media.RatingCompat r1 = new android.support.v4.media.RatingCompat
                int r0 = r2.readInt()
                float r2 = r2.readFloat()
                r1.<init>(r0, r2)
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.RatingCompat[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.RatingCompat[] r0 = new android.support.v4.media.RatingCompat[r1]
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static float a(android.media.Rating r0) {
                float r0 = r0.getPercentRating()
                return r0
        }

        public static int b(android.media.Rating r0) {
                int r0 = r0.getRatingStyle()
                return r0
        }

        public static float c(android.media.Rating r0) {
                float r0 = r0.getStarRating()
                return r0
        }

        public static boolean d(android.media.Rating r0) {
                boolean r0 = r0.hasHeart()
                return r0
        }

        public static boolean e(android.media.Rating r0) {
                boolean r0 = r0.isRated()
                return r0
        }

        public static boolean f(android.media.Rating r0) {
                boolean r0 = r0.isThumbUp()
                return r0
        }

        public static android.media.Rating g(boolean r0) {
                android.media.Rating r0 = android.media.Rating.newHeartRating(r0)
                return r0
        }

        public static android.media.Rating h(float r0) {
                android.media.Rating r0 = android.media.Rating.newPercentageRating(r0)
                return r0
        }

        public static android.media.Rating i(int r0, float r1) {
                android.media.Rating r0 = android.media.Rating.newStarRating(r0, r1)
                return r0
        }

        public static android.media.Rating j(boolean r0) {
                android.media.Rating r0 = android.media.Rating.newThumbRating(r0)
                return r0
        }

        public static android.media.Rating k(int r0) {
                android.media.Rating r0 = android.media.Rating.newUnratedRating(r0)
                return r0
        }
    }

    static {
            android.support.v4.media.RatingCompat$a r0 = new android.support.v4.media.RatingCompat$a
            r0.<init>()
            android.support.v4.media.RatingCompat.CREATOR = r0
            return
    }

    public RatingCompat(int r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f29203a = r1
            r0.f29204b = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            int r0 = r0.f29203a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Rating:style="
            r0.<init>(r1)
            int r1 = r2.f29203a
            r0.append(r1)
            java.lang.String r1 = " rating="
            r0.append(r1)
            r1 = 0
            float r2 = r2.f29204b
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto L1b
            java.lang.String r2 = "unrated"
            goto L1f
        L1b:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L1f:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f29203a
            r1.writeInt(r2)
            float r0 = r0.f29204b
            r1.writeFloat(r0)
            return
    }
}
