package Y9;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$didJoinSession$1", f = "WranglerPlayerController.kt", l = {BR.sharingCharLimit}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f26891b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar, Continuation<? super k> continuation) {
        super(2, continuation);
        this.f26891b = fVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.f26891b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ContentItemMetadataProtobuf metadata;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26890a;
        f fVar = this.f26891b;
        if (i10 == 0) {
            r.b(obj);
            this.f26890a = 1;
            obj = fVar.d(100, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        f.a aVar2 = (f.a) obj;
        fVar.l = aVar2.f26836e;
        List<ContentItemProtobuf> contentItemList = aVar2.f26832a.getContentItemList();
        kotlin.jvm.internal.l.f(contentItemList, "getContentItemList(...)");
        ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) v.d0(contentItemList);
        PlaybackQueueItemProvider playbackQueueItemProviderBuild = new ItemListPlaybackQueueItemProvider.Builder().dataSource(new a(aVar2), null).setContainerType((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0 : p034ba.a.c(p034ba.a.a(metadata))).setInsertionNotificationMode(0).setStaticId(2147483646).build();
        kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild);
        fVar.prepare(playbackQueueItemProviderBuild);
        Iterator it = fVar.f26822c.iterator();
        while (it.hasNext()) {
            ((MediaPlayerController.Listener) it.next()).onRemoteSessionFullyLoaded(fVar);
        }
        return Unit.f62964a;
    }
}
