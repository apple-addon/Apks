package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29204b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public final RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final RatingCompat[] newArray(int i10) {
            return new RatingCompat[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static float a(Rating rating) {
            return rating.getPercentRating();
        }

        public static int b(Rating rating) {
            return rating.getRatingStyle();
        }

        public static float c(Rating rating) {
            return rating.getStarRating();
        }

        public static boolean d(Rating rating) {
            return rating.hasHeart();
        }

        public static boolean e(Rating rating) {
            return rating.isRated();
        }

        public static boolean f(Rating rating) {
            return rating.isThumbUp();
        }

        public static Rating g(boolean z10) {
            return Rating.newHeartRating(z10);
        }

        public static Rating h(float f10) {
            return Rating.newPercentageRating(f10);
        }

        public static Rating i(int i10, float f10) {
            return Rating.newStarRating(i10, f10);
        }

        public static Rating j(boolean z10) {
            return Rating.newThumbRating(z10);
        }

        public static Rating k(int i10) {
            return Rating.newUnratedRating(i10);
        }
    }

    public RatingCompat(int i10, float f10) {
        this.f29203a = i10;
        this.f29204b = f10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f29203a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f29203a);
        sb2.append(" rating=");
        float f10 = this.f29204b;
        sb2.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29203a);
        parcel.writeFloat(this.f29204b);
    }
}
