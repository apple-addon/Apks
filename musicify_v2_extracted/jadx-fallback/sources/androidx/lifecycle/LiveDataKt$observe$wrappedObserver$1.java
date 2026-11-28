package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class LiveDataKt$observe$wrappedObserver$1<T> implements androidx.lifecycle.K {
    final /* synthetic */ p308oi.l<T, kotlin.Unit> $onChanged;

    public LiveDataKt$observe$wrappedObserver$1(p308oi.l<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.$onChanged = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(T r1) {
            r0 = this;
            oi.l<T, kotlin.Unit> r0 = r0.$onChanged
            r0.invoke(r1)
            return
    }
}
