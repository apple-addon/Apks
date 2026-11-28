package Sc;

import Kc.v;
import P0.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements v<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f20622a;

    public b(byte[] bArr) {
        o.h(bArr, "Argument must not be null");
        this.f20622a = bArr;
    }

    @Override // Kc.v
    public final Class<byte[]> c() {
        return byte[].class;
    }

    @Override // Kc.v
    public final byte[] get() {
        return this.f20622a;
    }

    @Override // Kc.v
    public final int getSize() {
        return this.f20622a.length;
    }

    @Override // Kc.v
    public final void b() {
    }
}
