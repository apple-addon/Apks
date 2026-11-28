package p448w2;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f80196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80197b;

    public c(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f80196a = new Object[i10];
    }

    public T a() {
        int i10 = this.f80197b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f80196a;
        T t9 = (T) objArr[i11];
        l.e(t9, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i11] = null;
        this.f80197b--;
        return t9;
    }

    public boolean b(T instance) {
        Object[] objArr;
        boolean z10;
        l.g(instance, "instance");
        int i10 = this.f80197b;
        int i11 = 0;
        while (true) {
            objArr = this.f80196a;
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
        int i12 = this.f80197b;
        if (i12 >= objArr.length) {
            return false;
        }
        objArr[i12] = instance;
        this.f80197b = i12 + 1;
        return true;
    }
}
