package p402T4;

import kotlin.jvm.internal.C19981l;
import p596d5.InterfaceC18051b;

/* JADX INFO: renamed from: T4.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6289H<T> implements InterfaceC18051b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6320g0<T> f21114a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18051b f21115b;

    /* JADX INFO: renamed from: c */
    public int f21116c;

    /* JADX INFO: renamed from: d */
    public int f21117d;

    /* JADX INFO: renamed from: e */
    public int f21118e;

    /* JADX INFO: renamed from: f */
    public int f21119f;

    /* JADX INFO: renamed from: g */
    public int f21120g;

    public C6289H(InterfaceC6320g0<T> oldList, InterfaceC6320g0<T> newList, InterfaceC18051b interfaceC18051b) {
        C19981l.m26525g(oldList, "oldList");
        C19981l.m26525g(newList, "newList");
        this.f21114a = newList;
        this.f21115b = interfaceC18051b;
        this.f21116c = oldList.mo8632f();
        this.f21117d = oldList.mo8633n();
        this.f21118e = oldList.mo8631d();
        this.f21119f = 1;
        this.f21120g = 1;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: a */
    public final void mo8623a(int i10, int i11) {
        int i12 = this.f21118e;
        InterfaceC18051b interfaceC18051b = this.f21115b;
        if (i10 >= i12 && this.f21120g != 2) {
            int iMin = Math.min(i11, this.f21117d);
            if (iMin > 0) {
                this.f21120g = 3;
                interfaceC18051b.mo8625d(this.f21116c + i10, iMin, EnumC6341r.PLACEHOLDER_TO_ITEM);
                this.f21117d -= iMin;
            }
            int i13 = i11 - iMin;
            if (i13 > 0) {
                interfaceC18051b.mo8623a(i10 + iMin + this.f21116c, i13);
            }
        } else if (i10 <= 0 && this.f21119f != 2) {
            int iMin2 = Math.min(i11, this.f21116c);
            if (iMin2 > 0) {
                this.f21119f = 3;
                interfaceC18051b.mo8625d((0 - iMin2) + this.f21116c, iMin2, EnumC6341r.PLACEHOLDER_TO_ITEM);
                this.f21116c -= iMin2;
            }
            int i14 = i11 - iMin2;
            if (i14 > 0) {
                interfaceC18051b.mo8623a(this.f21116c, i14);
            }
        } else {
            interfaceC18051b.mo8623a(i10 + this.f21116c, i11);
        }
        this.f21118e += i11;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: b */
    public final void mo8624b(int i10, int i11) {
        int i12;
        int i13 = i10 + i11;
        int i14 = this.f21118e;
        InterfaceC18051b interfaceC18051b = this.f21115b;
        InterfaceC6320g0<T> interfaceC6320g0 = this.f21114a;
        if (i13 >= i14 && this.f21120g != 3) {
            int iMin = Math.min(interfaceC6320g0.mo8633n() - this.f21117d, i11);
            i12 = iMin >= 0 ? iMin : 0;
            int i15 = i11 - i12;
            if (i12 > 0) {
                this.f21120g = 2;
                interfaceC18051b.mo8625d(this.f21116c + i10, i12, EnumC6341r.ITEM_TO_PLACEHOLDER);
                this.f21117d += i12;
            }
            if (i15 > 0) {
                interfaceC18051b.mo8624b(i10 + i12 + this.f21116c, i15);
            }
        } else if (i10 <= 0 && this.f21119f != 3) {
            int iMin2 = Math.min(interfaceC6320g0.mo8632f() - this.f21116c, i11);
            i12 = iMin2 >= 0 ? iMin2 : 0;
            int i16 = i11 - i12;
            if (i16 > 0) {
                interfaceC18051b.mo8624b(this.f21116c, i16);
            }
            if (i12 > 0) {
                this.f21119f = 2;
                interfaceC18051b.mo8625d(this.f21116c, i12, EnumC6341r.ITEM_TO_PLACEHOLDER);
                this.f21116c += i12;
            }
        } else {
            interfaceC18051b.mo8624b(i10 + this.f21116c, i11);
        }
        this.f21118e -= i11;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: d */
    public final void mo8625d(int i10, int i11, Object obj) {
        this.f21115b.mo8625d(i10 + this.f21116c, i11, obj);
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: e */
    public final void mo8626e(int i10, int i11) {
        int i12 = this.f21116c;
        this.f21115b.mo8626e(i10 + i12, i11 + i12);
    }
}
