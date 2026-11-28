package p507Y9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import pa.C21550e;

/* JADX INFO: renamed from: Y9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsRemoved$1$1", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.hideSeparator}, m24906m = "invokeSuspend")
public final class C7965p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f27279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7955f f27280b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f27281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7965p(C7955f c7955f, String str, Continuation<? super C7965p> continuation) {
        super(2, continuation);
        this.f27280b = c7955f;
        this.f27281c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7965p(this.f27280b, this.f27281c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7965p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f27279a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21550e c21550e = this.f27280b.f27190f;
            if (c21550e != null) {
                this.f27279a = 1;
                if (c21550e.m28257o(this.f27281c, this) == enumC18475a) {
                    return enumC18475a;
                }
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
