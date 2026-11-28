package android.support.v4.media;

import F.C1093a;
import F9.j;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.apple.android.music.playback.MediaSessionConstants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1093a<String, Integer> f29195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f29196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f29197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f29198g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f29199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaMetadata f29200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaDescriptionCompat f29201c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<MediaMetadataCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MediaMetadataCompat[] newArray(int i10) {
            return new MediaMetadataCompat[i10];
        }
    }

    static {
        C1093a<String, Integer> c1093a = new C1093a<>();
        f29195d = c1093a;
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
        f29196e = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f29197f = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f29198g = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new a();
    }

    public MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f29199a = bundle2;
        MediaSessionCompat.a(bundle2);
    }

    public final MediaDescriptionCompat a() {
        Bitmap bitmap;
        Uri uri;
        MediaDescriptionCompat mediaDescriptionCompat = this.f29201c;
        if (mediaDescriptionCompat != null) {
            return mediaDescriptionCompat;
        }
        Bundle bundle = this.f29199a;
        CharSequence charSequence = bundle.getCharSequence("android.media.metadata.MEDIA_ID");
        String string = charSequence != null ? charSequence.toString() : null;
        CharSequence[] charSequenceArr = new CharSequence[3];
        CharSequence charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(charSequence2)) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < 3) {
                String[] strArr = f29196e;
                if (i11 >= strArr.length) {
                    break;
                }
                int i12 = i11 + 1;
                CharSequence charSequence3 = bundle.getCharSequence(strArr[i11]);
                if (!TextUtils.isEmpty(charSequence3)) {
                    charSequenceArr[i10] = charSequence3;
                    i10++;
                }
                i11 = i12;
            }
        } else {
            charSequenceArr[0] = charSequence2;
            charSequenceArr[1] = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceArr[2] = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        }
        int i13 = 0;
        while (true) {
            String[] strArr2 = f29197f;
            if (i13 >= strArr2.length) {
                bitmap = null;
                break;
            }
            try {
                bitmap = (Bitmap) bundle.getParcelable(strArr2[i13]);
            } catch (Exception unused) {
                bitmap = null;
            }
            if (bitmap != null) {
                break;
            }
            i13++;
        }
        int i14 = 0;
        while (true) {
            String[] strArr3 = f29198g;
            if (i14 >= strArr3.length) {
                uri = null;
                break;
            }
            CharSequence charSequence4 = bundle.getCharSequence(strArr3[i14]);
            String string2 = charSequence4 != null ? charSequence4.toString() : null;
            if (!TextUtils.isEmpty(string2)) {
                uri = Uri.parse(string2);
                break;
            }
            i14++;
        }
        CharSequence charSequence5 = bundle.getCharSequence("android.media.metadata.MEDIA_URI");
        String string3 = charSequence5 != null ? charSequence5.toString() : null;
        Uri uri2 = !TextUtils.isEmpty(string3) ? Uri.parse(string3) : null;
        CharSequence charSequence6 = charSequenceArr[0];
        CharSequence charSequence7 = charSequenceArr[1];
        CharSequence charSequence8 = charSequenceArr[2];
        Bundle bundle2 = new Bundle();
        if (bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            bundle2.putLong("android.media.extra.BT_FOLDER_TYPE", bundle.getLong("android.media.metadata.BT_FOLDER_TYPE", 0L));
        }
        if (bundle.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle2.putLong(MediaSessionConstants.METADATA_KEY_IS_DOWNLOADED, bundle.getLong("android.media.metadata.DOWNLOAD_STATUS", 0L));
        }
        MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(string, charSequence6, charSequence7, charSequence8, bitmap, uri, !bundle2.isEmpty() ? bundle2 : null, uri2);
        this.f29201c = mediaDescriptionCompat2;
        return mediaDescriptionCompat2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f29199a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f29202a;

        public b() {
            this.f29202a = new Bundle();
        }

        public final void a(String str, String str2) {
            C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
            if (c1093a.containsKey(str) && c1093a.get(str).intValue() != 1) {
                throw new IllegalArgumentException(j.c("The ", str, " key cannot be used to put a String"));
            }
            this.f29202a.putCharSequence(str, str2);
        }

        public b(MediaMetadataCompat mediaMetadataCompat) {
            Bundle bundle = new Bundle(mediaMetadataCompat.f29199a);
            this.f29202a = bundle;
            MediaSessionCompat.a(bundle);
        }
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.f29199a = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }
}
