package com.apple.android.music.profiles;

import android.os.Bundle;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1361g;
import p262M9.C3671p;
import p731k8.C19815l1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p817pc.C21602d0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14005A implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48792b;

    public /* synthetic */ C14005A(int i10, int i11, Object obj) {
        this.f48791a = i11;
        this.f48792b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Relationship relationship;
        MediaEntity[] entities;
        Object obj3 = this.f48792b;
        switch (this.f48791a) {
            case 0:
                MediaEntity entity = (MediaEntity) obj;
                C14107o0 shelf = (C14107o0) obj2;
                C19981l.m26525g(entity, "entity");
                C19981l.m26525g(shelf, "shelf");
                int i10 = CuratorLabelFragment.f48844c;
                CuratorLabelFragment curatorLabelFragment = (CuratorLabelFragment) obj3;
                String url = shelf.f49104f;
                String str = shelf.f49099a;
                if (url == null) {
                    Map<String, Relationship> views = entity.getViews();
                    if (views == null || (relationship = views.get(str)) == null) {
                        Map<String, Relationship> relationships = entity.getRelationships();
                        relationship = relationships != null ? relationships.get(str) : null;
                    }
                    MediaEntity mediaEntity = (relationship == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                    if (relationship == null || (url = relationship.getHref()) == null) {
                        url = mediaEntity != null ? mediaEntity.getUrl() : null;
                    }
                }
                String str2 = url;
                boolean z10 = shelf.f49105g != null;
                String string = C19981l.m26521c(str, "playlists") ? curatorLabelFragment.getString(R.string.playlists) : shelf.f49100b;
                List<MediaEntity> list = shelf.f49101c;
                MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list);
                Integer numValueOf = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if (str2 != null) {
                    Bundle bundleM2291d = C1361g.m2291d(PathRoomFragment.INTENT_KEY_PATH, str2);
                    bundleM2291d.putBoolean("intent_key_is_from_top_songs", C19981l.m26521c(str, BaseProfileEpoxyController.TOP_SONGS));
                    bundleM2291d.putString("url", str2);
                    bundleM2291d.putString("titleOfPage", string);
                    bundleM2291d.putBoolean("KEY_INCLUDE_RELATIONSHIPS", shelf.f49108j);
                    if (numValueOf != null) {
                        bundleM2291d.putInt("intent_key_content_type", numValueOf.intValue());
                    }
                    String str3 = shelf.f49106h;
                    if (str3 != null) {
                        bundleM2291d.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                    }
                    Integer num = shelf.f49107i;
                    if (num != null) {
                        bundleM2291d.putInt("KEY_PAGINATION_OFFSET", num.intValue());
                    }
                    C3671p.m5699p(C0953M.m1666g(curatorLabelFragment), z10 ? R.id.action_paginated_path_room : R.id.action_compose_path_room, bundleM2291d, null, null, 12);
                    MediaEntity mediaEntity3 = (MediaEntity) C10083v.m14448d0(list);
                    EnumC13331b.m16921t(curatorLabelFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "seeAll", str2, curatorLabelFragment.getViewController().m16107y0(mediaEntity3 != null ? mediaEntity3.getId() : null, 0, EnumC13331b.ACTION_CONTEXT_BUTTON, "seeAll", null), null);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                C19815l1.m26316a((InterfaceC21222a) obj3, (InterfaceC25604n) obj, C13017o.m16738m(7));
                break;
            default:
                ((Integer) obj2).getClass();
                C21602d0.m28288a((String) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C14005A(CuratorLabelFragment curatorLabelFragment) {
        this.f48791a = 0;
        this.f48792b = curatorLabelFragment;
    }
}
