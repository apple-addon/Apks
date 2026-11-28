package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends androidx.lifecycle.MutableLiveData<T> {
    private p370s.b<androidx.lifecycle.H<?>, androidx.lifecycle.MediatorLiveData.Source<?>> mSources;

    /* JADX INFO: compiled from: MusicApp */
    public static class Source<V> implements androidx.lifecycle.K<V> {
        final androidx.lifecycle.H<V> mLiveData;
        final androidx.lifecycle.K<? super V> mObserver;
        int mVersion;

        public Source(androidx.lifecycle.H<V> r2, androidx.lifecycle.K<? super V> r3) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.mVersion = r0
                r1.mLiveData = r2
                r1.mObserver = r3
                return
        }

        @Override // androidx.lifecycle.K
        public void onChanged(V r3) {
                r2 = this;
                int r0 = r2.mVersion
                androidx.lifecycle.H<V> r1 = r2.mLiveData
                int r1 = r1.getVersion()
                if (r0 == r1) goto L17
                androidx.lifecycle.H<V> r0 = r2.mLiveData
                int r0 = r0.getVersion()
                r2.mVersion = r0
                androidx.lifecycle.K<? super V> r2 = r2.mObserver
                r2.onChanged(r3)
            L17:
                return
        }

        public void plug() {
                r1 = this;
                androidx.lifecycle.H<V> r0 = r1.mLiveData
                r0.observeForever(r1)
                return
        }

        public void unplug() {
                r1 = this;
                androidx.lifecycle.H<V> r0 = r1.mLiveData
                r0.removeObserver(r1)
                return
        }
    }

    public MediatorLiveData() {
            r1 = this;
            r1.<init>()
            s.b r0 = new s.b
            r0.<init>()
            r1.mSources = r0
            return
    }

    public MediatorLiveData(T r1) {
            r0 = this;
            r0.<init>(r1)
            s.b r1 = new s.b
            r1.<init>()
            r0.mSources = r1
            return
    }

    public <S> void addSource(androidx.lifecycle.H<S> r3, androidx.lifecycle.K<? super S> r4) {
            r2 = this;
            if (r3 == 0) goto L2b
            androidx.lifecycle.MediatorLiveData$Source r0 = new androidx.lifecycle.MediatorLiveData$Source
            r0.<init>(r3, r4)
            s.b<androidx.lifecycle.H<?>, androidx.lifecycle.MediatorLiveData$Source<?>> r1 = r2.mSources
            java.lang.Object r3 = r1.e(r3, r0)
            androidx.lifecycle.MediatorLiveData$Source r3 = (androidx.lifecycle.MediatorLiveData.Source) r3
            if (r3 == 0) goto L1e
            androidx.lifecycle.K<? super V> r1 = r3.mObserver
            if (r1 != r4) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "This source was already added with the different observer"
            r2.<init>(r3)
            throw r2
        L1e:
            if (r3 == 0) goto L21
            goto L2a
        L21:
            boolean r2 = r2.hasActiveObservers()
            if (r2 == 0) goto L2a
            r0.plug()
        L2a:
            return
        L2b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "source cannot be null"
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
            r2 = this;
            s.b<androidx.lifecycle.H<?>, androidx.lifecycle.MediatorLiveData$Source<?>> r2 = r2.mSources
            java.util.Iterator r2 = r2.iterator()
        L6:
            r0 = r2
            s.b$e r0 = (s.b.e) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData$Source r0 = (androidx.lifecycle.MediatorLiveData.Source) r0
            r0.plug()
            goto L6
        L1f:
            return
    }

    @Override // androidx.lifecycle.H
    public void onInactive() {
            r2 = this;
            s.b<androidx.lifecycle.H<?>, androidx.lifecycle.MediatorLiveData$Source<?>> r2 = r2.mSources
            java.util.Iterator r2 = r2.iterator()
        L6:
            r0 = r2
            s.b$e r0 = (s.b.e) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData$Source r0 = (androidx.lifecycle.MediatorLiveData.Source) r0
            r0.unplug()
            goto L6
        L1f:
            return
    }

    public <S> void removeSource(androidx.lifecycle.H<S> r1) {
            r0 = this;
            s.b<androidx.lifecycle.H<?>, androidx.lifecycle.MediatorLiveData$Source<?>> r0 = r0.mSources
            java.lang.Object r0 = r0.f(r1)
            androidx.lifecycle.MediatorLiveData$Source r0 = (androidx.lifecycle.MediatorLiveData.Source) r0
            if (r0 == 0) goto Ld
            r0.unplug()
        Ld:
            return
    }
}
