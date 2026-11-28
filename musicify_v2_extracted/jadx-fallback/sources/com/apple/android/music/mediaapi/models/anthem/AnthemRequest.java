package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0017\u0018\u0000 &2\u00020\u0001:\u0002'&B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;", "", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "initialize", "Lcom/apple/android/music/mediaapi/models/anthem/Form;", "form", "", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "revisions", "", "meta", "<init>", "(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;Lek/b;Ldk/e;)V", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "getInitialize", "()Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "Lcom/apple/android/music/mediaapi/models/anthem/Form;", "getForm", "()Lcom/apple/android/music/mediaapi/models/anthem/Form;", "Ljava/util/List;", "getRevisions", "()Ljava/util/List;", "Ljava/lang/String;", "getMeta", "()Ljava/lang/String;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class AnthemRequest {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.anthem.AnthemRequest.Companion Companion = null;
    private final com.apple.android.music.mediaapi.models.anthem.Form form;
    private final com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem initialize;
    private final java.lang.String meta;
    private final java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> revisions;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.AnthemRequest> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.AnthemRequest$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.AnthemRequest$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.AnthemRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.anthem.Revision$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.Revision$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r0
            r0 = 3
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest.$childSerializers = r2
            return
    }

    public AnthemRequest() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ AnthemRequest(int r2, com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r3, com.apple.android.music.mediaapi.models.anthem.Form r4, java.util.List r5, java.lang.String r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.initialize = r0
            goto Ld
        Lb:
            r1.initialize = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.form = r0
            goto L16
        L14:
            r1.form = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.revisions = r0
            goto L1f
        L1d:
            r1.revisions = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.meta = r0
            return
        L26:
            r1.meta = r6
            return
    }

    public AnthemRequest(com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r1, com.apple.android.music.mediaapi.models.anthem.Form r2, java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.initialize = r1
            r0.form = r2
            r0.revisions = r3
            r0.meta = r4
            return
    }

    public /* synthetic */ AnthemRequest(com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r2, com.apple.android.music.mediaapi.models.anthem.Form r3, java.util.List r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.AnthemRequest.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.anthem.AnthemRequest r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.AnthemRequest.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r1 = r4.initialize
            if (r1 == 0) goto L15
        Ld:
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$$serializer r1 = com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r2 = r4.initialize
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.anthem.Form r1 = r4.form
            if (r1 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.anthem.Form$$serializer r1 = com.apple.android.music.mediaapi.models.anthem.Form$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.anthem.Form r2 = r4.form
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> r1 = r4.revisions
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r0 = r0[r1]
            java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> r2 = r4.revisions
            r5.Z(r6, r1, r0, r2)
        L3b:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L42
            goto L46
        L42:
            java.lang.String r0 = r4.meta
            if (r0 == 0) goto L4e
        L46:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r4 = r4.meta
            r1 = 3
            r5.Z(r6, r1, r0, r4)
        L4e:
            return
    }

    public final com.apple.android.music.mediaapi.models.anthem.Form getForm() {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.Form r0 = r0.form
            return r0
    }

    public final com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem getInitialize() {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r0 = r0.initialize
            return r0
    }

    public final java.lang.String getMeta() {
            r0 = this;
            java.lang.String r0 = r0.meta
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> getRevisions() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.anthem.Revision> r0 = r0.revisions
            return r0
    }
}
