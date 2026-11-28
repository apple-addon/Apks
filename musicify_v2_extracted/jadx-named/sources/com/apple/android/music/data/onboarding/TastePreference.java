package com.apple.android.music.data.onboarding;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.playback.util.PlayerConstants;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18532V;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0017\u0018\u0000 <2\u00020\u0001:\u0002<=B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006BM\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0002\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%R\u001c\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\t\u0010&\u0012\u0004\b'\u0010\u0003R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010(\u0012\u0004\b,\u0010\u0003\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010+R(\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010&\u0012\u0004\b/\u0010\u0003\u001a\u0004\b-\u0010%\"\u0004\b.\u0010\u001fR(\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010&\u0012\u0004\b2\u0010\u0003\u001a\u0004\b0\u0010%\"\u0004\b1\u0010\u001fR(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u00103\u0012\u0004\b8\u0010\u0003\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u00103\u0012\u0004\b;\u0010\u0003\u001a\u0004\b9\u00105\"\u0004\b:\u00107¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreference;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "id", "", "name", "score", "userPreference", "", "x", "y", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;IIDDLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/data/onboarding/TastePreference;Lek/b;Ldk/e;)V", "getId", "()Ljava/lang/String;", "setId", "(I)V", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "I", "getId$annotations", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getName$annotations", "getScore", "setScore", "getScore$annotations", "getUserPreference", "setUserPreference", "getUserPreference$annotations", "D", "getX", "()D", "setX", "(D)V", "getX$annotations", "getY", "setY", "getY$annotations", "CREATOR", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class TastePreference implements Parcelable {
    private int id;
    private String name;
    private int score;
    private int userPreference;
    private double x;
    private double y;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.android.music.data.onboarding.TastePreference$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/data/onboarding/TastePreference;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreference;", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "newArray", "(I)[Lcom/apple/android/music/data/onboarding/TastePreference;", "Lbk/c;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18532V
    public static final class Companion implements Parcelable.Creator<TastePreference> {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<TastePreference> serializer() {
            return TastePreference$$serializer.INSTANCE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreference createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new TastePreference(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreference[] newArray(int size) {
            return new TastePreference[size];
        }
    }

    public /* synthetic */ TastePreference(int i10, int i11, String str, int i12, int i13, double d10, double d11, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i11;
        }
        if ((i10 & 2) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i10 & 4) == 0) {
            this.score = 0;
        } else {
            this.score = i12;
        }
        if ((i10 & 8) == 0) {
            this.userPreference = 0;
        } else {
            this.userPreference = i13;
        }
        if ((i10 & 16) == 0) {
            this.x = 0.0d;
        } else {
            this.x = d10;
        }
        if ((i10 & 32) == 0) {
            this.y = 0.0d;
        } else {
            this.y = d11;
        }
    }

    public static final /* synthetic */ void write$Self(TastePreference self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.id != 0) {
            output.mo3433Y(0, self.id, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.name);
        }
        if (output.mo24452u0(serialDesc) || self.score != 0) {
            output.mo3433Y(2, self.score, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.userPreference != 0) {
            output.mo3433Y(3, self.userPreference, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || Double.compare(self.x, 0.0d) != 0) {
            output.mo3430N(serialDesc, 4, self.x);
        }
        if (!output.mo24452u0(serialDesc) && Double.compare(self.y, 0.0d) == 0) {
            return;
        }
        output.mo3430N(serialDesc, 5, self.y);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getId() {
        return String.valueOf(this.id);
    }

    public final String getName() {
        return this.name;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getUserPreference() {
        return this.userPreference;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final void setId(int id2) {
        this.id = id2;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScore(int i10) {
        this.score = i10;
    }

    public final void setUserPreference(int i10) {
        this.userPreference = i10;
    }

    public final void setX(double d10) {
        this.x = d10;
    }

    public final void setY(double d10) {
        this.y = d10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeInt(this.score);
        dest.writeInt(this.userPreference);
        dest.writeDouble(this.x);
        dest.writeDouble(this.y);
    }

    public TastePreference() {
    }

    public TastePreference(Parcel parcel) {
        C19981l.m26525g(parcel, "parcel");
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.score = parcel.readInt();
        this.userPreference = parcel.readInt();
        this.x = parcel.readDouble();
        this.y = parcel.readDouble();
    }

    private static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getScore$annotations() {
    }

    public static /* synthetic */ void getUserPreference$annotations() {
    }

    public static /* synthetic */ void getX$annotations() {
    }

    public static /* synthetic */ void getY$annotations() {
    }
}
