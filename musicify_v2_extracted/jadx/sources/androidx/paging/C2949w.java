package androidx.paging;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.paging.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.LegacyPagingSource$load$2", f = "LegacyPagingSource.jvm.kt", l = {110}, m = "invokeSuspend")
public final class C2949w extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super b0.b.C0388b<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2947u<Object, Object> f32871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2935h.e<Object> f32872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0.a<Object> f32873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2949w(C2947u<Object, Object> c2947u, AbstractC2935h.e<Object> eVar, b0.a<Object> aVar, Continuation<? super C2949w> continuation) {
        super(2, continuation);
        this.f32871b = c2947u;
        this.f32872c = eVar;
        this.f32873d = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2949w(this.f32871b, this.f32872c, this.f32873d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super b0.b.C0388b<Object, Object>> continuation) {
        return ((C2949w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32870a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2935h<Object, Object> abstractC2935h = this.f32871b.f32864c;
            this.f32870a = 1;
            obj = abstractC2935h.e(this.f32872c, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        AbstractC2935h.a aVar2 = (AbstractC2935h.a) obj;
        List<Value> list = aVar2.f32748a;
        boolean zIsEmpty = list.isEmpty();
        b0.a<Object> aVar3 = this.f32873d;
        return new b0.b.C0388b(list, (zIsEmpty && (aVar3 instanceof b0.a.b)) ? null : aVar2.f32749b, (aVar2.f32748a.isEmpty() && (aVar3 instanceof b0.a.C0387a)) ? null : aVar2.f32750c, aVar2.f32751d, aVar2.f32752e);
    }
}
