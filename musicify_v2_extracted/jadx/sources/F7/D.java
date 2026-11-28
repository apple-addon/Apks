package F7;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.y0;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.AbstractC3144h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$1", f = "CollectionLibraryStateMachine.kt", l = {BR.isActivated}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1128g f3968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f3969c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f3970a;

        public a(x xVar) {
            this.f3970a = xVar;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044  */
        /* JADX WARN: Code duplicated, block: B:20:0x005f  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            Object value;
            Jj.a.InterfaceC0080a interfaceC0080aR;
            D7.o oVarB;
            boolean z10;
            List list = (List) obj;
            x xVar = this.f3970a;
            int iN = p042bi.G.n(p042bi.p.A(list, 10));
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((D7.h) it.next()).f2693c.f2711a;
                MediaEntity itemById = xVar.f4027b.getItemById(str);
                if (itemById != null) {
                    xVar.f4028c.getClass();
                    oVarB = E7.g.b(itemById);
                    if (oVarB == null) {
                        oVarB = D7.o.c.f2730b;
                    }
                } else {
                    oVarB = D7.o.c.f2730b;
                }
                D7.o oVar = oVarB;
                if (xVar.f4027b.hasNetworkConnection()) {
                    z10 = false;
                } else {
                    D7.o.f2721a.getClass();
                    if (kotlin.jvm.internal.l.c(oVar, D7.o.b.f2728f)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(itemById);
                boolean zIsAvailable = itemById != null ? itemById.isAvailable() : true;
                K k10 = xVar.f4030e;
                k10.getClass();
                D7.u.a aVar = (D7.u.a) ((Jj.a) k10.f3987a.getValue()).get(str);
                Pair pair = new Pair(str, aVar != null ? D7.u.a.a(aVar, oVar, null, false, zG, zIsAvailable, z10, 6) : new D7.u.a(oVar, null, xVar.f4032g, zG, zIsAvailable, z10));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            K k11 = this.f3970a.f4030e;
            k11.getClass();
            y0 y0Var = k11.f3987a;
            do {
                value = y0Var.getValue();
                interfaceC0080aR = ((Jj.a) value).r();
                ((AbstractC3144h) interfaceC0080aR).b().retainAll(linkedHashMap.keySet());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    D7.u.a aVar2 = (D7.u.a) entry.getValue();
                    if (!kotlin.jvm.internal.l.c(interfaceC0080aR.get(str2), aVar2)) {
                        interfaceC0080aR.put(str2, aVar2);
                    }
                }
            } while (!y0Var.compareAndSet(value, interfaceC0080aR.build()));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C1128g c1128g, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f3968b = c1128g;
        this.f3969c = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D(this.f3968b, this.f3969c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3967a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1832g trackDisplayItems = ((BaseCollectionViewModel) this.f3968b.f3999b).getTrackDisplayItems();
            a aVar2 = new a(this.f3969c);
            this.f3967a = 1;
            if (trackDisplayItems.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
