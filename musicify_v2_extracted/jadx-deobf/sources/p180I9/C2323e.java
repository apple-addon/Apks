package p180I9;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$applyAnthemData$1$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C2323e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2322d f7537a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map<String, MediaEntity> f7538b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2323e(C2322d c2322d, Map<String, ? extends MediaEntity> map, Continuation<? super C2323e> continuation) {
        super(2, continuation);
        this.f7537a = c2322d;
        this.f7538b = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2323e(this.f7537a, this.f7538b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2323e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C2322d.m3656M(this.f7537a, C10083v.m14426M0(this.f7538b.values()));
        return Unit.f64582a;
    }
}
