package mc;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: renamed from: mc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseListWidgetRepository$setDataSource$2", m24904f = "BaseListWidgetRepository.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C20636k extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f67041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC20638m f67042b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<MediaEntity> f67043c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20636k(AbstractC20638m abstractC20638m, List<? extends MediaEntity> list, Continuation<? super C20636k> continuation) {
        super(2, continuation);
        this.f67042b = abstractC20638m;
        this.f67043c = list;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20636k c20636k = new C20636k(this.f67042b, this.f67043c, continuation);
        c20636k.f67041a = obj;
        return c20636k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C20636k) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        ((C4306a) this.f67041a).m6537h(this.f67042b.mo27199a(), C25000a2.m31162e(this.f67043c));
        return Unit.f64582a;
    }
}
