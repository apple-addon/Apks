package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C8565a();

    /* JADX INFO: renamed from: a */
    public final int f29619a;

    /* JADX INFO: renamed from: b */
    public final float f29620b;

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8565a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public final RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final RatingCompat[] newArray(int i10) {
            return new RatingCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8566b {
        /* JADX INFO: renamed from: a */
        public static float m11075a(Rating rating) {
            return rating.getPercentRating();
        }

        /* JADX INFO: renamed from: b */
        public static int m11076b(Rating rating) {
            return rating.getRatingStyle();
        }

        /* JADX INFO: renamed from: c */
        public static float m11077c(Rating rating) {
            return rating.getStarRating();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m11078d(Rating rating) {
            return rating.hasHeart();
        }

        /* JADX INFO: renamed from: e */
        public static boolean m11079e(Rating rating) {
            return rating.isRated();
        }

        /* JADX INFO: renamed from: f */
        public static boolean m11080f(Rating rating) {
            return rating.isThumbUp();
        }

        /* JADX INFO: renamed from: g */
        public static Rating m11081g(boolean z10) {
            return Rating.newHeartRating(z10);
        }

        /* JADX INFO: renamed from: h */
        public static Rating m11082h(float f10) {
            return Rating.newPercentageRating(f10);
        }

        /* JADX INFO: renamed from: i */
        public static Rating m11083i(int i10, float f10) {
            return Rating.newStarRating(i10, f10);
        }

        /* JADX INFO: renamed from: j */
        public static Rating m11084j(boolean z10) {
            return Rating.newThumbRating(z10);
        }

        /* JADX INFO: renamed from: k */
        public static Rating m11085k(int i10) {
            return Rating.newUnratedRating(i10);
        }
    }

    public RatingCompat(int i10, float f10) {
        this.f29619a = i10;
        this.f29620b = f10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f29619a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f29619a);
        sb2.append(" rating=");
        float f10 = this.f29620b;
        sb2.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29619a);
        parcel.writeFloat(this.f29620b);
    }
}
