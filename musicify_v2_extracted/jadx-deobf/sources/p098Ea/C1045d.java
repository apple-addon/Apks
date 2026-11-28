package p098Ea;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: Ea.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1045d<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<PlaybackQueueItemProvider> f3324b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f3325c;

    public C1045d(String str, C19964F<PlaybackQueueItemProvider> c19964f, String str2) {
        this.f3323a = str;
        this.f3324b = c19964f;
        this.f3325c = str2;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        MediaEntity[] data;
        Relationship relationship;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        Integer queryCmdStatus = mediaApiResponse != null ? mediaApiResponse.getQueryCmdStatus() : null;
        if (((queryCmdStatus != null && queryCmdStatus.intValue() == 0) || (queryCmdStatus != null && queryCmdStatus.intValue() == -1)) && (data = mediaApiResponse.getData()) != null) {
            C19971b c19971bM1378s = C0748c.m1378s(data);
            while (c19971bM1378s.hasNext()) {
                MediaEntity mediaEntity = (MediaEntity) c19971bM1378s.next();
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
                C1043b c1043b = C1043b.f3301a;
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
                        C1043b c1043b2 = C1043b.f3301a;
                        String id2 = mediaEntity2.getId();
                        String str = this.f3323a;
                        C19981l.m26521c(str, id2);
                        mediaEntity2.getId();
                        mediaEntity2.getTitle();
                        if (C19981l.m26521c(str, mediaEntity2.getId())) {
                            this.f3324b.f64587a = (T) new StorePlaybackQueueItemProvider.Builder(this.f3325c).startItemIndex(i11).build();
                            return Unit.f64582a;
                        }
                        i10++;
                        i11 = i12;
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
