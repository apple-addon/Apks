package com.apple.android.music.data.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006BW\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0004\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b$\u0010%R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010&\u0012\u0004\b'\u0010\u0006¨\u0006*"}, d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "Lcom/apple/android/music/data/onboarding/TastePreference;", "Landroid/os/Parcel;", "parcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "", "seen0", "id", "", "name", "score", "userPreference", "", "x", "y", "imageUri", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;IIDDLjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;Lek/b;Ldk/e;)V", "write$Self", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "getImageUri", "()Ljava/lang/String;", "Ljava/lang/String;", "getImageUri$annotations", "CREATOR", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class TastePreferenceLabel extends com.apple.android.music.data.onboarding.TastePreference {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.onboarding.TastePreferenceLabel.CREATOR CREATOR = null;
    private java.lang.String imageUri;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "", "size", "", "newArray", "(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "Lbk/c;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @fk.V
    public static final class CREATOR implements android.os.Parcelable.Creator<com.apple.android.music.data.onboarding.TastePreferenceLabel> {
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
        public com.apple.android.music.data.onboarding.TastePreferenceLabel createFromParcel(android.os.Parcel r1) {
                r0 = this;
                java.lang.String r0 = "parcel"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.data.onboarding.TastePreferenceLabel r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabel
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.onboarding.TastePreferenceLabel createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabel r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.data.onboarding.TastePreferenceLabel[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabel[] r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabel[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.data.onboarding.TastePreferenceLabel[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabel[] r0 = r0.newArray(r1)
                return r0
        }

        public final p044bk.c<com.apple.android.music.data.onboarding.TastePreferenceLabel> serializer() {
                r0 = this;
                com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer r0 = com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.data.onboarding.TastePreferenceLabel$CREATOR r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabel$CREATOR
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.onboarding.TastePreferenceLabel.CREATOR = r0
            r0 = 8
            com.apple.android.music.data.onboarding.TastePreferenceLabel.$stable = r0
            return
    }

    public TastePreferenceLabel() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ TastePreferenceLabel(int r12, int r13, java.lang.String r14, int r15, int r16, double r17, double r19, java.lang.String r21, fk.k0 r22) {
            r11 = this;
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r10 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10)
            r12 = r12 & 64
            if (r12 != 0) goto L18
            r12 = 0
        L15:
            r11.imageUri = r12
            return
        L18:
            r12 = r21
            goto L15
    }

    public TastePreferenceLabel(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.lang.String r2 = r2.readString()
            r1.imageUri = r2
            return
    }

    private static /* synthetic */ void getImageUri$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.data.onboarding.TastePreferenceLabel r2, ek.b r3, p088dk.e r4) {
            com.apple.android.music.data.onboarding.TastePreference.write$Self(r2, r3, r4)
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.String r0 = r2.imageUri
            if (r0 == 0) goto L16
        Le:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r2 = r2.imageUri
            r1 = 6
            r3.Z(r4, r1, r0, r2)
        L16:
            return
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getImageUri() {
            r0 = this;
            java.lang.String r0 = r0.imageUri
            return r0
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.l.g(r2, r0)
            super.writeToParcel(r2, r3)
            java.lang.String r1 = r1.imageUri
            r2.writeString(r1)
            return
    }
}
