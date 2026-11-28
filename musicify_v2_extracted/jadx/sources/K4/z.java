package K4;

import C3.C1005x;
import F.C1093a;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1093a<String, Integer> f10682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f10683e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f10684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaMetadata f10685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f10686c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<z> {
        @Override // android.os.Parcelable.Creator
        public final z createFromParcel(Parcel parcel) {
            return new z(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final z[] newArray(int i10) {
            return new z[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f10687a = new Bundle();

        public final void a(String str, Bitmap bitmap) {
            Integer num = z.f10682d.get(str);
            if (num != null && num.intValue() != 2) {
                throw new IllegalArgumentException(F9.j.c("The ", str, " key cannot be used to put a Bitmap"));
            }
            this.f10687a.putParcelable(str, bitmap);
        }

        public final void b(String str, long j10) {
            Integer num = z.f10682d.get(str);
            if (num != null && num.intValue() != 0) {
                throw new IllegalArgumentException(F9.j.c("The ", str, " key cannot be used to put a long"));
            }
            this.f10687a.putLong(str, j10);
        }

        public final void c(String str, D d10) {
            Parcelable parcelable;
            Integer num = z.f10682d.get(str);
            if (num != null && num.intValue() != 3) {
                throw new IllegalArgumentException(F9.j.c("The ", str, " key cannot be used to put a Rating"));
            }
            if (d10.f10525c == null) {
                boolean zC = d10.c();
                int i10 = d10.f10523a;
                if (zC) {
                    float f10 = d10.f10524b;
                    switch (i10) {
                        case 1:
                            d10.f10525c = Rating.newHeartRating(i10 == 1 && f10 == 1.0f);
                            break;
                        case 2:
                            d10.f10525c = Rating.newThumbRating(i10 == 2 && f10 == 1.0f);
                            break;
                        case 3:
                        case 4:
                        case 5:
                            d10.f10525c = Rating.newStarRating(i10, d10.b());
                            break;
                        case 6:
                            if (i10 != 6 || !d10.c()) {
                                f10 = -1.0f;
                            }
                            d10.f10525c = Rating.newPercentageRating(f10);
                            break;
                        default:
                            parcelable = null;
                            break;
                    }
                } else {
                    d10.f10525c = Rating.newUnratedRating(i10);
                }
                parcelable = d10.f10525c;
            } else {
                parcelable = d10.f10525c;
            }
            this.f10687a.putParcelable(str, parcelable);
        }

        public final void d(String str, String str2) {
            Integer num = z.f10682d.get(str);
            if (num != null && num.intValue() != 1) {
                throw new IllegalArgumentException(F9.j.c("The ", str, " key cannot be used to put a String"));
            }
            this.f10687a.putCharSequence(str, str2);
        }

        public final void e(CharSequence charSequence, String str) {
            Integer num = z.f10682d.get(str);
            if (num != null && num.intValue() != 1) {
                throw new IllegalArgumentException(F9.j.c("The ", str, " key cannot be used to put a CharSequence"));
            }
            this.f10687a.putCharSequence(str, charSequence);
        }
    }

    static {
        C1093a<String, Integer> c1093a = new C1093a<>();
        f10682d = c1093a;
        c1093a.put("android.media.metadata.TITLE", 1);
        c1093a.put("android.media.metadata.ARTIST", 1);
        c1093a.put("android.media.metadata.DURATION", 0);
        c1093a.put("android.media.metadata.ALBUM", 1);
        c1093a.put("android.media.metadata.AUTHOR", 1);
        c1093a.put("android.media.metadata.WRITER", 1);
        c1093a.put("android.media.metadata.COMPOSER", 1);
        c1093a.put("android.media.metadata.COMPILATION", 1);
        c1093a.put("android.media.metadata.DATE", 1);
        c1093a.put("android.media.metadata.YEAR", 0);
        c1093a.put("android.media.metadata.GENRE", 1);
        c1093a.put("android.media.metadata.TRACK_NUMBER", 0);
        c1093a.put("android.media.metadata.NUM_TRACKS", 0);
        c1093a.put("android.media.metadata.DISC_NUMBER", 0);
        c1093a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c1093a.put("android.media.metadata.ART", 2);
        c1093a.put("android.media.metadata.ART_URI", 1);
        c1093a.put("android.media.metadata.ALBUM_ART", 2);
        c1093a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c1093a.put("android.media.metadata.USER_RATING", 3);
        c1093a.put("android.media.metadata.RATING", 3);
        c1093a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c1093a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c1093a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c1093a.put("android.media.metadata.DISPLAY_ICON", 2);
        c1093a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c1093a.put("android.media.metadata.MEDIA_ID", 1);
        c1093a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c1093a.put("android.media.metadata.MEDIA_URI", 1);
        c1093a.put("android.media.metadata.ADVERTISEMENT", 0);
        c1093a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f10683e = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new a();
    }

    public z(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f10684a = bundle2;
        ClassLoader classLoader = A.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    public final long a(String str) {
        return this.f10684a.getLong(str, 0L);
    }

    public final Bitmap b() {
        String[] strArr = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART"};
        for (int i10 = 0; i10 < 3; i10++) {
            String str = strArr[i10];
            Bundle bundle = this.f10684a;
            if (bundle.containsKey(str)) {
                try {
                    return (Bitmap) bundle.getParcelable(str);
                } catch (Exception e10) {
                    C1005x.h("Failed to retrieve a key as Bitmap.", e10);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f10684a);
    }

    public z(Parcel parcel) {
        Bundle bundle = parcel.readBundle(A.class.getClassLoader());
        bundle.getClass();
        this.f10684a = bundle;
    }
}
