package fk;

import java.util.Arrays;

/* JADX INFO: renamed from: fk.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4966i extends d0<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f58320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58321b;

    @Override // fk.d0
    public final byte[] a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f58320a, this.f58321b);
        kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        byte[] bArr = this.f58320a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
            this.f58320a = bArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58321b;
    }
}
