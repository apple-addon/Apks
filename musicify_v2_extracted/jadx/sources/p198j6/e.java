package p198j6;

import android.view.View;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T extends View> implements k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f60223a;

    /* JADX WARN: Multi-variable type inference failed */
    public e(View view) {
        this.f60223a = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return l.c(this.f60223a, ((e) obj).f60223a);
        }
        return false;
    }

    @Override // p198j6.k
    public final T getView() {
        return this.f60223a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f60223a.hashCode() * 31);
    }

    @Override // p198j6.k
    public final boolean r() {
        return true;
    }
}
