package android.support.v4.media.session;

import F9.k;
import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f29257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f29258h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f29259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f29260k;
    public final Bundle l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PlaybackState f29261x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        public static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        public static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        public static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        public static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        public static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        public static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        public static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        public static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        public static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        public static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        public static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        public static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        public static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        public static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        public static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        public static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        public static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        public static void s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        public static void t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        public static void u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        public static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        public static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static void x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        public static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f29270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f29271e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f29272f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f29267a = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f29273g = -1;

        public final PlaybackStateCompat a() {
            return new PlaybackStateCompat(this.f29268b, this.f29269c, 0L, this.f29270d, this.f29271e, 0, null, this.f29272f, this.f29267a, this.f29273g, null);
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, ArrayList arrayList, long j14, Bundle bundle) {
        this.f29251a = i10;
        this.f29252b = j10;
        this.f29253c = j11;
        this.f29254d = f10;
        this.f29255e = j12;
        this.f29256f = i11;
        this.f29257g = charSequence;
        this.f29258h = j13;
        this.f29259j = new ArrayList(arrayList);
        this.f29260k = j14;
        this.l = bundle;
    }

    public static PlaybackStateCompat a(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> listJ = b.j(playbackState);
        if (listJ != null) {
            ArrayList arrayList2 = new ArrayList(listJ.size());
            for (PlaybackState.CustomAction customAction2 : listJ) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle bundleL = b.l(customAction3);
                    MediaSessionCompat.a(bundleL);
                    customAction = new CustomAction(b.f(customAction3), b.o(customAction3), b.m(customAction3), bundleL);
                    customAction.f29266e = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle bundleA = c.a(playbackState);
        MediaSessionCompat.a(bundleA);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundleA);
        playbackStateCompat.f29261x = playbackState;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f29251a);
        sb2.append(", position=");
        sb2.append(this.f29252b);
        sb2.append(", buffered position=");
        sb2.append(this.f29253c);
        sb2.append(", speed=");
        sb2.append(this.f29254d);
        sb2.append(", updated=");
        sb2.append(this.f29258h);
        sb2.append(", actions=");
        sb2.append(this.f29255e);
        sb2.append(", error code=");
        sb2.append(this.f29256f);
        sb2.append(", error message=");
        sb2.append(this.f29257g);
        sb2.append(", custom actions=");
        sb2.append(this.f29259j);
        sb2.append(", active item id=");
        return k.b(this.f29260k, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29251a);
        parcel.writeLong(this.f29252b);
        parcel.writeFloat(this.f29254d);
        parcel.writeLong(this.f29258h);
        parcel.writeLong(this.f29253c);
        parcel.writeLong(this.f29255e);
        TextUtils.writeToParcel(this.f29257g, parcel, i10);
        parcel.writeTypedList(this.f29259j);
        parcel.writeLong(this.f29260k);
        parcel.writeBundle(this.l);
        parcel.writeInt(this.f29256f);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f29263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f29265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PlaybackState.CustomAction f29266e;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<CustomAction> {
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
            this.f29262a = str;
            this.f29263b = charSequence;
            this.f29264c = i10;
            this.f29265d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f29263b) + ", mIcon=" + this.f29264c + ", mExtras=" + this.f29265d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f29262a);
            TextUtils.writeToParcel(this.f29263b, parcel, i10);
            parcel.writeInt(this.f29264c);
            parcel.writeBundle(this.f29265d);
        }

        public CustomAction(Parcel parcel) {
            this.f29262a = parcel.readString();
            this.f29263b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f29264c = parcel.readInt();
            this.f29265d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f29251a = parcel.readInt();
        this.f29252b = parcel.readLong();
        this.f29254d = parcel.readFloat();
        this.f29258h = parcel.readLong();
        this.f29253c = parcel.readLong();
        this.f29255e = parcel.readLong();
        this.f29257g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f29259j = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f29260k = parcel.readLong();
        this.l = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f29256f = parcel.readInt();
    }
}
