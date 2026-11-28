package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 implements com.google.protobuf.H0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f55765a;

    public I0(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.f55765a = r1
            return
    }

    @Override // com.google.protobuf.H0.b
    public final byte a(int r1) {
            r0 = this;
            byte[] r0 = r0.f55765a
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.protobuf.H0.b
    public final int size() {
            r0 = this;
            byte[] r0 = r0.f55765a
            int r0 = r0.length
            return r0
    }
}
