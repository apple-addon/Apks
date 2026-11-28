package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/model/AirTime;", "Ljava/io/Serializable;", "start", "", "end", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStart", "()Ljava/lang/String;", "getEnd", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AirTime implements java.io.Serializable {
    private final java.lang.String end;
    private final java.lang.String start;

    public AirTime() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public AirTime(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.end = r2
            return
    }

    public /* synthetic */ AirTime(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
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

    public static /* synthetic */ com.apple.android.music.model.AirTime copy$default(com.apple.android.music.model.AirTime r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.start
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.end
        Lc:
            com.apple.android.music.model.AirTime r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.start
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.end
            return r0
    }

    public final com.apple.android.music.model.AirTime copy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.model.AirTime r0 = new com.apple.android.music.model.AirTime
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.model.AirTime
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.AirTime r5 = (com.apple.android.music.model.AirTime) r5
            java.lang.String r1 = r4.start
            java.lang.String r3 = r5.start
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.end
            java.lang.String r5 = r5.end
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getEnd() {
            r0 = this;
            java.lang.String r0 = r0.end
            return r0
    }

    public final java.lang.String getStart() {
            r0 = this;
            java.lang.String r0 = r0.start
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.start
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r2.end
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.start
            java.lang.String r4 = r4.end
            java.lang.String r1 = "AirTime(start="
            java.lang.String r2 = ", end="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
