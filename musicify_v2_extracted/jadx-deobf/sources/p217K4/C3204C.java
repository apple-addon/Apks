package p217K4;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import p047C3.C0519d0;
import p118F9.C1365k;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: K4.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C3204C implements Parcelable {
    public static final Parcelable.Creator<C3204C> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f10628a;

    /* JADX INFO: renamed from: b */
    public final long f10629b;

    /* JADX INFO: renamed from: c */
    public final long f10630c;

    /* JADX INFO: renamed from: d */
    public final float f10631d;

    /* JADX INFO: renamed from: e */
    public final long f10632e;

    /* JADX INFO: renamed from: f */
    public final int f10633f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f10634g;

    /* JADX INFO: renamed from: h */
    public final long f10635h;

    /* JADX INFO: renamed from: j */
    public final AbstractCollection f10636j;

    /* JADX INFO: renamed from: k */
    public final long f10637k;

    /* JADX INFO: renamed from: l */
    public final Bundle f10638l;

    /* JADX INFO: renamed from: x */
    public PlaybackState f10639x;

    /* JADX INFO: renamed from: K4.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C3204C> {
        @Override // android.os.Parcelable.Creator
        public final C3204C createFromParcel(Parcel parcel) {
            return new C3204C(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C3204C[] newArray(int i10) {
            return new C3204C[i10];
        }
    }

    public C3204C(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, ArrayList arrayList, long j14, Bundle bundle) {
        AbstractCollection arrayList2;
        this.f10628a = i10;
        this.f10629b = j10;
        this.f10630c = j11;
        this.f10631d = f10;
        this.f10632e = j12;
        this.f10633f = i11;
        this.f10634g = charSequence;
        this.f10635h = j13;
        if (arrayList == null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            arrayList2 = C6809l0.f23112e;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.f10636j = arrayList2;
        this.f10637k = j14;
        this.f10638l = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static C3204C m5054a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    b bVar = new b(customAction.getAction(), customAction.getName(), customAction.getIcon(), C0519d0.m1000n(customAction.getExtras()));
                    bVar.f10644e = customAction;
                    arrayList.add(bVar);
                }
            }
        }
        C3204C c3204c = new C3204C(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), C0519d0.m1000n(playbackState.getExtras()));
        c3204c.f10639x = playbackState;
        return c3204c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f10628a);
        sb2.append(", position=");
        sb2.append(this.f10629b);
        sb2.append(", buffered position=");
        sb2.append(this.f10630c);
        sb2.append(", speed=");
        sb2.append(this.f10631d);
        sb2.append(", updated=");
        sb2.append(this.f10635h);
        sb2.append(", actions=");
        sb2.append(this.f10632e);
        sb2.append(", error code=");
        sb2.append(this.f10633f);
        sb2.append(", error message=");
        sb2.append(this.f10634g);
        sb2.append(", custom actions=");
        sb2.append(this.f10636j);
        sb2.append(", active item id=");
        return C1365k.m2298b(this.f10637k, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10628a);
        parcel.writeLong(this.f10629b);
        parcel.writeFloat(this.f10631d);
        parcel.writeLong(this.f10635h);
        parcel.writeLong(this.f10630c);
        parcel.writeLong(this.f10632e);
        TextUtils.writeToParcel(this.f10634g, parcel, i10);
        parcel.writeTypedList(this.f10636j);
        parcel.writeLong(this.f10637k);
        parcel.writeBundle(this.f10638l);
        parcel.writeInt(this.f10633f);
    }

    /* JADX INFO: renamed from: K4.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final String f10640a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f10641b;

        /* JADX INFO: renamed from: c */
        public final int f10642c;

        /* JADX INFO: renamed from: d */
        public final Bundle f10643d;

        /* JADX INFO: renamed from: e */
        public PlaybackState.CustomAction f10644e;

        /* JADX INFO: renamed from: K4.C$b$a */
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
            this.f10640a = str;
            this.f10641b = charSequence;
            this.f10642c = i10;
            this.f10643d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f10641b) + ", mIcon=" + this.f10642c + ", mExtras=" + this.f10643d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f10640a);
            TextUtils.writeToParcel(this.f10641b, parcel, i10);
            parcel.writeInt(this.f10642c);
            parcel.writeBundle(this.f10643d);
        }

        public b(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            this.f10640a = string;
            CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            charSequence.getClass();
            this.f10641b = charSequence;
            this.f10642c = parcel.readInt();
            this.f10643d = parcel.readBundle(C3202A.class.getClassLoader());
        }
    }

    public C3204C(Parcel parcel) {
        this.f10628a = parcel.readInt();
        this.f10629b = parcel.readLong();
        this.f10631d = parcel.readFloat();
        this.f10635h = parcel.readLong();
        this.f10630c = parcel.readLong();
        this.f10632e = parcel.readLong();
        this.f10634g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection abstractCollectionCreateTypedArrayList = parcel.createTypedArrayList(b.CREATOR);
        if (abstractCollectionCreateTypedArrayList == null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            abstractCollectionCreateTypedArrayList = C6809l0.f23112e;
        }
        this.f10636j = abstractCollectionCreateTypedArrayList;
        this.f10637k = parcel.readLong();
        this.f10638l = parcel.readBundle(C3202A.class.getClassLoader());
        this.f10633f = parcel.readInt();
    }
}
