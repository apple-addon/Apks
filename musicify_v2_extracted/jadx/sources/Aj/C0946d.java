package Aj;

import java.util.Arrays;
import java.util.Iterator;
import p042bi.AbstractC3138b;
import p426uj.U;

/* JADX INFO: renamed from: Aj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0946d<T> extends AbstractC0945c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f508b;

    /* JADX INFO: renamed from: Aj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3138b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f509c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0946d<T> f510d;

        public a(C0946d<T> c0946d) {
            this.f510d = c0946d;
        }

        @Override // p042bi.AbstractC3138b
        public final void a() {
            int i10;
            Object[] objArr;
            do {
                i10 = this.f509c + 1;
                this.f509c = i10;
                objArr = this.f510d.f507a;
                if (i10 >= objArr.length) {
                    break;
                }
            } while (objArr[i10] == null);
            if (i10 >= objArr.length) {
                this.f36235a = 2;
                return;
            }
            T t9 = (T) objArr[i10];
            kotlin.jvm.internal.l.e(t9, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            this.f36236b = t9;
            this.f36235a = 1;
        }
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
        return this.f508b;
    }

    @Override // Aj.AbstractC0945c
    public final void e(int i10, U value) {
        kotlin.jvm.internal.l.g(value, "value");
        Object[] objArr = this.f507a;
        if (objArr.length <= i10) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i10);
            Object[] objArrCopyOf = Arrays.copyOf(this.f507a, length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f507a = objArrCopyOf;
        }
        Object[] objArr2 = this.f507a;
        if (objArr2[i10] == null) {
            this.f508b++;
        }
        objArr2[i10] = value;
    }

    @Override // Aj.AbstractC0945c
    public final T get(int i10) {
        return (T) p042bi.n.W(i10, this.f507a);
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
