package p468x2;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements Iterator<View>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f82797b;

    public J(ViewGroup viewGroup) {
        this.f82797b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f82796a < this.f82797b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f82796a;
        this.f82796a = i10 + 1;
        View childAt = this.f82797b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f82796a - 1;
        this.f82796a = i10;
        this.f82797b.removeViewAt(i10);
    }
}
