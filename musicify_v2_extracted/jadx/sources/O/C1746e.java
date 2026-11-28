package O;

import I.InterfaceC1249l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", l = {1347}, m = "invokeSuspend", v = 1)
public final class C1746e extends p150gi.i implements p308oi.r<InterfaceC1739b, Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1739b f13986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Y f13987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f13989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f13990f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1746e(C1768p<Object> c1768p, InterfaceC1249l<Float> interfaceC1249l, Continuation<? super C1746e> continuation) {
        super(4, continuation);
        this.f13989e = c1768p;
        this.f13990f = interfaceC1249l;
    }

    @Override // p308oi.r
    public final Object invoke(InterfaceC1739b interfaceC1739b, Y<Object> y10, Object obj, Continuation<? super Unit> continuation) {
        C1746e c1746e = new C1746e(this.f13989e, this.f13990f, continuation);
        c1746e.f13986b = interfaceC1739b;
        c1746e.f13987c = y10;
        c1746e.f13988d = obj;
        return c1746e.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13985a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1739b interfaceC1739b = this.f13986b;
            Y y10 = this.f13987c;
            Object obj2 = this.f13988d;
            C1768p<Object> c1768p = this.f13989e;
            float fA = c1768p.f14170k.a();
            this.f13986b = null;
            this.f13987c = null;
            this.f13985a = 1;
            if (C1758k.a(c1768p, fA, interfaceC1739b, y10, obj2, this.f13990f, this) == aVar) {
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
