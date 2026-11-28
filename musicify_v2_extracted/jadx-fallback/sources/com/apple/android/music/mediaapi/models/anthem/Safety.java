package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R6\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Safety;", "", "<init>", "()V", "", "seen0", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Link;", "links", "", "text", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/ArrayList;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/Safety;Lek/b;Ldk/e;)V", "write$Self", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getLinks", "()Ljava/util/ArrayList;", "setLinks", "(Ljava/util/ArrayList;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Safety {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.anthem.Safety.Companion Companion = null;
    private java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> links;
    private java.lang.String text;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Safety$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Safety;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.Safety> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.Safety$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.Safety$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.Safety$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.Safety$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.Safety.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.anthem.Link$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.Link$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.anthem.Safety.$childSerializers = r2
            return
    }

    public Safety() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Safety(int r2, java.util.ArrayList r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.links = r0
            goto Ld
        Lb:
            r1.links = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.text = r0
            return
        L14:
            r1.text = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.Safety.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.Safety r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.Safety.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> r1 = r3.links
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> r2 = r3.links
            r4.Z(r5, r1, r0, r2)
        L15:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r0 = r3.text
            if (r0 == 0) goto L28
        L20:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.text
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L28:
            return
    }

    public final java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> getLinks() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> r0 = r0.links
            return r0
    }

    public final java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }

    public final void setLinks(java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Link> r1) {
            r0 = this;
            r0.links = r1
            return
    }

    public final void setText(java.lang.String r1) {
            r0 = this;
            r0.text = r1
            return
    }
}
