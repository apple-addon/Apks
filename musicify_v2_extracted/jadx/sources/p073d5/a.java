package p073d5;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f56574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56575b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56576c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56577d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f56578e = null;

    public a(b bVar) {
        this.f56574a = bVar;
    }

    @Override // p073d5.b
    public final void a(int i10, int i11) {
        int i12;
        if (this.f56575b == 1 && i10 >= (i12 = this.f56576c)) {
            int i13 = this.f56577d;
            if (i10 <= i12 + i13) {
                this.f56577d = i13 + i11;
                this.f56576c = Math.min(i10, i12);
                return;
            }
        }
        c();
        this.f56576c = i10;
        this.f56577d = i11;
        this.f56575b = 1;
    }

    @Override // p073d5.b
    public final void b(int i10, int i11) {
        int i12;
        if (this.f56575b == 2 && (i12 = this.f56576c) >= i10 && i12 <= i10 + i11) {
            this.f56577d += i11;
            this.f56576c = i10;
        } else {
            c();
            this.f56576c = i10;
            this.f56577d = i11;
            this.f56575b = 2;
        }
    }

    public final void c() {
        int i10 = this.f56575b;
        if (i10 == 0) {
            return;
        }
        b bVar = this.f56574a;
        if (i10 == 1) {
            bVar.a(this.f56576c, this.f56577d);
        } else if (i10 == 2) {
            bVar.b(this.f56576c, this.f56577d);
        } else if (i10 == 3) {
            bVar.d(this.f56576c, this.f56577d, this.f56578e);
        }
        this.f56578e = null;
        this.f56575b = 0;
    }

    @Override // p073d5.b
    @SuppressLint({"UnknownNullness"})
    public final void d(int i10, int i11, Object obj) {
        int i12;
        int i13;
        int i14;
        if (this.f56575b == 3 && i10 <= (i13 = this.f56577d + (i12 = this.f56576c)) && (i14 = i10 + i11) >= i12 && this.f56578e == obj) {
            this.f56576c = Math.min(i10, i12);
            this.f56577d = Math.max(i13, i14) - this.f56576c;
            return;
        }
        c();
        this.f56576c = i10;
        this.f56577d = i11;
        this.f56578e = obj;
        this.f56575b = 3;
    }

    @Override // p073d5.b
    public final void e(int i10, int i11) {
        c();
        this.f56574a.e(i10, i11);
    }
}
