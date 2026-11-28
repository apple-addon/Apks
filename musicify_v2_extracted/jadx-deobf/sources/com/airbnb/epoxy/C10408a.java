package com.airbnb.epoxy;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10408a {

    /* JADX INFO: renamed from: a */
    public final ArrayList<C10429j0> f38048a = new ArrayList<>(5);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static AbstractC9187u m14938a(Context context) {
        if (context instanceof InterfaceC9131C) {
            return ((InterfaceC9131C) context).getLifecycle();
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        C19981l.m26524f(baseContext, "baseContext");
        return m14938a(baseContext);
    }
}
