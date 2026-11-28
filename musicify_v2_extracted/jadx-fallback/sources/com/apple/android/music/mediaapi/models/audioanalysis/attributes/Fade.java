package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "Ljava/io/Serializable;", "", "startInMilliseconds", "endInMilliseconds", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lek/b;Ldk/e;)V", "Ljava/lang/Integer;", "getStartInMilliseconds", "()Ljava/lang/Integer;", "setStartInMilliseconds", "(Ljava/lang/Integer;)V", "getEndInMilliseconds", "setEndInMilliseconds", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Fade implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade.Companion Companion = null;
    private java.lang.Integer endInMilliseconds;
    private java.lang.Integer startInMilliseconds;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade.Companion = r0
            return
    }

    public Fade() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ Fade(int r2, java.lang.Integer r3, java.lang.Integer r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.startInMilliseconds = r0
            goto Ld
        Lb:
            r1.startInMilliseconds = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.endInMilliseconds = r0
            return
        L14:
            r1.endInMilliseconds = r4
            return
    }

    public Fade(java.lang.Integer r1, java.lang.Integer r2) {
            r0 = this;
            r0.<init>()
            r0.startInMilliseconds = r1
            r0.endInMilliseconds = r2
            return
    }

    public /* synthetic */ Fade(java.lang.Integer r2, java.lang.Integer r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.Integer r0 = r3.startInMilliseconds
            if (r0 == 0) goto L13
        Lb:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.startInMilliseconds
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Integer r0 = r3.endInMilliseconds
            if (r0 == 0) goto L26
        L1e:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r3 = r3.endInMilliseconds
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.Integer getEndInMilliseconds() {
            r0 = this;
            java.lang.Integer r0 = r0.endInMilliseconds
            return r0
    }

    public final java.lang.Integer getStartInMilliseconds() {
            r0 = this;
            java.lang.Integer r0 = r0.startInMilliseconds
            return r0
    }

    public final void setEndInMilliseconds(java.lang.Integer r1) {
            r0 = this;
            r0.endInMilliseconds = r1
            return
    }

    public final void setStartInMilliseconds(java.lang.Integer r1) {
            r0 = this;
            r0.startInMilliseconds = r1
            return
    }
}
