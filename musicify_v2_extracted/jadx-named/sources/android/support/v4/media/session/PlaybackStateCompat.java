package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import p118F9.C1365k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C8584a();

    /* JADX INFO: renamed from: a */
    public final int f29667a;

    /* JADX INFO: renamed from: b */
    public final long f29668b;

    /* JADX INFO: renamed from: c */
    public final long f29669c;

    /* JADX INFO: renamed from: d */
    public final float f29670d;

    /* JADX INFO: renamed from: e */
    public final long f29671e;

    /* JADX INFO: renamed from: f */
    public final int f29672f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f29673g;

    /* JADX INFO: renamed from: h */
    public final long f29674h;

    /* JADX INFO: renamed from: j */
    public final ArrayList f29675j;

    /* JADX INFO: renamed from: k */
    public final long f29676k;

    /* JADX INFO: renamed from: l */
    public final Bundle f29677l;

    /* JADX INFO: renamed from: x */
    public PlaybackState f29678x;

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8584a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8585b {
        /* JADX INFO: renamed from: a */
        public static void m11161a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        /* JADX INFO: renamed from: b */
        public static PlaybackState.CustomAction m11162b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: c */
        public static PlaybackState m11163c(PlaybackState.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: d */
        public static PlaybackState.Builder m11164d() {
            return new PlaybackState.Builder();
        }

        /* JADX INFO: renamed from: e */
        public static PlaybackState.CustomAction.Builder m11165e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        /* JADX INFO: renamed from: f */
        public static String m11166f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        /* JADX INFO: renamed from: g */
        public static long m11167g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        /* JADX INFO: renamed from: h */
        public static long m11168h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        /* JADX INFO: renamed from: i */
        public static long m11169i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        /* JADX INFO: renamed from: j */
        public static List<PlaybackState.CustomAction> m11170j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        /* JADX INFO: renamed from: k */
        public static CharSequence m11171k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        /* JADX INFO: renamed from: l */
        public static Bundle m11172l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        /* JADX INFO: renamed from: m */
        public static int m11173m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        /* JADX INFO: renamed from: n */
        public static long m11174n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        /* JADX INFO: renamed from: o */
        public static CharSequence m11175o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        /* JADX INFO: renamed from: p */
        public static float m11176p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        /* JADX INFO: renamed from: q */
        public static long m11177q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        /* JADX INFO: renamed from: r */
        public static int m11178r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        /* JADX INFO: renamed from: s */
        public static void m11179s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        /* JADX INFO: renamed from: t */
        public static void m11180t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        /* JADX INFO: renamed from: u */
        public static void m11181u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        /* JADX INFO: renamed from: v */
        public static void m11182v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        /* JADX INFO: renamed from: w */
        public static void m11183w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* JADX INFO: renamed from: x */
        public static void m11184x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8586c {
        /* JADX INFO: renamed from: a */
        public static Bundle m11185a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        /* JADX INFO: renamed from: b */
        public static void m11186b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8587d {

        /* JADX INFO: renamed from: b */
        public int f29685b;

        /* JADX INFO: renamed from: c */
        public long f29686c;

        /* JADX INFO: renamed from: d */
        public float f29687d;

        /* JADX INFO: renamed from: e */
        public long f29688e;

        /* JADX INFO: renamed from: f */
        public long f29689f;

        /* JADX INFO: renamed from: a */
        public final ArrayList f29684a = new ArrayList();

        /* JADX INFO: renamed from: g */
        public final long f29690g = -1;

        /* JADX INFO: renamed from: a */
        public final PlaybackStateCompat m11187a() {
            return new PlaybackStateCompat(this.f29685b, this.f29686c, 0L, this.f29687d, this.f29688e, 0, null, this.f29689f, this.f29684a, this.f29690g, null);
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, ArrayList arrayList, long j14, Bundle bundle) {
        this.f29667a = i10;
        this.f29668b = j10;
        this.f29669c = j11;
        this.f29670d = f10;
        this.f29671e = j12;
        this.f29672f = i11;
        this.f29673g = charSequence;
        this.f29674h = j13;
        this.f29675j = new ArrayList(arrayList);
        this.f29676k = j14;
        this.f29677l = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStateCompat m11160a(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> listM11170j = C8585b.m11170j(playbackState);
        if (listM11170j != null) {
            ArrayList arrayList2 = new ArrayList(listM11170j.size());
            for (PlaybackState.CustomAction customAction2 : listM11170j) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle bundleM11172l = C8585b.m11172l(customAction3);
                    MediaSessionCompat.m11105a(bundleM11172l);
                    customAction = new CustomAction(C8585b.m11166f(customAction3), C8585b.m11175o(customAction3), C8585b.m11173m(customAction3), bundleM11172l);
                    customAction.f29683e = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle bundleM11185a = C8586c.m11185a(playbackState);
        MediaSessionCompat.m11105a(bundleM11185a);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(C8585b.m11178r(playbackState), C8585b.m11177q(playbackState), C8585b.m11169i(playbackState), C8585b.m11176p(playbackState), C8585b.m11167g(playbackState), 0, C8585b.m11171k(playbackState), C8585b.m11174n(playbackState), arrayList, C8585b.m11168h(playbackState), bundleM11185a);
        playbackStateCompat.f29678x = playbackState;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f29667a);
        sb2.append(", position=");
        sb2.append(this.f29668b);
        sb2.append(", buffered position=");
        sb2.append(this.f29669c);
        sb2.append(", speed=");
        sb2.append(this.f29670d);
        sb2.append(", updated=");
        sb2.append(this.f29674h);
        sb2.append(", actions=");
        sb2.append(this.f29671e);
        sb2.append(", error code=");
        sb2.append(this.f29672f);
        sb2.append(", error message=");
        sb2.append(this.f29673g);
        sb2.append(", custom actions=");
        sb2.append(this.f29675j);
        sb2.append(", active item id=");
        return C1365k.m2298b(this.f29676k, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29667a);
        parcel.writeLong(this.f29668b);
        parcel.writeFloat(this.f29670d);
        parcel.writeLong(this.f29674h);
        parcel.writeLong(this.f29669c);
        parcel.writeLong(this.f29671e);
        TextUtils.writeToParcel(this.f29673g, parcel, i10);
        parcel.writeTypedList(this.f29675j);
        parcel.writeLong(this.f29676k);
        parcel.writeBundle(this.f29677l);
        parcel.writeInt(this.f29672f);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C8583a();

        /* JADX INFO: renamed from: a */
        public final String f29679a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f29680b;

        /* JADX INFO: renamed from: c */
        public final int f29681c;

        /* JADX INFO: renamed from: d */
        public final Bundle f29682d;

        /* JADX INFO: renamed from: e */
        public PlaybackState.CustomAction f29683e;

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        /* JADX INFO: compiled from: MusicApp */
        public class C8583a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public final CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f29679a = str;
            this.f29680b = charSequence;
            this.f29681c = i10;
            this.f29682d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f29680b) + ", mIcon=" + this.f29681c + ", mExtras=" + this.f29682d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f29679a);
            TextUtils.writeToParcel(this.f29680b, parcel, i10);
            parcel.writeInt(this.f29681c);
            parcel.writeBundle(this.f29682d);
        }

        public CustomAction(Parcel parcel) {
            this.f29679a = parcel.readString();
            this.f29680b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f29681c = parcel.readInt();
            this.f29682d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f29667a = parcel.readInt();
        this.f29668b = parcel.readLong();
        this.f29670d = parcel.readFloat();
        this.f29674h = parcel.readLong();
        this.f29669c = parcel.readLong();
        this.f29671e = parcel.readLong();
        this.f29673g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f29675j = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f29676k = parcel.readLong();
        this.f29677l = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f29672f = parcel.readInt();
    }
}
