package p314P;

import ba.C9906a;
import bi.C10083v;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p306Oc.C4446c;
import p424U5.C6635T;
import p424U5.C6638W;
import p469Wb.C7435A;
import p476Wi.C7508v;
import p507Y9.C7955f;
import p592d1.InterfaceC18030a;
import p683i1.C19081x;
import p703j1.C19259b;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: P.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4544e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15396c;

    public /* synthetic */ C4544e(Object obj, int i10, Object obj2) {
        this.f15394a = i10;
        this.f15395b = obj;
        this.f15396c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f15394a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C19961C c19961c = (C19961C) this.f15395b;
                float f10 = c19961c.f64584a - fFloatValue;
                c19961c.f64584a = f10;
                ((InterfaceC21233l) this.f15396c).invoke(Float.valueOf(f10));
                break;
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6638W) this.f15395b).f22406b.insert(_connection, (C6635T) this.f15396c);
                break;
            case 2:
                C19081x c19081x = (C19081x) obj;
                ((C19259b) ((C7508v) this.f15395b).f25487c).m25612a(c19081x.f61094b, c19081x.f61095c);
                ((C7435A) this.f15396c).m9881b(Float.intBitsToFloat((int) (C4446c.m6775m(c19081x, false) >> 32)));
                c19081x.m25297a();
                break;
            case 3:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                C7955f c7955f = (C7955f) this.f15395b;
                listener.onPlaybackStateUpdated(c7955f);
                List<ContentItemProtobuf> contentItemsList = ((UpdateContentItemMessageProtobuf) this.f15396c).getContentItemsList();
                C19981l.m26524f(contentItemsList, "getContentItemsList(...)");
                ContentItemMetadataProtobuf metadata = ((ContentItemProtobuf) C10083v.m14446b0(contentItemsList)).getMetadata();
                C19981l.m26524f(metadata, "getMetadata(...)");
                if (C9906a.m14188a(metadata) == 27 || c7955f.f27195l) {
                    PlaybackQueueProtobuf playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
                    C19981l.m26524f(playbackQueueProtobufBuild, "build(...)");
                    c7955f.m10415e(playbackQueueProtobufBuild);
                }
                LocalPlaybackQueueManager localPlaybackQueueManager = c7955f.f27189e;
                PlayerQueueItem itemAtIndex = localPlaybackQueueManager.getItemAtIndex(localPlaybackQueueManager.getCurrentIndex());
                if (itemAtIndex != null) {
                    listener.onMetadataUpdated(c7955f, itemAtIndex);
                }
                break;
            case 4:
                C0952L c0952l = (C0952L) obj;
                if (!C19981l.m26521c((C0952L) this.f15395b, c0952l)) {
                    ((InterfaceC21233l) this.f15396c).invoke(c0952l);
                }
                break;
            default:
                ((InterfaceC21222a) this.f15395b).invoke();
                ((InterfaceC18030a) this.f15396c).mo24018a(16);
                break;
        }
        return Unit.f64582a;
    }
}
