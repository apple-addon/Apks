package p913v8;

import ai.C8537n;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p017Ah.InterfaceC0136b;
import p052C8.C0568c;
import p052C8.C0575j;
import p052C8.C0576k;
import p052C8.C0577l;
import p1000zh.InterfaceC25925k;
import p159H8.C1909b;
import p230Kh.C3335p;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p603dc.C18088c;
import p870s8.C23119a;
import p928w8.C24390b;
import p928w8.C24391c;
import p928w8.C24392d;
import p992z8.C25762h;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: v8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23713b implements InterfaceC25925k<C24391c> {

    /* JADX INFO: renamed from: d */
    public C25762h f79333d;

    /* JADX INFO: renamed from: f */
    public final C4507d f79335f;

    /* JADX INFO: renamed from: g */
    public InterfaceC0136b f79336g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f79337h;

    /* JADX INFO: renamed from: j */
    public C23119a f79338j;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f79330a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final ArrayList f79331b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f79332c = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final C7846b f79334e = new C7846b();

    /* JADX INFO: renamed from: v8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f79339a;

        static {
            int[] iArr = new int[C24391c.a.values().length];
            try {
                iArr[C24391c.a.ENQUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C24391c.a.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C24391c.a.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C24391c.a.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C24391c.a.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C24391c.a.CANCEL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C24391c.a.CANCELALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f79339a = iArr;
        }
    }

    public C23713b() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C4518o c4518o = C7482a.f25397a;
        this.f79335f = new C4507d(executorServiceNewSingleThreadExecutor);
        this.f79337h = new AtomicBoolean(false);
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b disposable) {
        C19981l.m26525g(disposable, "disposable");
        this.f79336g = disposable;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(C24391c c24391c) {
        long j10;
        C24391c command = c24391c;
        C19981l.m26525g(command, "command");
        C24391c.a aVar = command.f82408a;
        Objects.toString(aVar);
        int i10 = a.f79339a[aVar.ordinal()];
        AtomicBoolean atomicBoolean = this.f79337h;
        LinkedHashMap linkedHashMap = this.f79332c;
        ArrayList<C25762h> arrayList = this.f79331b;
        C7846b c7846b = this.f79334e;
        switch (i10) {
            case 1:
                C25762h c25762h = ((C24392d) command).f82409b;
                boolean zM30070h = m30070h(c25762h.f89224a);
                ArrayList arrayList2 = c25762h.f89225b;
                C1909b c1909b = c25762h.f89224a;
                if (zM30070h) {
                    long j11 = c1909b.f6232a;
                    arrayList2.size();
                    return;
                } else {
                    long j12 = c1909b.f6232a;
                    arrayList2.size();
                    arrayList.add(c25762h);
                    m30067e();
                    return;
                }
            case 2:
                linkedHashMap.size();
                InterfaceC25760f interfaceC25760f = (InterfaceC25760f) linkedHashMap.get(null);
                if (interfaceC25760f == null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C25762h c25762h2 = (C25762h) it.next();
                        if (C19981l.m26521c(null, c25762h2.f89224a.getId())) {
                            Iterator it2 = c25762h2.f89225b.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC25760f) it2.next()).pause();
                            }
                            it.remove();
                            linkedHashMap.remove(null);
                        }
                    }
                } else {
                    interfaceC25760f.pause();
                    linkedHashMap.remove(null);
                }
                m30068f();
                return;
            case 3:
                linkedHashMap.size();
                InterfaceC25760f interfaceC25760f2 = (InterfaceC25760f) linkedHashMap.get(null);
                if (interfaceC25760f2 != null) {
                    interfaceC25760f2.mo233f();
                    return;
                }
                for (C25762h c25762h3 : arrayList) {
                    if (C19981l.m26521c(null, c25762h3.f89224a.getId())) {
                        Iterator it3 = c25762h3.f89225b.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC25760f) it3.next()).mo233f();
                        }
                    }
                }
                return;
            case 4:
                if (atomicBoolean.weakCompareAndSet(false, true)) {
                    if (c7846b.m10288p()) {
                        c7846b.mo1744c(new C0577l(C0568c.a.DOWNLOADS_STOPPED, null));
                    }
                    m30066d();
                    return;
                }
                return;
            case 5:
                Objects.toString(atomicBoolean);
                if (atomicBoolean.weakCompareAndSet(true, false) && c7846b.m10288p()) {
                    c7846b.mo1744c(new C0576k(C0568c.a.DOWNLOADS_RESTARTED, null));
                    return;
                }
                return;
            case 6:
                C1909b c1909b2 = ((C24390b) command).f82407b;
                long j13 = c1909b2.f6232a;
                linkedHashMap.size();
                Iterator it4 = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it4.hasNext();
                    j10 = c1909b2.f6232a;
                    if (zHasNext) {
                        C25762h c25762h4 = (C25762h) it4.next();
                        if (j10 == c25762h4.f89224a.f6232a) {
                            c25762h4.m32185e();
                            Unit unit = Unit.f64582a;
                            it4.remove();
                        }
                    } else {
                        Iterator it5 = linkedHashMap.entrySet().iterator();
                        while (it5.hasNext()) {
                            Map.Entry entry = (Map.Entry) it5.next();
                            if (((InterfaceC25760f) entry.getValue()).mo230b().f6232a == j10) {
                                InterfaceC25760f interfaceC25760f3 = (InterfaceC25760f) linkedHashMap.get((String) entry.getKey());
                                if (interfaceC25760f3 != null) {
                                    interfaceC25760f3.cancel();
                                }
                                it5.remove();
                            }
                        }
                    }
                }
                C25762h c25762h5 = this.f79333d;
                if (c25762h5 != null && c25762h5.f89224a.f6232a == j10) {
                    c25762h5.m32185e();
                    this.f79333d = null;
                }
                linkedHashMap.size();
                return;
            case 7:
                m30066d();
                return;
            default:
                throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30066d() {
        LinkedHashMap linkedHashMap = this.f79332c;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC25760f) ((Map.Entry) it.next()).getValue()).cancel();
        }
        linkedHashMap.clear();
        ArrayList arrayList = this.f79331b;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C25762h) it2.next()).m32185e();
        }
        arrayList.clear();
        C25762h c25762h = this.f79333d;
        if (c25762h != null) {
            c25762h.m32185e();
        }
        this.f79333d = null;
        C7846b c7846b = this.f79334e;
        if (c7846b.m10288p()) {
            c7846b.mo1744c(new C0575j(C0568c.a.DOWNLOADS_CANCELED, null));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30067e() {
        if (this.f79337h.get()) {
            return;
        }
        ArrayList arrayList = this.f79331b;
        boolean zIsEmpty = arrayList.isEmpty();
        C25762h c25762h = this.f79333d;
        boolean zHasNext = c25762h != null ? c25762h.f89229f.hasNext() : false;
        C4507d scheduler = this.f79335f;
        if (zIsEmpty || zHasNext) {
            Objects.toString(this.f79333d);
        } else {
            C25762h c25762h2 = (C25762h) arrayList.remove(0);
            this.f79333d = c25762h2;
            if (c25762h2 != null) {
                C1909b c1909b = c25762h2.f89224a;
            }
            if (c25762h2 != null) {
                C19981l.m26525g(scheduler, "scheduler");
                c25762h2.f89231h = this;
            }
        }
        C25762h c25762h3 = this.f79333d;
        if (c25762h3 != null) {
            if (c25762h3 != null) {
                c25762h3.f89229f.hasNext();
            }
            LinkedHashMap linkedHashMap = this.f79332c;
            linkedHashMap.size();
            while (true) {
                C25762h c25762h4 = this.f79333d;
                if (c25762h4 == null || !c25762h4.f89229f.hasNext() || linkedHashMap.size() >= 5) {
                    break;
                }
                C25762h c25762h5 = this.f79333d;
                InterfaceC25760f interfaceC25760f = null;
                if (c25762h5 != null) {
                    ListIterator listIterator = c25762h5.f89229f;
                    if (listIterator.hasNext()) {
                        interfaceC25760f = (InterfaceC25760f) listIterator.next();
                    }
                }
                if (interfaceC25760f != null) {
                    if (linkedHashMap.containsKey(interfaceC25760f.mo236id())) {
                        InterfaceC25760f interfaceC25760f2 = (InterfaceC25760f) linkedHashMap.get(interfaceC25760f.mo236id());
                        if (interfaceC25760f2 != null) {
                            interfaceC25760f2.mo230b();
                        }
                        long j10 = interfaceC25760f.mo230b().f6232a;
                    } else {
                        int i10 = interfaceC25760f.mo230b().f6242l;
                        long jMo232d = interfaceC25760f.mo232d();
                        int i11 = interfaceC25760f.mo230b().f6242l;
                        long jMo32182e = interfaceC25760f.mo32182e();
                        long j11 = interfaceC25760f.mo230b().f6232a;
                        InterfaceC25760f.c cVarState = interfaceC25760f.state();
                        int i12 = interfaceC25760f.mo230b().f6241k;
                        interfaceC25760f.mo32183h();
                        Objects.toString(cVarState);
                        if (jMo232d <= 0 || i11 != jMo32182e) {
                            C3335p c3335pM32278i = interfaceC25760f.mo235i().m32278i(scheduler);
                            C25762h c25762h6 = this.f79333d;
                            C19981l.m26522d(c25762h6);
                            c3335pM32278i.mo32274d(c25762h6);
                            linkedHashMap.put(interfaceC25760f.mo236id(), interfaceC25760f);
                            long j12 = interfaceC25760f.mo230b().f6232a;
                            interfaceC25760f.run();
                        } else {
                            long j13 = interfaceC25760f.mo230b().f6232a;
                            if (jMo232d == interfaceC25760f.mo230b().f6242l) {
                                interfaceC25760f.mo229a(InterfaceC25760f.c.COMPLETED);
                            } else {
                                long j14 = interfaceC25760f.mo230b().f6232a;
                                C3335p c3335pM32278i2 = interfaceC25760f.mo235i().m32278i(scheduler);
                                C25762h c25762h7 = this.f79333d;
                                C19981l.m26522d(c25762h7);
                                c3335pM32278i2.mo32274d(c25762h7);
                                linkedHashMap.put(interfaceC25760f.mo236id(), interfaceC25760f);
                                long j15 = interfaceC25760f.mo230b().f6232a;
                                interfaceC25760f.mo233f();
                            }
                        }
                    }
                }
            }
            C25762h c25762h8 = this.f79333d;
            if (c25762h8 != null) {
                C1909b c1909b2 = c25762h8.f89224a;
            }
            if (c25762h8 != null) {
                c25762h8.f89229f.hasNext();
            }
            linkedHashMap.size();
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m30068f() {
        int size;
        synchronized (this.f79332c) {
            size = this.f79332c.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: g */
    public final void m30069g(C0568c downloadEvent) {
        C19981l.m26525g(downloadEvent, "downloadEvent");
        C7846b c7846b = this.f79334e;
        if (c7846b.m10288p()) {
            c7846b.mo1744c(downloadEvent);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m30070h(C1909b queueItem) {
        boolean zContains;
        C19981l.m26525g(queueItem, "queueItem");
        synchronized (this.f79330a) {
            zContains = this.f79330a.contains(Long.valueOf(queueItem.f6232a));
        }
        return zContains;
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        String errorMessage = C0001b.m5e("DownloadableConsumer onError() e: ", e10.getMessage());
        if (this.f79338j != null) {
            C19981l.m26525g(errorMessage, "errorMessage");
            C23712a c23712a = new C23712a(errorMessage);
            c23712a.getMessage();
            C18088c.m24076c(c23712a);
        }
        e10.getMessage();
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
    }
}
