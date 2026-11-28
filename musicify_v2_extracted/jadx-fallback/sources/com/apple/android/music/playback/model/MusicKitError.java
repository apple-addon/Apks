package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/playback/model/MusicKitError;", "", "errorType", "Lcom/apple/android/music/playback/model/MusicKitErrorType;", "title", "", "message", "<init>", "(Lcom/apple/android/music/playback/model/MusicKitErrorType;Ljava/lang/String;Ljava/lang/String;)V", "getErrorType", "()Lcom/apple/android/music/playback/model/MusicKitErrorType;", "getTitle", "()Ljava/lang/String;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicKitError {
    private final com.apple.android.music.playback.model.MusicKitErrorType errorType;
    private final java.lang.String message;
    private final java.lang.String title;

    public MusicKitError(com.apple.android.music.playback.model.MusicKitErrorType r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "errorType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.errorType = r2
            r1.title = r3
            r1.message = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.model.MusicKitError copy$default(com.apple.android.music.playback.model.MusicKitError r0, com.apple.android.music.playback.model.MusicKitErrorType r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            com.apple.android.music.playback.model.MusicKitErrorType r1 = r0.errorType
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.title
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.message
        L12:
            com.apple.android.music.playback.model.MusicKitError r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final com.apple.android.music.playback.model.MusicKitErrorType component1() {
            r0 = this;
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r0.errorType
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final com.apple.android.music.playback.model.MusicKitError copy(com.apple.android.music.playback.model.MusicKitErrorType r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "errorType"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.playback.model.MusicKitError r0 = new com.apple.android.music.playback.model.MusicKitError
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.model.MusicKitError
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.model.MusicKitError r5 = (com.apple.android.music.playback.model.MusicKitError) r5
            com.apple.android.music.playback.model.MusicKitErrorType r1 = r4.errorType
            com.apple.android.music.playback.model.MusicKitErrorType r3 = r5.errorType
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r4 = r4.message
            java.lang.String r5 = r5.message
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final com.apple.android.music.playback.model.MusicKitErrorType getErrorType() {
            r0 = this;
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r0.errorType
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public int hashCode() {
            r3 = this;
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r3.errorType
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.title
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.message
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r2 = r3.hashCode()
        L1f:
            int r0 = r0 + r2
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            com.apple.android.music.playback.model.MusicKitErrorType r0 = r4.errorType
            java.lang.String r1 = r4.title
            java.lang.String r4 = r4.message
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "MusicKitError(errorType="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", title="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", message="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
