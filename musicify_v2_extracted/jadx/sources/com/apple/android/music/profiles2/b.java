package com.apple.android.music.profiles2;

import Nj.G;
import Qj.j0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1$1$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
public final class b extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f47944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f47945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaApiResponse f47946c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, ArtistViewModel artistViewModel, MediaApiResponse mediaApiResponse, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f47944a = str;
        this.f47945b = artistViewModel;
        this.f47946c = mediaApiResponse;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f47944a, this.f47945b, this.f47946c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        String str = this.f47944a;
        ArtistViewModel artistViewModel = this.f47945b;
        if (!l.c(str, artistViewModel.lastSeenArtistId)) {
            return Unit.f62964a;
        }
        j0 j0Var = artistViewModel._defaultPlayableContent;
        MediaEntity[] data = this.f47946c.getData();
        j0Var.setValue((data == null || (mediaEntity = (MediaEntity) n.S(data)) == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) n.S(entities));
        artistViewModel.defaultPlayableContentFetched = true;
        return Unit.f62964a;
    }
}
