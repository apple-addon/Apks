package p376Rj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p334Pj.InterfaceC4696v;
import p355Qj.C4872k;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m24904f = "ChannelFlow.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
public final class C5490e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f18708a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18709b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4866h<Object> f18710c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC5492g<Object> f18711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5490e(InterfaceC4866h<Object> interfaceC4866h, AbstractC5492g<Object> abstractC5492g, Continuation<? super C5490e> continuation) {
        super(2, continuation);
        this.f18710c = interfaceC4866h;
        this.f18711d = abstractC5492g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5490e c5490e = new C5490e(this.f18710c, this.f18711d, continuation);
        c5490e.f18709b = obj;
        return c5490e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5490e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f18708a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4696v<Object> interfaceC4696vMo7103j = this.f18711d.mo7103j((InterfaceC4052G) this.f18709b);
            this.f18708a = 1;
            Object objM7107a = C4872k.m7107a(this.f18710c, interfaceC4696vMo7103j, true, this);
            if (objM7107a != obj2) {
                objM7107a = Unit.f64582a;
            }
            if (objM7107a == obj2) {
                return obj2;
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
