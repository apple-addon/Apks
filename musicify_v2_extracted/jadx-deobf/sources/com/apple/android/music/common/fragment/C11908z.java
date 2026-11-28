package com.apple.android.music.common.fragment;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p382S4.C5732a;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11908z implements C5732a.a, InterfaceC19977h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11906x f42812a;

    public C11908z(C11906x c11906x) {
        this.f42812a = c11906x;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C5732a.a) && (obj instanceof InterfaceC19977h)) {
            return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19977h
    public final InterfaceC8529f<?> getFunctionDelegate() {
        return this.f42812a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
