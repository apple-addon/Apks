package p708j6;

import android.view.View;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19319e<T extends View> implements InterfaceC19325k<T> {

    /* JADX INFO: renamed from: a */
    public final T f61794a;

    /* JADX WARN: Multi-variable type inference failed */
    public C19319e(View view) {
        this.f61794a = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19319e) {
            return C19981l.m26521c(this.f61794a, ((C19319e) obj).f61794a);
        }
        return false;
    }

    @Override // p708j6.InterfaceC19325k
    public final T getView() {
        return this.f61794a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f61794a.hashCode() * 31);
    }

    @Override // p708j6.InterfaceC19325k
    /* JADX INFO: renamed from: r */
    public final boolean mo25644r() {
        return true;
    }
}
