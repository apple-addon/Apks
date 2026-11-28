package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$readState$2", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.isDownloading, C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend")
public final class C3085B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC3130k0<Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3133m<Object> f10010b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3085B(C3133m c3133m, Continuation continuation) {
        super(2, continuation);
        this.f10010b = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3085B(this.f10010b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC3130k0<Object>> continuation) {
        return ((C3085B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r6 == r0) goto L20;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10009a;
        C3133m<Object> c3133m = this.f10010b;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return (AbstractC3130k0) obj;
            }
            C8541r.m11034b(obj);
            if (c3133m.f10166h.m4900a() instanceof C3105W) {
                return c3133m.f10166h.m4900a();
            }
            this.f10009a = 1;
            if (c3133m.m4927h(this) != enumC18475a) {
            }
            return enumC18475a;
            this.f10009a = 2;
            obj = C3133m.m4924e(c3133m, false, this);
        } catch (Throwable th2) {
            return new C3110a0(-1, th2);
        }
    }
}
