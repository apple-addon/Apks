package T4;

import androidx.paging.AbstractC2950x;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V extends kotlin.jvm.internal.n implements p308oi.l<WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f20910a = new V(1);

    @Override // p308oi.l
    public final Boolean invoke(WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> weakReference) {
        WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> it = weakReference;
        kotlin.jvm.internal.l.g(it, "it");
        return Boolean.valueOf(it.get() == null);
    }
}
