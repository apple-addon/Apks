package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u001a\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0018¨\u0006("}, d2 = {"Lcom/apple/android/music/library/model/SectionPosition;", "", "", "position", "", "enabled", "<init>", "(IZ)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IIZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/library/model/SectionPosition;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lcom/apple/android/music/library/model/SectionPosition;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getPosition", "Z", "getEnabled", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SectionPosition {
    public static final int $stable = 0;
    public static final com.apple.android.music.library.model.SectionPosition.Companion Companion = null;
    private final boolean enabled;
    private final int position;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/library/model/SectionPosition$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/library/model/SectionPosition;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.library.model.SectionPosition> serializer() {
                r0 = this;
                com.apple.android.music.library.model.SectionPosition$$serializer r0 = com.apple.android.music.library.model.SectionPosition$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.library.model.SectionPosition$Companion r0 = new com.apple.android.music.library.model.SectionPosition$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.library.model.SectionPosition.Companion = r0
            return
    }

    public /* synthetic */ SectionPosition(int r2, int r3, boolean r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 3
            r0 = 3
            if (r0 != r5) goto Ld
            r1.<init>()
            r1.position = r3
            r1.enabled = r4
            return
        Ld:
            com.apple.android.music.library.model.SectionPosition$$serializer r1 = com.apple.android.music.library.model.SectionPosition$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public SectionPosition(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.position = r1
            r0.enabled = r2
            return
    }

    public static /* synthetic */ com.apple.android.music.library.model.SectionPosition copy$default(com.apple.android.music.library.model.SectionPosition r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = r0.position
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            boolean r2 = r0.enabled
        Lc:
            com.apple.android.music.library.model.SectionPosition r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.library.model.SectionPosition r2, ek.b r3, p088dk.e r4) {
            int r0 = r2.position
            r1 = 0
            r3.Y(r1, r0, r4)
            r0 = 1
            boolean r2 = r2.enabled
            r3.y(r4, r0, r2)
            return
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.enabled
            return r0
    }

    public final com.apple.android.music.library.model.SectionPosition copy(int r1, boolean r2) {
            r0 = this;
            com.apple.android.music.library.model.SectionPosition r0 = new com.apple.android.music.library.model.SectionPosition
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.library.model.SectionPosition
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.library.model.SectionPosition r5 = (com.apple.android.music.library.model.SectionPosition) r5
            int r1 = r4.position
            int r3 = r5.position
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r4 = r4.enabled
            boolean r5 = r5.enabled
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final boolean getEnabled() {
            r0 = this;
            boolean r0 = r0.enabled
            return r0
    }

    public final int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.position
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r1.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.position
            boolean r3 = r3.enabled
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SectionPosition(position="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", enabled="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
