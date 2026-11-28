package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18553i extends AbstractC18544d0<byte[]> {

    /* JADX INFO: renamed from: a */
    public byte[] f59871a;

    /* JADX INFO: renamed from: b */
    public int f59872b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final byte[] mo24713a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f59871a, this.f59872b);
        C19981l.m26524f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        byte[] bArr = this.f59871a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            C19981l.m26524f(bArrCopyOf, "copyOf(...)");
            this.f59871a = bArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59872b;
    }
}
