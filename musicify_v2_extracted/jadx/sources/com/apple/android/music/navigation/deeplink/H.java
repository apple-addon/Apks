package com.apple.android.music.navigation.deeplink;

import Nj.C1709l;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.K;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.CollectionItemView;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver$resolveParentAlbum$2", f = "SongAlbumResolver.kt", l = {46}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super E.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f45584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f45585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(String str, ActivityC2871t activityC2871t, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f45584b = str;
        this.f45585c = activityC2871t;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H(this.f45584b, this.f45585c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super E.a> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f45583a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        E e10 = E.f45573a;
        this.f45583a = 1;
        e10.getClass();
        final androidx.lifecycle.H<MediaApiResponse> hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(new Song(this.f45584b)).withSources(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)})).build());
        final C1709l c1709l = new C1709l(1, W.c(this));
        c1709l.s();
        K<MediaApiResponse> k10 = new K<MediaApiResponse>() { // from class: com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1
            @Override // androidx.lifecycle.K
            public void onChanged(MediaApiResponse value) {
                Set<Integer> sources;
                MediaEntity[] data;
                MediaEntity mediaEntity;
                Map<String, Relationship> relationships;
                Relationship relationship;
                MediaEntity[] entities;
                MediaEntity mediaEntity2;
                String id2;
                String href;
                CollectionItemView collectionItemView;
                E.f45573a.getClass();
                boolean z10 = false;
                E.a aVar2 = null;
                if (value != null && (data = value.getData()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Type.ALBUMS.getType())) != null && (entities = relationship.getEntities()) != null && (mediaEntity2 = (MediaEntity) p042bi.n.S(entities)) != null && (id2 = mediaEntity2.getId()) != null && (href = mediaEntity2.getHref()) != null && (collectionItemView = mediaEntity.toCollectionItemView(null, false)) != null) {
                    aVar2 = new E.a(id2, href, collectionItemView);
                }
                if (value != null && (sources = value.getSources()) != null && sources.contains(1)) {
                    z10 = true;
                }
                if ((aVar2 == null || !z10) && (value == null || !value.isCommandCompleted())) {
                    return;
                }
                hQueryEntity.removeObserver(this);
                Uj.y yVarG = c1709l.g(aVar2);
                if (yVarG != null) {
                    c1709l.N(yVarG);
                }
            }
        };
        c1709l.u(new F(hQueryEntity, 0, k10));
        hQueryEntity.observe(this.f45585c, k10);
        Object objR = c1709l.r();
        return objR == aVar ? aVar : objR;
    }
}
