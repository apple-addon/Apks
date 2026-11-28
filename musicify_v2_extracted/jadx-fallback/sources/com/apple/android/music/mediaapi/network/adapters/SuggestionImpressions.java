package com.apple.android.music.mediaapi.network.adapters;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0083\b\u0018\u0000 42\u00020\u0001:\u000254B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ2\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010&\u0012\u0004\b*\u0010+\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010&\u0012\u0004\b.\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010)R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010/\u0012\u0004\b3\u0010+\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "Ljava/io/Serializable;", "", "id", "type", "Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getId$annotations", "()V", "getType", "setType", "getType$annotations", "Lcom/apple/android/music/mediaapi/network/adapters/Meta;", "getMeta", "setMeta", "(Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
final class SuggestionImpressions implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions.Companion Companion = null;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45367id;
    private com.apple.android.music.mediaapi.network.adapters.Meta meta;
    private java.lang.String type;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$$serializer r0 = com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$Companion r0 = new com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions.Companion = r0
            return
    }

    public /* synthetic */ SuggestionImpressions(int r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.mediaapi.network.adapters.Meta r5, fk.k0 r6) {
            r1 = this;
            r6 = r2 & 7
            r0 = 7
            if (r0 != r6) goto Lf
            r1.<init>()
            r1.f45367id = r3
            r1.type = r4
            r1.meta = r5
            return
        Lf:
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$$serializer r1 = com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public SuggestionImpressions(java.lang.String r2, java.lang.String r3, com.apple.android.music.mediaapi.network.adapters.Meta r4) {
            r1 = this;
            java.lang.String r0 = "meta"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f45367id = r2
            r1.type = r3
            r1.meta = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions copy$default(com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r0, java.lang.String r1, java.lang.String r2, com.apple.android.music.mediaapi.network.adapters.Meta r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.f45367id
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.type
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            com.apple.android.music.mediaapi.network.adapters.Meta r3 = r0.meta
        L12:
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void getId$annotations() {
            return
    }

    public static /* synthetic */ void getMeta$annotations() {
            return
    }

    public static /* synthetic */ void getType$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r3, ek.b r4, p088dk.e r5) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f45367id
            r2 = 0
            r4.Z(r5, r2, r0, r1)
            java.lang.String r1 = r3.type
            r2 = 1
            r4.Z(r5, r2, r0, r1)
            com.apple.android.music.mediaapi.network.adapters.Meta$$serializer r0 = com.apple.android.music.mediaapi.network.adapters.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.network.adapters.Meta r3 = r3.meta
            r1 = 2
            r4.v(r5, r1, r0, r3)
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f45367id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.Meta component3() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.Meta r0 = r0.meta
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions copy(java.lang.String r1, java.lang.String r2, com.apple.android.music.mediaapi.network.adapters.Meta r3) {
            r0 = this;
            java.lang.String r0 = "meta"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r0 = new com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r5 = (com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions) r5
            java.lang.String r1 = r4.f45367id
            java.lang.String r3 = r5.f45367id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.type
            java.lang.String r3 = r5.type
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.mediaapi.network.adapters.Meta r4 = r4.meta
            com.apple.android.music.mediaapi.network.adapters.Meta r5 = r5.meta
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45367id
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.Meta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.Meta r0 = r0.meta
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f45367id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.type
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.network.adapters.Meta r3 = r3.meta
            int r3 = r3.hashCode()
            int r0 = r0 + r3
            return r0
    }

    public final void setId(java.lang.String r1) {
            r0 = this;
            r0.f45367id = r1
            return
    }

    public final void setMeta(com.apple.android.music.mediaapi.network.adapters.Meta r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.meta = r2
            return
    }

    public final void setType(java.lang.String r1) {
            r0 = this;
            r0.type = r1
            return
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.f45367id
            java.lang.String r1 = r5.type
            com.apple.android.music.mediaapi.network.adapters.Meta r5 = r5.meta
            java.lang.String r2 = "SuggestionImpressions(id="
            java.lang.String r3 = ", type="
            java.lang.String r4 = ", meta="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
