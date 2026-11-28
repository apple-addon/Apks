package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"getItemLibraryButtonState", "", "isInLibrary", "", "isDownloaded", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)I", "SV_MediaApi_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LibraryAttributesKt {
    public static final int getItemLibraryButtonState(java.lang.Boolean r0, java.lang.Boolean r1) {
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L17
            kotlin.jvm.internal.l.d(r1)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L15
            r0 = 100
            return r0
        L15:
            r0 = 1
            return r0
        L17:
            r0 = 0
            return r0
    }

    public static /* synthetic */ int getItemLibraryButtonState$default(java.lang.Boolean r0, java.lang.Boolean r1, int r2, java.lang.Object r3) {
            r3 = r2 & 1
            if (r3 == 0) goto L6
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L6:
            r2 = r2 & 2
            if (r2 == 0) goto Lc
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        Lc:
            int r0 = getItemLibraryButtonState(r0, r1)
            return r0
    }
}
