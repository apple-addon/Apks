package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Edit;", "", "<init>", "()V", "", "seen0", "", "rationale", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "revision", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/Edit;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getRationale", "()Ljava/lang/String;", "setRationale", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "getRevision", "()Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "setRevision", "(Lcom/apple/android/music/mediaapi/models/anthem/Revision;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Edit {
    public static final com.apple.android.music.mediaapi.models.anthem.Edit.Companion Companion = null;
    private java.lang.String rationale;
    private com.apple.android.music.mediaapi.models.anthem.Revision revision;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Edit$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Edit;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.Edit> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.Edit$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.Edit$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.Edit$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.Edit$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.Edit.Companion = r0
            return
    }

    public Edit() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Edit(int r2, java.lang.String r3, com.apple.android.music.mediaapi.models.anthem.Revision r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.rationale = r0
            goto Ld
        Lb:
            r1.rationale = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.revision = r0
            return
        L14:
            r1.revision = r4
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.Edit r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.rationale
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.rationale
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.mediaapi.models.anthem.Revision r0 = r3.revision
            if (r0 == 0) goto L26
        L1e:
            com.apple.android.music.mediaapi.models.anthem.Revision$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.Revision$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.anthem.Revision r3 = r3.revision
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.String getRationale() {
            r0 = this;
            java.lang.String r0 = r0.rationale
            return r0
    }

    public final com.apple.android.music.mediaapi.models.anthem.Revision getRevision() {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.Revision r0 = r0.revision
            return r0
    }

    public final void setRationale(java.lang.String r1) {
            r0 = this;
            r0.rationale = r1
            return
    }

    public final void setRevision(com.apple.android.music.mediaapi.models.anthem.Revision r1) {
            r0 = this;
            r0.revision = r1
            return
    }
}
