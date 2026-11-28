package p019Aj;

import bi.AbstractC10063b;
import bi.C10075n;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p903uj.AbstractC23559U;

/* JADX INFO: renamed from: Aj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0149d<T> extends AbstractC0148c<T> {

    /* JADX INFO: renamed from: a */
    public Object[] f479a;

    /* JADX INFO: renamed from: b */
    public int f480b;

    /* JADX INFO: renamed from: Aj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10063b<T> {

        /* JADX INFO: renamed from: c */
        public int f481c = -1;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C0149d<T> f482d;

        public a(C0149d<T> c0149d) {
            this.f482d = c0149d;
        }

        @Override // bi.AbstractC10063b
        /* JADX INFO: renamed from: a */
        public final void mo334a() {
            int i10;
            Object[] objArr;
            do {
                i10 = this.f481c + 1;
                this.f481c = i10;
                objArr = this.f482d.f479a;
                if (i10 >= objArr.length) {
                    break;
                }
            } while (objArr[i10] == null);
            if (i10 >= objArr.length) {
                this.f36796a = 2;
                return;
            }
            T t9 = (T) objArr[i10];
            C19981l.m26523e(t9, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            this.f36797b = t9;
            this.f36796a = 1;
        }
    }

    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: d */
    public final int mo332d() {
        return this.f480b;
    }

    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: e */
    public final void mo333e(int i10, AbstractC23559U value) {
        C19981l.m26525g(value, "value");
        Object[] objArr = this.f479a;
        if (objArr.length <= i10) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i10);
            Object[] objArrCopyOf = Arrays.copyOf(this.f479a, length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f479a = objArrCopyOf;
        }
        Object[] objArr2 = this.f479a;
        if (objArr2[i10] == null) {
            this.f480b++;
        }
        objArr2[i10] = value;
    }

    @Override // p019Aj.AbstractC0148c
    public final T get(int i10) {
        return (T) C10075n.m14363W(i10, this.f479a);
    }

    @Override // p019Aj.AbstractC0148c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
