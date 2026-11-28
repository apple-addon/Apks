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
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006BW\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0004\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b$\u0010%R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010&\u0012\u0004\b'\u0010\u0006¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "Lcom/apple/android/music/data/onboarding/TastePreference;", "Landroid/os/Parcel;", "parcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "", "seen0", "id", "", "name", "score", "userPreference", "", "x", "y", "imageUri", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;IIDDLjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;Lek/b;Ldk/e;)V", "write$Self", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "getImageUri", "()Ljava/lang/String;", "Ljava/lang/String;", "getImageUri$annotations", "CREATOR", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class TastePreferenceLabel extends TastePreference {
    private String imageUri;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.android.music.data.onboarding.TastePreferenceLabel$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "newArray", "(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "Lbk/c;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18532V
    public static final class Companion implements Parcelable.Creator<TastePreferenceLabel> {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<TastePreferenceLabel> serializer() {
            return TastePreferenceLabel$$serializer.INSTANCE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceLabel createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new TastePreferenceLabel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceLabel[] newArray(int size) {
            return new TastePreferenceLabel[size];
        }
    }

    public /* synthetic */ TastePreferenceLabel(int i10, int i11, String str, int i12, int i13, double d10, double d11, String str2, C18558k0 c18558k0) {
        super(i10, i11, str, i12, i13, d10, d11, c18558k0);
        this.imageUri = (i10 & 64) == 0 ? null : str2;
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(TastePreferenceLabel self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        TastePreference.write$Self(self, output, serialDesc);
        if (!output.mo24452u0(serialDesc) && self.imageUri == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.imageUri);
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeString(this.imageUri);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TastePreferenceLabel(Parcel parcel) {
        super(parcel);
        C19981l.m26525g(parcel, "parcel");
        this.imageUri = parcel.readString();
    }

    public TastePreferenceLabel() {
    }

    private static /* synthetic */ void getImageUri$annotations() {
    }
}
