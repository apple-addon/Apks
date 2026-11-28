package p731k8;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: k8.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertDetailsScreenKt$ConcertDetailsScreen$2$1$1$1$4$3$1", m24904f = "ConcertDetailsScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19734O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f63724a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3932d f63725b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19734O(MediaEntity mediaEntity, C3932d c3932d, Continuation<? super C19734O> continuation) {
        super(2, continuation);
        this.f63724a = mediaEntity;
        this.f63725b = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19734O(this.f63724a, this.f63725b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19734O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c(this.f63724a.getId(), 0, "PosterItem", 0, null, null, null, null, false, null, this.f63725b, null, null, 7160);
        return Unit.f64582a;
    }
}
