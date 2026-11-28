package fk;

import ai.C8521D;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18586y0 extends AbstractC18544d0<C8521D> {

    /* JADX INFO: renamed from: a */
    public short[] f59929a;

    /* JADX INFO: renamed from: b */
    public int f59930b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final C8521D mo24713a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f59929a, this.f59930b);
        C19981l.m26524f(sArrCopyOf, "copyOf(...)");
        return new C8521D(sArrCopyOf);
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        short[] sArr = this.f59929a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            C19981l.m26524f(sArrCopyOf, "copyOf(...)");
            this.f59929a = sArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59930b;
    }
}
