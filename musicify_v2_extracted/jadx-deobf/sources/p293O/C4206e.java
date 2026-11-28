package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.InterfaceC2125l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: O.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", m24904f = "AnchoredDraggable.kt", m24905l = {1347}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4206e extends AbstractC18781i implements InterfaceC21239r<InterfaceC4197b, InterfaceC4190Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14161a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4197b f14162b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ InterfaceC4190Y f14163c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f14164d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4239p<Object> f14165e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC2125l<Float> f14166f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4206e(C4239p<Object> c4239p, InterfaceC2125l<Float> interfaceC2125l, Continuation<? super C4206e> continuation) {
        super(4, continuation);
        this.f14165e = c4239p;
        this.f14166f = interfaceC2125l;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC4197b interfaceC4197b, InterfaceC4190Y<Object> interfaceC4190Y, Object obj, Continuation<? super Unit> continuation) {
        C4206e c4206e = new C4206e(this.f14165e, this.f14166f, continuation);
        c4206e.f14162b = interfaceC4197b;
        c4206e.f14163c = interfaceC4190Y;
        c4206e.f14164d = obj;
        return c4206e.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14161a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4197b interfaceC4197b = this.f14162b;
            InterfaceC4190Y interfaceC4190Y = this.f14163c;
            Object obj2 = this.f14164d;
            C4239p<Object> c4239p = this.f14165e;
            float fMo31756a = c4239p.f14349k.mo31756a();
            this.f14162b = null;
            this.f14163c = null;
            this.f14161a = 1;
            if (C4224k.m6380a(c4239p, fMo31756a, interfaceC4197b, interfaceC4190Y, obj2, this.f14166f, this) == enumC18475a) {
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
