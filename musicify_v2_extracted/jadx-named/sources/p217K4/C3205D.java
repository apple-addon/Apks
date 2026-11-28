package p217K4;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import p047C3.C0550x;

/* JADX INFO: renamed from: K4.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C3205D implements Parcelable {
    public static final Parcelable.Creator<C3205D> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f10645a;

    /* JADX INFO: renamed from: b */
    public final float f10646b;

    /* JADX INFO: renamed from: c */
    public Parcelable f10647c;

    /* JADX INFO: renamed from: K4.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C3205D> {
        @Override // android.os.Parcelable.Creator
        public final C3205D createFromParcel(Parcel parcel) {
            return new C3205D(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final C3205D[] newArray(int i10) {
            return new C3205D[i10];
        }
    }

    public C3205D(int i10, float f10) {
        this.f10645a = i10;
        this.f10646b = f10;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public static C3205D m5055a(Parcelable parcelable) {
        C3205D c3205d;
        C3205D c3205d2 = null;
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
                        c3205d2 = new C3205D(ratingStyle, -1.0f);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        c3205d = new C3205D(1, rating.hasHeart() ? 1.0f : 0.0f);
                        break;
                    case 2:
                        c3205d = new C3205D(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3205d2 = m5057f(rating.getStarRating(), ratingStyle);
                        break;
                    case 6:
                        c3205d2 = m5056d(rating.getPercentRating());
                        break;
                }
                c3205d2 = c3205d;
            }
            c3205d2.getClass();
            c3205d2.f10647c = parcelable;
        }
        return c3205d2;
    }

    /* JADX INFO: renamed from: d */
    public static C3205D m5056d(float f10) {
        if (f10 >= 0.0f && f10 <= 100.0f) {
            return new C3205D(6, f10);
        }
        C0550x.m1059d("Invalid percentage-based rating value");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C3205D m5057f(float f10, int i10) {
        float f11;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else {
            if (i10 != 5) {
                C0550x.m1059d("Invalid rating style (" + i10 + ") for a star rating");
                return null;
            }
            f11 = 5.0f;
        }
        if (f10 >= 0.0f && f10 <= f11) {
            return new C3205D(i10, f10);
        }
        C0550x.m1059d("Trying to set out of range star-based rating");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final float m5058b() {
        int i10 = this.f10645a;
        if ((i10 == 3 || i10 == 4 || i10 == 5) && m5059c()) {
            return this.f10646b;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5059c() {
        return this.f10646b >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f10645a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f10645a);
        sb2.append(" rating=");
        float f10 = this.f10646b;
        sb2.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10645a);
        parcel.writeFloat(this.f10646b);
    }
}
