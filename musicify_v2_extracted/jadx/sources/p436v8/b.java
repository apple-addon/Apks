package p436v8;

import C8.j;
import Kh.p;
import Oh.d;
import Oh.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p454w8.c;
import p514z8.f;
import p514z8.h;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements k<c> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f77574d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f77576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.b f77577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f77578h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p379s8.a f77579j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f77571a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f77572b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f77573c = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xh.b f77575e = new Xh.b();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77580a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.ENQUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.a.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.a.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.a.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.a.CANCEL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.a.CANCELALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f77580a = iArr;
        }
    }

    public b() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        o oVar = Wh.a.f25060a;
        this.f77576f = new d(executorServiceNewSingleThreadExecutor);
        this.f77578h = new AtomicBoolean(false);
    }

    @Override // p522zh.k
    public final void a(Ah.b disposable) {
        l.g(disposable, "disposable");
        this.f77577g = disposable;
    }

    @Override // p522zh.k
    public final void c(c cVar) {
        long j10;
        c command = cVar;
        l.g(command, "command");
        c.a aVar = command.f80572a;
        Objects.toString(aVar);
        int i10 = a.f77580a[aVar.ordinal()];
        AtomicBoolean atomicBoolean = this.f77578h;
        LinkedHashMap linkedHashMap = this.f77573c;
        ArrayList<h> arrayList = this.f77572b;
        Xh.b bVar = this.f77575e;
        switch (i10) {
            case 1:
                h hVar = ((p454w8.d) command).f80573b;
                boolean zH = h(hVar.f87278a);
                ArrayList arrayList2 = hVar.f87279b;
                H8.b bVar2 = hVar.f87278a;
                if (zH) {
                    long j11 = bVar2.f6179a;
                    arrayList2.size();
                    return;
                } else {
                    long j12 = bVar2.f6179a;
                    arrayList2.size();
                    arrayList.add(hVar);
                    e();
                    return;
                }
            case 2:
                linkedHashMap.size();
                f fVar = (f) linkedHashMap.get(null);
                if (fVar == null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        h hVar2 = (h) it.next();
                        if (l.c(null, hVar2.f87278a.getId())) {
                            Iterator it2 = hVar2.f87279b.iterator();
                            while (it2.hasNext()) {
                                ((f) it2.next()).pause();
                            }
                            it.remove();
                            linkedHashMap.remove(null);
                        }
                    }
                } else {
                    fVar.pause();
                    linkedHashMap.remove(null);
                }
                f();
                return;
            case 3:
                linkedHashMap.size();
                f fVar2 = (f) linkedHashMap.get(null);
                if (fVar2 != null) {
                    fVar2.f();
                    return;
                }
                for (h hVar3 : arrayList) {
                    if (l.c(null, hVar3.f87278a.getId())) {
                        Iterator it3 = hVar3.f87279b.iterator();
                        while (it3.hasNext()) {
                            ((f) it3.next()).f();
                        }
                    }
                }
                return;
            case 4:
                if (atomicBoolean.weakCompareAndSet(false, true)) {
                    if (bVar.p()) {
                        bVar.c(new C8.l(C8.c.a.DOWNLOADS_STOPPED, null));
                    }
                    d();
                    return;
                }
                return;
            case 5:
                Objects.toString(atomicBoolean);
                if (atomicBoolean.weakCompareAndSet(true, false) && bVar.p()) {
                    bVar.c(new C8.k(C8.c.a.DOWNLOADS_RESTARTED, null));
                    return;
                }
                return;
            case 6:
                H8.b bVar3 = ((p454w8.b) command).f80571b;
                long j13 = bVar3.f6179a;
                linkedHashMap.size();
                Iterator it4 = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it4.hasNext();
                    j10 = bVar3.f6179a;
                    if (zHasNext) {
                        h hVar4 = (h) it4.next();
                        if (j10 == hVar4.f87278a.f6179a) {
                            hVar4.e();
                            Unit unit = Unit.f62964a;
                            it4.remove();
                        }
                    } else {
                        Iterator it5 = linkedHashMap.entrySet().iterator();
                        while (it5.hasNext()) {
                            Map.Entry entry = (Map.Entry) it5.next();
                            if (((f) entry.getValue()).b().f6179a == j10) {
                                f fVar3 = (f) linkedHashMap.get((String) entry.getKey());
                                if (fVar3 != null) {
                                    fVar3.cancel();
                                }
                                it5.remove();
                            }
                        }
                    }
                }
                h hVar5 = this.f77574d;
                if (hVar5 != null && hVar5.f87278a.f6179a == j10) {
                    hVar5.e();
                    this.f77574d = null;
                }
                linkedHashMap.size();
                return;
            case 7:
                d();
                return;
            default:
                throw new n();
        }
    }

    public final void d() {
        LinkedHashMap linkedHashMap = this.f77573c;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((f) ((Map.Entry) it.next()).getValue()).cancel();
        }
        linkedHashMap.clear();
        ArrayList arrayList = this.f77572b;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((h) it2.next()).e();
        }
        arrayList.clear();
        h hVar = this.f77574d;
        if (hVar != null) {
            hVar.e();
        }
        this.f77574d = null;
        Xh.b bVar = this.f77575e;
        if (bVar.p()) {
            bVar.c(new j(C8.c.a.DOWNLOADS_CANCELED, null));
        }
    }

    public final void e() {
        if (this.f77578h.get()) {
            return;
        }
        ArrayList arrayList = this.f77572b;
        boolean zIsEmpty = arrayList.isEmpty();
        h hVar = this.f77574d;
        boolean zHasNext = hVar != null ? hVar.f87283f.hasNext() : false;
        d scheduler = this.f77576f;
        if (zIsEmpty || zHasNext) {
            Objects.toString(this.f77574d);
        } else {
            h hVar2 = (h) arrayList.remove(0);
            this.f77574d = hVar2;
            if (hVar2 != null) {
                H8.b bVar = hVar2.f87278a;
            }
            if (hVar2 != null) {
                l.g(scheduler, "scheduler");
                hVar2.f87285h = this;
            }
        }
        h hVar3 = this.f77574d;
        if (hVar3 != null) {
            if (hVar3 != null) {
                hVar3.f87283f.hasNext();
            }
            LinkedHashMap linkedHashMap = this.f77573c;
            linkedHashMap.size();
            while (true) {
                h hVar4 = this.f77574d;
                if (hVar4 == null || !hVar4.f87283f.hasNext() || linkedHashMap.size() >= 5) {
                    break;
                }
                h hVar5 = this.f77574d;
                f fVar = null;
                if (hVar5 != null) {
                    ListIterator listIterator = hVar5.f87283f;
                    if (listIterator.hasNext()) {
                        fVar = (f) listIterator.next();
                    }
                }
                if (fVar != null) {
                    if (linkedHashMap.containsKey(fVar.id())) {
                        f fVar2 = (f) linkedHashMap.get(fVar.id());
                        if (fVar2 != null) {
                            fVar2.b();
                        }
                        long j10 = fVar.b().f6179a;
                    } else {
                        int i10 = fVar.b().l;
                        long jD = fVar.d();
                        int i11 = fVar.b().l;
                        long jE = fVar.e();
                        long j11 = fVar.b().f6179a;
                        f.c cVarState = fVar.state();
                        int i12 = fVar.b().f6188k;
                        fVar.h();
                        Objects.toString(cVarState);
                        if (jD <= 0 || i11 != jE) {
                            p pVarI = fVar.i().i(scheduler);
                            h hVar6 = this.f77574d;
                            l.d(hVar6);
                            pVarI.d(hVar6);
                            linkedHashMap.put(fVar.id(), fVar);
                            long j12 = fVar.b().f6179a;
                            fVar.run();
                        } else {
                            long j13 = fVar.b().f6179a;
                            if (jD == fVar.b().l) {
                                fVar.a(f.c.COMPLETED);
                            } else {
                                long j14 = fVar.b().f6179a;
                                p pVarI2 = fVar.i().i(scheduler);
                                h hVar7 = this.f77574d;
                                l.d(hVar7);
                                pVarI2.d(hVar7);
                                linkedHashMap.put(fVar.id(), fVar);
                                long j15 = fVar.b().f6179a;
                                fVar.f();
                            }
                        }
                    }
                }
            }
            h hVar8 = this.f77574d;
            if (hVar8 != null) {
                H8.b bVar2 = hVar8.f87278a;
            }
            if (hVar8 != null) {
                hVar8.f87283f.hasNext();
            }
            linkedHashMap.size();
        }
    }

    public final int f() {
        int size;
        synchronized (this.f77573c) {
            size = this.f77573c.size();
        }
        return size;
    }

    public final void g(C8.c downloadEvent) {
        l.g(downloadEvent, "downloadEvent");
        Xh.b bVar = this.f77575e;
        if (bVar.p()) {
            bVar.c(downloadEvent);
        }
    }

    public final boolean h(H8.b queueItem) {
        boolean zContains;
        l.g(queueItem, "queueItem");
        synchronized (this.f77571a) {
            zContains = this.f77571a.contains(Long.valueOf(queueItem.f6179a));
        }
        return zContains;
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        l.g(e10, "e");
        String errorMessage = A.b.e("DownloadableConsumer onError() e: ", e10.getMessage());
        if (this.f77579j != null) {
            l.g(errorMessage, "errorMessage");
            p436v8.a aVar = new p436v8.a(errorMessage);
            aVar.getMessage();
            p080dc.c.c(aVar);
        }
        e10.getMessage();
    }

    @Override // p522zh.k
    public final void b() {
    }
}
