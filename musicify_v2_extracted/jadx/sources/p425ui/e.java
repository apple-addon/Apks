package p425ui;

import java.util.NoSuchElementException;
import p042bi.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76982d;

    public e(int i10, int i11, int i12) {
        this.f76979a = i12;
        this.f76980b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f76981c = z10;
        this.f76982d = z10 ? i10 : i11;
    }

    @Override // p042bi.D
    public final int a() {
        int i10 = this.f76982d;
        if (i10 != this.f76980b) {
            this.f76982d = this.f76979a + i10;
            return i10;
        }
        if (!this.f76981c) {
            throw new NoSuchElementException();
        }
        this.f76981c = false;
        return i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f76981c;
    }
}
