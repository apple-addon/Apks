package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p060ce.AbstractBinderC3215o;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends AbstractBinderC3215o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4993b f52896h = new C4993b("AppVisibilityProxy", null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f52897i = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f52898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52899g;

    public F() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener");
        this.f52898f = Collections.synchronizedSet(new HashSet());
        this.f52899g = f52897i;
    }
}
