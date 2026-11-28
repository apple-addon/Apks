package p217K4;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p047C3.C0550x;
import p108F.C1199a;
import p118F9.C1364j;

/* JADX INFO: renamed from: K4.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C3233z implements Parcelable {
    public static final Parcelable.Creator<C3233z> CREATOR;

    /* JADX INFO: renamed from: d */
    public static final C1199a<String, Integer> f10804d;

    /* JADX INFO: renamed from: e */
    public static final String[] f10805e;

    /* JADX INFO: renamed from: a */
    public final Bundle f10806a;

    /* JADX INFO: renamed from: b */
    public MediaMetadata f10807b;

    /* JADX INFO: renamed from: c */
    public byte[] f10808c;

    /* JADX INFO: renamed from: K4.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C3233z> {
        @Override // android.os.Parcelable.Creator
        public final C3233z createFromParcel(Parcel parcel) {
            return new C3233z(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C3233z[] newArray(int i10) {
            return new C3233z[i10];
        }
    }

    /* JADX INFO: renamed from: K4.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Bundle f10809a = new Bundle();

        /* JADX INFO: renamed from: a */
        public final void m5094a(String str, Bitmap bitmap) {
            Integer num = C3233z.f10804d.get(str);
            if (num != null && num.intValue() != 2) {
                throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a Bitmap"));
            }
            this.f10809a.putParcelable(str, bitmap);
        }

        /* JADX INFO: renamed from: b */
        public final void m5095b(String str, long j10) {
            Integer num = C3233z.f10804d.get(str);
            if (num != null && num.intValue() != 0) {
                throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a long"));
            }
            this.f10809a.putLong(str, j10);
        }

        /* JADX INFO: renamed from: c */
        public final void m5096c(String str, C3205D c3205d) {
            Parcelable parcelable;
            Integer num = C3233z.f10804d.get(str);
            if (num != null && num.intValue() != 3) {
                throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a Rating"));
            }
            if (c3205d.f10647c == null) {
                boolean zM5059c = c3205d.m5059c();
                int i10 = c3205d.f10645a;
                if (zM5059c) {
                    float f10 = c3205d.f10646b;
                    switch (i10) {
                        case 1:
                            c3205d.f10647c = Rating.newHeartRating(i10 == 1 && f10 == 1.0f);
                            break;
                        case 2:
                            c3205d.f10647c = Rating.newThumbRating(i10 == 2 && f10 == 1.0f);
                            break;
                        case 3:
                        case 4:
                        case 5:
                            c3205d.f10647c = Rating.newStarRating(i10, c3205d.m5058b());
                            break;
                        case 6:
                            if (i10 != 6 || !c3205d.m5059c()) {
                                f10 = -1.0f;
                            }
                            c3205d.f10647c = Rating.newPercentageRating(f10);
                            break;
                        default:
                            parcelable = null;
                            break;
                    }
                } else {
                    c3205d.f10647c = Rating.newUnratedRating(i10);
                }
                parcelable = c3205d.f10647c;
            } else {
                parcelable = c3205d.f10647c;
            }
            this.f10809a.putParcelable(str, parcelable);
        }

        /* JADX INFO: renamed from: d */
        public final void m5097d(String str, String str2) {
            Integer num = C3233z.f10804d.get(str);
            if (num != null && num.intValue() != 1) {
                throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a String"));
            }
            this.f10809a.putCharSequence(str, str2);
        }

        /* JADX INFO: renamed from: e */
        public final void m5098e(CharSequence charSequence, String str) {
            Integer num = C3233z.f10804d.get(str);
            if (num != null && num.intValue() != 1) {
                throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a CharSequence"));
            }
            this.f10809a.putCharSequence(str, charSequence);
        }
    }

    static {
        C1199a<String, Integer> c1199a = new C1199a<>();
        f10804d = c1199a;
        c1199a.put("android.media.metadata.TITLE", 1);
        c1199a.put("android.media.metadata.ARTIST", 1);
        c1199a.put("android.media.metadata.DURATION", 0);
        c1199a.put("android.media.metadata.ALBUM", 1);
        c1199a.put("android.media.metadata.AUTHOR", 1);
        c1199a.put("android.media.metadata.WRITER", 1);
        c1199a.put("android.media.metadata.COMPOSER", 1);
        c1199a.put("android.media.metadata.COMPILATION", 1);
        c1199a.put("android.media.metadata.DATE", 1);
        c1199a.put("android.media.metadata.YEAR", 0);
        c1199a.put("android.media.metadata.GENRE", 1);
        c1199a.put("android.media.metadata.TRACK_NUMBER", 0);
        c1199a.put("android.media.metadata.NUM_TRACKS", 0);
        c1199a.put("android.media.metadata.DISC_NUMBER", 0);
        c1199a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c1199a.put("android.media.metadata.ART", 2);
        c1199a.put("android.media.metadata.ART_URI", 1);
        c1199a.put("android.media.metadata.ALBUM_ART", 2);
        c1199a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c1199a.put("android.media.metadata.USER_RATING", 3);
        c1199a.put("android.media.metadata.RATING", 3);
        c1199a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c1199a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c1199a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c1199a.put("android.media.metadata.DISPLAY_ICON", 2);
        c1199a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c1199a.put("android.media.metadata.MEDIA_ID", 1);
        c1199a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c1199a.put("android.media.metadata.MEDIA_URI", 1);
        c1199a.put("android.media.metadata.ADVERTISEMENT", 0);
        c1199a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f10805e = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new a();
    }

    public C3233z(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f10806a = bundle2;
        ClassLoader classLoader = C3202A.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final long m5092a(String str) {
        return this.f10806a.getLong(str, 0L);
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m5093b() {
        String[] strArr = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART"};
        for (int i10 = 0; i10 < 3; i10++) {
            String str = strArr[i10];
            Bundle bundle = this.f10806a;
            if (bundle.containsKey(str)) {
                try {
                    return (Bitmap) bundle.getParcelable(str);
                } catch (Exception e10) {
                    C0550x.m1063h("Failed to retrieve a key as Bitmap.", e10);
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
        parcel.writeBundle(this.f10806a);
    }

    public C3233z(Parcel parcel) {
        Bundle bundle = parcel.readBundle(C3202A.class.getClassLoader());
        bundle.getClass();
        this.f10806a = bundle;
    }
}
