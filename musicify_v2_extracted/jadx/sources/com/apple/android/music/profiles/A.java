package com.apple.android.music.profiles;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p221k8.C5205l1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47505b;

    public /* synthetic */ A(int i10, int i11, Object obj) {
        this.f47504a = i11;
        this.f47505b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Relationship relationship;
        MediaEntity[] entities;
        Object obj3 = this.f47505b;
        switch (this.f47504a) {
            case 0:
                MediaEntity entity = (MediaEntity) obj;
                o0 shelf = (o0) obj2;
                kotlin.jvm.internal.l.g(entity, "entity");
                kotlin.jvm.internal.l.g(shelf, "shelf");
                int i10 = CuratorLabelFragment.f47557c;
                CuratorLabelFragment curatorLabelFragment = (CuratorLabelFragment) obj3;
                String url = shelf.f47815f;
                String str = shelf.f47810a;
                if (url == null) {
                    Map<String, Relationship> views = entity.getViews();
                    if (views == null || (relationship = views.get(str)) == null) {
                        Map<String, Relationship> relationships = entity.getRelationships();
                        relationship = relationships != null ? relationships.get(str) : null;
                    }
                    MediaEntity mediaEntity = (relationship == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
                    if (relationship == null || (url = relationship.getHref()) == null) {
                        url = mediaEntity != null ? mediaEntity.getUrl() : null;
                    }
                }
                String str2 = url;
                boolean z10 = shelf.f47816g != null;
                String string = kotlin.jvm.internal.l.c(str, "playlists") ? curatorLabelFragment.getString(R.string.playlists) : shelf.f47811b;
                List<MediaEntity> list = shelf.f47812c;
                MediaEntity mediaEntity2 = (MediaEntity) p042bi.v.d0(list);
                Integer numValueOf = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if (str2 != null) {
                    Bundle bundleD = F9.g.d(PathRoomFragment.INTENT_KEY_PATH, str2);
                    bundleD.putBoolean("intent_key_is_from_top_songs", kotlin.jvm.internal.l.c(str, BaseProfileEpoxyController.TOP_SONGS));
                    bundleD.putString("url", str2);
                    bundleD.putString("titleOfPage", string);
                    bundleD.putBoolean("KEY_INCLUDE_RELATIONSHIPS", shelf.f47819j);
                    if (numValueOf != null) {
                        bundleD.putInt("intent_key_content_type", numValueOf.intValue());
                    }
                    String str3 = shelf.f47817h;
                    if (str3 != null) {
                        bundleD.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                    }
                    Integer num = shelf.f47818i;
                    if (num != null) {
                        bundleD.putInt("KEY_PAGINATION_OFFSET", num.intValue());
                    }
                    M9.p.p(E1.M.g(curatorLabelFragment), z10 ? R.id.action_paginated_path_room : R.id.action_compose_path_room, bundleD, null, null, 12);
                    MediaEntity mediaEntity3 = (MediaEntity) p042bi.v.d0(list);
                    com.apple.android.music.metrics.b.t(curatorLabelFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", str2, curatorLabelFragment.getViewController().y0(mediaEntity3 != null ? mediaEntity3.getId() : null, 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                C5205l1.a((p308oi.a) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                break;
            default:
                ((Integer) obj2).getClass();
                p322pc.d0.a((String) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ A(CuratorLabelFragment curatorLabelFragment) {
        this.f47504a = 0;
        this.f47505b = curatorLabelFragment;
    }
}
