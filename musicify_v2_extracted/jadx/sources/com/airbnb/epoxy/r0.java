package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Fj.i<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0<AbstractC3245w<?>, Object> f37530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f37531b;

    public r0(q0<AbstractC3245w<?>, Object> q0Var, ViewGroup viewGroup) {
        this.f37530a = q0Var;
        this.f37531b = viewGroup;
    }

    @Override // Fj.i
    public final Iterator<View> iterator() {
        this.f37530a.getClass();
        ViewGroup viewGroup = this.f37531b;
        kotlin.jvm.internal.l.g(viewGroup, "<this>");
        return new s0(viewGroup);
    }
}
