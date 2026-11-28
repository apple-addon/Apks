package p217K4;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p047C3.C0519d0;

/* JADX INFO: renamed from: K4.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C3232y implements Parcelable {
    public static final Parcelable.Creator<C3232y> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final String f10794a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f10795b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f10796c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f10797d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f10798e;

    /* JADX INFO: renamed from: f */
    public byte[] f10799f;

    /* JADX INFO: renamed from: g */
    public final Uri f10800g;

    /* JADX INFO: renamed from: h */
    public final Bundle f10801h;

    /* JADX INFO: renamed from: j */
    public final Uri f10802j;

    /* JADX INFO: renamed from: k */
    public MediaDescription f10803k;

    /* JADX INFO: renamed from: K4.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C3232y> {
        @Override // android.os.Parcelable.Creator
        public final C3232y createFromParcel(Parcel parcel) {
            return C3232y.m5090a((MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final C3232y[] newArray(int i10) {
            return new C3232y[i10];
        }
    }

    public C3232y(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f10794a = str;
        this.f10795b = charSequence;
        this.f10796c = charSequence2;
        this.f10797d = charSequence3;
        this.f10798e = bitmap;
        this.f10800g = uri;
        this.f10801h = bundle;
        this.f10802j = uri2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX INFO: renamed from: a */
    public static C3232y m5090a(MediaDescription mediaDescription) {
        Uri mediaUri;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle bundleM1000n = C0519d0.m1000n(mediaDescription.getExtras());
        if (bundleM1000n != null) {
            bundleM1000n = new Bundle(bundleM1000n);
        }
        Bundle bundle = null;
        if (bundleM1000n != null) {
            mediaUri = (Uri) bundleM1000n.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (mediaUri != null) {
                if (!bundleM1000n.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleM1000n.size() != 2) {
                    bundleM1000n.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleM1000n.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            if (mediaUri == null) {
                mediaUri = mediaDescription.getMediaUri();
            }
            C3232y c3232y = new C3232y(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
            c3232y.f10803k = mediaDescription;
            return c3232y;
        }
        mediaUri = null;
        bundle = bundleM1000n;
        if (mediaUri == null) {
            mediaUri = mediaDescription.getMediaUri();
        }
        C3232y c3232y2 = new C3232y(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
        c3232y2.f10803k = mediaDescription;
        return c3232y2;
    }

    /* JADX INFO: renamed from: b */
    public final MediaDescription m5091b() {
        MediaDescription mediaDescription = this.f10803k;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f10794a);
        builder.setTitle(this.f10795b);
        builder.setSubtitle(this.f10796c);
        builder.setDescription(this.f10797d);
        builder.setIconBitmap(this.f10798e);
        builder.setIconUri(this.f10800g);
        builder.setExtras(this.f10801h);
        builder.setMediaUri(this.f10802j);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f10803k = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f10795b) + ", " + ((Object) this.f10796c) + ", " + ((Object) this.f10797d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        m5091b().writeToParcel(parcel, i10);
    }
}
