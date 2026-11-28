package p943x2;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: x2.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24866J implements Iterator<View>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f84644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f84645b;

    public C24866J(ViewGroup viewGroup) {
        this.f84645b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f84644a < this.f84645b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f84644a;
        this.f84644a = i10 + 1;
        View childAt = this.f84645b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f84644a - 1;
        this.f84644a = i10;
        this.f84645b.removeViewAt(i10);
    }
}
