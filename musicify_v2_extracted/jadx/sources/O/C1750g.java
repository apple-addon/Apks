package O;

import I.InterfaceC1249l;
import I.InterfaceC1274y;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", l = {1394, 1412, 1436}, m = "invokeSuspend", v = 1)
public final class C1750g extends p150gi.i implements p308oi.r<InterfaceC1739b, Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1739b f13997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Y f13998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f14000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f14001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f14002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1274y<Float> f14003h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1750g(C1768p c1768p, InterfaceC1249l interfaceC1249l, kotlin.jvm.internal.C c10, InterfaceC1274y interfaceC1274y, Continuation continuation) {
        super(4, continuation);
        this.f14000e = c1768p;
        this.f14001f = interfaceC1249l;
        this.f14002g = c10;
        this.f14003h = interfaceC1274y;
    }

    @Override // p308oi.r
    public final Object invoke(InterfaceC1739b interfaceC1739b, Y<Object> y10, Object obj, Continuation<? super Unit> continuation) {
        kotlin.jvm.internal.C c10 = this.f14002g;
        InterfaceC1274y<Float> interfaceC1274y = this.f14003h;
        C1750g c1750g = new C1750g(this.f14000e, this.f14001f, c10, interfaceC1274y, continuation);
        c1750g.f13997b = interfaceC1739b;
        c1750g.f13998c = y10;
        c1750g.f13999d = obj;
        return c1750g.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13996a;
        kotlin.jvm.internal.C c10 = this.f14002g;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1739b interfaceC1739b = this.f13997b;
            Y y10 = this.f13998c;
            Object obj2 = this.f13999d;
            float fC = y10.c(obj2);
            if (!Float.isNaN(fC)) {
                kotlin.jvm.internal.C c11 = new kotlin.jvm.internal.C();
                C1768p<Object> c1768p = this.f14000e;
                float fA = Float.isNaN(c1768p.f14169j.a()) ? 0.0f : c1768p.f14169j.a();
                c11.f62966a = fA;
                if (fA != fC) {
                    this.f13997b = null;
                    this.f13998c = null;
                    this.f13996a = 1;
                    if (C1758k.a(this.f14000e, 0.0f, interfaceC1739b, y10, obj2, this.f14001f, this) == aVar) {
                        return aVar;
                    }
                    c10.f62966a = 0.0f;
                }
            }
        } else if (i10 == 1) {
            p020ai.r.b(obj);
            c10.f62966a = 0.0f;
        } else if (i10 == 2) {
            p020ai.r.b(obj);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            c10.f62966a = 0.0f;
        }
        return Unit.f62964a;
    }
}
