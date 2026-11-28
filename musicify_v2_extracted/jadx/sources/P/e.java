package P;

import E1.L;
import U5.T;
import U5.W;
import Wb.A;
import Wi.v;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C;
import p173i1.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15207c;

    public /* synthetic */ e(Object obj, int i10, Object obj2) {
        this.f15205a = i10;
        this.f15206b = obj;
        this.f15207c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f15205a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C c10 = (C) this.f15206b;
                float f10 = c10.f62966a - fFloatValue;
                c10.f62966a = f10;
                ((p308oi.l) this.f15207c).invoke(Float.valueOf(f10));
                break;
            case 1:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((W) this.f15206b).f22123b.insert(_connection, (T) this.f15207c);
                break;
            case 2:
                x xVar = (x) obj;
                ((p193j1.b) ((v) this.f15206b).f25150c).a(xVar.f59532b, xVar.f59533c);
                ((A) this.f15207c).b(Float.intBitsToFloat((int) (Oc.c.m(xVar, false) >> 32)));
                xVar.a();
                break;
            case 3:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                Y9.f fVar = (Y9.f) this.f15206b;
                listener.onPlaybackStateUpdated(fVar);
                List<ContentItemProtobuf> contentItemsList = ((UpdateContentItemMessageProtobuf) this.f15207c).getContentItemsList();
                kotlin.jvm.internal.l.f(contentItemsList, "getContentItemsList(...)");
                ContentItemMetadataProtobuf metadata = ((ContentItemProtobuf) p042bi.v.b0(contentItemsList)).getMetadata();
                kotlin.jvm.internal.l.f(metadata, "getMetadata(...)");
                if (p034ba.a.a(metadata) == 27 || fVar.l) {
                    PlaybackQueueProtobuf playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
                    kotlin.jvm.internal.l.f(playbackQueueProtobufBuild, "build(...)");
                    fVar.e(playbackQueueProtobufBuild);
                }
                LocalPlaybackQueueManager localPlaybackQueueManager = fVar.f26824e;
                PlayerQueueItem itemAtIndex = localPlaybackQueueManager.getItemAtIndex(localPlaybackQueueManager.getCurrentIndex());
                if (itemAtIndex != null) {
                    listener.onMetadataUpdated(fVar, itemAtIndex);
                }
                break;
            case 4:
                L l = (L) obj;
                if (!kotlin.jvm.internal.l.c((L) this.f15206b, l)) {
                    ((p308oi.l) this.f15207c).invoke(l);
                }
                break;
            default:
                ((p308oi.a) this.f15206b).invoke();
                ((p069d1.a) this.f15207c).a(16);
                break;
        }
        return Unit.f62964a;
    }
}
