package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.navTabsHeight, C13449BR.negativeOptionDrawable}, m24906m = "invokeSuspend")
public final class C3149w extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Pair<? extends AbstractC3130k0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a */
    public Throwable f10229a;

    /* JADX INFO: renamed from: b */
    public int f10230b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object> f10231c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3149w(C3133m<Object> c3133m, Continuation<? super C3149w> continuation) {
        super(1, continuation);
        this.f10231c = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C3149w(this.f10231c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Pair<? extends AbstractC3130k0<Object>, ? extends Boolean>> continuation) {
        return ((C3149w) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        AbstractC3130k0 c3110a0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10230b;
        C3133m<Object> c3133m = this.f10231c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f10230b = 1;
                obj = C3133m.m4925f(c3133m, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.f10229a;
                    C8541r.m11034b(obj);
                    c3110a0 = new C3110a0(((Number) obj).intValue(), th2);
                    return new Pair(c3110a0, Boolean.TRUE);
                }
                C8541r.m11034b(obj);
            }
            c3110a0 = (AbstractC3130k0) obj;
        } catch (Throwable th3) {
            InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
            this.f10229a = th3;
            this.f10230b = 2;
            Integer version = interfaceC3107YM4926g.getVersion();
            if (version != enumC18475a) {
                obj = version;
                th2 = th3;
            }
            return enumC18475a;
        }
        return new Pair(c3110a0, Boolean.TRUE);
    }
}
