package com.apple.android.music.player;

import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.Bag;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$fetchBagParameters$1", f = "MediaPlaybackManager.kt", l = {1376}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f46210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f46212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f46213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ U f46215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PlaybackQueueItemProvider.CancellationContext f46216g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(U u9, PlaybackQueueItemProvider.CancellationContext cancellationContext, Continuation continuation) {
        super(2, continuation);
        this.f46215f = u9;
        this.f46216g = cancellationContext;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S(this.f46215f, this.f46216g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((S) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46214e;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                str = "radio";
                str2 = "max-queue-size-in-request";
                p243lb.b bVarE = D1.v.e();
                this.f46210a = "radio";
                this.f46211b = "continue-listening";
                this.f46212c = "max-queue-size-in-request";
                this.f46213d = "max-upcoming-tracks-to-maintain";
                this.f46214e = 1;
                Object objB = p243lb.b.b(bVarE, null, this, 3);
                if (objB == aVar) {
                    return aVar;
                }
                str3 = "continue-listening";
                obj = objB;
                str4 = "max-upcoming-tracks-to-maintain";
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = this.f46213d;
                str2 = this.f46212c;
                str3 = this.f46211b;
                str = this.f46210a;
                p020ai.r.b(obj);
            }
            Bag bag = (Bag) obj;
            this.f46215f.invoke(new Integer(bag.intFromPath(5, new String[]{str, str3, str2})), new Integer(bag.intFromPath(5, new String[]{str, str3, str4})));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            PlaybackQueueItemProvider.CancellationContext cancellationContext = this.f46216g;
            if (cancellationContext != null) {
                cancellationContext.cancel();
            }
        }
        return Unit.f62964a;
    }
}
