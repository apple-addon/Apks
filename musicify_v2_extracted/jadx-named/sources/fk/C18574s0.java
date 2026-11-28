package fk;

import ai.C8548y;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18574s0 extends AbstractC18544d0<C8548y> {

    /* JADX INFO: renamed from: a */
    public int[] f59902a;

    /* JADX INFO: renamed from: b */
    public int f59903b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final C8548y mo24713a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f59902a, this.f59903b);
        C19981l.m26524f(iArrCopyOf, "copyOf(...)");
        return new C8548y(iArrCopyOf);
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        int[] iArr = this.f59902a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f59902a = iArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59903b;
    }
}
