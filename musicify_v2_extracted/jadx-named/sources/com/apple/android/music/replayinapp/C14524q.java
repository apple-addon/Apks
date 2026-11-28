package com.apple.android.music.replayinapp;

import android.content.Context;
import android.os.Bundle;
import android.text.format.Formatter;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.C11499E0;
import com.apple.android.music.common.actionsheet.C11650V;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.android.music.p586ui.modal.C15423d1;
import com.apple.android.music.p586ui.modal.C15426e1;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p149Gj.C1732w;
import p262M9.C3671p;
import p295O1.C4303q;
import p298O4.C4390w;
import p368Rb.C5068n;
import p568bc.C9916a;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21233l;
import p930wa.C24577M;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14524q {
    /* JADX INFO: renamed from: a */
    public static C15423d1 m18819a(Context context, File assetFile, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(assetFile, "assetFile");
        C11499E0 c11499e0 = C11499E0.f41622a;
        C11650V c11650v = new C11650V(context, null, C24577M.f83791c);
        c11499e0.getClass();
        ArrayList arrayList = new ArrayList();
        int size = c11650v.f42088a.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionItemView itemAtIndex = c11650v.getItemAtIndex(i10);
            String id2 = itemAtIndex.getId();
            C19981l.m26524f(id2, "getId(...)");
            String title = itemAtIndex.getTitle();
            C19981l.m26524f(title, "getTitle(...)");
            String description = itemAtIndex.getDescription();
            C19981l.m26524f(description, "getDescription(...)");
            String url = itemAtIndex.getUrl();
            C19981l.m26524f(url, "getUrl(...)");
            arrayList.add(new C15426e1(id2, title, description, url, itemAtIndex.getIconDrawable(), interfaceC21233l));
        }
        return new C15423d1(new C15417b1(new C15406X(null, null, assetFile, null, 0L, 0.0f, 0.0f, null, null, false, null, InterfaceC20527k.a.f66630a, null, 786427), new C15419c0(null, context.getString(R.string.replay_share_sheet_title), C1255m.m2189c(context.getColor(R.color.label_color)), null, 0, 121), new C15406X(null, null, assetFile, null, 0L, 0.0f, 0.0f, null, null, false, null, null, null, 1048571), new C15419c0(null, Formatter.formatShortFileSize(context, assetFile.length()), C1255m.m2189c(context.getColor(R.color.secondary_label_color)), null, 0, 121), null, 16), arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static String m18820b(ReplayRoomData replayRoomData, String str, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-267651191);
        if ((replayRoomData != null ? replayRoomData.getSelectedMonth() : null) == null) {
            String viewId = replayRoomData != null ? replayRoomData.getViewId() : null;
            if (viewId != null) {
                switch (viewId.hashCode()) {
                    case -448024928:
                        if (!viewId.equals("top-album-by-month")) {
                            str = null;
                        }
                        break;
                    case -174341928:
                        if (!viewId.equals("top-artist-by-month")) {
                            str = null;
                        }
                        break;
                    case 1173460170:
                        if (!viewId.equals("top-song-by-month")) {
                            str = null;
                        }
                        break;
                    case 1443874443:
                        if (!viewId.equals("achieved-and-in-progress-milestones")) {
                            str = null;
                        }
                        break;
                    case 1659122397:
                        if (!viewId.equals("achieved-milestones")) {
                            str = null;
                        }
                        break;
                    default:
                        str = null;
                        break;
                }
            } else {
                str = null;
            }
        }
        interfaceC25604n.mo31804J();
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static String m18821c(String title, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(title, "title");
        interfaceC25604n.mo31810P(729076182);
        String hexString = Integer.toHexString(C1255m.m2187L(((C9916a) interfaceC25604n.mo31835y(C5068n.f17225d)).f36216z));
        C19981l.m26524f(hexString, "toHexString(...)");
        String strSubstring = hexString.substring(2);
        C19981l.m26524f(strSubstring, "substring(...)");
        String strM2970B = C1732w.m2970B(C1732w.m2970B(C1732w.m2970B(title, C4303q.m6520s(interfaceC25604n, R.string.mark_start_tag), C4303q.m6519r(R.string.font_color_start_tag, new Object[]{strSubstring}, interfaceC25604n)), C4303q.m6520s(interfaceC25604n, R.string.mark_end_tag), C4303q.m6520s(interfaceC25604n, R.string.font_color_end_tag)), "\\n", C4303q.m6520s(interfaceC25604n, R.string.line_break_tag));
        interfaceC25604n.mo31804J();
        return strM2970B;
    }

    /* JADX INFO: renamed from: d */
    public static void m18822d(C4390w navCtrl, MusicSummariesMilestones milestone, String str, Integer num, Integer num2) {
        Artwork artwork;
        Artwork lightFlavor;
        Artwork artwork2;
        Artwork darkFlavor;
        C19981l.m26525g(navCtrl, "navCtrl");
        C19981l.m26525g(milestone, "milestone");
        Attributes attributes = milestone.getAttributes();
        String kind = attributes != null ? attributes.getKind() : null;
        Attributes attributes2 = milestone.getAttributes();
        String dateReached = attributes2 != null ? attributes2.getDateReached() : null;
        Attributes attributes3 = milestone.getAttributes();
        String url = (attributes3 == null || (artwork2 = attributes3.getArtwork()) == null || (darkFlavor = artwork2.getDarkFlavor()) == null) ? null : darkFlavor.getUrl();
        Attributes attributes4 = milestone.getAttributes();
        String url2 = (attributes4 == null || (artwork = attributes4.getArtwork()) == null || (lightFlavor = artwork.getLightFlavor()) == null) ? null : lightFlavor.getUrl();
        String id2 = milestone.getId();
        Attributes attributes5 = milestone.getAttributes();
        MilestoneFullScreenFragment.C14455a c14455a = new MilestoneFullScreenFragment.C14455a(kind, dateReached, url, url2, str, id2, num, num2, attributes5 != null ? attributes5.getValue() : null);
        Bundle bundle = new Bundle();
        bundle.putSerializable("intent_key_milestones_data", c14455a);
        C3671p.m5699p(navCtrl, R.id.replay_milestone_full_screen_fragment, bundle, null, null, 12);
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m18823e(String viewId, List list) {
        Integer[] months;
        C19981l.m26525g(viewId, "viewId");
        int iHashCode = viewId.hashCode();
        if (iHashCode == -448024928 ? !viewId.equals("top-album-by-month") : iHashCode == -174341928 ? !viewId.equals("top-artist-by-month") : !(iHashCode == 1173460170 && viewId.equals("top-song-by-month"))) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                MediaEntity mediaEntity = (MediaEntity) obj;
                if (!(mediaEntity instanceof MusicSummaries) || ((MusicSummaries) mediaEntity).unwrapEntity().getAttributes() != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        List<MediaEntity> listM14426M0 = list != null ? C10083v.m14426M0(list) : null;
        HashMap map = new HashMap();
        if (listM14426M0 != null) {
            for (MediaEntity mediaEntity2 : listM14426M0) {
                Meta meta = mediaEntity2.getMeta();
                if (meta != null && (months = meta.getMonths()) != null) {
                    for (Integer num : months) {
                        map.put(Integer.valueOf(num.intValue()), mediaEntity2.shallowCopy());
                    }
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            ((MediaEntity) entry.getValue()).setAssociatedMonth((Integer) entry.getKey());
        }
        Collection collectionValues = new TreeMap(map).values();
        C19981l.m26524f(collectionValues, "<get-values>(...)");
        List listM14426M1 = C10083v.m14426M0(collectionValues);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM14426M1) {
            if (((MediaEntity) obj2).getAttributes() != null) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
