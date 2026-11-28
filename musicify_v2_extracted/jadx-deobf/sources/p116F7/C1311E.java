package p116F7;

import ai.C8541r;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0798d;
import p073D7.InterfaceC0809o;
import p073D7.InterfaceC0815u;
import p095E7.C1010g;
import p095E7.C1022s;
import p149Gj.C1731v;
import p211Jj.InterfaceC2940a;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p803oi.InterfaceC21237p;
import p881t8.C23301b;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: F7.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$2", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C1311E extends AbstractC18781i implements InterfaceC21237p<Pair<? extends C23301b, ? extends EnumC23303d>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f3984a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1341x f3985b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1311E(C1341x c1341x, Continuation<? super C1311E> continuation) {
        super(2, continuation);
        this.f3985b = c1341x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1311E c1311e = new C1311E(this.f3985b, continuation);
        c1311e.f3984a = obj;
        return c1311e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Pair<? extends C23301b, ? extends EnumC23303d> pair, Continuation<? super Unit> continuation) {
        return ((C1311E) create(pair, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x0237  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Set<Integer> set;
        C4901y0 c4901y0;
        Object value;
        InterfaceC2940a interfaceC2940aMo4776S;
        C4901y0 c4901y1;
        Object value2;
        InterfaceC2940a interfaceC2940aMo4776S2;
        InterfaceC0809o interfaceC0809oM1734b;
        C4901y0 c4901y2;
        Object value3;
        InterfaceC2940a interfaceC2940aMo4776S3;
        C4901y0 c4901y3;
        Object value4;
        InterfaceC2940a interfaceC2940aMo4776S4;
        InterfaceC0809o interfaceC0809oM1734b2;
        InterfaceC0809o interfaceC0809o;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Pair pair = (Pair) this.f3984a;
        C23301b c23301b = (C23301b) pair.component1();
        EnumC23303d newState = (EnumC23303d) pair.component2();
        C1341x c1341x = this.f3985b;
        c1341x.getClass();
        if (c23301b == null) {
            Objects.toString(newState);
            switch (C1341x.a.f4054a[newState.ordinal()]) {
                case 1:
                    if (c1341x.f4050l) {
                        c1341x.m2255b(EnumC23303d.COMPLETE);
                    } else {
                        c1341x.m2263j();
                    }
                    c1341x.f4040b.onContainerDownloadsSettled();
                    break;
                case 2:
                case 3:
                    c1341x.f4050l = false;
                    c1341x.m2263j();
                    c1341x.m2260g(InterfaceC0798d.b.f2684a);
                    c1341x.f4040b.reloadData();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    final boolean zM16317m = C12357a.m16317m();
                    if (zM16317m != c1341x.f4045g) {
                        c1341x.f4045g = zM16317m;
                        c1341x.f4043e.m2253a(null, new InterfaceC21237p() { // from class: F7.t
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj2, Object obj3) {
                                InterfaceC0815u.a s10 = (InterfaceC0815u.a) obj3;
                                C19981l.m26525g((String) obj2, "<unused var>");
                                C19981l.m26525g(s10, "s");
                                return InterfaceC0815u.a.m1461a(s10, null, null, zM16317m, false, false, false, 59);
                            }
                        });
                    }
                    break;
            }
        } else if (c23301b.f77906a) {
            String id2 = c23301b.getId();
            C19981l.m26524f(id2, "getId(...)");
            Long lM2968r = C1731v.m2968r(id2);
            if (lM2968r != null) {
                if (c1341x.f4040b.isCurrentCollection(lM2968r.longValue())) {
                    c23301b.getId();
                    Objects.toString(newState);
                    c1341x.m2255b(newState);
                } else if (c1341x.f4040b.isCurrentCollection(c23301b.getId())) {
                    c23301b.getId();
                    Objects.toString(newState);
                    c1341x.m2255b(newState);
                } else {
                    c23301b.getId();
                    Objects.toString(newState);
                    String id3 = c23301b.getId();
                    BaseCollectionViewModel baseCollectionViewModel = c1341x.f4040b;
                    Set<Integer> itemIndexesById = baseCollectionViewModel.getItemIndexesById(id3);
                    set = itemIndexesById;
                    if (set != null || set.isEmpty()) {
                        c23301b.getId();
                        Objects.toString(newState);
                    } else {
                        Iterator<T> it = itemIndexesById.iterator();
                        while (it.hasNext()) {
                            MediaEntity itemAtPos = baseCollectionViewModel.getItemAtPos(((Number) it.next()).intValue());
                            if (itemAtPos != null) {
                                c23301b.getId();
                                itemAtPos.getTitle();
                                Objects.toString(newState);
                                C1022s.f3256a.getClass();
                                LibraryAttributes libraryAttributes = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes == null) {
                                    boolean zIsAvailable = itemAtPos.isAvailable();
                                    Long persistentId = itemAtPos.getPersistentId();
                                    ItemLibraryAttributes itemLibraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                                    itemLibraryAttributes.setAvailable(zIsAvailable);
                                    libraryAttributes = itemLibraryAttributes;
                                }
                                itemAtPos.setLibraryAttributes(libraryAttributes);
                                C19981l.m26525g(newState, "newState");
                                itemAtPos.getTitle();
                                newState.toString();
                                C1022s.m1739c(itemAtPos, newState, false);
                            }
                        }
                        int i10 = C1341x.a.f4054a[newState.ordinal()];
                        C1010g c1010g = c1341x.f4041c;
                        C1317K c1317k = c1341x.f4043e;
                        switch (i10) {
                            case 8:
                                if (!c23301b.f77906a) {
                                    MediaEntity itemById = baseCollectionViewModel.getItemById(c23301b.getId());
                                    if (itemById != null) {
                                        c1341x.m2259f(itemById);
                                    }
                                    String id4 = c23301b.getId();
                                    C19981l.m26524f(id4, "getId(...)");
                                    c1317k.getClass();
                                    do {
                                        c4901y0 = c1317k.f4000a;
                                        value = c4901y0.getValue();
                                        interfaceC2940aMo4776S = (InterfaceC2940a) value;
                                        InterfaceC0815u.a aVar = (InterfaceC0815u.a) interfaceC2940aMo4776S.get(id4);
                                        if (aVar != null) {
                                            InterfaceC0815u.a aVarM1461a = InterfaceC0815u.a.m1461a(aVar, null, Float.valueOf(0.0f), false, false, false, false, 61);
                                            if (!C19981l.m26521c(aVarM1461a, aVar)) {
                                                interfaceC2940aMo4776S = interfaceC2940aMo4776S.mo4776S(id4, aVarM1461a);
                                            }
                                        }
                                    } while (!c4901y0.compareAndSet(value, interfaceC2940aMo4776S));
                                }
                                break;
                            case 9:
                                String id5 = c23301b.getId();
                                C19981l.m26524f(id5, "getId(...)");
                                InterfaceC4124r0 interfaceC4124r0Remove = c1341x.f4052n.remove(id5);
                                if (interfaceC4124r0Remove != null) {
                                    interfaceC4124r0Remove.mo6132a(null);
                                }
                                C1317K c1317k2 = c1341x.f4043e;
                                c1317k2.getClass();
                                do {
                                    c4901y1 = c1317k2.f4000a;
                                    value2 = c4901y1.getValue();
                                    interfaceC2940aMo4776S2 = (InterfaceC2940a) value2;
                                    InterfaceC0815u.a aVar2 = (InterfaceC0815u.a) interfaceC2940aMo4776S2.get(id5);
                                    if (aVar2 != null) {
                                        InterfaceC0815u.a aVarM1461a2 = InterfaceC0815u.a.m1461a(aVar2, null, null, false, false, false, false, 61);
                                        if (!C19981l.m26521c(aVarM1461a2, aVar2)) {
                                            interfaceC2940aMo4776S2 = interfaceC2940aMo4776S2.mo4776S(id5, aVarM1461a2);
                                        }
                                    }
                                } while (!c4901y1.compareAndSet(value2, interfaceC2940aMo4776S2));
                                String id6 = c23301b.getId();
                                C19981l.m26524f(id6, "getId(...)");
                                MediaEntity itemById2 = baseCollectionViewModel.getItemById(id6);
                                if (itemById2 != null) {
                                    c1010g.getClass();
                                    interfaceC0809oM1734b = C1010g.m1734b(itemById2);
                                    if (interfaceC0809oM1734b == null) {
                                        InterfaceC0809o.f2723a.getClass();
                                        interfaceC0809oM1734b = InterfaceC0809o.b.f2730f;
                                    }
                                } else {
                                    InterfaceC0809o.f2723a.getClass();
                                    interfaceC0809oM1734b = InterfaceC0809o.b.f2730f;
                                }
                                InterfaceC0809o interfaceC0809o2 = interfaceC0809oM1734b;
                                c1317k.getClass();
                                do {
                                    c4901y2 = c1317k.f4000a;
                                    value3 = c4901y2.getValue();
                                    interfaceC2940aMo4776S3 = (InterfaceC2940a) value3;
                                    InterfaceC0815u.a aVar3 = (InterfaceC0815u.a) interfaceC2940aMo4776S3.get(id6);
                                    if (aVar3 != null) {
                                        InterfaceC0815u.a aVarM1461a3 = InterfaceC0815u.a.m1461a(aVar3, interfaceC0809o2, null, false, false, false, false, 62);
                                        if (!C19981l.m26521c(aVarM1461a3, aVar3)) {
                                            interfaceC2940aMo4776S3 = interfaceC2940aMo4776S3.mo4776S(id6, aVarM1461a3);
                                        }
                                    }
                                } while (!c4901y2.compareAndSet(value3, interfaceC2940aMo4776S3));
                                break;
                            case 10:
                            case 11:
                                String id7 = c23301b.getId();
                                C19981l.m26524f(id7, "getId(...)");
                                InterfaceC4124r0 interfaceC4124r0Remove2 = c1341x.f4052n.remove(id7);
                                if (interfaceC4124r0Remove2 != null) {
                                    interfaceC4124r0Remove2.mo6132a(null);
                                }
                                C1317K c1317k3 = c1341x.f4043e;
                                c1317k3.getClass();
                                do {
                                    c4901y3 = c1317k3.f4000a;
                                    value4 = c4901y3.getValue();
                                    interfaceC2940aMo4776S4 = (InterfaceC2940a) value4;
                                    InterfaceC0815u.a aVar4 = (InterfaceC0815u.a) interfaceC2940aMo4776S4.get(id7);
                                    if (aVar4 != null) {
                                        InterfaceC0815u.a aVarM1461a4 = InterfaceC0815u.a.m1461a(aVar4, null, null, false, false, false, false, 61);
                                        if (!C19981l.m26521c(aVarM1461a4, aVar4)) {
                                            interfaceC2940aMo4776S4 = interfaceC2940aMo4776S4.mo4776S(id7, aVarM1461a4);
                                        }
                                    }
                                } while (!c4901y3.compareAndSet(value4, interfaceC2940aMo4776S4));
                                String id8 = c23301b.getId();
                                C19981l.m26524f(id8, "getId(...)");
                                MediaEntity itemById3 = baseCollectionViewModel.getItemById(id8);
                                if (itemById3 != null) {
                                    c1010g.getClass();
                                    interfaceC0809oM1734b2 = C1010g.m1734b(itemById3);
                                    if (interfaceC0809oM1734b2 == null) {
                                        InterfaceC0809o.f2723a.getClass();
                                        interfaceC0809oM1734b2 = InterfaceC0809o.b.f2726b;
                                    }
                                } else {
                                    InterfaceC0809o.f2723a.getClass();
                                    interfaceC0809oM1734b2 = InterfaceC0809o.b.f2726b;
                                }
                                InterfaceC0809o interfaceC0809o3 = interfaceC0809oM1734b2;
                                c1317k.getClass();
                                while (true) {
                                    C4901y0 c4901y4 = c1317k.f4000a;
                                    Object value5 = c4901y4.getValue();
                                    InterfaceC2940a interfaceC2940aMo4776S5 = (InterfaceC2940a) value5;
                                    InterfaceC0815u.a aVar5 = (InterfaceC0815u.a) interfaceC2940aMo4776S5.get(id8);
                                    if (aVar5 == null) {
                                        interfaceC0809o = interfaceC0809o3;
                                    } else {
                                        InterfaceC0815u.a aVarM1461a5 = InterfaceC0815u.a.m1461a(aVar5, interfaceC0809o3, null, false, false, false, false, 62);
                                        interfaceC0809o = interfaceC0809o3;
                                        if (!C19981l.m26521c(aVarM1461a5, aVar5)) {
                                            interfaceC2940aMo4776S5 = interfaceC2940aMo4776S5.mo4776S(id8, aVarM1461a5);
                                        }
                                    }
                                    if (!c4901y4.compareAndSet(value5, interfaceC2940aMo4776S5)) {
                                        interfaceC0809o3 = interfaceC0809o;
                                    }
                                    break;
                                }
                                break;
                        }
                        c1341x.m2258e();
                    }
                }
            } else if (c1341x.f4040b.isCurrentCollection(c23301b.getId())) {
                c23301b.getId();
                Objects.toString(newState);
                c1341x.m2255b(newState);
            } else {
                c23301b.getId();
                Objects.toString(newState);
                String id9 = c23301b.getId();
                BaseCollectionViewModel baseCollectionViewModel2 = c1341x.f4040b;
                Set<Integer> itemIndexesById2 = baseCollectionViewModel2.getItemIndexesById(id9);
                set = itemIndexesById2;
                if (set != null) {
                    c23301b.getId();
                    Objects.toString(newState);
                } else {
                    c23301b.getId();
                    Objects.toString(newState);
                }
            }
        } else if (c1341x.f4040b.isCurrentCollection(c23301b.getId())) {
            c23301b.getId();
            Objects.toString(newState);
            c1341x.m2255b(newState);
        } else {
            c23301b.getId();
            Objects.toString(newState);
            String id10 = c23301b.getId();
            BaseCollectionViewModel baseCollectionViewModel3 = c1341x.f4040b;
            Set<Integer> itemIndexesById3 = baseCollectionViewModel3.getItemIndexesById(id10);
            set = itemIndexesById3;
            if (set != null) {
                c23301b.getId();
                Objects.toString(newState);
            } else {
                c23301b.getId();
                Objects.toString(newState);
            }
        }
        return Unit.f64582a;
    }
}
