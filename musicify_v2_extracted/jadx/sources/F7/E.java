package F7;

import Nj.InterfaceC1721r0;
import Qj.y0;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$2", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Pair<? extends p398t8.b, ? extends p398t8.d>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f3972b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(x xVar, Continuation<? super E> continuation) {
        super(2, continuation);
        this.f3972b = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        E e10 = new E(this.f3972b, continuation);
        e10.f3971a = obj;
        return e10;
    }

    @Override // p308oi.p
    public final Object invoke(Pair<? extends p398t8.b, ? extends p398t8.d> pair, Continuation<? super Unit> continuation) {
        return ((E) create(pair, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x0237  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Set<Integer> set;
        y0 y0Var;
        Object value;
        Jj.a aVarS;
        y0 y0Var2;
        Object value2;
        Jj.a aVarS2;
        D7.o oVarB;
        y0 y0Var3;
        Object value3;
        Jj.a aVarS3;
        y0 y0Var4;
        Object value4;
        Jj.a aVarS4;
        D7.o oVarB2;
        D7.o oVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Pair pair = (Pair) this.f3971a;
        p398t8.b bVar = (p398t8.b) pair.component1();
        p398t8.d newState = (p398t8.d) pair.component2();
        x xVar = this.f3972b;
        xVar.getClass();
        if (bVar == null) {
            Objects.toString(newState);
            switch (x.a.f4040a[newState.ordinal()]) {
                case 1:
                    if (xVar.l) {
                        xVar.b(p398t8.d.COMPLETE);
                    } else {
                        xVar.j();
                    }
                    xVar.f4027b.onContainerDownloadsSettled();
                    break;
                case 2:
                case 3:
                    xVar.l = false;
                    xVar.j();
                    xVar.g(D7.d.b.f2682a);
                    xVar.f4027b.reloadData();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    final boolean zM = com.apple.android.music.download.controller.a.m();
                    if (zM != xVar.f4032g) {
                        xVar.f4032g = zM;
                        xVar.f4030e.a(null, new p308oi.p() { // from class: F7.t
                            @Override // p308oi.p
                            public final Object invoke(Object obj2, Object obj3) {
                                D7.u.a s10 = (D7.u.a) obj3;
                                kotlin.jvm.internal.l.g((String) obj2, "<unused var>");
                                kotlin.jvm.internal.l.g(s10, "s");
                                return D7.u.a.a(s10, null, null, zM, false, false, false, 59);
                            }
                        });
                    }
                    break;
            }
        } else if (bVar.f76161a) {
            String id2 = bVar.getId();
            kotlin.jvm.internal.l.f(id2, "getId(...)");
            Long lR = Gj.v.r(id2);
            if (lR != null) {
                if (xVar.f4027b.isCurrentCollection(lR.longValue())) {
                    bVar.getId();
                    Objects.toString(newState);
                    xVar.b(newState);
                } else if (xVar.f4027b.isCurrentCollection(bVar.getId())) {
                    bVar.getId();
                    Objects.toString(newState);
                    xVar.b(newState);
                } else {
                    bVar.getId();
                    Objects.toString(newState);
                    String id3 = bVar.getId();
                    BaseCollectionViewModel baseCollectionViewModel = xVar.f4027b;
                    Set<Integer> itemIndexesById = baseCollectionViewModel.getItemIndexesById(id3);
                    set = itemIndexesById;
                    if (set != null || set.isEmpty()) {
                        bVar.getId();
                        Objects.toString(newState);
                    } else {
                        Iterator<T> it = itemIndexesById.iterator();
                        while (it.hasNext()) {
                            MediaEntity itemAtPos = baseCollectionViewModel.getItemAtPos(((Number) it.next()).intValue());
                            if (itemAtPos != null) {
                                bVar.getId();
                                itemAtPos.getTitle();
                                Objects.toString(newState);
                                E7.s.f3251a.getClass();
                                LibraryAttributes libraryAttributes = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes == null) {
                                    boolean zIsAvailable = itemAtPos.isAvailable();
                                    Long persistentId = itemAtPos.getPersistentId();
                                    ItemLibraryAttributes itemLibraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                                    itemLibraryAttributes.setAvailable(zIsAvailable);
                                    libraryAttributes = itemLibraryAttributes;
                                }
                                itemAtPos.setLibraryAttributes(libraryAttributes);
                                kotlin.jvm.internal.l.g(newState, "newState");
                                itemAtPos.getTitle();
                                newState.toString();
                                E7.s.c(itemAtPos, newState, false);
                            }
                        }
                        int i10 = x.a.f4040a[newState.ordinal()];
                        E7.g gVar = xVar.f4028c;
                        K k10 = xVar.f4030e;
                        switch (i10) {
                            case 8:
                                if (!bVar.f76161a) {
                                    MediaEntity itemById = baseCollectionViewModel.getItemById(bVar.getId());
                                    if (itemById != null) {
                                        xVar.f(itemById);
                                    }
                                    String id4 = bVar.getId();
                                    kotlin.jvm.internal.l.f(id4, "getId(...)");
                                    k10.getClass();
                                    do {
                                        y0Var = k10.f3987a;
                                        value = y0Var.getValue();
                                        aVarS = (Jj.a) value;
                                        D7.u.a aVar2 = (D7.u.a) aVarS.get(id4);
                                        if (aVar2 != null) {
                                            D7.u.a aVarA = D7.u.a.a(aVar2, null, Float.valueOf(0.0f), false, false, false, false, 61);
                                            if (!kotlin.jvm.internal.l.c(aVarA, aVar2)) {
                                                aVarS = aVarS.S(id4, aVarA);
                                            }
                                        }
                                    } while (!y0Var.compareAndSet(value, aVarS));
                                }
                                break;
                            case 9:
                                String id5 = bVar.getId();
                                kotlin.jvm.internal.l.f(id5, "getId(...)");
                                InterfaceC1721r0 interfaceC1721r0Remove = xVar.f4038n.remove(id5);
                                if (interfaceC1721r0Remove != null) {
                                    interfaceC1721r0Remove.a(null);
                                }
                                K k11 = xVar.f4030e;
                                k11.getClass();
                                do {
                                    y0Var2 = k11.f3987a;
                                    value2 = y0Var2.getValue();
                                    aVarS2 = (Jj.a) value2;
                                    D7.u.a aVar3 = (D7.u.a) aVarS2.get(id5);
                                    if (aVar3 != null) {
                                        D7.u.a aVarA2 = D7.u.a.a(aVar3, null, null, false, false, false, false, 61);
                                        if (!kotlin.jvm.internal.l.c(aVarA2, aVar3)) {
                                            aVarS2 = aVarS2.S(id5, aVarA2);
                                        }
                                    }
                                } while (!y0Var2.compareAndSet(value2, aVarS2));
                                String id6 = bVar.getId();
                                kotlin.jvm.internal.l.f(id6, "getId(...)");
                                MediaEntity itemById2 = baseCollectionViewModel.getItemById(id6);
                                if (itemById2 != null) {
                                    gVar.getClass();
                                    oVarB = E7.g.b(itemById2);
                                    if (oVarB == null) {
                                        D7.o.f2721a.getClass();
                                        oVarB = D7.o.b.f2728f;
                                    }
                                } else {
                                    D7.o.f2721a.getClass();
                                    oVarB = D7.o.b.f2728f;
                                }
                                D7.o oVar2 = oVarB;
                                k10.getClass();
                                do {
                                    y0Var3 = k10.f3987a;
                                    value3 = y0Var3.getValue();
                                    aVarS3 = (Jj.a) value3;
                                    D7.u.a aVar4 = (D7.u.a) aVarS3.get(id6);
                                    if (aVar4 != null) {
                                        D7.u.a aVarA3 = D7.u.a.a(aVar4, oVar2, null, false, false, false, false, 62);
                                        if (!kotlin.jvm.internal.l.c(aVarA3, aVar4)) {
                                            aVarS3 = aVarS3.S(id6, aVarA3);
                                        }
                                    }
                                } while (!y0Var3.compareAndSet(value3, aVarS3));
                                break;
                            case 10:
                            case 11:
                                String id7 = bVar.getId();
                                kotlin.jvm.internal.l.f(id7, "getId(...)");
                                InterfaceC1721r0 interfaceC1721r0Remove2 = xVar.f4038n.remove(id7);
                                if (interfaceC1721r0Remove2 != null) {
                                    interfaceC1721r0Remove2.a(null);
                                }
                                K k12 = xVar.f4030e;
                                k12.getClass();
                                do {
                                    y0Var4 = k12.f3987a;
                                    value4 = y0Var4.getValue();
                                    aVarS4 = (Jj.a) value4;
                                    D7.u.a aVar5 = (D7.u.a) aVarS4.get(id7);
                                    if (aVar5 != null) {
                                        D7.u.a aVarA4 = D7.u.a.a(aVar5, null, null, false, false, false, false, 61);
                                        if (!kotlin.jvm.internal.l.c(aVarA4, aVar5)) {
                                            aVarS4 = aVarS4.S(id7, aVarA4);
                                        }
                                    }
                                } while (!y0Var4.compareAndSet(value4, aVarS4));
                                String id8 = bVar.getId();
                                kotlin.jvm.internal.l.f(id8, "getId(...)");
                                MediaEntity itemById3 = baseCollectionViewModel.getItemById(id8);
                                if (itemById3 != null) {
                                    gVar.getClass();
                                    oVarB2 = E7.g.b(itemById3);
                                    if (oVarB2 == null) {
                                        D7.o.f2721a.getClass();
                                        oVarB2 = D7.o.b.f2724b;
                                    }
                                } else {
                                    D7.o.f2721a.getClass();
                                    oVarB2 = D7.o.b.f2724b;
                                }
                                D7.o oVar3 = oVarB2;
                                k10.getClass();
                                while (true) {
                                    y0 y0Var5 = k10.f3987a;
                                    Object value5 = y0Var5.getValue();
                                    Jj.a aVarS5 = (Jj.a) value5;
                                    D7.u.a aVar6 = (D7.u.a) aVarS5.get(id8);
                                    if (aVar6 == null) {
                                        oVar = oVar3;
                                    } else {
                                        D7.u.a aVarA5 = D7.u.a.a(aVar6, oVar3, null, false, false, false, false, 62);
                                        oVar = oVar3;
                                        if (!kotlin.jvm.internal.l.c(aVarA5, aVar6)) {
                                            aVarS5 = aVarS5.S(id8, aVarA5);
                                        }
                                    }
                                    if (!y0Var5.compareAndSet(value5, aVarS5)) {
                                        oVar3 = oVar;
                                    }
                                    break;
                                }
                                break;
                        }
                        xVar.e();
                    }
                }
            } else if (xVar.f4027b.isCurrentCollection(bVar.getId())) {
                bVar.getId();
                Objects.toString(newState);
                xVar.b(newState);
            } else {
                bVar.getId();
                Objects.toString(newState);
                String id9 = bVar.getId();
                BaseCollectionViewModel baseCollectionViewModel2 = xVar.f4027b;
                Set<Integer> itemIndexesById2 = baseCollectionViewModel2.getItemIndexesById(id9);
                set = itemIndexesById2;
                if (set != null) {
                    bVar.getId();
                    Objects.toString(newState);
                } else {
                    bVar.getId();
                    Objects.toString(newState);
                }
            }
        } else if (xVar.f4027b.isCurrentCollection(bVar.getId())) {
            bVar.getId();
            Objects.toString(newState);
            xVar.b(newState);
        } else {
            bVar.getId();
            Objects.toString(newState);
            String id10 = bVar.getId();
            BaseCollectionViewModel baseCollectionViewModel3 = xVar.f4027b;
            Set<Integer> itemIndexesById3 = baseCollectionViewModel3.getItemIndexesById(id10);
            set = itemIndexesById3;
            if (set != null) {
                bVar.getId();
                Objects.toString(newState);
            } else {
                bVar.getId();
                Objects.toString(newState);
            }
        }
        return Unit.f62964a;
    }
}
