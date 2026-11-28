package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import p861s.C23004b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    private C23004b<AbstractC9138H<?>, Source<?>> mSources;

    /* JADX INFO: compiled from: MusicApp */
    public static class Source<V> implements InterfaceC9141K<V> {
        final AbstractC9138H<V> mLiveData;
        final InterfaceC9141K<? super V> mObserver;
        int mVersion = -1;

        public Source(AbstractC9138H<V> abstractC9138H, InterfaceC9141K<? super V> interfaceC9141K) {
            this.mLiveData = abstractC9138H;
            this.mObserver = interfaceC9141K;
        }

        @Override // androidx.lifecycle.InterfaceC9141K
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
        this.mSources = new C23004b<>();
    }

    public <S> void addSource(AbstractC9138H<S> abstractC9138H, InterfaceC9141K<? super S> interfaceC9141K) {
        if (abstractC9138H == null) {
            throw new NullPointerException("source cannot be null");
        }
        Source<?> source = new Source<>(abstractC9138H, interfaceC9141K);
        Source<?> sourceMo29340e = this.mSources.mo29340e(abstractC9138H, source);
        if (sourceMo29340e != null && sourceMo29340e.mObserver != interfaceC9141K) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (sourceMo29340e == null && hasActiveObservers()) {
            source.plug();
        }
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void onActive() {
        Iterator<Map.Entry<AbstractC9138H<?>, Source<?>>> it = this.mSources.iterator();
        while (true) {
            C23004b.e eVar = (C23004b.e) it;
            if (!eVar.hasNext()) {
                return;
            } else {
                ((Source) ((Map.Entry) eVar.next()).getValue()).plug();
            }
        }
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void onInactive() {
        Iterator<Map.Entry<AbstractC9138H<?>, Source<?>>> it = this.mSources.iterator();
        while (true) {
            C23004b.e eVar = (C23004b.e) it;
            if (!eVar.hasNext()) {
                return;
            } else {
                ((Source) ((Map.Entry) eVar.next()).getValue()).unplug();
            }
        }
    }

    public <S> void removeSource(AbstractC9138H<S> abstractC9138H) {
        Source<?> sourceMo29341f = this.mSources.mo29341f(abstractC9138H);
        if (sourceMo29341f != null) {
            sourceMo29341f.unplug();
        }
    }

    public MediatorLiveData(T t9) {
        super(t9);
        this.mSources = new C23004b<>();
    }
}
