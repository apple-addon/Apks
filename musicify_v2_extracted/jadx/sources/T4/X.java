package T4;

import androidx.paging.AbstractC2950x;
import androidx.paging.C2929b;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends kotlin.jvm.internal.n implements p308oi.l<WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2929b f20915a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(C2929b c2929b) {
        super(1);
        this.f20915a = c2929b;
    }

    @Override // p308oi.l
    public final Boolean invoke(WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> weakReference) {
        WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> it = weakReference;
        kotlin.jvm.internal.l.g(it, "it");
        return Boolean.valueOf(it.get() == null || it.get() == this.f20915a);
    }
}
