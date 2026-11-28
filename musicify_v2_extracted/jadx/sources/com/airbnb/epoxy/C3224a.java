package com.airbnb.epoxy;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC2922u;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3224a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<j0> f37460a = new ArrayList<>(5);

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC2922u a(Context context) {
        if (context instanceof androidx.lifecycle.C) {
            return ((androidx.lifecycle.C) context).getLifecycle();
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        kotlin.jvm.internal.l.f(baseContext, "baseContext");
        return a(baseContext);
    }
}
