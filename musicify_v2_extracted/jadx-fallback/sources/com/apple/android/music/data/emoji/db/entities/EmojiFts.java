package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiFts;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiFts {
    public static final int $stable = 0;
    private final java.lang.String name;

    public EmojiFts(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.name = r2
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.entities.EmojiFts copy$default(com.apple.android.music.data.emoji.db.entities.EmojiFts r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.String r1 = r0.name
        L6:
            com.apple.android.music.data.emoji.db.entities.EmojiFts r0 = r0.copy(r1)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final com.apple.android.music.data.emoji.db.entities.EmojiFts copy(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.data.emoji.db.entities.EmojiFts r0 = new com.apple.android.music.data.emoji.db.entities.EmojiFts
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.data.emoji.db.entities.EmojiFts
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.db.entities.EmojiFts r4 = (com.apple.android.music.data.emoji.db.entities.EmojiFts) r4
            java.lang.String r3 = r3.name
            java.lang.String r4 = r4.name
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.name
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.String r2 = r2.name
            java.lang.String r0 = "EmojiFts(name="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
