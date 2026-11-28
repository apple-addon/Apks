package p922w2;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: w2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24288c<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f82023a;

    /* JADX INFO: renamed from: b */
    public int f82024b;

    public C24288c(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f82023a = new Object[i10];
    }

    /* JADX INFO: renamed from: a */
    public T mo30512a() {
        int i10 = this.f82024b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f82023a;
        T t9 = (T) objArr[i11];
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i11] = null;
        this.f82024b--;
        return t9;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo30513b(T instance) {
        Object[] objArr;
        boolean z10;
        C19981l.m26525g(instance, "instance");
        int i10 = this.f82024b;
        int i11 = 0;
        while (true) {
            objArr = this.f82023a;
            if (i11 >= i10) {
                z10 = false;
                break;
            }
            if (objArr[i11] == instance) {
                z10 = true;
                break;
            }
            i11++;
        }
        if (z10) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i12 = this.f82024b;
        if (i12 >= objArr.length) {
            return false;
        }
        objArr[i12] = instance;
        this.f82024b = i12 + 1;
        return true;
    }
}
