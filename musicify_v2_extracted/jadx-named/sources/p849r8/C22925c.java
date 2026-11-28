package p849r8;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4068O;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: r8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$probeKeyAttestation$outcome$1", m24904f = "FpdiHealthProbe.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow}, m24906m = "invokeSuspend")
public final class C22925c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f76575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4068O f76576b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22925c(C4068O c4068o, Continuation continuation) {
        super(2, continuation);
        this.f76576b = c4068o;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C22925c(this.f76576b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C22925c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f76575a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f76575a = 1;
        Object objM6278O = this.f76576b.m6278O(this);
        return objM6278O == enumC18475a ? enumC18475a : objM6278O;
    }
}
