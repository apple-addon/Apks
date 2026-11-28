package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    private p370s.b<H<?>, Source<?>> mSources;

    /* JADX INFO: compiled from: MusicApp */
    public static class Source<V> implements K<V> {
        final H<V> mLiveData;
        final K<? super V> mObserver;
        int mVersion = -1;

        public Source(H<V> h3, K<? super V> k10) {
            this.mLiveData = h3;
            this.mObserver = k10;
        }

        @Override // androidx.lifecycle.K
        public void onChanged(V v9) {
            if (this.mVersion != this.mLiveData.getVersion()) {
                this.mVersion = this.mLiveData.getVersion();
                this.mObserver.onChanged(v9);
            }
        }

        public void plug() {
            this.mLiveData.observeForever(this);
        }

        public void unplug() {
            this.mLiveData.removeObserver(this);
        }
    }

    public MediatorLiveData() {
        this.mSources = new p370s.b<>();
    }

    public <S> void addSource(H<S> h3, K<? super S> k10) {
        if (h3 == null) {
            throw new NullPointerException("source cannot be null");
        }
        Source<?> source = new Source<>(h3, k10);
        Source<?> sourceE = this.mSources.e(h3, source);
        if (sourceE != null && sourceE.mObserver != k10) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (sourceE == null && hasActiveObservers()) {
            source.plug();
        }
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
        Iterator<Map.Entry<H<?>, Source<?>>> it = this.mSources.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            } else {
                ((Source) ((Map.Entry) eVar.next()).getValue()).plug();
            }
        }
    }

    @Override // androidx.lifecycle.H
    public void onInactive() {
        Iterator<Map.Entry<H<?>, Source<?>>> it = this.mSources.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            } else {
                ((Source) ((Map.Entry) eVar.next()).getValue()).unplug();
            }
        }
    }

    public <S> void removeSource(H<S> h3) {
        Source<?> sourceF = this.mSources.f(h3);
        if (sourceF != null) {
            sourceF.unplug();
        }
    }

    public MediatorLiveData(T t9) {
        super(t9);
        this.mSources = new p370s.b<>();
    }
}
