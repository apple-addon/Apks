package com.apple.android.music.profiles2;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.profiles2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1$1$1", m24904f = "ArtistViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C14152b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f49234a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArtistViewModel f49235b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaApiResponse f49236c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14152b(String str, ArtistViewModel artistViewModel, MediaApiResponse mediaApiResponse, Continuation<? super C14152b> continuation) {
        super(2, continuation);
        this.f49234a = str;
        this.f49235b = artistViewModel;
        this.f49236c = mediaApiResponse;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14152b(this.f49234a, this.f49235b, this.f49236c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14152b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        String str = this.f49234a;
        ArtistViewModel artistViewModel = this.f49235b;
        if (!C19981l.m26521c(str, artistViewModel.lastSeenArtistId)) {
            return Unit.f64582a;
        }
        InterfaceC4871j0 interfaceC4871j0 = artistViewModel._defaultPlayableContent;
        MediaEntity[] data = this.f49236c.getData();
        interfaceC4871j0.setValue((data == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities));
        artistViewModel.defaultPlayableContentFetched = true;
        return Unit.f64582a;
    }
}
