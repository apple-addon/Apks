package fk;

import ai.C8518A;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18580v0 extends AbstractC18544d0<C8518A> {

    /* JADX INFO: renamed from: a */
    public long[] f59916a;

    /* JADX INFO: renamed from: b */
    public int f59917b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final C8518A mo24713a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f59916a, this.f59917b);
        C19981l.m26524f(jArrCopyOf, "copyOf(...)");
        return new C8518A(jArrCopyOf);
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        long[] jArr = this.f59916a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f59916a = jArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59917b;
    }
}
