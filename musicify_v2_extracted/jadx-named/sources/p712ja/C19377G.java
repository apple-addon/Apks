package p712ja;

import ai.C8541r;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadStorageLocationBlocking$1", m24904f = "DownloadPreferencesManager.kt", m24905l = {C13449BR.repeatActionAllowed}, m24906m = "invokeSuspend")
public final class C19377G extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC12368g f62041b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19377G(EnumC12368g enumC12368g, Continuation<? super C19377G> continuation) {
        super(2, continuation);
        this.f62041b = enumC12368g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19377G(this.f62041b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19377G) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62040a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19383J c19383j = C19383J.f62054a;
            this.f62040a = 1;
            c19383j.getClass();
            if (C19383J.m25694j(this.f62041b, this) == enumC18475a) {
                return enumC18475a;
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
