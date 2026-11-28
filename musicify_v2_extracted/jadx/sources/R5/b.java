package R5;

import Pj.t;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", l = {63}, m = "invokeSuspend")
public final class b extends p150gi.i implements p<t<? super Q5.b>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c<Object> f16933c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Q5.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<Object> f16934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t<Q5.b> f16935b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(c<Object> cVar, t<? super Q5.b> tVar) {
            this.f16934a = cVar;
            this.f16935b = tVar;
        }

        @Override // Q5.a
        public final void a(Object obj) {
            c<Object> cVar = this.f16934a;
            this.f16935b.j().e(cVar.d(obj) ? new Q5.b.C0167b(cVar.c()) : Q5.b.a.f15658a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c<Object> cVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f16933c = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.f16933c, continuation);
        bVar.f16932b = obj;
        return bVar;
    }

    @Override // p308oi.p
    public final Object invoke(t<? super Q5.b> tVar, Continuation<? super Unit> continuation) {
        return ((b) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.Object] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16931a;
        if (i10 == 0) {
            r.b(obj);
            t tVar = (t) this.f16932b;
            c<Object> cVar = this.f16933c;
            a aVar2 = new a(cVar, tVar);
            S5.i<Object> iVar = cVar.f16936a;
            iVar.getClass();
            synchronized (iVar.f19130c) {
                try {
                    if (iVar.f19131d.add(aVar2)) {
                        if (iVar.f19131d.size() == 1) {
                            iVar.f19132e = iVar.a();
                            M5.r rVarA = M5.r.a();
                            int i11 = S5.j.f19133a;
                            Objects.toString(iVar.f19132e);
                            rVarA.getClass();
                            iVar.c();
                        }
                        aVar2.a(iVar.f19132e);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            R5.a aVar3 = new R5.a(this.f16933c, 0, aVar2);
            this.f16931a = 1;
            if (Pj.r.a(tVar, aVar3, this) == aVar) {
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
