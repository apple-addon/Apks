package com.apple.android.music.common.fragment;

import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements S4.a.InterfaceC0197a, InterfaceC5264h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f41619a;

    public z(x xVar) {
        this.f41619a = xVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof S4.a.InterfaceC0197a) && (obj instanceof InterfaceC5264h)) {
            return kotlin.jvm.internal.l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final InterfaceC2826f<?> getFunctionDelegate() {
        return this.f41619a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
