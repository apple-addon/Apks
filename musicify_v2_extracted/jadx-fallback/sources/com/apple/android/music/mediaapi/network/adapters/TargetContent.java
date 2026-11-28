package com.apple.android.music.mediaapi.network.adapters;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\"\u0012\u0004\b&\u0010'\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010\"\u0012\u0004\b*\u0010'\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010%¨\u0006-"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;", "Ljava/io/Serializable;", "", "id", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getId$annotations", "()V", "getType", "setType", "getType$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class TargetContent implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.network.adapters.TargetContent.Companion Companion = null;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45368id;
    private java.lang.String type;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/TargetContent$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.network.adapters.TargetContent> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.network.adapters.TargetContent$$serializer r0 = com.apple.android.music.mediaapi.network.adapters.TargetContent$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.network.adapters.TargetContent$Companion r0 = new com.apple.android.music.mediaapi.network.adapters.TargetContent$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.network.adapters.TargetContent.Companion = r0
            return
    }

    public /* synthetic */ TargetContent(int r2, java.lang.String r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 3
            r0 = 3
            if (r0 != r5) goto Ld
            r1.<init>()
            r1.f45368id = r3
            r1.type = r4
            return
        Ld:
            com.apple.android.music.mediaapi.network.adapters.TargetContent$$serializer r1 = com.apple.android.music.mediaapi.network.adapters.TargetContent$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public TargetContent(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f45368id = r2
            r1.type = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.network.adapters.TargetContent copy$default(com.apple.android.music.mediaapi.network.adapters.TargetContent r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.f45368id
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.type
        Lc:
            com.apple.android.music.mediaapi.network.adapters.TargetContent r0 = r0.copy(r1, r2)
            return r0
    }

    public static /* synthetic */ void getId$annotations() {
            return
    }

    public static /* synthetic */ void getType$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.network.adapters.TargetContent r3, ek.b r4, p088dk.e r5) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f45368id
            r2 = 0
            r4.Z(r5, r2, r0, r1)
            r0 = 1
            java.lang.String r3 = r3.type
            r4.w0(r5, r0, r3)
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f45368id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.TargetContent copy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.network.adapters.TargetContent r0 = new com.apple.android.music.mediaapi.network.adapters.TargetContent
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.network.adapters.TargetContent
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.network.adapters.TargetContent r5 = (com.apple.android.music.mediaapi.network.adapters.TargetContent) r5
            java.lang.String r1 = r4.f45368id
            java.lang.String r3 = r5.f45368id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.type
            java.lang.String r5 = r5.type
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45368id
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f45368id
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            java.lang.String r1 = r1.type
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final void setId(java.lang.String r1) {
            r0 = this;
            r0.f45368id = r1
            return
    }

    public final void setType(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.type = r2
            return
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f45368id
            java.lang.String r4 = r4.type
            java.lang.String r1 = "TargetContent(id="
            java.lang.String r2 = ", type="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
