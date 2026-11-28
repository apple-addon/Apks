package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9141K;
import bi.C10075n;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.CollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p436Uj.C6898y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver$resolveParentAlbum$2", m24904f = "SongAlbumResolver.kt", m24905l = {46}, m24906m = "invokeSuspend")
public final class C13390H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C13387E.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f46831a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f46832b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ActivityC9033t f46833c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13390H(String str, ActivityC9033t activityC9033t, Continuation<? super C13390H> continuation) {
        super(2, continuation);
        this.f46832b = str;
        this.f46833c = activityC9033t;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13390H(this.f46832b, this.f46833c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C13387E.a> continuation) {
        return ((C13390H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f46831a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C13387E c13387e = C13387E.f46821a;
        this.f46831a = 1;
        c13387e.getClass();
        final AbstractC9138H<MediaApiResponse> abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(new Song(this.f46832b)).withSources(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)})).build());
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
        c4111l.m6245s();
        InterfaceC9141K<MediaApiResponse> interfaceC9141K = new InterfaceC9141K<MediaApiResponse>() { // from class: com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1
            @Override // androidx.lifecycle.InterfaceC9141K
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
                C13387E.f46821a.getClass();
                boolean z10 = false;
                C13387E.a aVar = null;
                if (value != null && (data = value.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Type.ALBUMS.getType())) != null && (entities = relationship.getEntities()) != null && (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) != null && (id2 = mediaEntity2.getId()) != null && (href = mediaEntity2.getHref()) != null && (collectionItemView = mediaEntity.toCollectionItemView(null, false)) != null) {
                    aVar = new C13387E.a(id2, href, collectionItemView);
                }
                if (value != null && (sources = value.getSources()) != null && sources.contains(1)) {
                    z10 = true;
                }
                if ((aVar == null || !z10) && (value == null || !value.isCommandCompleted())) {
                    return;
                }
                abstractC9138HQueryEntity.removeObserver(this);
                C6898y c6898yMo6230g = c4111l.mo6230g(aVar);
                if (c6898yMo6230g != null) {
                    c4111l.mo6227N(c6898yMo6230g);
                }
            }
        };
        c4111l.m6247u(new C13388F(abstractC9138HQueryEntity, 0, interfaceC9141K));
        abstractC9138HQueryEntity.observe(this.f46833c, interfaceC9141K);
        Object objM6244r = c4111l.m6244r();
        return objM6244r == enumC18475a ? enumC18475a : objM6244r;
    }
}
