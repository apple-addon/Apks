package la;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import bi.C10075n;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C15582q0;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p803oi.InterfaceC21241t;

/* JADX INFO: renamed from: la.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20216a0 implements InterfaceC21241t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArtistFragment f65480a;

    public /* synthetic */ C20216a0(ArtistFragment artistFragment) {
        this.f65480a = artistFragment;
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
    /* JADX INFO: renamed from: a */
    public final Object m26709a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String href;
        Bundle bundle;
        C11950t0 c11950t0M17637x1;
        View viewM17636v1;
        String href2;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Bundle bundle2;
        boolean z10;
        Integer numM19466a;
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
        int i10 = ArtistFragment.f49161f;
        C19981l.m26525g(key, "key");
        C19981l.m26525g(variants, "variants");
        ArtistFragment artistFragment = this.f65480a;
        if (!artistFragment.isFragmentFinishing()) {
            if (key.equals(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) || key.equals("ALL_UPCOMING_CONCERTS")) {
                artistFragment.m17639z1("seeAll");
            } else if (relationship != null) {
                List list = (List) variants.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
                boolean z11 = list != null && list.contains("release-year");
                String str3 = null;
                if (key.equals("ESSENTIALS") && !C20236f0.m26710A(relationship)) {
                    relationship.getHref();
                    relationship.getNext();
                    String href3 = relationship.getHref();
                    if (href3 != null && !C1708A.m2860Q(href3)) {
                        str3 = href3;
                    }
                    if (str3 != null) {
                        str2 = str3;
                    }
                    artistFragment.m17634A1(str2, relationship, str, z11);
                } else if (!key.equals("MORE_TO_HEAR") || C20236f0.m26710A(relationship)) {
                    if (relationship2 != null || (entities3 = relationship2.getEntities()) == null || (mediaEntity3 = (MediaEntity) C10075n.m14359S(entities3)) == null) {
                        href = null;
                    } else {
                        href = mediaEntity3.getHref();
                    }
                    if (href != null || C1708A.m2860Q(href)) {
                        href = null;
                    }
                    if (href == null || str2 == null) {
                        bundle = new Bundle();
                        bundle.putBoolean("intent_key_is_from_top_songs", key.equals("TOP_SONGS"));
                        bundle.putBoolean("albumsShowReleaseYear", z11);
                        c11950t0M17637x1 = artistFragment.m17637x1();
                        viewM17636v1 = artistFragment.m17636v1();
                        c11950t0M17637x1.getClass();
                        if (relationship2 != null || (entities2 = relationship2.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities2)) == null) {
                            href2 = null;
                        } else {
                            href2 = mediaEntity2.getHref();
                        }
                        if (href2 != null && (entities = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) != null) {
                            mediaEntity.getContentType();
                            bundle2 = new Bundle(bundle);
                            bundle2.putString("profileViewRelationShipKey", key);
                            bundle2.putInt("intent_key_fragments_to_pop", c11950t0M17637x1.f42899y + 1);
                            bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                            String string = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                            C19981l.m26524f(string, "toString(...)");
                            String next = relationship.getNext();
                            z10 = next != null || C1708A.m2860Q(next);
                            boolean z12 = !z10;
                            if (!z10 && (numM19466a = C15582q0.m19466a(relationship)) != null) {
                                bundle2.putInt("KEY_PAGINATION_OFFSET", numM19466a.intValue());
                            }
                            c11950t0M17637x1.m16104C0(string, z12, str, C11950t0.m16101z0(relationship.getEntities(), null, z12), bundle2, viewM17636v1, true);
                        }
                    } else {
                        artistFragment.m17634A1(str2, relationship, str, z11);
                    }
                } else {
                    String href4 = relationship.getHref();
                    if (href4 == null || C1708A.m2860Q(href4)) {
                        href4 = null;
                    }
                    if (href4 == null) {
                        href4 = str2;
                    }
                    if (href4 != null) {
                        artistFragment.m17634A1(href4, relationship, str, z11);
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
                            c11950t0M17637x1 = artistFragment.m17637x1();
                            viewM17636v1 = artistFragment.m17636v1();
                            c11950t0M17637x1.getClass();
                            if (relationship2 != null) {
                                href2 = null;
                            } else {
                                href2 = null;
                            }
                            if (href2 != null) {
                                mediaEntity.getContentType();
                                bundle2 = new Bundle(bundle);
                                bundle2.putString("profileViewRelationShipKey", key);
                                bundle2.putInt("intent_key_fragments_to_pop", c11950t0M17637x1.f42899y + 1);
                                bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                                String string2 = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                                C19981l.m26524f(string2, "toString(...)");
                                String next2 = relationship.getNext();
                                if (next2 != null) {
                                }
                                boolean z13 = !z10;
                                if (!z10) {
                                    bundle2.putInt("KEY_PAGINATION_OFFSET", numM19466a.intValue());
                                }
                                c11950t0M17637x1.m16104C0(string2, z13, str, C11950t0.m16101z0(relationship.getEntities(), null, z13), bundle2, viewM17636v1, true);
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putBoolean("intent_key_is_from_top_songs", key.equals("TOP_SONGS"));
                            bundle.putBoolean("albumsShowReleaseYear", z11);
                            c11950t0M17637x1 = artistFragment.m17637x1();
                            viewM17636v1 = artistFragment.m17636v1();
                            c11950t0M17637x1.getClass();
                            if (relationship2 != null) {
                                href2 = null;
                            } else {
                                href2 = null;
                            }
                            if (href2 != null) {
                                mediaEntity.getContentType();
                                bundle2 = new Bundle(bundle);
                                bundle2.putString("profileViewRelationShipKey", key);
                                bundle2.putInt("intent_key_fragments_to_pop", c11950t0M17637x1.f42899y + 1);
                                bundle2.putBoolean("KEY_PAGINATION_CANVAS_PAGE", true);
                                String string3 = Uri.parse(href2).buildUpon().appendQueryParameter("include", "contents").appendQueryParameter(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "seeAllDisplay").appendQueryParameter("omit[resource]", "autos").appendQueryParameter("platform", "android").build().toString();
                                C19981l.m26524f(string3, "toString(...)");
                                String next3 = relationship.getNext();
                                if (next3 != null) {
                                }
                                boolean z14 = !z10;
                                if (!z10) {
                                    bundle2.putInt("KEY_PAGINATION_OFFSET", numM19466a.intValue());
                                }
                                c11950t0M17637x1.m16104C0(string3, z14, str, C11950t0.m16101z0(relationship.getEntities(), null, z14), bundle2, viewM17636v1, true);
                            }
                        }
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
