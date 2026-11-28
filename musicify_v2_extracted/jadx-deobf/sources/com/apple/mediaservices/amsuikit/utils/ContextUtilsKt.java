package com.apple.mediaservices.amsuikit.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContextUtilsKt {
    public static final Activity findActivity(Context context) {
        C19981l.m26525g(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            C19981l.m26524f(context, "getBaseContext(...)");
        }
        return null;
    }
}
