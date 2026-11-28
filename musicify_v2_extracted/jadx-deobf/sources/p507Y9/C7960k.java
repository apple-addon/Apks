package p507Y9;

import ai.C8541r;
import ba.C9906a;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Y9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$didJoinSession$1", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.sharingCharLimit}, m24906m = "invokeSuspend")
public final class C7960k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f27256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7955f f27257b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7960k(C7955f c7955f, Continuation<? super C7960k> continuation) {
        super(2, continuation);
        this.f27257b = c7955f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7960k(this.f27257b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7960k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ContentItemMetadataProtobuf metadata;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f27256a;
        C7955f c7955f = this.f27257b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f27256a = 1;
            obj = c7955f.m10414d(100, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C7955f.a aVar = (C7955f.a) obj;
        c7955f.f27195l = aVar.f27202e;
        List<ContentItemProtobuf> contentItemList = aVar.f27198a.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
        ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList);
        PlaybackQueueItemProvider playbackQueueItemProviderBuild = new ItemListPlaybackQueueItemProvider.Builder().dataSource(new C7950a(aVar), null).setContainerType((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0 : C9906a.m14190c(C9906a.m14188a(metadata))).setInsertionNotificationMode(0).setStaticId(2147483646).build();
        C19981l.m26522d(playbackQueueItemProviderBuild);
        c7955f.prepare(playbackQueueItemProviderBuild);
        Iterator it = c7955f.f27187c.iterator();
        while (it.hasNext()) {
            ((MediaPlayerController.Listener) it.next()).onRemoteSessionFullyLoaded(c7955f);
        }
        return Unit.f64582a;
    }
}
