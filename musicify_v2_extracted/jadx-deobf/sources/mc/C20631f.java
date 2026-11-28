package mc;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: renamed from: mc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$2", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C20631f extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f67015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f67016b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f67017c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC20633h f67018d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20631f(String str, MediaEntity mediaEntity, AbstractC20633h abstractC20633h, Continuation<? super C20631f> continuation) {
        super(2, continuation);
        this.f67016b = str;
        this.f67017c = mediaEntity;
        this.f67018d = abstractC20633h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20631f c20631f = new C20631f(this.f67016b, this.f67017c, this.f67018d, continuation);
        c20631f.f67015a = obj;
        return c20631f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C20631f) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f67015a;
        AbstractC20633h abstractC20633h = this.f67018d;
        String str = this.f67016b;
        if (str != null) {
            c4306a.m6537h(abstractC20633h.mo27193d(), str);
        }
        MediaEntity mediaEntity = this.f67017c;
        if (mediaEntity != null) {
            c4306a.m6537h(abstractC20633h.mo27192c(), C25000a2.m31161d(mediaEntity));
        }
        return Unit.f64582a;
    }
}
