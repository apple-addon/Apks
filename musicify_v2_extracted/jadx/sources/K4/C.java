package K4;

import C3.d0;
import Uf.l0;
import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C implements Parcelable {
    public static final Parcelable.Creator<C> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f10513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10514h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractCollection f10515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f10516k;
    public final Bundle l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PlaybackState f10517x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C> {
        @Override // android.os.Parcelable.Creator
        public final C createFromParcel(Parcel parcel) {
            return new C(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C[] newArray(int i10) {
            return new C[i10];
        }
    }

    public C(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, ArrayList arrayList, long j14, Bundle bundle) {
        AbstractCollection arrayList2;
        this.f10507a = i10;
        this.f10508b = j10;
        this.f10509c = j11;
        this.f10510d = f10;
        this.f10511e = j12;
        this.f10512f = i11;
        this.f10513g = charSequence;
        this.f10514h = j13;
        if (arrayList == null) {
            Uf.E.b bVar = Uf.E.f22670b;
            arrayList2 = l0.f22820e;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.f10515j = arrayList2;
        this.f10516k = j14;
        this.l = bundle;
    }

    public static C a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    b bVar = new b(customAction.getAction(), customAction.getName(), customAction.getIcon(), d0.n(customAction.getExtras()));
                    bVar.f10522e = customAction;
                    arrayList.add(bVar);
                }
            }
        }
        C c10 = new C(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), d0.n(playbackState.getExtras()));
        c10.f10517x = playbackState;
        return c10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f10507a);
        sb2.append(", position=");
        sb2.append(this.f10508b);
        sb2.append(", buffered position=");
        sb2.append(this.f10509c);
        sb2.append(", speed=");
        sb2.append(this.f10510d);
        sb2.append(", updated=");
        sb2.append(this.f10514h);
        sb2.append(", actions=");
        sb2.append(this.f10511e);
        sb2.append(", error code=");
        sb2.append(this.f10512f);
        sb2.append(", error message=");
        sb2.append(this.f10513g);
        sb2.append(", custom actions=");
        sb2.append(this.f10515j);
        sb2.append(", active item id=");
        return F9.k.b(this.f10516k, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10507a);
        parcel.writeLong(this.f10508b);
        parcel.writeFloat(this.f10510d);
        parcel.writeLong(this.f10514h);
        parcel.writeLong(this.f10509c);
        parcel.writeLong(this.f10511e);
        TextUtils.writeToParcel(this.f10513g, parcel, i10);
        parcel.writeTypedList(this.f10515j);
        parcel.writeLong(this.f10516k);
        parcel.writeBundle(this.l);
        parcel.writeInt(this.f10512f);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f10519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f10521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PlaybackState.CustomAction f10522e;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f10518a = str;
            this.f10519b = charSequence;
            this.f10520c = i10;
            this.f10521d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f10519b) + ", mIcon=" + this.f10520c + ", mExtras=" + this.f10521d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f10518a);
            TextUtils.writeToParcel(this.f10519b, parcel, i10);
            parcel.writeInt(this.f10520c);
            parcel.writeBundle(this.f10521d);
        }

        public b(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            this.f10518a = string;
            CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            charSequence.getClass();
            this.f10519b = charSequence;
            this.f10520c = parcel.readInt();
            this.f10521d = parcel.readBundle(A.class.getClassLoader());
        }
    }

    public C(Parcel parcel) {
        this.f10507a = parcel.readInt();
        this.f10508b = parcel.readLong();
        this.f10510d = parcel.readFloat();
        this.f10514h = parcel.readLong();
        this.f10509c = parcel.readLong();
        this.f10511e = parcel.readLong();
        this.f10513g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection abstractCollectionCreateTypedArrayList = parcel.createTypedArrayList(b.CREATOR);
        if (abstractCollectionCreateTypedArrayList == null) {
            Uf.E.b bVar = Uf.E.f22670b;
            abstractCollectionCreateTypedArrayList = l0.f22820e;
        }
        this.f10515j = abstractCollectionCreateTypedArrayList;
        this.f10516k = parcel.readLong();
        this.l = parcel.readBundle(A.class.getClassLoader());
        this.f10512f = parcel.readInt();
    }
}
