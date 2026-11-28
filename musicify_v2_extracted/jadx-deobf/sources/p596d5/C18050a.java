package p596d5;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: d5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18050a implements InterfaceC18051b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18051b f58074a;

    /* JADX INFO: renamed from: b */
    public int f58075b = 0;

    /* JADX INFO: renamed from: c */
    public int f58076c = -1;

    /* JADX INFO: renamed from: d */
    public int f58077d = -1;

    /* JADX INFO: renamed from: e */
    public Object f58078e = null;

    public C18050a(InterfaceC18051b interfaceC18051b) {
        this.f58074a = interfaceC18051b;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: a */
    public final void mo8623a(int i10, int i11) {
        int i12;
        if (this.f58075b == 1 && i10 >= (i12 = this.f58076c)) {
            int i13 = this.f58077d;
            if (i10 <= i12 + i13) {
                this.f58077d = i13 + i11;
                this.f58076c = Math.min(i10, i12);
                return;
            }
        }
        m24065c();
        this.f58076c = i10;
        this.f58077d = i11;
        this.f58075b = 1;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: b */
    public final void mo8624b(int i10, int i11) {
        int i12;
        if (this.f58075b == 2 && (i12 = this.f58076c) >= i10 && i12 <= i10 + i11) {
            this.f58077d += i11;
            this.f58076c = i10;
        } else {
            m24065c();
            this.f58076c = i10;
            this.f58077d = i11;
            this.f58075b = 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24065c() {
        int i10 = this.f58075b;
        if (i10 == 0) {
            return;
        }
        InterfaceC18051b interfaceC18051b = this.f58074a;
        if (i10 == 1) {
            interfaceC18051b.mo8623a(this.f58076c, this.f58077d);
        } else if (i10 == 2) {
            interfaceC18051b.mo8624b(this.f58076c, this.f58077d);
        } else if (i10 == 3) {
            interfaceC18051b.mo8625d(this.f58076c, this.f58077d, this.f58078e);
        }
        this.f58078e = null;
        this.f58075b = 0;
    }

    @Override // p596d5.InterfaceC18051b
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: d */
    public final void mo8625d(int i10, int i11, Object obj) {
        int i12;
        int i13;
        int i14;
        if (this.f58075b == 3 && i10 <= (i13 = this.f58077d + (i12 = this.f58076c)) && (i14 = i10 + i11) >= i12 && this.f58078e == obj) {
            this.f58076c = Math.min(i10, i12);
            this.f58077d = Math.max(i13, i14) - this.f58076c;
            return;
        }
        m24065c();
        this.f58076c = i10;
        this.f58077d = i11;
        this.f58078e = obj;
        this.f58075b = 3;
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: e */
    public final void mo8626e(int i10, int i11) {
        m24065c();
        this.f58074a.mo8626e(i10, i11);
    }
}
