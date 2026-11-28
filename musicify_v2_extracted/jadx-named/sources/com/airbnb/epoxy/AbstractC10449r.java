package com.airbnb.epoxy;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10424h.a;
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
import p363R6.C5033b;

/* JADX INFO: renamed from: com.airbnb.epoxy.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10449r implements InterfaceC10405X {
    private static final int DELAY_TO_CHECK_ADAPTER_COUNT_MS = 3000;
    private static final InterfaceC10431k0 NO_OP_TIMER = new C5033b(5);
    public static Handler defaultDiffingHandler;
    public static Handler defaultModelBuildingHandler;
    private static boolean filterDuplicatesDefault;
    private static boolean globalDebugLoggingEnabled;
    private static d globalExceptionHandler;
    private final C10451s adapter;
    private final Runnable buildModelsRunnable;
    private C10466t debugObserver;
    private volatile boolean filterDuplicates;
    private volatile boolean hasBuiltModelsEver;
    private final AbstractC10426i helper;
    private final List<e> interceptors;
    private final Handler modelBuildHandler;
    private List<f> modelInterceptorCallbacks;
    private C10430k modelsBeingBuilt;
    private int recyclerViewAttachCount;
    private volatile int requestedModelBuildType;
    private AbstractC10469w<?> stagedModel;
    private volatile Thread threadBuildingModels;
    private InterfaceC10431k0 timer;

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            ArrayList arrayList;
            List list;
            AbstractC10449r.this.threadBuildingModels = Thread.currentThread();
            AbstractC10449r.this.cancelPendingModelBuild();
            AbstractC10449r.this.helper.resetAutoModels();
            AbstractC10449r abstractC10449r = AbstractC10449r.this;
            C10430k c10430k = new C10430k(AbstractC10449r.this.getExpectedModelCount());
            if (c10430k.f38034a) {
                throw new IllegalStateException("Notifications already paused");
            }
            c10430k.f38034a = true;
            abstractC10449r.modelsBeingBuilt = c10430k;
            AbstractC10449r.this.timer.mo7339b("Models built");
            try {
                AbstractC10449r.this.buildModels();
                AbstractC10449r.this.addCurrentlyStagedModelIfExists();
                AbstractC10449r.this.timer.stop();
                AbstractC10449r.this.runInterceptors();
                AbstractC10449r abstractC10449r2 = AbstractC10449r.this;
                abstractC10449r2.filterDuplicatesIfNeeded(abstractC10449r2.modelsBeingBuilt);
                C10430k c10430k2 = AbstractC10449r.this.modelsBeingBuilt;
                c10430k2.f38035b = C10430k.f38087c;
                if (!c10430k2.f38034a) {
                    throw new IllegalStateException("Notifications already resumed");
                }
                c10430k2.f38034a = false;
                AbstractC10449r.this.timer.mo7339b("Models diffed");
                C10451s c10451s = AbstractC10449r.this.adapter;
                C10430k c10430k3 = AbstractC10449r.this.modelsBeingBuilt;
                List<? extends AbstractC10469w<?>> list2 = c10451s.f38122j.f38067f;
                if (!list2.isEmpty() && list2.get(0).f38183c != null) {
                    for (int i11 = 0; i11 < list2.size(); i11++) {
                        list2.get(i11).m14986B(i11, "The model was changed between being bound and when models were rebuilt");
                    }
                }
                C10418e c10418e = c10451s.f38122j;
                synchronized (c10418e) {
                    C10418e.b bVar = c10418e.f38065d;
                    synchronized (bVar) {
                        i10 = bVar.f38071a + 1;
                        bVar.f38071a = i10;
                    }
                    arrayList = c10418e.f38066e;
                    list = arrayList;
                }
                if (c10430k3 == arrayList) {
                    if (arrayList == null) {
                        list = Collections.EMPTY_LIST;
                    }
                    C10404W.f38026c.execute(new RunnableC10414d(c10418e, c10430k3, i10, new C10438o(list, list, null)));
                } else if (c10430k3 == null || c10430k3.isEmpty()) {
                    C10404W.f38026c.execute(new RunnableC10414d(c10418e, null, i10, (arrayList == null || arrayList.isEmpty()) ? null : new C10438o(arrayList, Collections.EMPTY_LIST, null)));
                } else if (arrayList == null || arrayList.isEmpty()) {
                    C10404W.f38026c.execute(new RunnableC10414d(c10418e, c10430k3, i10, new C10438o(Collections.EMPTY_LIST, c10430k3, null)));
                } else {
                    c10418e.f38062a.execute(new RunnableC10412c(c10418e, new C10418e.a(arrayList, c10430k3, c10418e.f38064c), i10, c10430k3, arrayList));
                }
                AbstractC10449r.this.timer.stop();
                AbstractC10449r.this.modelsBeingBuilt = null;
                AbstractC10449r.this.hasBuiltModelsEver = true;
                AbstractC10449r.this.threadBuildingModels = null;
            } catch (Throwable th2) {
                AbstractC10449r.this.timer.stop();
                AbstractC10449r.this.modelsBeingBuilt = null;
                AbstractC10449r.this.hasBuiltModelsEver = true;
                AbstractC10449r.this.threadBuildingModels = null;
                AbstractC10449r.this.stagedModel = null;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements d {
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC10449r abstractC10449r = AbstractC10449r.this;
            if (abstractC10449r.recyclerViewAttachCount > 1) {
                abstractC10449r.onExceptionSwallowed(new IllegalStateException("This EpoxyController had its adapter added to more than one ReyclerView. Epoxy does not support attaching an adapter to multiple RecyclerViews because saved state will not work properly. If you did not intend to attach your adapter to multiple RecyclerViews you may be leaking a reference to a previous RecyclerView. Make sure to remove the adapter from any previous RecyclerViews (eg if the adapter is reused in a Fragment across multiple onCreateView/onDestroyView cycles). See https://github.com/airbnb/epoxy/wiki/Avoiding-Memory-Leaks for more information."));
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        void m14967a();
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.r$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo14968a();

        /* JADX INFO: renamed from: b */
        void mo14969b();
    }

    static {
        Handler handler = C10404W.f38025b.f38022a;
        defaultModelBuildingHandler = handler;
        defaultDiffingHandler = handler;
        filterDuplicatesDefault = false;
        globalDebugLoggingEnabled = false;
        globalExceptionHandler = new b();
    }

    public AbstractC10449r() {
        this(defaultModelBuildingHandler, defaultDiffingHandler);
    }

    private void assertIsBuildingModels() {
        if (!isBuildingModels()) {
            throw new C10400S("Can only call this when inside the `buildModels` method");
        }
    }

    private void assertNotBuildingModels() {
        if (isBuildingModels()) {
            throw new C10400S("Cannot call this from inside `buildModels`");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterDuplicatesIfNeeded(List<AbstractC10469w<?>> list) {
        if (this.filterDuplicates) {
            this.timer.mo7339b("Duplicates filtered");
            HashSet hashSet = new HashSet(list.size());
            ListIterator<AbstractC10469w<?>> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                AbstractC10469w<?> next = listIterator.next();
                if (!hashSet.add(Long.valueOf(next.f38181a))) {
                    int iPreviousIndex = listIterator.previousIndex();
                    listIterator.remove();
                    int iFindPositionOfDuplicate = findPositionOfDuplicate(list, next);
                    AbstractC10469w<?> abstractC10469w = list.get(iFindPositionOfDuplicate);
                    if (iPreviousIndex <= iFindPositionOfDuplicate) {
                        iFindPositionOfDuplicate++;
                    }
                    onExceptionSwallowed(new C10400S("Two models have the same ID. ID's must be unique!\nOriginal has position " + iFindPositionOfDuplicate + ":\n" + abstractC10469w + "\nDuplicate has position " + iPreviousIndex + ":\n" + next));
                }
            }
            this.timer.stop();
        }
    }

    private int findPositionOfDuplicate(List<AbstractC10469w<?>> list, AbstractC10469w<?> abstractC10469w) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).f38181a == abstractC10469w.f38181a) {
                return i10;
            }
        }
        throw new IllegalArgumentException("No duplicates in list");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getExpectedModelCount() {
        int i10 = this.adapter.f38124l;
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
                    it.next().mo14969b();
                }
            }
            this.timer.mo7339b("Interceptors executed");
            Iterator<e> it2 = this.interceptors.iterator();
            while (it2.hasNext()) {
                it2.next().m14967a();
            }
            this.timer.stop();
            List<f> list2 = this.modelInterceptorCallbacks;
            if (list2 != null) {
                Iterator<f> it3 = list2.iterator();
                while (it3.hasNext()) {
                    it3.next().mo14968a();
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

    @Override // com.airbnb.epoxy.InterfaceC10405X
    public void add(AbstractC10469w<?> abstractC10469w) {
        abstractC10469w.mo2344d(this);
    }

    public void addAfterInterceptorCallback(f fVar) {
        assertIsBuildingModels();
        if (this.modelInterceptorCallbacks == null) {
            this.modelInterceptorCallbacks = new ArrayList();
        }
        this.modelInterceptorCallbacks.add(fVar);
    }

    public void addCurrentlyStagedModelIfExists() {
        AbstractC10469w<?> abstractC10469w = this.stagedModel;
        if (abstractC10469w != null) {
            abstractC10469w.mo2344d(this);
        }
        this.stagedModel = null;
    }

    public void addInterceptor(e eVar) {
        this.interceptors.add(eVar);
    }

    public void addInternal(AbstractC10469w<?> abstractC10469w) {
        assertIsBuildingModels();
        if (abstractC10469w.f38187g) {
            throw new C10400S("You must set an id on a model before adding it. Use the @AutoModel annotation if you want an id to be automatically generated for you.");
        }
        clearModelFromStaging(abstractC10469w);
        abstractC10469w.f38184d = null;
        this.modelsBeingBuilt.add(abstractC10469w);
    }

    public void addModelBuildListener(InterfaceC10413c0 interfaceC10413c0) {
        this.adapter.f38125m.add(interfaceC10413c0);
    }

    public abstract void buildModels();

    public synchronized void cancelPendingModelBuild() {
        if (this.requestedModelBuildType != 0) {
            this.requestedModelBuildType = 0;
            this.modelBuildHandler.removeCallbacks(this.buildModelsRunnable);
        }
    }

    public void clearModelFromStaging(AbstractC10469w<?> abstractC10469w) {
        if (this.stagedModel != abstractC10469w) {
            addCurrentlyStagedModelIfExists();
        }
        this.stagedModel = null;
    }

    public C10451s getAdapter() {
        return this.adapter;
    }

    public int getFirstIndexOfModelInBuildingList(AbstractC10469w<?> abstractC10469w) {
        assertIsBuildingModels();
        int size = this.modelsBeingBuilt.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.modelsBeingBuilt.get(i10) == abstractC10469w) {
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
        return this.adapter.f38073d;
    }

    public GridLayoutManager.AbstractC9388c getSpanSizeLookup() {
        return this.adapter.f38077h;
    }

    public boolean hasPendingModelBuild() {
        boolean z10;
        if (this.requestedModelBuildType == 0 && this.threadBuildingModels == null) {
            C10418e.b bVar = this.adapter.f38122j.f38065d;
            synchronized (bVar) {
                z10 = bVar.f38071a > bVar.f38072b;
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

    public boolean isModelAddedMultipleTimes(AbstractC10469w<?> abstractC10469w) {
        assertIsBuildingModels();
        int size = this.modelsBeingBuilt.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (this.modelsBeingBuilt.get(i11) == abstractC10469w) {
                i10++;
            }
        }
        return i10 > 1;
    }

    public boolean isMultiSpan() {
        return this.adapter.f38073d > 1;
    }

    public boolean isStickyHeader(int i10) {
        return false;
    }

    public void moveModel(int i10, int i11) {
        assertNotBuildingModels();
        C10451s c10451s = this.adapter;
        c10451s.getClass();
        ArrayList arrayList = new ArrayList(c10451s.f38122j.f38067f);
        arrayList.add(i11, (AbstractC10469w) arrayList.remove(i10));
        c10451s.f38121i.f38049a = true;
        c10451s.f33741a.m13543c(i10, i11);
        c10451s.f38121i.f38049a = false;
        if (c10451s.f38122j.m14941a(arrayList)) {
            c10451s.f38123k.requestModelBuild();
        }
        requestDelayedModelBuild(500);
    }

    public void notifyModelChanged(int i10) {
        assertNotBuildingModels();
        C10451s c10451s = this.adapter;
        c10451s.getClass();
        ArrayList arrayList = new ArrayList(c10451s.f38122j.f38067f);
        c10451s.f38121i.f38049a = true;
        c10451s.m13534h(i10);
        c10451s.f38121i.f38049a = false;
        if (c10451s.f38122j.m14941a(arrayList)) {
            c10451s.f38123k.requestModelBuild();
        }
    }

    public void onAttachedToRecyclerViewInternal(RecyclerView recyclerView) {
        int i10 = this.recyclerViewAttachCount + 1;
        this.recyclerViewAttachCount = i10;
        if (i10 > 1) {
            C10404W.f38025b.f38022a.postDelayed(new c(), 3000L);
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
        C10451s c10451s = this.adapter;
        if (c10451s.f38075f.f38079a.m2131k() > 0) {
            throw new IllegalStateException("State cannot be restored once views have been bound. It should be done before adding the adapter to the recycler view.");
        }
        if (bundle != null) {
            C10435m0 c10435m0 = (C10435m0) bundle.getParcelable("saved_state_view_holders");
            c10451s.f38076g = c10435m0;
            if (c10435m0 == null) {
                throw new IllegalStateException("Tried to restore instance state, but onSaveInstanceState was never called.");
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        C10451s c10451s = this.adapter;
        C10424h c10424h = c10451s.f38075f;
        c10424h.getClass();
        C10424h.a aVar = c10424h.new a();
        while (aVar.hasNext()) {
            c10451s.f38076g.m14959m((C10392J) aVar.next());
        }
        if (c10451s.f38076g.m2131k() > 0 && !c10451s.f33742b) {
            throw new IllegalStateException("Must have stable ids when saving view holder state");
        }
        bundle.putParcelable("saved_state_view_holders", c10451s.f38076g);
    }

    public void removeInterceptor(e eVar) {
        this.interceptors.remove(eVar);
    }

    public void removeModelBuildListener(InterfaceC10413c0 interfaceC10413c0) {
        this.adapter.f38125m.remove(interfaceC10413c0);
    }

    public synchronized void requestDelayedModelBuild(int i10) {
        try {
            if (isBuildingModels()) {
                throw new C10400S("Cannot call `requestDelayedModelBuild` from inside `buildModels`");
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
            throw new C10400S("Cannot call `requestModelBuild` from inside `buildModels`");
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
            C10466t c10466t = this.debugObserver;
            if (c10466t != null) {
                this.adapter.m13540v(c10466t);
                return;
            }
            return;
        }
        C10434m c10434m = new C10434m();
        c10434m.f38090a = -1L;
        c10434m.f38091b = null;
        this.timer = c10434m;
        if (this.debugObserver == null) {
            this.debugObserver = new C10466t();
        }
        this.adapter.m13538t(this.debugObserver);
    }

    public void setFilterDuplicates(boolean z10) {
        this.filterDuplicates = z10;
    }

    public void setSpanCount(int i10) {
        this.adapter.f38073d = i10;
    }

    public void setStagedModel(AbstractC10469w<?> abstractC10469w) {
        if (abstractC10469w != this.stagedModel) {
            addCurrentlyStagedModelIfExists();
        }
        this.stagedModel = abstractC10469w;
    }

    public AbstractC10449r(Handler handler, Handler handler2) {
        AbstractC10426i abstractC10426i;
        this.recyclerViewAttachCount = 0;
        this.interceptors = new CopyOnWriteArrayList();
        this.filterDuplicates = filterDuplicatesDefault;
        this.threadBuildingModels = null;
        this.timer = NO_OP_TIMER;
        LinkedHashMap linkedHashMap = C10428j.f38082a;
        Constructor<?> constructorM14954a = C10428j.m14954a(getClass());
        if (constructorM14954a == null) {
            abstractC10426i = C10428j.f38083b;
        } else {
            try {
                abstractC10426i = (AbstractC10426i) constructorM14954a.newInstance(this);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Unable to invoke " + constructorM14954a, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Unable to invoke " + constructorM14954a, e11);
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
        this.helper = abstractC10426i;
        this.requestedModelBuildType = 0;
        this.buildModelsRunnable = new a();
        this.adapter = new C10451s(this, handler2);
        this.modelBuildHandler = handler;
        setDebugLoggingEnabled(globalDebugLoggingEnabled);
    }

    public void add(AbstractC10469w<?>... abstractC10469wArr) {
        C10430k c10430k = this.modelsBeingBuilt;
        c10430k.ensureCapacity(c10430k.size() + abstractC10469wArr.length);
        for (AbstractC10469w<?> abstractC10469w : abstractC10469wArr) {
            add(abstractC10469w);
        }
    }

    public void add(List<? extends AbstractC10469w<?>> list) {
        C10430k c10430k = this.modelsBeingBuilt;
        c10430k.ensureCapacity(list.size() + c10430k.size());
        Iterator<? extends AbstractC10469w<?>> it = list.iterator();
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

    public void onModelUnbound(C10392J c10392j, AbstractC10469w<?> abstractC10469w) {
    }

    public void onViewAttachedToWindow(C10392J c10392j, AbstractC10469w<?> abstractC10469w) {
    }

    public void onViewDetachedFromWindow(C10392J c10392j, AbstractC10469w<?> abstractC10469w) {
    }

    public void onModelBound(C10392J c10392j, AbstractC10469w<?> abstractC10469w, int i10, AbstractC10469w<?> abstractC10469w2) {
    }
}
