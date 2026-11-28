package fk;

import ai.C8546w;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18568p0 extends AbstractC18544d0<C8546w> {

    /* JADX INFO: renamed from: a */
    public byte[] f59894a;

    /* JADX INFO: renamed from: b */
    public int f59895b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final C8546w mo24713a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f59894a, this.f59895b);
        C19981l.m26524f(bArrCopyOf, "copyOf(...)");
        return new C8546w(bArrCopyOf);
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        byte[] bArr = this.f59894a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            C19981l.m26524f(bArrCopyOf, "copyOf(...)");
            this.f59894a = bArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59895b;
    }
}
