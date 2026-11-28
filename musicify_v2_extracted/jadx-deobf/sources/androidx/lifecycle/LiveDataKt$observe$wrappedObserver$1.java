package androidx.lifecycle;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 0, 0}, m26491xi = C13449BR.hideTitle)
public final class LiveDataKt$observe$wrappedObserver$1<T> implements InterfaceC9141K {
    final /* synthetic */ InterfaceC21233l<T, Unit> $onChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveDataKt$observe$wrappedObserver$1(InterfaceC21233l<? super T, Unit> interfaceC21233l) {
        this.$onChanged = interfaceC21233l;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(T t9) {
        this.$onChanged.invoke(t9);
    }
}
