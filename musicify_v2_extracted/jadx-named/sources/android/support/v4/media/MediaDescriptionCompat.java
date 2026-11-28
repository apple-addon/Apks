package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C8560a();

    /* JADX INFO: renamed from: a */
    public final String f29602a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f29603b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f29604c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f29605d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f29606e;

    /* JADX INFO: renamed from: f */
    public final Uri f29607f;

    /* JADX INFO: renamed from: g */
    public final Bundle f29608g;

    /* JADX INFO: renamed from: h */
    public final Uri f29609h;

    /* JADX INFO: renamed from: j */
    public MediaDescription f29610j;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8560a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m11054a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8561b {
        /* JADX INFO: renamed from: a */
        public static MediaDescription m11055a(MediaDescription.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: b */
        public static MediaDescription.Builder m11056b() {
            return new MediaDescription.Builder();
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m11057c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        /* JADX INFO: renamed from: d */
        public static Bundle m11058d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        /* JADX INFO: renamed from: e */
        public static Bitmap m11059e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        /* JADX INFO: renamed from: f */
        public static Uri m11060f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        /* JADX INFO: renamed from: g */
        public static String m11061g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        /* JADX INFO: renamed from: h */
        public static CharSequence m11062h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        /* JADX INFO: renamed from: i */
        public static CharSequence m11063i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        /* JADX INFO: renamed from: j */
        public static void m11064j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* JADX INFO: renamed from: k */
        public static void m11065k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* JADX INFO: renamed from: l */
        public static void m11066l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        /* JADX INFO: renamed from: m */
        public static void m11067m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        /* JADX INFO: renamed from: n */
        public static void m11068n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        /* JADX INFO: renamed from: o */
        public static void m11069o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* JADX INFO: renamed from: p */
        public static void m11070p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8562c {
        /* JADX INFO: renamed from: a */
        public static Uri m11071a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        /* JADX INFO: renamed from: b */
        public static void m11072b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f29602a = str;
        this.f29603b = charSequence;
        this.f29604c = charSequence2;
        this.f29605d = charSequence3;
        this.f29606e = bitmap;
        this.f29607f = uri;
        this.f29608g = bundle;
        this.f29609h = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m11054a(Object obj) {
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String strM11061g = C8561b.m11061g(mediaDescription);
        CharSequence charSequenceM11063i = C8561b.m11063i(mediaDescription);
        CharSequence charSequenceM11062h = C8561b.m11062h(mediaDescription);
        CharSequence charSequenceM11057c = C8561b.m11057c(mediaDescription);
        Bitmap bitmapM11059e = C8561b.m11059e(mediaDescription);
        Uri uriM11060f = C8561b.m11060f(mediaDescription);
        Bundle bundleM11058d = C8561b.m11058d(mediaDescription);
        if (bundleM11058d != null) {
            MediaSessionCompat.m11105a(bundleM11058d);
            try {
                bundleM11058d.isEmpty();
            } catch (BadParcelableException unused) {
                bundleM11058d = null;
            }
        }
        Uri uriM11071a = bundleM11058d != null ? (Uri) bundleM11058d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uriM11071a == null) {
            bundle = bundleM11058d;
        } else if (bundleM11058d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleM11058d.size() == 2) {
            bundle = null;
        } else {
            bundleM11058d.remove("android.support.v4.media.description.MEDIA_URI");
            bundleM11058d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleM11058d;
        }
        if (uriM11071a == null) {
            uriM11071a = C8562c.m11071a(mediaDescription);
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strM11061g, charSequenceM11063i, charSequenceM11062h, charSequenceM11057c, bitmapM11059e, uriM11060f, bundle, uriM11071a);
        mediaDescriptionCompat.f29610j = mediaDescription;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f29603b) + ", " + ((Object) this.f29604c) + ", " + ((Object) this.f29605d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        MediaDescription mediaDescriptionM11055a = this.f29610j;
        if (mediaDescriptionM11055a == null) {
            MediaDescription.Builder builderM11056b = C8561b.m11056b();
            C8561b.m11068n(builderM11056b, this.f29602a);
            C8561b.m11070p(builderM11056b, this.f29603b);
            C8561b.m11069o(builderM11056b, this.f29604c);
            C8561b.m11064j(builderM11056b, this.f29605d);
            C8561b.m11066l(builderM11056b, this.f29606e);
            C8561b.m11067m(builderM11056b, this.f29607f);
            C8561b.m11065k(builderM11056b, this.f29608g);
            C8562c.m11072b(builderM11056b, this.f29609h);
            mediaDescriptionM11055a = C8561b.m11055a(builderM11056b);
            this.f29610j = mediaDescriptionM11055a;
        }
        mediaDescriptionM11055a.writeToParcel(parcel, i10);
    }
}
