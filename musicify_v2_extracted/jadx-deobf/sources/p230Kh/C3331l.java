package p230Kh;

import java.util.Objects;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p167Hh.AbstractC1970c;
import p195J3.C2519q;

/* JADX INFO: renamed from: Kh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3331l<T> extends AbstractC25923i<T> {

    /* JADX INFO: renamed from: a */
    public final T[] f11231a;

    /* JADX INFO: renamed from: Kh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC1970c<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11232a;

        /* JADX INFO: renamed from: b */
        public final T[] f11233b;

        /* JADX INFO: renamed from: c */
        public int f11234c;

        /* JADX INFO: renamed from: d */
        public boolean f11235d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f11236e;

        public a(InterfaceC25925k<? super T> interfaceC25925k, T[] tArr) {
            this.f11232a = interfaceC25925k;
            this.f11233b = tArr;
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f11234c = this.f11233b.length;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11236e = true;
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11236e;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            this.f11235d = true;
            return 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return this.f11234c == this.f11233b.length;
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() {
            int i10 = this.f11234c;
            T[] tArr = this.f11233b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f11234c = i10 + 1;
            T t9 = tArr[i10];
            Objects.requireNonNull(t9, "The array element is null");
            return t9;
        }
    }

    public C3331l(T[] tArr) {
        this.f11231a = tArr;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        T[] tArr = this.f11231a;
        a aVar = new a(interfaceC25925k, tArr);
        interfaceC25925k.mo1742a(aVar);
        if (aVar.f11235d) {
            return;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length && !aVar.f11236e; i10++) {
            T t9 = tArr[i10];
            if (t9 == null) {
                aVar.f11232a.onError(new NullPointerException(C2519q.m4021d(i10, "The element at index ", " is null")));
                return;
            }
            aVar.f11232a.mo1744c(t9);
        }
        if (aVar.f11236e) {
            return;
        }
        aVar.f11232a.mo1743b();
    }
}
