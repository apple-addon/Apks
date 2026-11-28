package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;

/* JADX INFO: renamed from: com.airbnb.epoxy.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10450r0 implements InterfaceC1460i<View> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC10448q0<AbstractC10469w<?>, Object> f38118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f38119b;

    public C10450r0(ViewOnClickListenerC10448q0<AbstractC10469w<?>, Object> viewOnClickListenerC10448q0, ViewGroup viewGroup) {
        this.f38118a = viewOnClickListenerC10448q0;
        this.f38119b = viewGroup;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<View> iterator() {
        this.f38118a.getClass();
        ViewGroup viewGroup = this.f38119b;
        C19981l.m26525g(viewGroup, "<this>");
        return new C10452s0(viewGroup);
    }
}
