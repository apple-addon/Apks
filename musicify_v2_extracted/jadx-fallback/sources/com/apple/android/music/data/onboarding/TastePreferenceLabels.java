package com.apple.android.music.data.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002%&B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B+\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0003\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00152\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010#\u0012\u0004\b$\u0010\u0004¨\u0006'"}, d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "LZ6/c;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "labels", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;Lek/b;Ldk/e;)V", "write$Self", "getLabels", "()Ljava/util/List;", "setLabels", "(Ljava/util/List;)V", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/util/List;", "getLabels$annotations", "CREATOR", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class TastePreferenceLabels extends Z6.c implements android.os.Parcelable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.data.onboarding.TastePreferenceLabels.CREATOR CREATOR = null;
    private java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> labels;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "", "size", "", "newArray", "(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;", "Lbk/c;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @fk.V
    public static final class CREATOR implements android.os.Parcelable.Creator<com.apple.android.music.data.onboarding.TastePreferenceLabels> {
        private CREATOR() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ CREATOR(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.data.onboarding.TastePreferenceLabels createFromParcel(android.os.Parcel r1) {
                r0 = this;
                java.lang.String r0 = "parcel"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.data.onboarding.TastePreferenceLabels r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabels
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.onboarding.TastePreferenceLabels createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabels r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.data.onboarding.TastePreferenceLabels[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabels[] r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabels[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.onboarding.TastePreferenceLabels[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabels[] r0 = r0.newArray(r1)
                return r0
        }

        public final p044bk.c<com.apple.android.music.data.onboarding.TastePreferenceLabels> serializer() {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabels$$serializer r0 = com.apple.android.music.data.onboarding.TastePreferenceLabels$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.data.onboarding.TastePreferenceLabels$CREATOR r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabels$CREATOR
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.onboarding.TastePreferenceLabels.CREATOR = r0
            r0 = 8
            com.apple.android.music.data.onboarding.TastePreferenceLabels.$stable = r0
            fk.e r0 = new fk.e
            com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer r1 = com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.INSTANCE
            r0.<init>(r1)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.data.onboarding.TastePreferenceLabels.$childSerializers = r1
            return
    }

    public TastePreferenceLabels() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ TastePreferenceLabels(int r1, java.util.List r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.labels = r1
            return
        Lb:
            r0.labels = r2
            return
    }

    public TastePreferenceLabels(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            com.apple.android.music.data.onboarding.TastePreferenceLabel$CREATOR r0 = com.apple.android.music.data.onboarding.TastePreferenceLabel.CREATOR
            java.util.ArrayList r0 = r2.createTypedArrayList(r0)
            r1.labels = r0
            java.lang.String r2 = r2.readString()
            r1.status = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.data.onboarding.TastePreferenceLabels.$childSerializers
            return r0
    }

    private static /* synthetic */ void getLabels$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.data.onboarding.TastePreferenceLabels r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.data.onboarding.TastePreferenceLabels.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> r1 = r2.labels
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> r2 = r2.labels
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> getLabels() {
            r0 = this;
            java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> r0 = r0.labels
            return r0
    }

    public final void setLabels(java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> r1) {
            r0 = this;
            r0.labels = r1
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "dest"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.List<com.apple.android.music.data.onboarding.TastePreferenceLabel> r2 = r0.labels
            r1.writeTypedList(r2)
            java.lang.Object r0 = r0.status
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L13
            java.lang.String r0 = (java.lang.String) r0
            goto L14
        L13:
            r0 = 0
        L14:
            r1.writeString(r0)
            return
    }
}
