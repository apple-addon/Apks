package p116F7;

import ai.C8541r;
import bi.AbstractC10069h;
import bi.C10055G;
import bi.C10077p;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p073D7.C0802h;
import p073D7.InterfaceC0809o;
import p073D7.InterfaceC0815u;
import p095E7.C1010g;
import p211Jj.InterfaceC2940a;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$1", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {C13449BR.isActivated}, m24906m = "invokeSuspend")
public final class C1310D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3980a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1324g f3981b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1341x f3982c;

    /* JADX INFO: renamed from: F7.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1341x f3983a;

        public a(C1341x c1341x) {
            this.f3983a = c1341x;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044  */
        /* JADX WARN: Code duplicated, block: B:20:0x005f  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            Object value;
            InterfaceC2940a.a aVarMo4777r;
            InterfaceC0809o interfaceC0809oM1734b;
            boolean z10;
            List list = (List) obj;
            C1341x c1341x = this.f3983a;
            int iM14317n = C10055G.m14317n(C10077p.m14397A(list, 10));
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((C0802h) it.next()).f2695c.f2713a;
                MediaEntity itemById = c1341x.f4040b.getItemById(str);
                if (itemById != null) {
                    c1341x.f4041c.getClass();
                    interfaceC0809oM1734b = C1010g.m1734b(itemById);
                    if (interfaceC0809oM1734b == null) {
                        interfaceC0809oM1734b = InterfaceC0809o.c.f2732b;
                    }
                } else {
                    interfaceC0809oM1734b = InterfaceC0809o.c.f2732b;
                }
                InterfaceC0809o interfaceC0809o = interfaceC0809oM1734b;
                if (c1341x.f4040b.hasNetworkConnection()) {
                    z10 = false;
                } else {
                    InterfaceC0809o.f2723a.getClass();
                    if (C19981l.m26521c(interfaceC0809o, InterfaceC0809o.b.f2730f)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                boolean zM15436g = C10746b.c.m15436g(itemById);
                boolean zIsAvailable = itemById != null ? itemById.isAvailable() : true;
                C1317K c1317k = c1341x.f4043e;
                c1317k.getClass();
                InterfaceC0815u.a aVar = (InterfaceC0815u.a) ((InterfaceC2940a) c1317k.f4000a.getValue()).get(str);
                Pair pair = new Pair(str, aVar != null ? InterfaceC0815u.a.m1461a(aVar, interfaceC0809o, null, false, zM15436g, zIsAvailable, z10, 6) : new InterfaceC0815u.a(interfaceC0809o, null, c1341x.f4045g, zM15436g, zIsAvailable, z10));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            C1317K c1317k2 = this.f3983a.f4043e;
            c1317k2.getClass();
            C4901y0 c4901y0 = c1317k2.f4000a;
            do {
                value = c4901y0.getValue();
                aVarMo4777r = ((InterfaceC2940a) value).mo4777r();
                ((AbstractC10069h) aVarMo4777r).mo1601b().retainAll(linkedHashMap.keySet());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    InterfaceC0815u.a aVar2 = (InterfaceC0815u.a) entry.getValue();
                    if (!C19981l.m26521c(aVarMo4777r.get(str2), aVar2)) {
                        aVarMo4777r.put(str2, aVar2);
                    }
                }
            } while (!c4901y0.compareAndSet(value, aVarMo4777r.build()));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1310D(C1324g c1324g, C1341x c1341x, Continuation continuation) {
        super(2, continuation);
        this.f3981b = c1324g;
        this.f3982c = c1341x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1310D(this.f3981b, this.f3982c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1310D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3980a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4864g trackDisplayItems = ((BaseCollectionViewModel) this.f3981b.f4012b).getTrackDisplayItems();
            a aVar = new a(this.f3982c);
            this.f3980a = 1;
            if (trackDisplayItems.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
