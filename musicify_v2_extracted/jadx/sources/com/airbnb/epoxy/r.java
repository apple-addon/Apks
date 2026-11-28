package com.airbnb.epoxy;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3231h.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r implements X {
    private static final int DELAY_TO_CHECK_ADAPTER_COUNT_MS = 3000;
    private static final k0 NO_OP_TIMER = new R6.b(5);
    public static Handler defaultDiffingHandler;
    public static Handler defaultModelBuildingHandler;
    private static boolean filterDuplicatesDefault;
    private static boolean globalDebugLoggingEnabled;
    private static d globalExceptionHandler;
    private final C3241s adapter;
    private final Runnable buildModelsRunnable;
    private C3242t debugObserver;
    private volatile boolean filterDuplicates;
    private volatile boolean hasBuiltModelsEver;
    private final AbstractC3232i helper;
    private final List<e> interceptors;
    private final Handler modelBuildHandler;
    private List<f> modelInterceptorCallbacks;
    private C3234k modelsBeingBuilt;
    private int recyclerViewAttachCount;
    private volatile int requestedModelBuildType;
    private AbstractC3245w<?> stagedModel;
    private volatile Thread threadBuildingModels;
    private k0 timer;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            ArrayList arrayList;
            List list;
            r.this.threadBuildingModels = Thread.currentThread();
            r.this.cancelPendingModelBuild();
            r.this.helper.resetAutoModels();
            r rVar = r.this;
            C3234k c3234k = new C3234k(r.this.getExpectedModelCount());
            if (c3234k.f37446a) {
                throw new IllegalStateException("Notifications already paused");
            }
            c3234k.f37446a = true;
            rVar.modelsBeingBuilt = c3234k;
            r.this.timer.b("Models built");
            try {
                r.this.buildModels();
                r.this.addCurrentlyStagedModelIfExists();
                r.this.timer.stop();
                r.this.runInterceptors();
                r rVar2 = r.this;
                rVar2.filterDuplicatesIfNeeded(rVar2.modelsBeingBuilt);
                C3234k c3234k2 = r.this.modelsBeingBuilt;
                c3234k2.f37447b = C3234k.f37499c;
                if (!c3234k2.f37446a) {
                    throw new IllegalStateException("Notifications already resumed");
                }
                c3234k2.f37446a = false;
                r.this.timer.b("Models diffed");
                C3241s c3241s = r.this.adapter;
                C3234k c3234k3 = r.this.modelsBeingBuilt;
                List<? extends AbstractC3245w<?>> list2 = c3241s.f37534j.f37479f;
                if (!list2.isEmpty() && list2.get(0).f37594c != null) {
                    for (int i11 = 0; i11 < list2.size(); i11++) {
                        list2.get(i11).B(i11, "The model was changed between being bound and when models were rebuilt");
                    }
                }
                C3228e c3228e = c3241s.f37534j;
                synchronized (c3228e) {
                    C3228e.b bVar = c3228e.f37477d;
                    synchronized (bVar) {
                        i10 = bVar.f37483a + 1;
                        bVar.f37483a = i10;
                    }
                    arrayList = c3228e.f37478e;
                    list = arrayList;
                }
                if (c3234k3 == arrayList) {
                    if (arrayList == null) {
                        list = Collections.EMPTY_LIST;
                    }
                    W.f37438c.execute(new RunnableC3227d(c3228e, c3234k3, i10, new C3238o(list, list, null)));
                } else if (c3234k3 == null || c3234k3.isEmpty()) {
                    W.f37438c.execute(new RunnableC3227d(c3228e, null, i10, (arrayList == null || arrayList.isEmpty()) ? null : new C3238o(arrayList, Collections.EMPTY_LIST, null)));
                } else if (arrayList == null || arrayList.isEmpty()) {
                    W.f37438c.execute(new RunnableC3227d(c3228e, c3234k3, i10, new C3238o(Collections.EMPTY_LIST, c3234k3, null)));
                } else {
                    c3228e.f37474a.execute(new RunnableC3226c(c3228e, new C3228e.a(arrayList, c3234k3, c3228e.f37476c), i10, c3234k3, arrayList));
                }
                r.this.timer.stop();
                r.this.modelsBeingBuilt = null;
                r.this.hasBuiltModelsEver = true;
                r.this.threadBuildingModels = null;
            } catch (Throwable th2) {
                r.this.timer.stop();
                r.this.modelsBeingBuilt = null;
                r.this.hasBuiltModelsEver = true;
                r.this.threadBuildingModels = null;
                r.this.stagedModel = null;
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r rVar = r.this;
            if (rVar.recyclerViewAttachCount > 1) {
                rVar.onExceptionSwallowed(new IllegalStateException("This EpoxyController had its adapter added to more than one ReyclerView. Epoxy does not support attaching an adapter to multiple RecyclerViews because saved state will not work properly. If you did not intend to attach your adapter to multiple RecyclerViews you may be leaking a reference to a previous RecyclerView. Make sure to remove the adapter from any previous RecyclerViews (eg if the adapter is reused in a Fragment across multiple onCreateView/onDestroyView cycles). See https://github.com/airbnb/epoxy/wiki/Avoiding-Memory-Leaks for more information."));
            }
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
        Handler handler = W.f37437b.f37434a;
        defaultModelBuildingHandler = handler;
        defaultDiffingHandler = handler;
        filterDuplicatesDefault = false;
        globalDebugLoggingEnabled = false;
        globalExceptionHandler = new b();
    }

    public r() {
        this(defaultModelBuildingHandler, defaultDiffingHandler);
    }

    private void assertIsBuildingModels() {
        if (!isBuildingModels()) {
            throw new S("Can only call this when inside the `buildModels` method");
        }
    }

    private void assertNotBuildingModels() {
        if (isBuildingModels()) {
            throw new S("Cannot call this from inside `buildModels`");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterDuplicatesIfNeeded(List<AbstractC3245w<?>> list) {
        if (this.filterDuplicates) {
            this.timer.b("Duplicates filtered");
            HashSet hashSet = new HashSet(list.size());
            ListIterator<AbstractC3245w<?>> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                AbstractC3245w<?> next = listIterator.next();
                if (!hashSet.add(Long.valueOf(next.f37592a))) {
                    int iPreviousIndex = listIterator.previousIndex();
                    listIterator.remove();
                    int iFindPositionOfDuplicate = findPositionOfDuplicate(list, next);
                    AbstractC3245w<?> abstractC3245w = list.get(iFindPositionOfDuplicate);
                    if (iPreviousIndex <= iFindPositionOfDuplicate) {
                        iFindPositionOfDuplicate++;
                    }
                    onExceptionSwallowed(new S("Two models have the same ID. ID's must be unique!\nOriginal has position " + iFindPositionOfDuplicate + ":\n" + abstractC3245w + "\nDuplicate has position " + iPreviousIndex + ":\n" + next));
                }
            }
            this.timer.stop();
        }
    }

    private int findPositionOfDuplicate(List<AbstractC3245w<?>> list, AbstractC3245w<?> abstractC3245w) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).f37592a == abstractC3245w.f37592a) {
                return i10;
            }
        }
        throw new IllegalArgumentException("No duplicates in list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getExpectedModelCount() {
        int i10 = this.adapter.l;
        if (i10 != 0) {
            return i10;
        }
        return 25;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runInterceptors() {
        if (!this.interceptors.isEmpty()) {
            List<f> list = this.modelInterceptorCallbacks;
            if (list != null) {
                Iterator<f> it = list.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            }
            this.timer.b("Interceptors executed");
            Iterator<e> it2 = this.interceptors.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            this.timer.stop();
            List<f> list2 = this.modelInterceptorCallbacks;
            if (list2 != null) {
                Iterator<f> it3 = list2.iterator();
                while (it3.hasNext()) {
                    it3.next().a();
                }
            }
        }
        this.modelInterceptorCallbacks = null;
    }

    public static void setGlobalDebugLoggingEnabled(boolean z10) {
        globalDebugLoggingEnabled = z10;
    }

    public static void setGlobalDuplicateFilteringDefault(boolean z10) {
        filterDuplicatesDefault = z10;
    }

    public static void setGlobalExceptionHandler(d dVar) {
        globalExceptionHandler = dVar;
    }

    @Override // com.airbnb.epoxy.X
    public void add(AbstractC3245w<?> abstractC3245w) {
        abstractC3245w.d(this);
    }

    public void addAfterInterceptorCallback(f fVar) {
        assertIsBuildingModels();
        if (this.modelInterceptorCallbacks == null) {
            this.modelInterceptorCallbacks = new ArrayList();
        }
        this.modelInterceptorCallbacks.add(fVar);
    }

    public void addCurrentlyStagedModelIfExists() {
        AbstractC3245w<?> abstractC3245w = this.stagedModel;
        if (abstractC3245w != null) {
            abstractC3245w.d(this);
        }
        this.stagedModel = null;
    }

    public void addInterceptor(e eVar) {
        this.interceptors.add(eVar);
    }

    public void addInternal(AbstractC3245w<?> abstractC3245w) {
        assertIsBuildingModels();
        if (abstractC3245w.f37598g) {
            throw new S("You must set an id on a model before adding it. Use the @AutoModel annotation if you want an id to be automatically generated for you.");
        }
        clearModelFromStaging(abstractC3245w);
        abstractC3245w.f37595d = null;
        this.modelsBeingBuilt.add(abstractC3245w);
    }

    public void addModelBuildListener(c0 c0Var) {
        this.adapter.f37536m.add(c0Var);
    }

    public abstract void buildModels();

    public synchronized void cancelPendingModelBuild() {
        if (this.requestedModelBuildType != 0) {
            this.requestedModelBuildType = 0;
            this.modelBuildHandler.removeCallbacks(this.buildModelsRunnable);
        }
    }

    public void clearModelFromStaging(AbstractC3245w<?> abstractC3245w) {
        if (this.stagedModel != abstractC3245w) {
            addCurrentlyStagedModelIfExists();
        }
        this.stagedModel = null;
    }

    public C3241s getAdapter() {
        return this.adapter;
    }

    public int getFirstIndexOfModelInBuildingList(AbstractC3245w<?> abstractC3245w) {
        assertIsBuildingModels();
        int size = this.modelsBeingBuilt.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.modelsBeingBuilt.get(i10) == abstractC3245w) {
                return i10;
            }
        }
        return -1;
    }

    public int getModelCountBuiltSoFar() {
        assertIsBuildingModels();
        return this.modelsBeingBuilt.size();
    }

    public int getSpanCount() {
        return this.adapter.f37485d;
    }

    public GridLayoutManager.c getSpanSizeLookup() {
        return this.adapter.f37489h;
    }

    public boolean hasPendingModelBuild() {
        boolean z10;
        if (this.requestedModelBuildType == 0 && this.threadBuildingModels == null) {
            C3228e.b bVar = this.adapter.f37534j.f37477d;
            synchronized (bVar) {
                z10 = bVar.f37483a > bVar.f37484b;
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public boolean isBuildingModels() {
        return this.threadBuildingModels == Thread.currentThread();
    }

    public boolean isDebugLoggingEnabled() {
        return this.timer != NO_OP_TIMER;
    }

    public boolean isDuplicateFilteringEnabled() {
        return this.filterDuplicates;
    }

    public boolean isModelAddedMultipleTimes(AbstractC3245w<?> abstractC3245w) {
        assertIsBuildingModels();
        int size = this.modelsBeingBuilt.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (this.modelsBeingBuilt.get(i11) == abstractC3245w) {
                i10++;
            }
        }
        return i10 > 1;
    }

    public boolean isMultiSpan() {
        return this.adapter.f37485d > 1;
    }

    public boolean isStickyHeader(int i10) {
        return false;
    }

    public void moveModel(int i10, int i11) {
        assertNotBuildingModels();
        C3241s c3241s = this.adapter;
        c3241s.getClass();
        ArrayList arrayList = new ArrayList(c3241s.f37534j.f37479f);
        arrayList.add(i11, (AbstractC3245w) arrayList.remove(i10));
        c3241s.f37533i.f37461a = true;
        c3241s.f33237a.c(i10, i11);
        c3241s.f37533i.f37461a = false;
        if (c3241s.f37534j.a(arrayList)) {
            c3241s.f37535k.requestModelBuild();
        }
        requestDelayedModelBuild(500);
    }

    public void notifyModelChanged(int i10) {
        assertNotBuildingModels();
        C3241s c3241s = this.adapter;
        c3241s.getClass();
        ArrayList arrayList = new ArrayList(c3241s.f37534j.f37479f);
        c3241s.f37533i.f37461a = true;
        c3241s.h(i10);
        c3241s.f37533i.f37461a = false;
        if (c3241s.f37534j.a(arrayList)) {
            c3241s.f37535k.requestModelBuild();
        }
    }

    public void onAttachedToRecyclerViewInternal(RecyclerView recyclerView) {
        int i10 = this.recyclerViewAttachCount + 1;
        this.recyclerViewAttachCount = i10;
        if (i10 > 1) {
            W.f37437b.f37434a.postDelayed(new c(), 3000L);
        }
        onAttachedToRecyclerView(recyclerView);
    }

    public void onDetachedFromRecyclerViewInternal(RecyclerView recyclerView) {
        this.recyclerViewAttachCount--;
        onDetachedFromRecyclerView(recyclerView);
    }

    public void onExceptionSwallowed(RuntimeException runtimeException) {
        globalExceptionHandler.getClass();
    }

    public void onRestoreInstanceState(Bundle bundle) {
        C3241s c3241s = this.adapter;
        if (c3241s.f37487f.f37491a.k() > 0) {
            throw new IllegalStateException("State cannot be restored once views have been bound. It should be done before adding the adapter to the recycler view.");
        }
        if (bundle != null) {
            m0 m0Var = (m0) bundle.getParcelable("saved_state_view_holders");
            c3241s.f37488g = m0Var;
            if (m0Var == null) {
                throw new IllegalStateException("Tried to restore instance state, but onSaveInstanceState was never called.");
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        C3241s c3241s = this.adapter;
        C3231h c3231h = c3241s.f37487f;
        c3231h.getClass();
        C3231h.a aVar = c3231h.new a();
        while (aVar.hasNext()) {
            c3241s.f37488g.m((J) aVar.next());
        }
        if (c3241s.f37488g.k() > 0 && !c3241s.f33238b) {
            throw new IllegalStateException("Must have stable ids when saving view holder state");
        }
        bundle.putParcelable("saved_state_view_holders", c3241s.f37488g);
    }

    public void removeInterceptor(e eVar) {
        this.interceptors.remove(eVar);
    }

    public void removeModelBuildListener(c0 c0Var) {
        this.adapter.f37536m.remove(c0Var);
    }

    public synchronized void requestDelayedModelBuild(int i10) {
        try {
            if (isBuildingModels()) {
                throw new S("Cannot call `requestDelayedModelBuild` from inside `buildModels`");
            }
            if (this.requestedModelBuildType == 2) {
                cancelPendingModelBuild();
            } else if (this.requestedModelBuildType == 1) {
                return;
            }
            this.requestedModelBuildType = i10 != 0 ? 2 : 1;
            this.modelBuildHandler.postDelayed(this.buildModelsRunnable, i10);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void requestModelBuild() {
        if (isBuildingModels()) {
            throw new S("Cannot call `requestModelBuild` from inside `buildModels`");
        }
        if (this.hasBuiltModelsEver) {
            requestDelayedModelBuild(0);
        } else {
            this.buildModelsRunnable.run();
        }
    }

    public void setDebugLoggingEnabled(boolean z10) {
        assertNotBuildingModels();
        if (!z10) {
            this.timer = NO_OP_TIMER;
            C3242t c3242t = this.debugObserver;
            if (c3242t != null) {
                this.adapter.v(c3242t);
                return;
            }
            return;
        }
        C3236m c3236m = new C3236m();
        c3236m.f37502a = -1L;
        c3236m.f37503b = null;
        this.timer = c3236m;
        if (this.debugObserver == null) {
            this.debugObserver = new C3242t();
        }
        this.adapter.t(this.debugObserver);
    }

    public void setFilterDuplicates(boolean z10) {
        this.filterDuplicates = z10;
    }

    public void setSpanCount(int i10) {
        this.adapter.f37485d = i10;
    }

    public void setStagedModel(AbstractC3245w<?> abstractC3245w) {
        if (abstractC3245w != this.stagedModel) {
            addCurrentlyStagedModelIfExists();
        }
        this.stagedModel = abstractC3245w;
    }

    public r(Handler handler, Handler handler2) {
        AbstractC3232i abstractC3232i;
        this.recyclerViewAttachCount = 0;
        this.interceptors = new CopyOnWriteArrayList();
        this.filterDuplicates = filterDuplicatesDefault;
        this.threadBuildingModels = null;
        this.timer = NO_OP_TIMER;
        LinkedHashMap linkedHashMap = C3233j.f37494a;
        Constructor<?> constructorA = C3233j.a(getClass());
        if (constructorA == null) {
            abstractC3232i = C3233j.f37495b;
        } else {
            try {
                abstractC3232i = (AbstractC3232i) constructorA.newInstance(this);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Unable to invoke " + constructorA, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Unable to invoke " + constructorA, e11);
            } catch (InvocationTargetException e12) {
                Throwable cause = e12.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (!(cause instanceof Error)) {
                    throw new RuntimeException("Unable to get Epoxy helper class.", cause);
                }
                throw ((Error) cause);
            }
        }
        this.helper = abstractC3232i;
        this.requestedModelBuildType = 0;
        this.buildModelsRunnable = new a();
        this.adapter = new C3241s(this, handler2);
        this.modelBuildHandler = handler;
        setDebugLoggingEnabled(globalDebugLoggingEnabled);
    }

    public void add(AbstractC3245w<?>... abstractC3245wArr) {
        C3234k c3234k = this.modelsBeingBuilt;
        c3234k.ensureCapacity(c3234k.size() + abstractC3245wArr.length);
        for (AbstractC3245w<?> abstractC3245w : abstractC3245wArr) {
            add(abstractC3245w);
        }
    }

    public void add(List<? extends AbstractC3245w<?>> list) {
        C3234k c3234k = this.modelsBeingBuilt;
        c3234k.ensureCapacity(list.size() + c3234k.size());
        Iterator<? extends AbstractC3245w<?>> it = list.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void setupStickyHeaderView(View view) {
    }

    public void teardownStickyHeaderView(View view) {
    }

    public void onModelUnbound(J j10, AbstractC3245w<?> abstractC3245w) {
    }

    public void onViewAttachedToWindow(J j10, AbstractC3245w<?> abstractC3245w) {
    }

    public void onViewDetachedFromWindow(J j10, AbstractC3245w<?> abstractC3245w) {
    }

    public void onModelBound(J j10, AbstractC3245w<?> abstractC3245w, int i10, AbstractC3245w<?> abstractC3245w2) {
    }
}
