package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContextUtilsKt {
    public static final android.app.Activity findActivity(android.content.Context r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
        L5:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L1c
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L10
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        L10:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            java.lang.String r0 = "getBaseContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            goto L5
        L1c:
            r1 = 0
            return r1
    }
}
