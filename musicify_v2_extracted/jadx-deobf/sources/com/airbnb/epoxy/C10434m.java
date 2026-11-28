package com.airbnb.epoxy;

import p195J3.C2446B;

/* JADX INFO: renamed from: com.airbnb.epoxy.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10434m implements InterfaceC10431k0 {

    /* JADX INFO: renamed from: a */
    public long f38090a;

    /* JADX INFO: renamed from: b */
    public String f38091b;

    @Override // com.airbnb.epoxy.InterfaceC10431k0
    /* JADX INFO: renamed from: b */
    public final void mo7339b(String str) {
        if (this.f38090a != -1) {
            throw new IllegalStateException("Timer was already started");
        }
        this.f38090a = System.nanoTime();
        this.f38091b = str;
    }

    @Override // com.airbnb.epoxy.InterfaceC10431k0
    public final void stop() {
        if (this.f38090a == -1) {
            throw new IllegalStateException("Timer was not started");
        }
        String.format(C2446B.m3847a(new StringBuilder(), this.f38091b, ": %.3fms"), Float.valueOf((System.nanoTime() - this.f38090a) / 1000000.0f));
        this.f38090a = -1L;
        this.f38091b = null;
    }
}
