package com.apple.android.music.mediaapi.models.internals;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"getItemLibraryButtonState", "", "isInLibrary", "", "isDownloaded", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)I", "SV_MediaApi_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryAttributesKt {
    public static final int getItemLibraryButtonState(Boolean bool, Boolean bool2) {
        C19981l.m26522d(bool);
        if (!bool.booleanValue()) {
            return 0;
        }
        C19981l.m26522d(bool2);
        return bool2.booleanValue() ? 100 : 1;
    }

    public static /* synthetic */ int getItemLibraryButtonState$default(Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i10 & 2) != 0) {
            bool2 = Boolean.FALSE;
        }
        return getItemLibraryButtonState(bool, bool2);
    }
}
