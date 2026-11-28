package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "fadeIn", "fadeOut", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "getFadeIn", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "setFadeIn", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;)V", "getFadeOut", "setFadeOut", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Fades implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade fadeIn;
    private com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade fadeOut;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades.Companion = r0
            return
    }

    public Fades() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Fades(int r2, com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r3, com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.fadeIn = r0
            goto Ld
        Lb:
            r1.fadeIn = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.fadeOut = r0
            return
        L14:
            r1.fadeOut = r4
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r0 = r3.fadeIn
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r1 = r3.fadeIn
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r0 = r3.fadeOut
            if (r0 == 0) goto L26
        L1e:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r3 = r3.fadeOut
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade getFadeIn() {
            r0 = this;
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r0 = r0.fadeIn
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade getFadeOut() {
            r0 = this;
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r0 = r0.fadeOut
            return r0
    }

    public final void setFadeIn(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r1) {
            r0 = this;
            r0.fadeIn = r1
            return
    }

    public final void setFadeOut(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r1) {
            r0 = this;
            r0.fadeOut = r1
            return
    }
}
