package K4;

import C3.d0;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f10673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f10674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f10675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f10676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f10677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f10678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f10679h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Uri f10680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaDescription f10681k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<y> {
        @Override // android.os.Parcelable.Creator
        public final y createFromParcel(Parcel parcel) {
            return y.a((MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final y[] newArray(int i10) {
            return new y[i10];
        }
    }

    public y(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f10672a = str;
        this.f10673b = charSequence;
        this.f10674c = charSequence2;
        this.f10675d = charSequence3;
        this.f10676e = bitmap;
        this.f10678g = uri;
        this.f10679h = bundle;
        this.f10680j = uri2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    public static y a(MediaDescription mediaDescription) {
        Uri mediaUri;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle bundleN = d0.n(mediaDescription.getExtras());
        if (bundleN != null) {
            bundleN = new Bundle(bundleN);
        }
        Bundle bundle = null;
        if (bundleN != null) {
            mediaUri = (Uri) bundleN.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (mediaUri != null) {
                if (!bundleN.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleN.size() != 2) {
                    bundleN.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleN.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            if (mediaUri == null) {
                mediaUri = mediaDescription.getMediaUri();
            }
            y yVar = new y(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
            yVar.f10681k = mediaDescription;
            return yVar;
        }
        mediaUri = null;
        bundle = bundleN;
        if (mediaUri == null) {
            mediaUri = mediaDescription.getMediaUri();
        }
        y yVar2 = new y(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
        yVar2.f10681k = mediaDescription;
        return yVar2;
    }

    public final MediaDescription b() {
        MediaDescription mediaDescription = this.f10681k;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f10672a);
        builder.setTitle(this.f10673b);
        builder.setSubtitle(this.f10674c);
        builder.setDescription(this.f10675d);
        builder.setIconBitmap(this.f10676e);
        builder.setIconUri(this.f10678g);
        builder.setExtras(this.f10679h);
        builder.setMediaUri(this.f10680j);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f10681k = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f10673b) + ", " + ((Object) this.f10674c) + ", " + ((Object) this.f10675d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        b().writeToParcel(parcel, i10);
    }
}
