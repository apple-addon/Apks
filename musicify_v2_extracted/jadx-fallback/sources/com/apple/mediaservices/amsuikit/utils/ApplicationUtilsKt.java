package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"isApplicationDebuggable", "", "context", "Landroid/content/Context;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationUtilsKt {
    public static final boolean isApplicationDebuggable(android.content.Context r1) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            android.content.Context r1 = r1.getApplicationContext()
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            int r1 = r1.flags
            r1 = r1 & 2
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }
}
