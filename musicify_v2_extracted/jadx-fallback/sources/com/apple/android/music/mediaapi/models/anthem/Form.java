package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Form;", "", "", "text", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/Form;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSource", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Form {
    public static final com.apple.android.music.mediaapi.models.anthem.Form.Companion Companion = null;
    private final java.lang.String source;
    private final java.lang.String text;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Form$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Form;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.Form> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.Form$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.Form$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.Form$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.Form$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.Form.Companion = r0
            return
    }

    public /* synthetic */ Form(int r2, java.lang.String r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 3
            r0 = 3
            if (r0 != r5) goto Ld
            r1.<init>()
            r1.text = r3
            r1.source = r4
            return
        Ld:
            com.apple.android.music.mediaapi.models.anthem.Form$$serializer r1 = com.apple.android.music.mediaapi.models.anthem.Form$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public Form(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.text = r2
            r1.source = r3
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.Form r2, ek.b r3, p088dk.e r4) {
            java.lang.String r0 = r2.text
            r1 = 0
            r3.w0(r4, r1, r0)
            r0 = 1
            java.lang.String r2 = r2.source
            r3.w0(r4, r0, r2)
            return
    }

    public final java.lang.String getSource() {
            r0 = this;
            java.lang.String r0 = r0.source
            return r0
    }

    public final java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }
}
