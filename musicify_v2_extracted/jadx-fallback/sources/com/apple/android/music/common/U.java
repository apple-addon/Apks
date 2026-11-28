package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements S4.a.InterfaceC0197a, kotlin.jvm.internal.InterfaceC5264h {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S4.a.InterfaceC0197a
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
            if (r0 == 0) goto L18
            ai.f r2 = r2.getFunctionDelegate()
            kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
            ai.f r3 = r3.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L18:
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
            r0 = this;
            com.apple.android.music.common.V r0 = com.apple.android.music.common.V.f40706a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ai.f r0 = r0.getFunctionDelegate()
            int r0 = r0.hashCode()
            return r0
    }
}
