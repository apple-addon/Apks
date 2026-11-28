package p707j5;

import ai.C8541r;
import androidx.room.AbstractC9504w;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m24904f = "DBUtil.android.kt", m24905l = {109}, m24906m = "invokeSuspend")
public final class C19303b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9504w f61743b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f61744c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f61745d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l f61746e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19303b(AbstractC9504w abstractC9504w, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) {
        super(2, continuation);
        this.f61743b = abstractC9504w;
        this.f61744c = z10;
        this.f61745d = z11;
        this.f61746e = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19303b(this.f61743b, continuation, this.f61746e, this.f61744c, this.f61745d);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C19303b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61742a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        boolean z10 = this.f61745d;
        boolean z11 = this.f61744c;
        AbstractC9504w abstractC9504w = this.f61743b;
        C19305d c19305d = new C19305d(abstractC9504w, null, this.f61746e, z10, z11);
        this.f61742a = 1;
        Object objUseConnection$room_runtime_release = abstractC9504w.useConnection$room_runtime_release(z11, c19305d, this);
        return objUseConnection$room_runtime_release == enumC18475a ? enumC18475a : objUseConnection$room_runtime_release;
    }
}
