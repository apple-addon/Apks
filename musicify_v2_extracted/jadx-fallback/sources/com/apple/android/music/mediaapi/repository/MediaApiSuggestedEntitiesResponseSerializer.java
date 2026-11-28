package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiSuggestedEntitiesResponseSerializer implements p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse> {
    public static final com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer r0 = new com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "MediaApiSuggestedEntitiesResponse"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.descriptor = r0
            return
    }

    private MediaApiSuggestedEntitiesResponseSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse deserialize(ek.c r9) {
            r8 = this;
            r8 = 1
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r9, r0)
            boolean r0 = r9 instanceof gk.k
            r1 = 0
            if (r0 == 0) goto Le
            gk.k r9 = (gk.k) r9
            goto Lf
        Le:
            r9 = r1
        Lf:
            if (r9 == 0) goto L79
            gk.l r0 = r9.A()
            gk.y r0 = gk.m.k(r0)
            java.lang.String r2 = "results"
            java.lang.Object r0 = r0.get(r2)
            gk.l r0 = (gk.l) r0
            if (r0 == 0) goto L36
            gk.y r0 = gk.m.k(r0)
            java.lang.String r2 = "suggested"
            java.lang.Object r0 = r0.get(r2)
            gk.l r0 = (gk.l) r0
            if (r0 == 0) goto L36
            gk.d r0 = gk.m.j(r0)
            goto L37
        L36:
            r0 = r1
        L37:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r2.<init>()
            if (r0 == 0) goto L62
            java.util.List<gk.l> r0 = r0.f58903a
            int r1 = r0.size()
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            r4 = 0
        L47:
            if (r4 >= r1) goto L61
            gk.c r5 = r9.g()
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r6 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r6 = r6.serializer()
            java.lang.Object r7 = r0.get(r4)
            gk.l r7 = (gk.l) r7
            java.lang.Object r5 = r5.a(r6, r7)
            r3[r4] = r5
            int r4 = r4 + r8
            goto L47
        L61:
            r1 = r3
        L62:
            r2.setData(r1)
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r9 = new com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse
            r9.<init>()
            java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse> r0 = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse.class
            java.lang.String r1 = "suggestedEntities"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            r0.setAccessible(r8)
            r0.set(r9, r2)
            return r9
        L79:
            bk.i r8 = new bk.i
            java.lang.String r9 = "This serializer can only be used with JSON"
            r8.<init>(r9)
            throw r8
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r1, com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            ai.o r0 = new ai.o
            java.lang.String r1 = "Implementation not needed"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r2
            r0.serialize(r1, r2)
            return
    }
}
