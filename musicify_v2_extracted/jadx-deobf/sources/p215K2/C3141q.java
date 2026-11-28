package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.stationSubTitle}, m24906m = "invokeSuspend")
public final class C3141q extends AbstractC18781i implements InterfaceC21233l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10200a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3084A f10201b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3141q(C3084A c3084a, Continuation continuation) {
        super(1, continuation);
        this.f10201b = c3084a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C3141q(this.f10201b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<Object> continuation) {
        return ((C3141q) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10200a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f10200a = 1;
        Object objInvoke = this.f10201b.invoke(this);
        return objInvoke == enumC18475a ? enumC18475a : objInvoke;
    }
}
