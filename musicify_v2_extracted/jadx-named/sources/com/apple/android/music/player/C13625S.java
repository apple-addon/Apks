package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.Bag;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import lb.C20307b;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$fetchBagParameters$1", m24904f = "MediaPlaybackManager.kt", m24905l = {1376}, m24906m = "invokeSuspend")
public final class C13625S extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public String f47478a;

    /* JADX INFO: renamed from: b */
    public String f47479b;

    /* JADX INFO: renamed from: c */
    public String f47480c;

    /* JADX INFO: renamed from: d */
    public String f47481d;

    /* JADX INFO: renamed from: e */
    public int f47482e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13629U f47483f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ PlaybackQueueItemProvider.CancellationContext f47484g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13625S(C13629U c13629u, PlaybackQueueItemProvider.CancellationContext cancellationContext, Continuation continuation) {
        super(2, continuation);
        this.f47483f = c13629u;
        this.f47484g = cancellationContext;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13625S(this.f47483f, this.f47484g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13625S) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47482e;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                str = "radio";
                str2 = "max-queue-size-in-request";
                C20307b c20307bM1394e = C0767v.m1394e();
                this.f47478a = "radio";
                this.f47479b = "continue-listening";
                this.f47480c = "max-queue-size-in-request";
                this.f47481d = "max-upcoming-tracks-to-maintain";
                this.f47482e = 1;
                Object objM26789b = C20307b.m26789b(c20307bM1394e, null, this, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
                str3 = "continue-listening";
                obj = objM26789b;
                str4 = "max-upcoming-tracks-to-maintain";
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = this.f47481d;
                str2 = this.f47480c;
                str3 = this.f47479b;
                str = this.f47478a;
                C8541r.m11034b(obj);
            }
            Bag bag = (Bag) obj;
            this.f47483f.invoke(new Integer(bag.intFromPath(5, new String[]{str, str3, str2})), new Integer(bag.intFromPath(5, new String[]{str, str3, str4})));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            PlaybackQueueItemProvider.CancellationContext cancellationContext = this.f47484g;
            if (cancellationContext != null) {
                cancellationContext.cancel();
            }
        }
        return Unit.f64582a;
    }
}
