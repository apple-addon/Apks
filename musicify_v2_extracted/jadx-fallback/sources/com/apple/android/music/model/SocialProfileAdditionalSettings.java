package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B#\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "", "<init>", "()V", "", "seen0", "", "hideListeningTo", "Lfk/k0;", "serializationConstructorMarker", "(IZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lek/b;Ldk/e;)V", "write$Self", "isHideListeningTo", "()Z", "setHideListeningTo", "(Z)V", "Z", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SocialProfileAdditionalSettings {
    public static final com.apple.android.music.model.SocialProfileAdditionalSettings.Companion Companion = null;

    @com.google.gson.annotations.Expose
    public boolean hideListeningTo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.model.SocialProfileAdditionalSettings> serializer() {
                r0 = this;
                com.apple.android.music.model.SocialProfileAdditionalSettings$$serializer r0 = com.apple.android.music.model.SocialProfileAdditionalSettings$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.SocialProfileAdditionalSettings$Companion r0 = new com.apple.android.music.model.SocialProfileAdditionalSettings$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.SocialProfileAdditionalSettings.Companion = r0
            return
    }

    public SocialProfileAdditionalSettings() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SocialProfileAdditionalSettings(int r1, boolean r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.hideListeningTo = r1
            return
        Lb:
            r0.hideListeningTo = r2
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.SocialProfileAdditionalSettings r1, ek.b r2, p088dk.e r3) {
            boolean r0 = r2.u0(r3)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            boolean r0 = r1.hideListeningTo
            if (r0 == 0) goto L11
        Lb:
            boolean r1 = r1.hideListeningTo
            r0 = 0
            r2.y(r3, r0, r1)
        L11:
            return
    }

    public final boolean isHideListeningTo() {
            r0 = this;
            boolean r0 = r0.hideListeningTo
            return r0
    }

    public final void setHideListeningTo(boolean r1) {
            r0 = this;
            r0.hideListeningTo = r1
            return
    }
}
