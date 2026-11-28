package p242la;

import Gj.A;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C4170q0;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p308oi.t;

/* JADX INFO: renamed from: la.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5320a0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArtistFragment f63846a;

    public /* synthetic */ C5320a0(ArtistFragment artistFragment) {
        this.f63846a = artistFragment;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0172  */
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String href;
        Bundle bundle;
        C3492t0 c3492t0X1;
        View viewV1;
        String href2;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Bundle bundle2;
        boolean z10;
        Integer numA;
        MediaEntity[] entities2;
        MediaEntity mediaEntity2;
        MediaEntity[] entities3;
        MediaEntity mediaEntity3;
        String key = (String) obj;
        Relationship relationship = (Relationship) obj2;
        Relationship relationship2 = (Relationship) obj3;
        String str = (String) obj4;
        String str2 = (String) obj5;
        Map variants = (Map) obj6;
        int i10 = ArtistFragment.f47871f;
        l.g(key, "key");
        l.g(variants, "variants");
        ArtistFragment artistFragment = this.f63846a;
        if (!artistFragment.isFragmentFinishing()) {
            if (key.equals(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) || key.equals("ALL_UPCOMING_CONCERTS")) {
                artistFragment.z1("seeAll");
            } else if (relationship != null) {
                List list = (List) variants.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
                boolean z11 = list != null && list.contains("release-year");
                String str3 = null;
                if (key.equals("ESSENTIALS") && !C5335f0.A(relationship)) {
                    relationship.getHref();
                    relationship.getNext();
                    String href3 = relationship.getHref();
                    if (href3 != null && !A.Q(href3)) {
                        str3 = href3;
                    }
                    if (str3 != null) {
                        str2 = str3;
                    }
                    artistFragment.A1(str2, relationship, str, z11);
                } else if (!key.equals("MORE_TO_HEAR") || C5335f0.A(relationship)) {
                    if (relationship2 != null || (entities3 = relationship2.getEntities()) == null || (mediaEntity3 = (MediaEntity) n.S(entities3)) == null) {
                        href = null;
                    } else {
                        href = mediaEntity3.getHref();
                    }
                    if (href != null || A.Q(href)) {
                        href = null;
                    }
                    if (href == null || str2 == null) {
                        bundle = new Bundle();
                        bundle.putBoolean("intent_key_is_from_top_songs", key.equals("TOP_SONGS"));
                        bundle.putBoolean("albumsShowReleaseYear", z11);
                        c3492t0X1 = artistFragment.x1();
                        viewV1 = artistFragment.v1();
                        c3492t0X1.getClass();
                        if (relationship2 != null || (entities2 = relationship2.getEntities()) == null || (mediaEntity2 = (MediaEntity) n.S(entities2)) == null) {
                            href2 = null;
                        } else {
                            href2 = mediaEntity2.getHref();
                        }
                        if (href2 != null && (entities = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) n.S(entities)) != null) {
                            mediaEntity.getContentType();
                            bundle2 = new Bundle(bundle);
                            bundle2.putString("profileViewRelationShipKey", key);
                            bundle2.putInt("intent_key_fragments_to_pop", c3492t0X1.f41705y + 1);
                            bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                            String string = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                            l.f(string, "toString(...)");
                            String next = relationship.getNext();
                            z10 = next != null || A.Q(next);
                            boolean z12 = !z10;
                            if (!z10 && (numA = C4170q0.a(relationship)) != null) {
                                bundle2.putInt("KEY_PAGINATION_OFFSET", numA.intValue());
                            }
                            c3492t0X1.C0(string, z12, str, C3492t0.z0(relationship.getEntities(), null, z12), bundle2, viewV1, true);
                        }
                    } else {
                        artistFragment.A1(str2, relationship, str, z11);
                    }
                } else {
                    String href4 = relationship.getHref();
                    if (href4 == null || A.Q(href4)) {
                        href4 = null;
                    }
                    if (href4 == null) {
                        href4 = str2;
                    }
                    if (href4 != null) {
                        artistFragment.A1(href4, relationship, str, z11);
                    } else {
                        if (relationship2 != null) {
                            href = null;
                        } else {
                            href = null;
                        }
                        if (href != null) {
                            href = null;
                        } else {
                            href = null;
                        }
                        if (href == null) {
                            bundle = new Bundle();
                            bundle.putBoolean("intent_key_is_from_top_songs", key.equals("TOP_SONGS"));
                            bundle.putBoolean("albumsShowReleaseYear", z11);
                            c3492t0X1 = artistFragment.x1();
                            viewV1 = artistFragment.v1();
                            c3492t0X1.getClass();
                            if (relationship2 != null) {
                                href2 = null;
                            } else {
                                href2 = null;
                            }
                            if (href2 != null) {
                                mediaEntity.getContentType();
                                bundle2 = new Bundle(bundle);
                                bundle2.putString("profileViewRelationShipKey", key);
                                bundle2.putInt("intent_key_fragments_to_pop", c3492t0X1.f41705y + 1);
                                bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                                String string2 = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                                l.f(string2, "toString(...)");
                                String next2 = relationship.getNext();
                                if (next2 != null) {
                                }
                                boolean z13 = !z10;
                                if (!z10) {
                                    bundle2.putInt("KEY_PAGINATION_OFFSET", numA.intValue());
                                }
                                c3492t0X1.C0(string2, z13, str, C3492t0.z0(relationship.getEntities(), null, z13), bundle2, viewV1, true);
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putBoolean("intent_key_is_from_top_songs", key.equals("TOP_SONGS"));
                            bundle.putBoolean("albumsShowReleaseYear", z11);
                            c3492t0X1 = artistFragment.x1();
                            viewV1 = artistFragment.v1();
                            c3492t0X1.getClass();
                            if (relationship2 != null) {
                                href2 = null;
                            } else {
                                href2 = null;
                            }
                            if (href2 != null) {
                                mediaEntity.getContentType();
                                bundle2 = new Bundle(bundle);
                                bundle2.putString("profileViewRelationShipKey", key);
                                bundle2.putInt("intent_key_fragments_to_pop", c3492t0X1.f41705y + 1);
                                bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                                String string3 = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                                l.f(string3, "toString(...)");
                                String next3 = relationship.getNext();
                                if (next3 != null) {
                                }
                                boolean z14 = !z10;
                                if (!z10) {
                                    bundle2.putInt("KEY_PAGINATION_OFFSET", numA.intValue());
                                }
                                c3492t0X1.C0(string3, z14, str, C3492t0.z0(relationship.getEntities(), null, z14), bundle2, viewV1, true);
                            }
                        }
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
