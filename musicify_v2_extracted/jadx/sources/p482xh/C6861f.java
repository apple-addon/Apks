package p482xh;

import I.C1269v0;
import I.InterfaceC1249l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.n;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.r;

/* JADX INFO: renamed from: xh.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {694}, m = "invokeSuspend")
public final class C6861f extends i implements r<InterfaceC6857b, Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC6857b f84010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Y f84011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f84012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f84014f;

    /* JADX INFO: renamed from: xh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p<Float, Float, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6857b f84015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C f84016b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6857b interfaceC6857b, C c10) {
            super(2);
            this.f84015a = interfaceC6857b;
            this.f84016b = c10;
        }

        @Override // p308oi.p
        public final Unit invoke(Float f10, Float f11) {
            float fFloatValue = f10.floatValue();
            this.f84015a.a(fFloatValue, f11.floatValue());
            this.f84016b.f62966a = fFloatValue;
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6861f(C6870o<Object> c6870o, float f10, Continuation<? super C6861f> continuation) {
        super(4, continuation);
        this.f84013e = c6870o;
        this.f84014f = f10;
    }

    @Override // p308oi.r
    public final Object invoke(InterfaceC6857b interfaceC6857b, Y<Object> y10, Object obj, Continuation<? super Unit> continuation) {
        C6861f c6861f = new C6861f(this.f84013e, this.f84014f, continuation);
        c6861f.f84010b = interfaceC6857b;
        c6861f.f84011c = y10;
        c6861f.f84012d = obj;
        return c6861f.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f84009a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC6857b interfaceC6857b = this.f84010b;
            float fC = this.f84011c.c(this.f84012d);
            if (!Float.isNaN(fC)) {
                C c10 = new C();
                C6870o<Object> c6870o = this.f84013e;
                float fA = Float.isNaN(c6870o.f84075j.a()) ? 0.0f : c6870o.f84075j.a();
                c10.f62966a = fA;
                InterfaceC1249l<Float> interfaceC1249l = c6870o.f84068c;
                a aVar2 = new a(interfaceC6857b, c10);
                this.f84010b = null;
                this.f84011c = null;
                this.f84009a = 1;
                if (C1269v0.a(fA, fC, this.f84014f, interfaceC1249l, aVar2, this) == aVar) {
                    return aVar;
                }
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
