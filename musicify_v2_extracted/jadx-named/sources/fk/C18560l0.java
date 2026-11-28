package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18560l0 extends AbstractC18544d0<short[]> {

    /* JADX INFO: renamed from: a */
    public short[] f59881a;

    /* JADX INFO: renamed from: b */
    public int f59882b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final short[] mo24713a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f59881a, this.f59882b);
        C19981l.m26524f(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        short[] sArr = this.f59881a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            C19981l.m26524f(sArrCopyOf, "copyOf(...)");
            this.f59881a = sArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59882b;
    }
}
