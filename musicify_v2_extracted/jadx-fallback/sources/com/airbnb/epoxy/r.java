package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r implements com.airbnb.epoxy.X {
    private static final int DELAY_TO_CHECK_ADAPTER_COUNT_MS = 3000;
    private static final com.airbnb.epoxy.k0 NO_OP_TIMER = null;
    public static android.os.Handler defaultDiffingHandler;
    public static android.os.Handler defaultModelBuildingHandler;
    private static boolean filterDuplicatesDefault;
    private static boolean globalDebugLoggingEnabled;
    private static com.airbnb.epoxy.r.d globalExceptionHandler;
    private final com.airbnb.epoxy.C3241s adapter;
    private final java.lang.Runnable buildModelsRunnable;
    private com.airbnb.epoxy.C3242t debugObserver;
    private volatile boolean filterDuplicates;
    private volatile boolean hasBuiltModelsEver;
    private final com.airbnb.epoxy.AbstractC3232i helper;
    private final java.util.List<com.airbnb.epoxy.r.e> interceptors;
    private final android.os.Handler modelBuildHandler;
    private java.util.List<com.airbnb.epoxy.r.f> modelInterceptorCallbacks;
    private com.airbnb.epoxy.C3234k modelsBeingBuilt;
    private int recyclerViewAttachCount;
    private volatile int requestedModelBuildType;
    private com.airbnb.epoxy.AbstractC3245w<?> stagedModel;
    private volatile java.lang.Thread threadBuildingModels;
    private com.airbnb.epoxy.k0 timer;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.r f37528a;

        public a(com.airbnb.epoxy.r r1) {
                r0 = this;
                r0.<init>()
                r0.f37528a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r11 = this;
                com.airbnb.epoxy.r r0 = r11.f37528a
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                com.airbnb.epoxy.r.access$002(r0, r1)
                com.airbnb.epoxy.r r0 = r11.f37528a
                r0.cancelPendingModelBuild()
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.i r0 = com.airbnb.epoxy.r.access$100(r0)
                r0.resetAutoModels()
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k r1 = new com.airbnb.epoxy.k
                com.airbnb.epoxy.r r2 = r11.f37528a
                int r2 = com.airbnb.epoxy.r.access$300(r2)
                r1.<init>(r2)
                boolean r2 = r1.f37446a
                if (r2 != 0) goto L16b
                r2 = 1
                r1.f37446a = r2
                com.airbnb.epoxy.r.access$202(r0, r1)
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k0 r0 = com.airbnb.epoxy.r.access$400(r0)
                java.lang.String r1 = "Models built"
                r0.b(r1)
                r1 = 0
                com.airbnb.epoxy.r r0 = r11.f37528a     // Catch: java.lang.Throwable -> L14c
                r0.buildModels()     // Catch: java.lang.Throwable -> L14c
                com.airbnb.epoxy.r r0 = r11.f37528a
                r0.addCurrentlyStagedModelIfExists()
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k0 r0 = com.airbnb.epoxy.r.access$400(r0)
                r0.stop()
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.r.access$700(r0)
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k r3 = com.airbnb.epoxy.r.access$200(r0)
                com.airbnb.epoxy.r.access$800(r0, r3)
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k r0 = com.airbnb.epoxy.r.access$200(r0)
                com.airbnb.epoxy.k$a r3 = com.airbnb.epoxy.C3234k.f37499c
                r0.f37447b = r3
                boolean r3 = r0.f37446a
                if (r3 == 0) goto L144
                r3 = 0
                r0.f37446a = r3
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k0 r0 = com.airbnb.epoxy.r.access$400(r0)
                java.lang.String r4 = "Models diffed"
                r0.b(r4)
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.s r0 = com.airbnb.epoxy.r.access$900(r0)
                com.airbnb.epoxy.r r4 = r11.f37528a
                com.airbnb.epoxy.k r9 = com.airbnb.epoxy.r.access$200(r4)
                com.airbnb.epoxy.e r4 = r0.f37534j
                java.util.List<? extends com.airbnb.epoxy.w<?>> r4 = r4.f37479f
                boolean r5 = r4.isEmpty()
                if (r5 != 0) goto Lab
                java.lang.Object r5 = r4.get(r3)
                com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
                com.airbnb.epoxy.r r5 = r5.f37594c
                if (r5 == 0) goto Lab
            L97:
                int r5 = r4.size()
                if (r3 >= r5) goto Lab
                java.lang.Object r5 = r4.get(r3)
                com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
                java.lang.String r6 = "The model was changed between being bound and when models were rebuilt"
                r5.B(r3, r6)
                int r3 = r3 + 1
                goto L97
            Lab:
                com.airbnb.epoxy.e r6 = r0.f37534j
                monitor-enter(r6)
                com.airbnb.epoxy.e$b r3 = r6.f37477d     // Catch: java.lang.Throwable -> L13b
                monitor-enter(r3)     // Catch: java.lang.Throwable -> L13b
                int r0 = r3.f37483a     // Catch: java.lang.Throwable -> L13e
                int r8 = r0 + 1
                r3.f37483a = r8     // Catch: java.lang.Throwable -> L13e
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L13b
                java.util.ArrayList r10 = r6.f37478e     // Catch: java.lang.Throwable -> L13b
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L13b
                if (r9 != r10) goto Ld1
                if (r10 != 0) goto Lc1
                java.util.List r10 = java.util.Collections.EMPTY_LIST
            Lc1:
                com.airbnb.epoxy.o r0 = new com.airbnb.epoxy.o
                r0.<init>(r10, r10, r1)
                com.airbnb.epoxy.W r3 = com.airbnb.epoxy.W.f37438c
                com.airbnb.epoxy.d r4 = new com.airbnb.epoxy.d
                r4.<init>(r6, r9, r8, r0)
                r3.execute(r4)
                goto L122
            Ld1:
                if (r9 == 0) goto L107
                boolean r0 = r9.isEmpty()
                if (r0 == 0) goto Lda
                goto L107
            Lda:
                if (r10 == 0) goto Lf5
                boolean r0 = r10.isEmpty()
                if (r0 == 0) goto Le3
                goto Lf5
            Le3:
                com.airbnb.epoxy.e$a r7 = new com.airbnb.epoxy.e$a
                com.airbnb.epoxy.s$a r0 = r6.f37476c
                r7.<init>(r10, r9, r0)
                com.airbnb.epoxy.O r0 = r6.f37474a
                com.airbnb.epoxy.c r5 = new com.airbnb.epoxy.c
                r5.<init>(r6, r7, r8, r9, r10)
                r0.execute(r5)
                goto L122
            Lf5:
                com.airbnb.epoxy.o r0 = new com.airbnb.epoxy.o
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r0.<init>(r3, r9, r1)
                com.airbnb.epoxy.W r3 = com.airbnb.epoxy.W.f37438c
                com.airbnb.epoxy.d r4 = new com.airbnb.epoxy.d
                r4.<init>(r6, r9, r8, r0)
                r3.execute(r4)
                goto L122
            L107:
                if (r10 == 0) goto L117
                boolean r0 = r10.isEmpty()
                if (r0 != 0) goto L117
                com.airbnb.epoxy.o r0 = new com.airbnb.epoxy.o
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r0.<init>(r10, r3, r1)
                goto L118
            L117:
                r0 = r1
            L118:
                com.airbnb.epoxy.W r3 = com.airbnb.epoxy.W.f37438c
                com.airbnb.epoxy.d r4 = new com.airbnb.epoxy.d
                r4.<init>(r6, r1, r8, r0)
                r3.execute(r4)
            L122:
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.k0 r0 = com.airbnb.epoxy.r.access$400(r0)
                r0.stop()
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.r.access$202(r0, r1)
                com.airbnb.epoxy.r r0 = r11.f37528a
                com.airbnb.epoxy.r.access$502(r0, r2)
                com.airbnb.epoxy.r r11 = r11.f37528a
                com.airbnb.epoxy.r.access$002(r11, r1)
                return
            L13b:
                r0 = move-exception
                r11 = r0
                goto L142
            L13e:
                r0 = move-exception
                r11 = r0
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L13e
                throw r11     // Catch: java.lang.Throwable -> L13b
            L142:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L13b
                throw r11
            L144:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "Notifications already resumed"
                r11.<init>(r0)
                throw r11
            L14c:
                r0 = move-exception
                com.airbnb.epoxy.r r3 = r11.f37528a
                com.airbnb.epoxy.k0 r3 = com.airbnb.epoxy.r.access$400(r3)
                r3.stop()
                com.airbnb.epoxy.r r3 = r11.f37528a
                com.airbnb.epoxy.r.access$202(r3, r1)
                com.airbnb.epoxy.r r3 = r11.f37528a
                com.airbnb.epoxy.r.access$502(r3, r2)
                com.airbnb.epoxy.r r2 = r11.f37528a
                com.airbnb.epoxy.r.access$002(r2, r1)
                com.airbnb.epoxy.r r11 = r11.f37528a
                com.airbnb.epoxy.r.access$602(r11, r1)
                throw r0
            L16b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "Notifications already paused"
                r11.<init>(r0)
                throw r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements com.airbnb.epoxy.r.d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.r f37529a;

        public c(com.airbnb.epoxy.r r1) {
                r0 = this;
                r0.<init>()
                r0.f37529a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                com.airbnb.epoxy.r r2 = r2.f37529a
                int r0 = com.airbnb.epoxy.r.access$1000(r2)
                r1 = 1
                if (r0 <= r1) goto L13
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This EpoxyController had its adapter added to more than one ReyclerView. Epoxy does not support attaching an adapter to multiple RecyclerViews because saved state will not work properly. If you did not intend to attach your adapter to multiple RecyclerViews you may be leaking a reference to a previous RecyclerView. Make sure to remove the adapter from any previous RecyclerViews (eg if the adapter is reused in a Fragment across multiple onCreateView/onDestroyView cycles). See https://github.com/airbnb/epoxy/wiki/Avoiding-Memory-Leaks for more information."
                r0.<init>(r1)
                r2.onExceptionSwallowed(r0)
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();

        void b();
    }

    static {
            R6.b r0 = new R6.b
            r1 = 5
            r0.<init>(r1)
            com.airbnb.epoxy.r.NO_OP_TIMER = r0
            com.airbnb.epoxy.W r0 = com.airbnb.epoxy.W.f37437b
            android.os.Handler r0 = r0.f37434a
            com.airbnb.epoxy.r.defaultModelBuildingHandler = r0
            com.airbnb.epoxy.r.defaultDiffingHandler = r0
            r0 = 0
            com.airbnb.epoxy.r.filterDuplicatesDefault = r0
            com.airbnb.epoxy.r.globalDebugLoggingEnabled = r0
            com.airbnb.epoxy.r$b r0 = new com.airbnb.epoxy.r$b
            r0.<init>()
            com.airbnb.epoxy.r.globalExceptionHandler = r0
            return
    }

    public r() {
            r2 = this;
            android.os.Handler r0 = com.airbnb.epoxy.r.defaultModelBuildingHandler
            android.os.Handler r1 = com.airbnb.epoxy.r.defaultDiffingHandler
            r2.<init>(r0, r1)
            return
    }

    public r(android.os.Handler r5, android.os.Handler r6) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.recyclerViewAttachCount = r0
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r4.interceptors = r1
            boolean r1 = com.airbnb.epoxy.r.filterDuplicatesDefault
            r4.filterDuplicates = r1
            r1 = 0
            r4.threadBuildingModels = r1
            com.airbnb.epoxy.k0 r1 = com.airbnb.epoxy.r.NO_OP_TIMER
            r4.timer = r1
            java.util.LinkedHashMap r1 = com.airbnb.epoxy.C3233j.f37494a
            java.lang.String r1 = "Unable to invoke "
            java.lang.Class r2 = r4.getClass()
            java.lang.reflect.Constructor r2 = com.airbnb.epoxy.C3233j.a(r2)
            if (r2 != 0) goto L29
            com.airbnb.epoxy.NoOpControllerHelper r1 = com.airbnb.epoxy.C3233j.f37495b
            goto L34
        L29:
            java.lang.Object[] r3 = new java.lang.Object[]{r4}     // Catch: java.lang.InstantiationException -> L4e java.lang.IllegalAccessException -> L50 java.lang.reflect.InvocationTargetException -> L52
            java.lang.Object r3 = r2.newInstance(r3)     // Catch: java.lang.InstantiationException -> L4e java.lang.IllegalAccessException -> L50 java.lang.reflect.InvocationTargetException -> L52
            com.airbnb.epoxy.i r3 = (com.airbnb.epoxy.AbstractC3232i) r3     // Catch: java.lang.InstantiationException -> L4e java.lang.IllegalAccessException -> L50 java.lang.reflect.InvocationTargetException -> L52
            r1 = r3
        L34:
            r4.helper = r1
            r4.requestedModelBuildType = r0
            com.airbnb.epoxy.r$a r0 = new com.airbnb.epoxy.r$a
            r0.<init>(r4)
            r4.buildModelsRunnable = r0
            com.airbnb.epoxy.s r0 = new com.airbnb.epoxy.s
            r0.<init>(r4, r6)
            r4.adapter = r0
            r4.modelBuildHandler = r5
            boolean r5 = com.airbnb.epoxy.r.globalDebugLoggingEnabled
            r4.setDebugLoggingEnabled(r5)
            return
        L4e:
            r4 = move-exception
            goto L6d
        L50:
            r4 = move-exception
            goto L7f
        L52:
            r4 = move-exception
            java.lang.Throwable r4 = r4.getCause()
            boolean r5 = r4 instanceof java.lang.RuntimeException
            if (r5 != 0) goto L6a
            boolean r5 = r4 instanceof java.lang.Error
            if (r5 == 0) goto L62
            java.lang.Error r4 = (java.lang.Error) r4
            throw r4
        L62:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Unable to get Epoxy helper class."
            r5.<init>(r6, r4)
            throw r5
        L6a:
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4
            throw r4
        L6d:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r1)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6, r4)
            throw r5
        L7f:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r1)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6, r4)
            throw r5
    }

    public static /* synthetic */ java.lang.Thread access$002(com.airbnb.epoxy.r r0, java.lang.Thread r1) {
            r0.threadBuildingModels = r1
            return r1
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3232i access$100(com.airbnb.epoxy.r r0) {
            com.airbnb.epoxy.i r0 = r0.helper
            return r0
    }

    public static /* synthetic */ int access$1000(com.airbnb.epoxy.r r0) {
            int r0 = r0.recyclerViewAttachCount
            return r0
    }

    public static /* synthetic */ com.airbnb.epoxy.C3234k access$200(com.airbnb.epoxy.r r0) {
            com.airbnb.epoxy.k r0 = r0.modelsBeingBuilt
            return r0
    }

    public static /* synthetic */ com.airbnb.epoxy.C3234k access$202(com.airbnb.epoxy.r r0, com.airbnb.epoxy.C3234k r1) {
            r0.modelsBeingBuilt = r1
            return r1
    }

    public static /* synthetic */ int access$300(com.airbnb.epoxy.r r0) {
            int r0 = r0.getExpectedModelCount()
            return r0
    }

    public static /* synthetic */ com.airbnb.epoxy.k0 access$400(com.airbnb.epoxy.r r0) {
            com.airbnb.epoxy.k0 r0 = r0.timer
            return r0
    }

    public static /* synthetic */ boolean access$502(com.airbnb.epoxy.r r0, boolean r1) {
            r0.hasBuiltModelsEver = r1
            return r1
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3245w access$602(com.airbnb.epoxy.r r0, com.airbnb.epoxy.AbstractC3245w r1) {
            r0.stagedModel = r1
            return r1
    }

    public static /* synthetic */ void access$700(com.airbnb.epoxy.r r0) {
            r0.runInterceptors()
            return
    }

    public static /* synthetic */ void access$800(com.airbnb.epoxy.r r0, java.util.List r1) {
            r0.filterDuplicatesIfNeeded(r1)
            return
    }

    public static /* synthetic */ com.airbnb.epoxy.C3241s access$900(com.airbnb.epoxy.r r0) {
            com.airbnb.epoxy.s r0 = r0.adapter
            return r0
    }

    private void assertIsBuildingModels() {
            r1 = this;
            boolean r1 = r1.isBuildingModels()
            if (r1 == 0) goto L7
            return
        L7:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r0 = "Can only call this when inside the `buildModels` method"
            r1.<init>(r0)
            throw r1
    }

    private void assertNotBuildingModels() {
            r1 = this;
            boolean r1 = r1.isBuildingModels()
            if (r1 != 0) goto L7
            return
        L7:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r0 = "Cannot call this from inside `buildModels`"
            r1.<init>(r0)
            throw r1
    }

    private void filterDuplicatesIfNeeded(java.util.List<com.airbnb.epoxy.AbstractC3245w<?>> r10) {
            r9 = this;
            boolean r0 = r9.filterDuplicates
            if (r0 != 0) goto L5
            return
        L5:
            com.airbnb.epoxy.k0 r0 = r9.timer
            java.lang.String r1 = "Duplicates filtered"
            r0.b(r1)
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r10.size()
            r0.<init>(r1)
            java.util.ListIterator r1 = r10.listIterator()
        L19:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L73
            java.lang.Object r2 = r1.next()
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            long r3 = r2.f37592a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            boolean r3 = r0.add(r3)
            if (r3 != 0) goto L19
            int r3 = r1.previousIndex()
            r1.remove()
            int r4 = r9.findPositionOfDuplicate(r10, r2)
            java.lang.Object r5 = r10.get(r4)
            com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
            if (r3 > r4) goto L46
            int r4 = r4 + 1
        L46:
            com.airbnb.epoxy.S r6 = new com.airbnb.epoxy.S
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Two models have the same ID. ID's must be unique!\nOriginal has position "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = ":\n"
            r7.append(r4)
            r7.append(r5)
            java.lang.String r5 = "\nDuplicate has position "
            r7.append(r5)
            r7.append(r3)
            r7.append(r4)
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            r6.<init>(r2)
            r9.onExceptionSwallowed(r6)
            goto L19
        L73:
            com.airbnb.epoxy.k0 r9 = r9.timer
            r9.stop()
            return
    }

    private int findPositionOfDuplicate(java.util.List<com.airbnb.epoxy.AbstractC3245w<?>> r6, com.airbnb.epoxy.AbstractC3245w<?> r7) {
            r5 = this;
            int r5 = r6.size()
            r0 = 0
        L5:
            if (r0 >= r5) goto L19
            java.lang.Object r1 = r6.get(r0)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            long r1 = r1.f37592a
            long r3 = r7.f37592a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L16
            return r0
        L16:
            int r0 = r0 + 1
            goto L5
        L19:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "No duplicates in list"
            r5.<init>(r6)
            throw r5
    }

    private int getExpectedModelCount() {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            int r0 = r0.l
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 25
            return r0
    }

    private void runInterceptors() {
            r2 = this;
            java.util.List<com.airbnb.epoxy.r$e> r0 = r2.interceptors
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5a
            java.util.List<com.airbnb.epoxy.r$f> r0 = r2.modelInterceptorCallbacks
            if (r0 == 0) goto L20
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            com.airbnb.epoxy.r$f r1 = (com.airbnb.epoxy.r.f) r1
            r1.b()
            goto L10
        L20:
            com.airbnb.epoxy.k0 r0 = r2.timer
            java.lang.String r1 = "Interceptors executed"
            r0.b(r1)
            java.util.List<com.airbnb.epoxy.r$e> r0 = r2.interceptors
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            com.airbnb.epoxy.r$e r1 = (com.airbnb.epoxy.r.e) r1
            r1.a()
            goto L2d
        L3d:
            com.airbnb.epoxy.k0 r0 = r2.timer
            r0.stop()
            java.util.List<com.airbnb.epoxy.r$f> r0 = r2.modelInterceptorCallbacks
            if (r0 == 0) goto L5a
            java.util.Iterator r0 = r0.iterator()
        L4a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r0.next()
            com.airbnb.epoxy.r$f r1 = (com.airbnb.epoxy.r.f) r1
            r1.a()
            goto L4a
        L5a:
            r0 = 0
            r2.modelInterceptorCallbacks = r0
            return
    }

    public static void setGlobalDebugLoggingEnabled(boolean r0) {
            com.airbnb.epoxy.r.globalDebugLoggingEnabled = r0
            return
    }

    public static void setGlobalDuplicateFilteringDefault(boolean r0) {
            com.airbnb.epoxy.r.filterDuplicatesDefault = r0
            return
    }

    public static void setGlobalExceptionHandler(com.airbnb.epoxy.r.d r0) {
            com.airbnb.epoxy.r.globalExceptionHandler = r0
            return
    }

    @Override // com.airbnb.epoxy.X
    public void add(com.airbnb.epoxy.AbstractC3245w<?> r1) {
            r0 = this;
            r1.d(r0)
            return
    }

    public void add(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r4) {
            r3 = this;
            com.airbnb.epoxy.k r0 = r3.modelsBeingBuilt
            int r1 = r0.size()
            int r2 = r4.size()
            int r2 = r2 + r1
            r0.ensureCapacity(r2)
            java.util.Iterator r4 = r4.iterator()
        L12:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r4.next()
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            r3.add(r0)
            goto L12
        L22:
            return
    }

    public void add(com.airbnb.epoxy.AbstractC3245w<?>... r4) {
            r3 = this;
            com.airbnb.epoxy.k r0 = r3.modelsBeingBuilt
            int r1 = r0.size()
            int r2 = r4.length
            int r1 = r1 + r2
            r0.ensureCapacity(r1)
            int r0 = r4.length
            r1 = 0
        Ld:
            if (r1 >= r0) goto L17
            r2 = r4[r1]
            r3.add(r2)
            int r1 = r1 + 1
            goto Ld
        L17:
            return
    }

    public void addAfterInterceptorCallback(com.airbnb.epoxy.r.f r2) {
            r1 = this;
            r1.assertIsBuildingModels()
            java.util.List<com.airbnb.epoxy.r$f> r0 = r1.modelInterceptorCallbacks
            if (r0 != 0) goto Le
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.modelInterceptorCallbacks = r0
        Le:
            java.util.List<com.airbnb.epoxy.r$f> r1 = r1.modelInterceptorCallbacks
            r1.add(r2)
            return
    }

    public void addCurrentlyStagedModelIfExists() {
            r1 = this;
            com.airbnb.epoxy.w<?> r0 = r1.stagedModel
            if (r0 == 0) goto L7
            r0.d(r1)
        L7:
            r0 = 0
            r1.stagedModel = r0
            return
    }

    public void addInterceptor(com.airbnb.epoxy.r.e r1) {
            r0 = this;
            java.util.List<com.airbnb.epoxy.r$e> r0 = r0.interceptors
            r0.add(r1)
            return
    }

    public void addInternal(com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r1 = this;
            r1.assertIsBuildingModels()
            boolean r0 = r2.f37598g
            if (r0 != 0) goto L13
            r1.clearModelFromStaging(r2)
            r0 = 0
            r2.f37595d = r0
            com.airbnb.epoxy.k r1 = r1.modelsBeingBuilt
            r1.Q(r2)
            return
        L13:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r2 = "You must set an id on a model before adding it. Use the @AutoModel annotation if you want an id to be automatically generated for you."
            r1.<init>(r2)
            throw r1
    }

    public void addModelBuildListener(com.airbnb.epoxy.c0 r1) {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            java.util.ArrayList r0 = r0.f37536m
            r0.add(r1)
            return
    }

    public abstract void buildModels();

    public synchronized void cancelPendingModelBuild() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.requestedModelBuildType     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            r0 = 0
            r2.requestedModelBuildType = r0     // Catch: java.lang.Throwable -> L10
            android.os.Handler r0 = r2.modelBuildHandler     // Catch: java.lang.Throwable -> L10
            java.lang.Runnable r1 = r2.buildModelsRunnable     // Catch: java.lang.Throwable -> L10
            r0.removeCallbacks(r1)     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r0 = move-exception
            goto L14
        L12:
            monitor-exit(r2)
            return
        L14:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public void clearModelFromStaging(com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r1 = this;
            com.airbnb.epoxy.w<?> r0 = r1.stagedModel
            if (r0 == r2) goto L7
            r1.addCurrentlyStagedModelIfExists()
        L7:
            r2 = 0
            r1.stagedModel = r2
            return
    }

    public com.airbnb.epoxy.C3241s getAdapter() {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            return r0
    }

    public int getFirstIndexOfModelInBuildingList(com.airbnb.epoxy.AbstractC3245w<?> r4) {
            r3 = this;
            r3.assertIsBuildingModels()
            com.airbnb.epoxy.k r0 = r3.modelsBeingBuilt
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L18
            com.airbnb.epoxy.k r2 = r3.modelsBeingBuilt
            java.lang.Object r2 = r2.get(r1)
            if (r2 != r4) goto L15
            return r1
        L15:
            int r1 = r1 + 1
            goto La
        L18:
            r3 = -1
            return r3
    }

    public int getModelCountBuiltSoFar() {
            r0 = this;
            r0.assertIsBuildingModels()
            com.airbnb.epoxy.k r0 = r0.modelsBeingBuilt
            int r0 = r0.size()
            return r0
    }

    public int getSpanCount() {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            int r0 = r0.f37485d
            return r0
    }

    public androidx.recyclerview.widget.GridLayoutManager.c getSpanSizeLookup() {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            com.airbnb.epoxy.f$a r0 = r0.f37489h
            return r0
    }

    public boolean hasPendingModelBuild() {
            r4 = this;
            int r0 = r4.requestedModelBuildType
            r1 = 1
            if (r0 != 0) goto L22
            java.lang.Thread r0 = r4.threadBuildingModels
            if (r0 != 0) goto L22
            com.airbnb.epoxy.s r4 = r4.adapter
            com.airbnb.epoxy.e r4 = r4.f37534j
            com.airbnb.epoxy.e$b r4 = r4.f37477d
            monitor-enter(r4)
            int r0 = r4.f37483a     // Catch: java.lang.Throwable -> L1f
            int r2 = r4.f37484b     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            if (r0 <= r2) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r3
        L1a:
            monitor-exit(r4)
            if (r0 == 0) goto L1e
            goto L22
        L1e:
            return r3
        L1f:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            throw r0
        L22:
            return r1
    }

    public boolean isBuildingModels() {
            r1 = this;
            java.lang.Thread r1 = r1.threadBuildingModels
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r1 != r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public boolean isDebugLoggingEnabled() {
            r1 = this;
            com.airbnb.epoxy.k0 r1 = r1.timer
            com.airbnb.epoxy.k0 r0 = com.airbnb.epoxy.r.NO_OP_TIMER
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public boolean isDuplicateFilteringEnabled() {
            r0 = this;
            boolean r0 = r0.filterDuplicates
            return r0
    }

    public boolean isModelAddedMultipleTimes(com.airbnb.epoxy.AbstractC3245w<?> r6) {
            r5 = this;
            r5.assertIsBuildingModels()
            com.airbnb.epoxy.k r0 = r5.modelsBeingBuilt
            int r0 = r0.size()
            r1 = 0
            r2 = r1
            r3 = r2
        Lc:
            if (r2 >= r0) goto L1b
            com.airbnb.epoxy.k r4 = r5.modelsBeingBuilt
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r6) goto L18
            int r3 = r3 + 1
        L18:
            int r2 = r2 + 1
            goto Lc
        L1b:
            r5 = 1
            if (r3 <= r5) goto L1f
            return r5
        L1f:
            return r1
    }

    public boolean isMultiSpan() {
            r1 = this;
            com.airbnb.epoxy.s r1 = r1.adapter
            int r1 = r1.f37485d
            r0 = 1
            if (r1 <= r0) goto L8
            return r0
        L8:
            r1 = 0
            return r1
    }

    public boolean isStickyHeader(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void moveModel(int r5, int r6) {
            r4 = this;
            r4.assertNotBuildingModels()
            com.airbnb.epoxy.s r0 = r4.adapter
            r0.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            com.airbnb.epoxy.e r2 = r0.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r2 = r2.f37479f
            r1.<init>(r2)
            java.lang.Object r2 = r1.remove(r5)
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            r1.add(r6, r2)
            com.airbnb.epoxy.a0 r2 = r0.f37533i
            r3 = 1
            r2.f37461a = r3
            androidx.recyclerview.widget.RecyclerView$g r2 = r0.f33237a
            r2.c(r5, r6)
            com.airbnb.epoxy.a0 r5 = r0.f37533i
            r6 = 0
            r5.f37461a = r6
            com.airbnb.epoxy.e r5 = r0.f37534j
            boolean r5 = r5.a(r1)
            if (r5 == 0) goto L36
            com.airbnb.epoxy.r r5 = r0.f37535k
            r5.requestModelBuild()
        L36:
            r5 = 500(0x1f4, float:7.0E-43)
            r4.requestDelayedModelBuild(r5)
            return
    }

    public void notifyModelChanged(int r4) {
            r3 = this;
            r3.assertNotBuildingModels()
            com.airbnb.epoxy.s r3 = r3.adapter
            r3.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            com.airbnb.epoxy.e r1 = r3.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r1 = r1.f37479f
            r0.<init>(r1)
            com.airbnb.epoxy.a0 r1 = r3.f37533i
            r2 = 1
            r1.f37461a = r2
            r3.h(r4)
            com.airbnb.epoxy.a0 r4 = r3.f37533i
            r1 = 0
            r4.f37461a = r1
            com.airbnb.epoxy.e r4 = r3.f37534j
            boolean r4 = r4.a(r0)
            if (r4 == 0) goto L2b
            com.airbnb.epoxy.r r3 = r3.f37535k
            r3.requestModelBuild()
        L2b:
            return
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            return
    }

    public void onAttachedToRecyclerViewInternal(androidx.recyclerview.widget.RecyclerView r5) {
            r4 = this;
            int r0 = r4.recyclerViewAttachCount
            r1 = 1
            int r0 = r0 + r1
            r4.recyclerViewAttachCount = r0
            if (r0 <= r1) goto L16
            com.airbnb.epoxy.W r0 = com.airbnb.epoxy.W.f37437b
            android.os.Handler r0 = r0.f37434a
            com.airbnb.epoxy.r$c r1 = new com.airbnb.epoxy.r$c
            r1.<init>(r4)
            r2 = 3000(0xbb8, double:1.482E-320)
            r0.postDelayed(r1, r2)
        L16:
            r4.onAttachedToRecyclerView(r5)
            return
    }

    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            return
    }

    public void onDetachedFromRecyclerViewInternal(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            int r0 = r1.recyclerViewAttachCount
            int r0 = r0 + (-1)
            r1.recyclerViewAttachCount = r0
            r1.onDetachedFromRecyclerView(r2)
            return
    }

    public void onExceptionSwallowed(java.lang.RuntimeException r1) {
            r0 = this;
            com.airbnb.epoxy.r$d r0 = com.airbnb.epoxy.r.globalExceptionHandler
            r0.getClass()
            return
    }

    public void onModelBound(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2, int r3, com.airbnb.epoxy.AbstractC3245w<?> r4) {
            r0 = this;
            return
    }

    public void onModelUnbound(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            return
    }

    public void onRestoreInstanceState(android.os.Bundle r2) {
            r1 = this;
            com.airbnb.epoxy.s r1 = r1.adapter
            com.airbnb.epoxy.h r0 = r1.f37487f
            F.u<com.airbnb.epoxy.J> r0 = r0.f37491a
            int r0 = r0.k()
            if (r0 > 0) goto L24
            if (r2 == 0) goto L23
            java.lang.String r0 = "saved_state_view_holders"
            android.os.Parcelable r2 = r2.getParcelable(r0)
            com.airbnb.epoxy.m0 r2 = (com.airbnb.epoxy.m0) r2
            r1.f37488g = r2
            if (r2 == 0) goto L1b
            goto L23
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Tried to restore instance state, but onSaveInstanceState was never called."
            r1.<init>(r2)
            throw r1
        L23:
            return
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "State cannot be restored once views have been bound. It should be done before adding the adapter to the recycler view."
            r1.<init>(r2)
            throw r1
    }

    public void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            com.airbnb.epoxy.s r3 = r3.adapter
            com.airbnb.epoxy.h r0 = r3.f37487f
            r0.getClass()
            com.airbnb.epoxy.h$a r1 = new com.airbnb.epoxy.h$a
            r1.<init>(r0)
        Lc:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r1.next()
            com.airbnb.epoxy.J r0 = (com.airbnb.epoxy.J) r0
            com.airbnb.epoxy.m0 r2 = r3.f37488g
            r2.m(r0)
            goto Lc
        L1e:
            com.airbnb.epoxy.m0 r0 = r3.f37488g
            int r0 = r0.k()
            if (r0 <= 0) goto L33
            boolean r0 = r3.f33238b
            if (r0 == 0) goto L2b
            goto L33
        L2b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Must have stable ids when saving view holder state"
            r3.<init>(r4)
            throw r3
        L33:
            java.lang.String r0 = "saved_state_view_holders"
            com.airbnb.epoxy.m0 r3 = r3.f37488g
            r4.putParcelable(r0, r3)
            return
    }

    public void onViewAttachedToWindow(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            return
    }

    public void onViewDetachedFromWindow(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            return
    }

    public void removeInterceptor(com.airbnb.epoxy.r.e r1) {
            r0 = this;
            java.util.List<com.airbnb.epoxy.r$e> r0 = r0.interceptors
            r0.remove(r1)
            return
    }

    public void removeModelBuildListener(com.airbnb.epoxy.c0 r1) {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            java.util.ArrayList r0 = r0.f37536m
            r0.remove(r1)
            return
    }

    public synchronized void requestDelayedModelBuild(int r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.isBuildingModels()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L29
            int r0 = r4.requestedModelBuildType     // Catch: java.lang.Throwable -> L11
            r1 = 1
            r2 = 2
            if (r0 != r2) goto L13
            r4.cancelPendingModelBuild()     // Catch: java.lang.Throwable -> L11
            goto L19
        L11:
            r5 = move-exception
            goto L31
        L13:
            int r0 = r4.requestedModelBuildType     // Catch: java.lang.Throwable -> L11
            if (r0 != r1) goto L19
            monitor-exit(r4)
            return
        L19:
            if (r5 != 0) goto L1c
            goto L1d
        L1c:
            r1 = r2
        L1d:
            r4.requestedModelBuildType = r1     // Catch: java.lang.Throwable -> L11
            android.os.Handler r0 = r4.modelBuildHandler     // Catch: java.lang.Throwable -> L11
            java.lang.Runnable r1 = r4.buildModelsRunnable     // Catch: java.lang.Throwable -> L11
            long r2 = (long) r5     // Catch: java.lang.Throwable -> L11
            r0.postDelayed(r1, r2)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)
            return
        L29:
            com.airbnb.epoxy.S r5 = new com.airbnb.epoxy.S     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = "Cannot call `requestDelayedModelBuild` from inside `buildModels`"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L11
            throw r5     // Catch: java.lang.Throwable -> L11
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r5
    }

    public void requestModelBuild() {
            r1 = this;
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto L15
            boolean r0 = r1.hasBuiltModelsEver
            if (r0 == 0) goto Lf
            r0 = 0
            r1.requestDelayedModelBuild(r0)
            return
        Lf:
            java.lang.Runnable r1 = r1.buildModelsRunnable
            r1.run()
            return
        L15:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r0 = "Cannot call `requestModelBuild` from inside `buildModels`"
            r1.<init>(r0)
            throw r1
    }

    public void setDebugLoggingEnabled(boolean r3) {
            r2 = this;
            r2.assertNotBuildingModels()
            if (r3 == 0) goto L26
            com.airbnb.epoxy.m r3 = new com.airbnb.epoxy.m
            r3.<init>()
            r0 = -1
            r3.f37502a = r0
            r0 = 0
            r3.f37503b = r0
            r2.timer = r3
            com.airbnb.epoxy.t r3 = r2.debugObserver
            if (r3 != 0) goto L1e
            com.airbnb.epoxy.t r3 = new com.airbnb.epoxy.t
            r3.<init>()
            r2.debugObserver = r3
        L1e:
            com.airbnb.epoxy.s r3 = r2.adapter
            com.airbnb.epoxy.t r2 = r2.debugObserver
            r3.t(r2)
            return
        L26:
            com.airbnb.epoxy.k0 r3 = com.airbnb.epoxy.r.NO_OP_TIMER
            r2.timer = r3
            com.airbnb.epoxy.t r3 = r2.debugObserver
            if (r3 == 0) goto L33
            com.airbnb.epoxy.s r2 = r2.adapter
            r2.v(r3)
        L33:
            return
    }

    public void setFilterDuplicates(boolean r1) {
            r0 = this;
            r0.filterDuplicates = r1
            return
    }

    public void setSpanCount(int r1) {
            r0 = this;
            com.airbnb.epoxy.s r0 = r0.adapter
            r0.f37485d = r1
            return
    }

    public void setStagedModel(com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r1 = this;
            com.airbnb.epoxy.w<?> r0 = r1.stagedModel
            if (r2 == r0) goto L7
            r1.addCurrentlyStagedModelIfExists()
        L7:
            r1.stagedModel = r2
            return
    }

    public void setupStickyHeaderView(android.view.View r1) {
            r0 = this;
            return
    }

    public void teardownStickyHeaderView(android.view.View r1) {
            r0 = this;
            return
    }
}
