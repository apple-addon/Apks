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

/* JADX INFO: renamed from: Y9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsMoved$1", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.imageHeight}, m24906m = "invokeSuspend")
public final class C7964o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f27275a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7955f f27276b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f27277c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f27278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7964o(C7955f c7955f, String str, String str2, Continuation<? super C7964o> continuation) {
        super(2, continuation);
        this.f27276b = c7955f;
        this.f27277c = str;
        this.f27278d = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7964o(this.f27276b, this.f27277c, this.f27278d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7964o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f27275a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21550e c21550e = this.f27276b.f27190f;
            if (c21550e != null) {
                this.f27275a = 1;
                if (c21550e.m28251i(this.f27277c, this.f27278d, this) == enumC18475a) {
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
