package Q5;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import U5.z;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", f = "WorkConstraintsTracker.kt", l = {67}, m = "invokeSuspend")
public final class j extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f15689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f15690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f15691d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f15692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z f15693b;

        public a(g gVar, z zVar) {
            this.f15692a = gVar;
            this.f15693b = zVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            z zVar = this.f15693b;
            this.f15692a.c(zVar, (b) obj);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i iVar, z zVar, g gVar, Continuation<? super j> continuation) {
        super(2, continuation);
        this.f15689b = iVar;
        this.f15690c = zVar;
        this.f15691d = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f15689b, this.f15690c, this.f15691d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15688a;
        if (i10 == 0) {
            r.b(obj);
            z spec = this.f15690c;
            i iVar = this.f15689b;
            iVar.getClass();
            l.g(spec, "spec");
            List<R5.f> list = iVar.f15682a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((R5.f) obj2).a(spec)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((R5.f) it.next()).b(spec.f22178j));
            }
            InterfaceC1832g interfaceC1832gO = Q0.o(new i.a((InterfaceC1832g[]) v.M0(arrayList2).toArray(new InterfaceC1832g[0])));
            a aVar2 = new a(this.f15691d, spec);
            this.f15688a = 1;
            if (interfaceC1832gO.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
