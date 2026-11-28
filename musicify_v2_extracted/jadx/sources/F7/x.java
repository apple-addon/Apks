package F7;

import Nj.InterfaceC1721r0;
import Qj.C1823b;
import Qj.C1824b0;
import Qj.k0;
import Qj.l0;
import Qj.y0;
import Qj.z0;
import android.os.Looper;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f4025p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.a f4026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BaseCollectionViewModel f4027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E7.g f4028c = E7.g.f3220a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E7.r f4029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f4030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0 f4031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f4032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y0 f4033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0 f4034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f4035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView<p398t8.c, Boolean> f4036k;
    public volatile boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1823b f4037m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap<String, InterfaceC1721r0> f4038n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4039o;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4040a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p398t8.d.SERVICE_OUT_OF_STORAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p398t8.d.SERVICE_PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p398t8.d.SERVICE_DOWNLOAD_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p398t8.d.SERVICE_DOWNLOADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p398t8.d.SERVICE_CONNECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p398t8.d.START.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p398t8.d.COMPLETE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p398t8.d.CANCEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[p398t8.d.ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f4040a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$registerTrackProgress$1", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ float f4041a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f4043c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4043c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = x.this.new b(this.f4043c, continuation);
            bVar.f4041a = ((Number) obj).floatValue();
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Float f10, Continuation<? super Unit> continuation) {
            return ((b) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            y0 y0Var;
            Object value;
            Jj.a aVarS;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            float f10 = this.f4041a;
            x xVar = x.this;
            ConcurrentHashMap<String, InterfaceC1721r0> concurrentHashMap = xVar.f4038n;
            String str = this.f4043c;
            if (concurrentHashMap.containsKey(str)) {
                float fB = p347qi.a.b(p425ui.j.g(f10, 0.0f, 1.0f) * 100) / 100.0f;
                K k10 = xVar.f4030e;
                k10.getClass();
                do {
                    y0Var = k10.f3987a;
                    value = y0Var.getValue();
                    aVarS = (Jj.a) value;
                    D7.u.a aVar2 = (D7.u.a) aVarS.get(str);
                    if (aVar2 != null) {
                        D7.u.a aVarA = D7.u.a.a(aVar2, null, Float.valueOf(fB), false, false, false, false, 61);
                        if (!kotlin.jvm.internal.l.c(aVarA, aVar2)) {
                            aVarS = aVarS.S(str, aVarA);
                        }
                    }
                } while (!y0Var.compareAndSet(value, aVarS));
            }
            return Unit.f62964a;
        }
    }

    public x(p413u3.a aVar, BaseCollectionViewModel baseCollectionViewModel) {
        this.f4026a = aVar;
        this.f4027b = baseCollectionViewModel;
        E7.r rVar = new E7.r(aVar, new y(this, null), new r(this, 0));
        this.f4029d = rVar;
        K k10 = new K();
        this.f4030e = k10;
        this.f4031f = k10.f3988b;
        this.f4032g = com.apple.android.music.download.controller.a.m();
        y0 y0VarA = z0.a(new B7.i(0));
        this.f4033h = y0VarA;
        this.f4034i = Q0.f(y0VarA);
        this.f4035j = rVar.f3249e;
        this.f4036k = ConcurrentHashMap.newKeySet();
        this.f4037m = Q0.h(new A(this, null));
        this.f4038n = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(D7.d action) {
        boolean z10;
        D7.d dVar;
        B7.h hVar;
        B7.h hVar2;
        kotlin.jvm.internal.l.g(action, "action");
        if (!kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("dispatchContainer must be called on the main thread");
        }
        B7.h current = ((B7.i) this.f4034i.f16135a.getValue()).f960b;
        B7.h hVar3 = null;
        while (true) {
            y0 y0Var = this.f4033h;
            Object value = y0Var.getValue();
            B7.i iVarA = (B7.i) value;
            if (iVarA.f962d != null) {
                z10 = false;
                dVar = action;
            } else {
                E7.g.f3220a.getClass();
                kotlin.jvm.internal.l.g(current, "current");
                if (action.equals(D7.d.a.f2681a)) {
                    if (current.equals(B7.h.e.f958a)) {
                        hVar = B7.h.c.f956a;
                        hVar2 = hVar;
                    } else {
                        hVar2 = null;
                    }
                } else if (action.equals(D7.d.C0028d.f2684a)) {
                    if (current.equals(B7.h.c.f956a) || current.equals(B7.h.a.f954a) || current.equals(B7.h.b.f955a)) {
                        hVar = B7.h.d.f957a;
                        hVar2 = hVar;
                    } else {
                        if (!current.equals(B7.h.e.f958a) && !current.equals(B7.h.d.f957a)) {
                            throw new p020ai.n();
                        }
                        hVar2 = null;
                    }
                } else if (action.equals(D7.d.b.f2682a)) {
                    if (current.equals(B7.h.c.f956a)) {
                        hVar = B7.h.b.f955a;
                        hVar2 = hVar;
                    } else {
                        hVar2 = null;
                    }
                } else {
                    if (!action.equals(D7.d.c.f2683a)) {
                        throw new p020ai.n();
                    }
                    if (current.equals(B7.h.a.f954a) || current.equals(B7.h.b.f955a)) {
                        hVar = B7.h.c.f956a;
                        hVar2 = hVar;
                    } else {
                        if (!current.equals(B7.h.e.f958a) && !current.equals(B7.h.c.f956a) && !current.equals(B7.h.d.f957a)) {
                            throw new p020ai.n();
                        }
                        hVar2 = null;
                    }
                }
                if (hVar2 == null) {
                    z10 = false;
                    dVar = action;
                } else {
                    dVar = action;
                    iVarA = B7.i.a(iVarA, null, null, hVar2, dVar, false, false, 51);
                    z10 = true;
                    hVar3 = hVar2;
                }
            }
            if (y0Var.compareAndSet(value, iVarA)) {
                dVar.toString();
                Objects.toString(current);
                Objects.toString(hVar3);
                if (z10) {
                    e();
                }
                return z10;
            }
            action = dVar;
        }
    }

    public final void b(p398t8.d dVar) {
        Objects.toString(dVar);
        if (dVar != p398t8.d.START && !this.l) {
            Objects.toString(dVar);
            return;
        }
        MediaEntity mediaEntityCurrentContainer = this.f4027b.currentContainer();
        E7.s.f3251a.getClass();
        E7.s.b(mediaEntityCurrentContainer, dVar);
        switch (a.f4040a[dVar.ordinal()]) {
            case 8:
                this.l = true;
                h(B7.g.b.f950a);
                g(D7.d.b.f2682a);
                break;
            case 9:
                this.l = false;
                h(B7.g.a.f949a);
                E7.s.a(mediaEntityCurrentContainer, dVar);
                k();
                c();
                j();
                break;
            case 10:
            case 11:
                this.l = false;
                h(B7.g.d.f952a);
                E7.s.a(mediaEntityCurrentContainer, dVar);
                k();
                c();
                j();
                break;
        }
        e();
    }

    public final void c() {
        D7.d dVar = ((B7.i) this.f4033h.getValue()).f962d;
        if (kotlin.jvm.internal.l.c(dVar, D7.d.c.f2683a) || kotlin.jvm.internal.l.c(dVar, D7.d.b.f2682a)) {
            g(dVar);
        }
    }

    public final void d(String id2) {
        y0 y0Var;
        Object value;
        Jj.a aVarS;
        MediaEntity itemById = this.f4027b.getItemById(id2);
        if (itemById == null) {
            return;
        }
        this.f4028c.getClass();
        D7.o oVarB = E7.g.b(itemById);
        Objects.toString(oVarB);
        K k10 = this.f4030e;
        k10.getClass();
        kotlin.jvm.internal.l.g(id2, "id");
        do {
            y0Var = k10.f3987a;
            value = y0Var.getValue();
            aVarS = (Jj.a) value;
            D7.u.a aVar = (D7.u.a) aVarS.get(id2);
            if (aVar != null) {
                D7.u.a aVarA = D7.u.a.a(aVar, oVarB, null, false, false, false, false, 62);
                if (!kotlin.jvm.internal.l.c(aVarA, aVar)) {
                    aVarS = aVarS.S(id2, aVarA);
                }
            }
        } while (!y0Var.compareAndSet(value, aVarS));
    }

    public final void e() {
        B7.h hVar;
        Object value;
        B7.i iVarA;
        Object value2;
        BaseCollectionViewModel baseCollectionViewModel = this.f4027b;
        Pair<Integer, Integer> libraryItemCounts = baseCollectionViewModel.getLibraryItemCounts();
        int iIntValue = libraryItemCounts.component1().intValue();
        int iIntValue2 = libraryItemCounts.component2().intValue();
        int iLaunchMode = baseCollectionViewModel.launchMode();
        y0 y0Var = this.f4033h;
        boolean z10 = ((B7.i) y0Var.getValue()).f964f;
        E7.g gVar = this.f4028c;
        if (z10) {
            gVar.getClass();
            if (E7.g.a(iLaunchMode, iIntValue, iIntValue2)) {
                do {
                    value2 = y0Var.getValue();
                } while (!y0Var.compareAndSet(value2, B7.i.a((B7.i) value2, null, null, null, null, false, false, 31)));
            }
        }
        B7.g downloadState = ((B7.i) y0Var.getValue()).f959a;
        boolean z11 = ((B7.i) y0Var.getValue()).f964f;
        gVar.getClass();
        kotlin.jvm.internal.l.g(downloadState, "downloadState");
        boolean zA = E7.g.a(iLaunchMode, iIntValue, iIntValue2);
        downloadState.toString();
        if (!z11 && !zA) {
            hVar = B7.h.e.f958a;
        } else if (downloadState.equals(B7.g.b.f950a)) {
            hVar = B7.h.b.f955a;
        } else if (downloadState.equals(B7.g.a.f949a)) {
            hVar = B7.h.a.f954a;
        } else if (downloadState.equals(B7.g.c.f951a)) {
            hVar = B7.h.d.f957a;
        } else {
            if (!downloadState.equals(B7.g.d.f952a) && !downloadState.equals(B7.g.e.f953a)) {
                throw new p020ai.n();
            }
            hVar = B7.h.c.f956a;
        }
        B7.h hVar2 = hVar;
        do {
            value = y0Var.getValue();
            iVarA = (B7.i) value;
            if (!kotlin.jvm.internal.l.c(iVarA.f960b, hVar2)) {
                iVarA = B7.i.a(iVarA, null, hVar2, null, null, false, false, 61);
            }
        } while (!y0Var.compareAndSet(value, iVarA));
    }

    public final void f(MediaEntity mediaEntity) {
        Long persistentId;
        String id2 = mediaEntity.getId();
        if (id2 == null || (persistentId = mediaEntity.getPersistentId()) == null) {
            return;
        }
        long jLongValue = persistentId.longValue();
        if (jLongValue == 0) {
            return;
        }
        ConcurrentHashMap<String, InterfaceC1721r0> concurrentHashMap = this.f4038n;
        if (concurrentHashMap.containsKey(id2)) {
            return;
        }
        mediaEntity.getTitle();
        concurrentHashMap.put(id2, Q0.B(new C1824b0(Q0.h(new H(this, jLongValue, null)), new b(id2, null)), this.f4026a));
    }

    public final void g(D7.d dVar) {
        y0 y0Var;
        Object value;
        B7.i iVarA;
        Objects.toString(dVar);
        do {
            y0Var = this.f4033h;
            value = y0Var.getValue();
            iVarA = (B7.i) value;
            if (kotlin.jvm.internal.l.c(iVarA.f962d, dVar)) {
                iVarA = B7.i.a(iVarA, null, null, null, null, false, false, 51);
            }
        } while (!y0Var.compareAndSet(value, iVarA));
    }

    public final void h(B7.g gVar) {
        B7.g gVar2;
        while (true) {
            y0 y0Var = this.f4033h;
            Object value = y0Var.getValue();
            B7.i iVarA = (B7.i) value;
            if (kotlin.jvm.internal.l.c(iVarA.f959a, gVar)) {
                gVar2 = gVar;
            } else {
                gVar2 = gVar;
                iVarA = B7.i.a(iVarA, gVar2, null, null, null, false, false, 62);
            }
            if (y0Var.compareAndSet(value, iVarA)) {
                return;
            } else {
                gVar = gVar2;
            }
        }
    }

    public final void i(boolean z10) {
        boolean z11;
        while (true) {
            y0 y0Var = this.f4033h;
            Object value = y0Var.getValue();
            B7.i iVarA = (B7.i) value;
            if (iVarA.f963e == z10) {
                z11 = z10;
            } else {
                z11 = z10;
                iVarA = B7.i.a(iVarA, null, null, null, null, z11, false, 47);
            }
            if (y0Var.compareAndSet(value, iVarA)) {
                return;
            } else {
                z10 = z11;
            }
        }
    }

    public final void j() {
        ConcurrentHashMap<String, InterfaceC1721r0> concurrentHashMap = this.f4038n;
        concurrentHashMap.size();
        Set<String> setKeySet = concurrentHashMap.keySet();
        kotlin.jvm.internal.l.f(setKeySet, "<get-keys>(...)");
        Set setR0 = p042bi.v.R0(setKeySet);
        Collection<InterfaceC1721r0> collectionValues = concurrentHashMap.values();
        kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC1721r0) it.next()).a(null);
        }
        concurrentHashMap.clear();
        u uVar = new u(0);
        this.f4030e.a(setR0, uVar);
    }

    public final void k() {
        this.f4030e.a(null, new w(this, 0));
    }
}
