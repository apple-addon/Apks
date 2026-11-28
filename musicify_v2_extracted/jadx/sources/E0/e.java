package E0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Iterator, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f3018d;

    public e(t tVar, u[] uVarArr) {
        this.f3015a = 0;
        this.f3018d = uVarArr;
        this.f3017c = true;
        uVarArr[0].a(tVar.f3040d, Integer.bitCount(tVar.f3037a) * 2, 0);
        this.f3016b = 0;
        a();
    }

    public void a() {
        int i10 = this.f3016b;
        u[] uVarArr = (u[]) this.f3018d;
        u uVar = uVarArr[i10];
        if (uVar.f3046d < uVar.f3045c) {
            return;
        }
        while (-1 < i10) {
            int iC = c(i10);
            if (iC == -1) {
                u uVar2 = uVarArr[i10];
                int i11 = uVar2.f3046d;
                Object[] objArr = uVar2.f3044b;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    uVar2.f3046d = i11 + 1;
                    iC = c(i10);
                }
            }
            if (iC != -1) {
                this.f3016b = iC;
                return;
            }
            if (i10 > 0) {
                u uVar3 = uVarArr[i10 - 1];
                int i12 = uVar3.f3046d;
                int length2 = uVar3.f3044b.length;
                uVar3.f3046d = i12 + 1;
            }
            uVarArr[i10].a(t.f3036e.f3040d, 0, 0);
            i10--;
        }
        this.f3017c = false;
    }

    public void b() {
        int i10 = this.f3016b;
        u[] uVarArr = (u[]) this.f3018d;
        u uVar = uVarArr[i10];
        if (uVar.f3046d < uVar.f3045c) {
            return;
        }
        while (-1 < i10) {
            int iD = d(i10);
            if (iD == -1) {
                u uVar2 = uVarArr[i10];
                int i11 = uVar2.f3046d;
                Object[] objArr = uVar2.f3044b;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    uVar2.f3046d = i11 + 1;
                    iD = d(i10);
                }
            }
            if (iD != -1) {
                this.f3016b = iD;
                return;
            }
            if (i10 > 0) {
                u uVar3 = uVarArr[i10 - 1];
                int i12 = uVar3.f3046d;
                int length2 = uVar3.f3044b.length;
                uVar3.f3046d = i12 + 1;
            }
            u uVar4 = uVarArr[i10];
            Object[] buffer = Kj.s.f11299e.f11303d;
            uVar4.getClass();
            kotlin.jvm.internal.l.g(buffer, "buffer");
            uVar4.f3044b = buffer;
            uVar4.f3045c = 0;
            uVar4.f3046d = 0;
            i10--;
        }
        this.f3017c = false;
    }

    public int c(int i10) {
        u[] uVarArr = (u[]) this.f3018d;
        u uVar = uVarArr[i10];
        int i11 = uVar.f3046d;
        if (i11 < uVar.f3045c) {
            return i10;
        }
        Object[] objArr = uVar.f3044b;
        if (i11 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i11];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        t tVar = (t) obj;
        if (i10 == 6) {
            u uVar2 = uVarArr[i10 + 1];
            Object[] objArr2 = tVar.f3040d;
            uVar2.a(objArr2, objArr2.length, 0);
        } else {
            uVarArr[i10 + 1].a(tVar.f3040d, Integer.bitCount(tVar.f3037a) * 2, 0);
        }
        return c(i10 + 1);
    }

    public int d(int i10) {
        u[] uVarArr = (u[]) this.f3018d;
        u uVar = uVarArr[i10];
        int i11 = uVar.f3046d;
        if (i11 < uVar.f3045c) {
            return i10;
        }
        Object[] objArr = uVar.f3044b;
        if (i11 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i11];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        Kj.s sVar = (Kj.s) obj;
        if (i10 == 6) {
            u uVar2 = uVarArr[i10 + 1];
            Object[] objArr2 = sVar.f11303d;
            int length2 = objArr2.length;
            uVar2.getClass();
            uVar2.f3044b = objArr2;
            uVar2.f3045c = length2;
            uVar2.f3046d = 0;
        } else {
            u uVar3 = uVarArr[i10 + 1];
            Object[] buffer = sVar.f11303d;
            int iBitCount = Integer.bitCount(sVar.f11300a) * 2;
            uVar3.getClass();
            kotlin.jvm.internal.l.g(buffer, "buffer");
            uVar3.f3044b = buffer;
            uVar3.f3045c = iBitCount;
            uVar3.f3046d = 0;
        }
        return d(i10 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3015a) {
            case 0:
                break;
        }
        return this.f3017c;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f3015a) {
            case 0:
                if (!this.f3017c) {
                    throw new NoSuchElementException();
                }
                Object next = ((u[]) this.f3018d)[this.f3016b].next();
                a();
                return next;
            default:
                if (!this.f3017c) {
                    throw new NoSuchElementException();
                }
                Object next2 = ((u[]) this.f3018d)[this.f3016b].next();
                b();
                return next2;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.f3015a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(Kj.s node, u[] uVarArr) {
        this.f3015a = 1;
        kotlin.jvm.internal.l.g(node, "node");
        this.f3018d = uVarArr;
        this.f3017c = true;
        u uVar = uVarArr[0];
        Object[] buffer = node.f11303d;
        int iBitCount = Integer.bitCount(node.f11300a) * 2;
        uVar.getClass();
        kotlin.jvm.internal.l.g(buffer, "buffer");
        uVar.f3044b = buffer;
        uVar.f3045c = iBitCount;
        uVar.f3046d = 0;
        this.f3016b = 0;
        b();
    }
}
