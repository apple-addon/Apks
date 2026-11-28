package com.apple.android.music.data.onboarding;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.playback.util.PlayerConstants;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.InterfaceC18532V;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p524Z6.C8236c;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002%&B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B+\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0003\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00152\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010#\u0012\u0004\b$\u0010\u0004¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "LZ6/c;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "labels", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;Lek/b;Ldk/e;)V", "write$Self", "getLabels", "()Ljava/util/List;", "setLabels", "(Ljava/util/List;)V", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/util/List;", "getLabels$annotations", "CREATOR", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class TastePreferenceLabels extends C8236c implements Parcelable {
    private List<TastePreferenceLabel> labels;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC10091c<Object>[] $childSerializers = {new C18545e(TastePreferenceLabel$$serializer.INSTANCE)};

    /* JADX INFO: renamed from: com.apple.android.music.data.onboarding.TastePreferenceLabels$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "newArray", "(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "Lbk/c;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18532V
    public static final class Companion implements Parcelable.Creator<TastePreferenceLabels> {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<TastePreferenceLabels> serializer() {
            return TastePreferenceLabels$$serializer.INSTANCE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceLabels createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new TastePreferenceLabels(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceLabels[] newArray(int size) {
            return new TastePreferenceLabels[size];
        }
    }

    public /* synthetic */ TastePreferenceLabels(int i10, List list, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.labels = null;
        } else {
            this.labels = list;
        }
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(TastePreferenceLabels self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (!output.mo24452u0(serialDesc) && self.labels == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.labels);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<TastePreferenceLabel> getLabels() {
        return this.labels;
    }

    public final void setLabels(List<TastePreferenceLabel> labels) {
        this.labels = labels;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        dest.writeTypedList(this.labels);
        Object obj = this.status;
        dest.writeString(obj instanceof String ? (String) obj : null);
    }

    public TastePreferenceLabels() {
    }

    public TastePreferenceLabels(Parcel parcel) {
        C19981l.m26525g(parcel, "parcel");
        this.labels = parcel.createTypedArrayList(TastePreferenceLabel.INSTANCE);
        this.status = parcel.readString();
    }

    private static /* synthetic */ void getLabels$annotations() {
    }
}
