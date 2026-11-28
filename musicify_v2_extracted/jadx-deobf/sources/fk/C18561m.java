package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18561m extends AbstractC18544d0<char[]> {

    /* JADX INFO: renamed from: a */
    public char[] f59883a;

    /* JADX INFO: renamed from: b */
    public int f59884b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final char[] mo24713a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f59883a, this.f59884b);
        C19981l.m26524f(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        char[] cArr = this.f59883a;
        if (cArr.length < i10) {
            int length = cArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
            C19981l.m26524f(cArrCopyOf, "copyOf(...)");
            this.f59883a = cArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59884b;
    }
}
