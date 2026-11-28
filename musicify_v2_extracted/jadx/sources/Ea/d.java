package Ea;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F<PlaybackQueueItemProvider> f3318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3319c;

    public d(String str, F<PlaybackQueueItemProvider> f10, String str2) {
        this.f3317a = str;
        this.f3318b = f10;
        this.f3319c = str2;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        MediaEntity[] data;
        Relationship relationship;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        Integer queryCmdStatus = mediaApiResponse != null ? mediaApiResponse.getQueryCmdStatus() : null;
        if (((queryCmdStatus != null && queryCmdStatus.intValue() == 0) || (queryCmdStatus != null && queryCmdStatus.intValue() == -1)) && (data = mediaApiResponse.getData()) != null) {
            C5258b c5258bS = D1.c.s(data);
            while (c5258bS.hasNext()) {
                MediaEntity mediaEntity = (MediaEntity) c5258bS.next();
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
                b bVar = b.f3295a;
                mediaEntity.getId();
                mediaEntity.getTitle();
                mediaEntity.getType();
                if (entities != null) {
                    new Integer(entities.length);
                }
                if (entities != null) {
                    int length = entities.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length) {
                        MediaEntity mediaEntity2 = entities[i10];
                        int i12 = i11 + 1;
                        b bVar2 = b.f3295a;
                        String id2 = mediaEntity2.getId();
                        String str = this.f3317a;
                        kotlin.jvm.internal.l.c(str, id2);
                        mediaEntity2.getId();
                        mediaEntity2.getTitle();
                        if (kotlin.jvm.internal.l.c(str, mediaEntity2.getId())) {
                            this.f3318b.f62969a = (T) new StorePlaybackQueueItemProvider.Builder(this.f3319c).startItemIndex(i11).build();
                            return Unit.f62964a;
                        }
                        i10++;
                        i11 = i12;
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
