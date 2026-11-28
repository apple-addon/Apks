package p902ui;

import bi.AbstractC10052D;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ui.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23534e extends AbstractC10052D {

    /* JADX INFO: renamed from: a */
    public final int f78735a;

    /* JADX INFO: renamed from: b */
    public final int f78736b;

    /* JADX INFO: renamed from: c */
    public boolean f78737c;

    /* JADX INFO: renamed from: d */
    public int f78738d;

    public C23534e(int i10, int i11, int i12) {
        this.f78735a = i12;
        this.f78736b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f78737c = z10;
        this.f78738d = z10 ? i10 : i11;
    }

    @Override // bi.AbstractC10052D
    /* JADX INFO: renamed from: a */
    public final int mo2110a() {
        int i10 = this.f78738d;
        if (i10 != this.f78736b) {
            this.f78738d = this.f78735a + i10;
            return i10;
        }
        if (!this.f78737c) {
            throw new NoSuchElementException();
        }
        this.f78737c = false;
        return i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f78737c;
    }
}
