package androidx.loader.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LoaderManagerImpl extends androidx.loader.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f31600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.loader.app.LoaderManagerImpl.a f31601b;

    /* JADX INFO: compiled from: MusicApp */
    public static class LoaderInfo<D> extends androidx.lifecycle.MutableLiveData<D> implements v3.b.a<D> {
        private final android.os.Bundle mArgs;
        private final int mId;
        private androidx.lifecycle.C mLifecycleOwner;
        private final p431v3.b<D> mLoader;
        private androidx.loader.app.LoaderManagerImpl.LoaderObserver<D> mObserver;
        private p431v3.b<D> mPriorLoader;

        public LoaderInfo(int r1, android.os.Bundle r2, p431v3.b<D> r3, p431v3.b<D> r4) {
                r0 = this;
                r0.<init>()
                r0.mId = r1
                r0.mArgs = r2
                r0.mLoader = r3
                r0.mPriorLoader = r4
                androidx.loader.app.LoaderManagerImpl$LoaderInfo r2 = r3.f77218b
                if (r2 != 0) goto L14
                r3.f77218b = r0
                r3.f77217a = r1
                return
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "There is already a listener registered"
                r0.<init>(r1)
                throw r0
        }

        public p431v3.b<D> destroy(boolean r5) {
                r4 = this;
                v3.b<D> r0 = r4.mLoader
                r0.a()
                v3.b<D> r0 = r4.mLoader
                r1 = 1
                r0.f77220d = r1
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r0 = r4.mObserver
                if (r0 == 0) goto L16
                r4.removeObserver(r0)
                if (r5 == 0) goto L16
                r0.reset()
            L16:
                v3.b<D> r2 = r4.mLoader
                androidx.loader.app.LoaderManagerImpl$LoaderInfo r3 = r2.f77218b
                if (r3 == 0) goto L44
                if (r3 != r4) goto L3c
                r3 = 0
                r2.f77218b = r3
                if (r0 == 0) goto L29
                boolean r0 = r0.hasDeliveredData()
                if (r0 == 0) goto L2b
            L29:
                if (r5 == 0) goto L39
            L2b:
                v3.b<D> r5 = r4.mLoader
                r5.f77221e = r1
                r0 = 0
                r5.f77219c = r0
                r5.f77220d = r0
                r5.f77222f = r0
                v3.b<D> r4 = r4.mPriorLoader
                return r4
            L39:
                v3.b<D> r4 = r4.mLoader
                return r4
            L3c:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Attempting to unregister the wrong listener"
                r4.<init>(r5)
                throw r4
            L44:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "No listener register"
                r4.<init>(r5)
                throw r4
        }

        public void dump(java.lang.String r6, java.io.FileDescriptor r7, java.io.PrintWriter r8, java.lang.String[] r9) {
                r5 = this;
                r8.print(r6)
                java.lang.String r7 = "mId="
                r8.print(r7)
                int r9 = r5.mId
                r8.print(r9)
                java.lang.String r9 = " mArgs="
                r8.print(r9)
                android.os.Bundle r9 = r5.mArgs
                r8.println(r9)
                r8.print(r6)
                java.lang.String r9 = "mLoader="
                r8.print(r9)
                v3.b<D> r9 = r5.mLoader
                r8.println(r9)
                v3.b<D> r9 = r5.mLoader
                java.lang.String r0 = "  "
                java.lang.String r1 = A.c.d(r6, r0)
                v3.a r9 = (p431v3.a) r9
                r9.getClass()
                r8.print(r1)
                r8.print(r7)
                int r7 = r9.f77217a
                r8.print(r7)
                java.lang.String r7 = " mListener="
                r8.print(r7)
                androidx.loader.app.LoaderManagerImpl$LoaderInfo r7 = r9.f77218b
                r8.println(r7)
                boolean r7 = r9.f77219c
                r2 = 0
                java.lang.String r3 = "mStarted="
                if (r7 != 0) goto L52
                boolean r7 = r9.f77222f
                if (r7 != 0) goto L52
                goto L6f
            L52:
                r8.print(r1)
                r8.print(r3)
                boolean r7 = r9.f77219c
                r8.print(r7)
                java.lang.String r7 = " mContentChanged="
                r8.print(r7)
                boolean r7 = r9.f77222f
                r8.print(r7)
                java.lang.String r7 = " mProcessingChange="
                r8.print(r7)
                r8.println(r2)
            L6f:
                boolean r7 = r9.f77220d
                if (r7 != 0) goto L77
                boolean r7 = r9.f77221e
                if (r7 == 0) goto L8e
            L77:
                r8.print(r1)
                java.lang.String r7 = "mAbandoned="
                r8.print(r7)
                boolean r7 = r9.f77220d
                r8.print(r7)
                java.lang.String r7 = " mReset="
                r8.print(r7)
                boolean r7 = r9.f77221e
                r8.println(r7)
            L8e:
                v3.a<D>$a r7 = r9.f77214h
                java.lang.String r4 = " waiting="
                if (r7 == 0) goto Lac
                r8.print(r1)
                java.lang.String r7 = "mTask="
                r8.print(r7)
                v3.a<D>$a r7 = r9.f77214h
                r8.print(r7)
                r8.print(r4)
                v3.a<D>$a r7 = r9.f77214h
                r7.getClass()
                r8.println(r2)
            Lac:
                v3.a<D>$a r7 = r9.f77215i
                if (r7 == 0) goto Lc8
                r8.print(r1)
                java.lang.String r7 = "mCancellingTask="
                r8.print(r7)
                v3.a<D>$a r7 = r9.f77215i
                r8.print(r7)
                r8.print(r4)
                v3.a<D>$a r7 = r9.f77215i
                r7.getClass()
                r8.println(r2)
            Lc8:
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r7 = r5.mObserver
                if (r7 == 0) goto Le2
                r8.print(r6)
                java.lang.String r7 = "mCallbacks="
                r8.print(r7)
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r7 = r5.mObserver
                r8.println(r7)
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r7 = r5.mObserver
                java.lang.String r9 = A.c.d(r6, r0)
                r7.dump(r9, r8)
            Le2:
                r8.print(r6)
                java.lang.String r7 = "mData="
                r8.print(r7)
                v3.b r7 = r5.getLoader()
                java.lang.Object r9 = r5.getValue()
                r7.getClass()
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r0 = 64
                r7.<init>(r0)
                if (r9 != 0) goto L104
                java.lang.String r9 = "null"
                r7.append(r9)
                goto L124
            L104:
                java.lang.Class r9 = r9.getClass()
                java.lang.String r0 = r9.getSimpleName()
                r7.append(r0)
                java.lang.String r0 = "{"
                r7.append(r0)
                int r9 = java.lang.System.identityHashCode(r9)
                java.lang.String r9 = java.lang.Integer.toHexString(r9)
                r7.append(r9)
                java.lang.String r9 = "}"
                r7.append(r9)
            L124:
                java.lang.String r7 = r7.toString()
                r8.println(r7)
                r8.print(r6)
                r8.print(r3)
                boolean r5 = r5.hasActiveObservers()
                r8.println(r5)
                return
        }

        public p431v3.b<D> getLoader() {
                r0 = this;
                v3.b<D> r0 = r0.mLoader
                return r0
        }

        public boolean isCallbackWaitingForData() {
                r2 = this;
                boolean r0 = r2.hasActiveObservers()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r2 = r2.mObserver
                if (r2 == 0) goto L14
                boolean r2 = r2.hasDeliveredData()
                if (r2 != 0) goto L14
                r2 = 1
                return r2
            L14:
                return r1
        }

        public void markForRedelivery() {
                r2 = this;
                androidx.lifecycle.C r0 = r2.mLifecycleOwner
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r1 = r2.mObserver
                if (r0 == 0) goto Le
                if (r1 == 0) goto Le
                super.removeObserver(r1)
                r2.observe(r0, r1)
            Le:
                return
        }

        @Override // androidx.lifecycle.H
        public void onActive() {
                r1 = this;
                v3.b<D> r1 = r1.mLoader
                r0 = 1
                r1.f77219c = r0
                r0 = 0
                r1.f77221e = r0
                r1.f77220d = r0
                ae.f r1 = (p016ae.f) r1
                java.util.concurrent.Semaphore r0 = r1.f29063j
                r0.drainPermits()
                r1.a()
                v3.a$a r0 = new v3.a$a
                r0.<init>(r1)
                r1.f77214h = r0
                r1.b()
                return
        }

        @Override // androidx.lifecycle.H
        public void onInactive() {
                r1 = this;
                v3.b<D> r1 = r1.mLoader
                r0 = 0
                r1.f77219c = r0
                return
        }

        @Override // v3.b.a
        public void onLoadComplete(p431v3.b<D> r2, D r3) {
                r1 = this;
                android.os.Looper r2 = android.os.Looper.myLooper()
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                if (r2 != r0) goto Le
                r1.setValue(r3)
                return
            Le:
                r1.postValue(r3)
                return
        }

        @Override // androidx.lifecycle.H
        public void removeObserver(androidx.lifecycle.K<? super D> r1) {
                r0 = this;
                super.removeObserver(r1)
                r1 = 0
                r0.mLifecycleOwner = r1
                r0.mObserver = r1
                return
        }

        public p431v3.b<D> setCallback(androidx.lifecycle.C r3, androidx.loader.app.a.InterfaceC0370a<D> r4) {
                r2 = this;
                androidx.loader.app.LoaderManagerImpl$LoaderObserver r0 = new androidx.loader.app.LoaderManagerImpl$LoaderObserver
                v3.b<D> r1 = r2.mLoader
                r0.<init>(r1, r4)
                r2.observe(r3, r0)
                androidx.loader.app.LoaderManagerImpl$LoaderObserver<D> r4 = r2.mObserver
                if (r4 == 0) goto L11
                r2.removeObserver(r4)
            L11:
                r2.mLifecycleOwner = r3
                r2.mObserver = r0
                v3.b<D> r2 = r2.mLoader
                return r2
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
        public void setValue(D r2) {
                r1 = this;
                super.setValue(r2)
                v3.b<D> r2 = r1.mPriorLoader
                if (r2 == 0) goto L14
                r0 = 1
                r2.f77221e = r0
                r0 = 0
                r2.f77219c = r0
                r2.f77220d = r0
                r2.f77222f = r0
                r2 = 0
                r1.mPriorLoader = r2
            L14:
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 64
                r0.<init>(r1)
                java.lang.String r1 = "LoaderInfo{"
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " #"
                r0.append(r1)
                int r1 = r2.mId
                r0.append(r1)
                java.lang.String r1 = " : "
                r0.append(r1)
                v3.b<D> r2 = r2.mLoader
                java.lang.Class r2 = r2.getClass()
                java.lang.String r1 = r2.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = "{"
                r0.append(r1)
                int r2 = java.lang.System.identityHashCode(r2)
                java.lang.String r2 = java.lang.Integer.toHexString(r2)
                r0.append(r2)
                java.lang.String r2 = "}}"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class LoaderObserver<D> implements androidx.lifecycle.K<D> {
        private final androidx.loader.app.a.InterfaceC0370a<D> mCallback;
        private boolean mDeliveredData;
        private final p431v3.b<D> mLoader;

        public LoaderObserver(p431v3.b<D> r2, androidx.loader.app.a.InterfaceC0370a<D> r3) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.mDeliveredData = r0
                r1.mLoader = r2
                r1.mCallback = r3
                return
        }

        public void dump(java.lang.String r1, java.io.PrintWriter r2) {
                r0 = this;
                r2.print(r1)
                java.lang.String r1 = "mDeliveredData="
                r2.print(r1)
                boolean r0 = r0.mDeliveredData
                r2.println(r0)
                return
        }

        public boolean hasDeliveredData() {
                r0 = this;
                boolean r0 = r0.mDeliveredData
                return r0
        }

        @Override // androidx.lifecycle.K
        public void onChanged(D r2) {
                r1 = this;
                r0 = 1
                r1.mDeliveredData = r0
                androidx.loader.app.a$a<D> r1 = r1.mCallback
                ae.u r1 = (p016ae.u) r1
                r1.getClass()
                java.lang.Void r2 = (java.lang.Void) r2
                com.google.android.gms.auth.api.signin.internal.SignInHubActivity r1 = r1.f29072a
                int r2 = r1.f52739f0
                android.content.Intent r0 = r1.f52740g0
                r1.setResult(r2, r0)
                r1.finish()
                return
        }

        public void reset() {
                r1 = this;
                boolean r0 = r1.mDeliveredData
                if (r0 == 0) goto L9
                androidx.loader.app.a$a<D> r1 = r1.mCallback
                r1.getClass()
            L9:
                return
        }

        public java.lang.String toString() {
                r0 = this;
                androidx.loader.app.a$a<D> r0 = r0.mCallback
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.lifecycle.b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final androidx.loader.app.LoaderManagerImpl.a.C0369a f31602c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F.c0<androidx.loader.app.LoaderManagerImpl.LoaderInfo> f31603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31604b;

        /* JADX INFO: renamed from: androidx.loader.app.LoaderManagerImpl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0369a implements androidx.lifecycle.e0.c {
            @Override // androidx.lifecycle.e0.c
            public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
                    r0 = this;
                    androidx.loader.app.LoaderManagerImpl$a r0 = new androidx.loader.app.LoaderManagerImpl$a
                    r0.<init>()
                    return r0
            }
        }

        static {
                androidx.loader.app.LoaderManagerImpl$a$a r0 = new androidx.loader.app.LoaderManagerImpl$a$a
                r0.<init>()
                androidx.loader.app.LoaderManagerImpl.a.f31602c = r0
                return
        }

        public a() {
                r1 = this;
                r1.<init>()
                F.c0 r0 = new F.c0
                r0.<init>()
                r1.f31603a = r0
                r0 = 0
                r1.f31604b = r0
                return
        }

        @Override // androidx.lifecycle.b0
        public final void onCleared() {
                r5 = this;
                super.onCleared()
                F.c0<androidx.loader.app.LoaderManagerImpl$LoaderInfo> r5 = r5.f31603a
                int r0 = r5.h()
                r1 = 0
                r2 = r1
            Lb:
                if (r2 >= r0) goto L1a
                java.lang.Object r3 = r5.i(r2)
                androidx.loader.app.LoaderManagerImpl$LoaderInfo r3 = (androidx.loader.app.LoaderManagerImpl.LoaderInfo) r3
                r4 = 1
                r3.destroy(r4)
                int r2 = r2 + 1
                goto Lb
            L1a:
                int r0 = r5.f3598d
                java.lang.Object[] r2 = r5.f3597c
                r3 = r1
            L1f:
                if (r3 >= r0) goto L27
                r4 = 0
                r2[r3] = r4
                int r3 = r3 + 1
                goto L1f
            L27:
                r5.f3598d = r1
                r5.f3595a = r1
                return
        }
    }

    public LoaderManagerImpl(androidx.lifecycle.C r3, androidx.lifecycle.f0 r4) {
            r2 = this;
            r2.<init>()
            r2.f31600a = r3
            androidx.loader.app.LoaderManagerImpl$a$a r3 = androidx.loader.app.LoaderManagerImpl.a.f31602c
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r4, r0)
            s3.a$a r0 = p374s3.a.C0822a.f75177b
            java.lang.String r1 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r0, r1)
            u3.d r1 = new u3.d
            r1.<init>(r4, r3, r0)
            java.lang.Class<androidx.loader.app.LoaderManagerImpl$a> r3 = androidx.loader.app.LoaderManagerImpl.a.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r4 = r3.h()
            if (r4 == 0) goto L33
            java.lang.String r0 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r4 = r0.concat(r4)
            androidx.lifecycle.b0 r3 = r1.a(r4, r3)
            androidx.loader.app.LoaderManagerImpl$a r3 = (androidx.loader.app.LoaderManagerImpl.a) r3
            r2.f31601b = r3
            return
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            r2.<init>(r3)
            throw r2
    }

    @java.lang.Deprecated
    public final void b(java.lang.String r5, java.io.FileDescriptor r6, java.io.PrintWriter r7, java.lang.String[] r8) {
            r4 = this;
            androidx.loader.app.LoaderManagerImpl$a r4 = r4.f31601b
            F.c0<androidx.loader.app.LoaderManagerImpl$LoaderInfo> r4 = r4.f31603a
            int r0 = r4.h()
            if (r0 <= 0) goto L51
            r7.print(r5)
            java.lang.String r0 = "Loaders:"
            r7.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "    "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
        L24:
            int r2 = r4.h()
            if (r1 >= r2) goto L51
            java.lang.Object r2 = r4.i(r1)
            androidx.loader.app.LoaderManagerImpl$LoaderInfo r2 = (androidx.loader.app.LoaderManagerImpl.LoaderInfo) r2
            r7.print(r5)
            java.lang.String r3 = "  #"
            r7.print(r3)
            int r3 = r4.f(r1)
            r7.print(r3)
            java.lang.String r3 = ": "
            r7.print(r3)
            java.lang.String r3 = r2.toString()
            r7.println(r3)
            r2.dump(r0, r6, r7, r8)
            int r1 = r1 + 1
            goto L24
        L51:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.String r1 = "LoaderManager{"
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " in "
            r0.append(r1)
            java.lang.Object r2 = r2.f31600a
            java.lang.Class r2 = r2.getClass()
            java.lang.String r1 = r2.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "{"
            r0.append(r1)
            int r2 = java.lang.System.identityHashCode(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = "}}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
