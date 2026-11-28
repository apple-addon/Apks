package androidx.lifecycle;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = BR.hideTitle)
public final class LiveDataKt$observe$wrappedObserver$1<T> implements K {
    final /* synthetic */ p308oi.l<T, Unit> $onChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveDataKt$observe$wrappedObserver$1(p308oi.l<? super T, Unit> lVar) {
        this.$onChanged = lVar;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(T t9) {
        this.$onChanged.invoke(t9);
    }
}
