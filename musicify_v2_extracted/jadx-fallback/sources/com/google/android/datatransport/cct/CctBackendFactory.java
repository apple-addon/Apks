package com.google.android.datatransport.cct;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.Keep
public class CctBackendFactory implements Id.d {
    public CctBackendFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Id.d
    public Id.m create(Id.h r3) {
            r2 = this;
            Fd.c r2 = new Fd.c
            android.content.Context r0 = r3.a()
            Qd.a r1 = r3.d()
            Qd.a r3 = r3.c()
            r2.<init>(r0, r1, r3)
            return r2
    }
}
