package K4;

import C3.C1005x;
import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class D implements Parcelable {
    public static final Parcelable.Creator<D> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Parcelable f10525c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<D> {
        @Override // android.os.Parcelable.Creator
        public final D createFromParcel(Parcel parcel) {
            return new D(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final D[] newArray(int i10) {
            return new D[i10];
        }
    }

    public D(int i10, float f10) {
        this.f10523a = i10;
        this.f10524b = f10;
    }

    @SuppressLint({"WrongConstant"})
    public static D a(Parcelable parcelable) {
        D d10;
        D d11 = null;
        if (parcelable != null) {
            Rating rating = (Rating) parcelable;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        d11 = new D(ratingStyle, -1.0f);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        d10 = new D(1, rating.hasHeart() ? 1.0f : 0.0f);
                        break;
                    case 2:
                        d10 = new D(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        d11 = f(rating.getStarRating(), ratingStyle);
                        break;
                    case 6:
                        d11 = d(rating.getPercentRating());
                        break;
                }
                d11 = d10;
            }
            d11.getClass();
            d11.f10525c = parcelable;
        }
        return d11;
    }

    public static D d(float f10) {
        if (f10 >= 0.0f && f10 <= 100.0f) {
            return new D(6, f10);
        }
        C1005x.d("Invalid percentage-based rating value");
        return null;
    }

    public static D f(float f10, int i10) {
        float f11;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else {
            if (i10 != 5) {
                C1005x.d("Invalid rating style (" + i10 + ") for a star rating");
                return null;
            }
            f11 = 5.0f;
        }
        if (f10 >= 0.0f && f10 <= f11) {
            return new D(i10, f10);
        }
        C1005x.d("Trying to set out of range star-based rating");
        return null;
    }

    public final float b() {
        int i10 = this.f10523a;
        if ((i10 == 3 || i10 == 4 || i10 == 5) && c()) {
            return this.f10524b;
        }
        return -1.0f;
    }

    public final boolean c() {
        return this.f10524b >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f10523a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f10523a);
        sb2.append(" rating=");
        float f10 = this.f10524b;
        sb2.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10523a);
        parcel.writeFloat(this.f10524b);
    }
}
