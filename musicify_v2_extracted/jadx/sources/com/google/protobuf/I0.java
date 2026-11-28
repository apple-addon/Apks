package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 implements H0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f55765a;

    public I0(byte[] bArr) {
        this.f55765a = bArr;
    }

    @Override // com.google.protobuf.H0.b
    public final byte a(int i10) {
        return this.f55765a[i10];
    }

    @Override // com.google.protobuf.H0.b
    public final int size() {
        return this.f55765a.length;
    }
}
