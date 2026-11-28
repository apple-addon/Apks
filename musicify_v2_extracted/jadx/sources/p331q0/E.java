package p331q0;

import Nj.C1699g;
import Nj.G;
import Q.d;
import Q.g;
import Q.h;
import Q.j;
import Q.k;
import Q.m;
import Qj.InterfaceC1833h;
import Qj.o0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", f = "FloatingActionButton.kt", l = {BR.maskCornerRadiusBottom}, m = "invokeSuspend", v = 1)
public final class E extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f68942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f68943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f68944d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f68945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G f68946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X f68947c;

        public a(ArrayList arrayList, G g10, X x10) {
            this.f68945a = arrayList;
            this.f68946b = g10;
            this.f68947c = x10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            j jVar = (j) obj;
            boolean z10 = jVar instanceof g;
            ArrayList arrayList = this.f68945a;
            if (z10) {
                arrayList.add(jVar);
            } else if (jVar instanceof h) {
                arrayList.remove(((h) jVar).f15569a);
            } else if (jVar instanceof d) {
                arrayList.add(jVar);
            } else if (jVar instanceof Q.e) {
                arrayList.remove(((Q.e) jVar).f15563a);
            } else if (jVar instanceof m.b) {
                arrayList.add(jVar);
            } else if (jVar instanceof m.c) {
                arrayList.remove(((m.c) jVar).f15578a);
            } else if (jVar instanceof m.a) {
                arrayList.remove(((m.a) jVar).f15576a);
            }
            C1699g.c(this.f68946b, null, null, new D(this.f68947c, (j) v.m0(arrayList), null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(k kVar, X x10, Continuation continuation) {
        super(2, continuation);
        this.f68943c = kVar;
        this.f68944d = x10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        E e10 = new E(this.f68943c, this.f68944d, continuation);
        e10.f68942b = obj;
        return e10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((E) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f68941a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f68942b;
            ArrayList arrayList = new ArrayList();
            o0 o0VarC = this.f68943c.c();
            a aVar2 = new a(arrayList, g10, this.f68944d);
            this.f68941a = 1;
            o0VarC.getClass();
            if (o0.l(o0VarC, aVar2, this) == aVar) {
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
