package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18547f extends AbstractC18544d0<boolean[]> {

    /* JADX INFO: renamed from: a */
    public boolean[] f59862a;

    /* JADX INFO: renamed from: b */
    public int f59863b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final boolean[] mo24713a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f59862a, this.f59863b);
        C19981l.m26524f(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        boolean[] zArr = this.f59862a;
        if (zArr.length < i10) {
            int length = zArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i10);
            C19981l.m26524f(zArrCopyOf, "copyOf(...)");
            this.f59862a = zArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59863b;
    }
}
