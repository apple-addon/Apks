package com.google.android.gms.internal.cast;

import ge.C18732b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p582ce.AbstractBinderC10322o;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC16531F extends AbstractBinderC10322o {

    /* JADX INFO: renamed from: h */
    public static final C18732b f54332h = new C18732b("AppVisibilityProxy", null);

    /* JADX INFO: renamed from: i */
    public static final int f54333i = 1;

    /* JADX INFO: renamed from: f */
    public final Set f54334f;

    /* JADX INFO: renamed from: g */
    public int f54335g;

    public BinderC16531F() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener");
        this.f54334f = Collections.synchronizedSet(new HashSet());
        this.f54335g = f54333i;
    }
}
