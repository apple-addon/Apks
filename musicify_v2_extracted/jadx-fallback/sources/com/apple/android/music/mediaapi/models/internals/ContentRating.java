package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ContentRating;", "Ljava/io/Serializable;", "", "name", "", "value", "rank", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ContentRating;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getValue", "()Ljava/lang/Integer;", "getRank", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ContentRating implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.ContentRating.Companion Companion = null;
    public static final java.lang.String EXPLICIT_VALUE = "explicit";
    public static final int RIAA_CONTENT_RATING_EXPLICIT = 500;
    public static final java.lang.String RIAA_SYSTEM = "riaa";
    private final java.lang.String name;
    private final java.lang.Integer rank;
    private final java.lang.Integer value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ContentRating;", "serializer", "()Lbk/c;", "", "RIAA_SYSTEM", "Ljava/lang/String;", "", "RIAA_CONTENT_RATING_EXPLICIT", "I", "EXPLICIT_VALUE", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.ContentRating> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.ContentRating$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ContentRating$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.ContentRating$Companion r0 = new com.apple.android.music.mediaapi.models.internals.ContentRating$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.ContentRating.Companion = r0
            return
    }

    public /* synthetic */ ContentRating(int r2, java.lang.String r3, java.lang.Integer r4, java.lang.Integer r5, fk.k0 r6) {
            r1 = this;
            r6 = r2 & 7
            r0 = 7
            if (r0 != r6) goto Lf
            r1.<init>()
            r1.name = r3
            r1.value = r4
            r1.rank = r5
            return
        Lf:
            com.apple.android.music.mediaapi.models.internals.ContentRating$$serializer r1 = com.apple.android.music.mediaapi.models.internals.ContentRating$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public ContentRating(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.value = r2
            r0.rank = r3
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.ContentRating r3, ek.b r4, p088dk.e r5) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.name
            r2 = 0
            r4.Z(r5, r2, r0, r1)
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.value
            r2 = 1
            r4.Z(r5, r2, r0, r1)
            java.lang.Integer r3 = r3.rank
            r1 = 2
            r4.Z(r5, r1, r0, r3)
            return
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.Integer getRank() {
            r0 = this;
            java.lang.Integer r0 = r0.rank
            return r0
    }

    public final java.lang.Integer getValue() {
            r0 = this;
            java.lang.Integer r0 = r0.value
            return r0
    }
}
