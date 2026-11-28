package com.apple.mediaservices.amsuikit.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, m26487d2 = {"isApplicationDebuggable", "", "context", "Landroid/content/Context;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ApplicationUtilsKt {
    public static final boolean isApplicationDebuggable(Context context) {
        C19981l.m26525g(context, "context");
        return (context.getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }
}
