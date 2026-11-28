package p883tb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p152H1.C1878n;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: tb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.AMOperation$executeAndBlock$1", m24904f = "AMOperation.kt", m24905l = {C13449BR.hasNext}, m24906m = "invokeSuspend")
public final class C23311d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C23313f<? extends Response>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f77953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC23310c f77954b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23311d(AbstractC23310c abstractC23310c, Continuation<? super C23311d> continuation) {
        super(2, continuation);
        this.f77954b = abstractC23310c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23311d(this.f77954b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C23313f<? extends Response>> continuation) {
        return ((C23311d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f77953a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f77953a = 1;
            AbstractC23310c abstractC23310c = this.f77954b;
            abstractC23310c.getClass();
            obj = AbstractC23310c.m29616a(abstractC23310c, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C23313f c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return c23313f;
    }
}
