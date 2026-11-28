package com.apple.android.music.replayinapp;

import Gj.w;
import O4.C1812w;
import android.content.Context;
import android.os.Bundle;
import android.text.format.Formatter;
import com.apple.android.music.R;
import com.apple.android.music.common.E0;
import com.apple.android.music.common.actionsheet.V;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.X;
import com.apple.android.music.ui.modal.b1;
import com.apple.android.music.ui.modal.d1;
import com.apple.android.music.ui.modal.e1;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p042bi.v;
import p252m1.InterfaceC5453k;
import p456wa.M;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static d1 a(Context context, File assetFile, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(assetFile, "assetFile");
        E0 e10 = E0.f40437a;
        V v9 = new V(context, null, M.f81950c);
        e10.getClass();
        ArrayList arrayList = new ArrayList();
        int size = v9.f40897a.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionItemView itemAtIndex = v9.getItemAtIndex(i10);
            String id2 = itemAtIndex.getId();
            kotlin.jvm.internal.l.f(id2, "getId(...)");
            String title = itemAtIndex.getTitle();
            kotlin.jvm.internal.l.f(title, "getTitle(...)");
            String description = itemAtIndex.getDescription();
            kotlin.jvm.internal.l.f(description, "getDescription(...)");
            String url = itemAtIndex.getUrl();
            kotlin.jvm.internal.l.f(url, "getUrl(...)");
            arrayList.add(new e1(id2, title, description, url, itemAtIndex.getIconDrawable(), lVar));
        }
        return new d1(new b1(new X(null, null, assetFile, null, 0L, 0.0f, 0.0f, null, null, false, null, InterfaceC5453k.a.f64979a, null, 786427), new C4091c0(null, context.getString(R.string.replay_share_sheet_title), F3.m.c(context.getColor(R.color.label_color)), null, 0, 121), new X(null, null, assetFile, null, 0L, 0.0f, 0.0f, null, null, false, null, null, null, 1048571), new C4091c0(null, Formatter.formatShortFileSize(context, assetFile.length()), F3.m.c(context.getColor(R.color.secondary_label_color)), null, 0, 121), null, 16), arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String b(ReplayRoomData replayRoomData, String str, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-267651191);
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
        interfaceC6988n.J();
        return str;
    }

    public static String c(String title, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(title, "title");
        interfaceC6988n.P(729076182);
        String hexString = Integer.toHexString(F3.m.L(((p036bc.a) interfaceC6988n.y(Rb.n.f17009d)).f35667z));
        kotlin.jvm.internal.l.f(hexString, "toHexString(...)");
        String strSubstring = hexString.substring(2);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        String strB = w.B(w.B(w.B(title, O1.q.s(interfaceC6988n, R.string.mark_start_tag), O1.q.r(R.string.font_color_start_tag, new Object[]{strSubstring}, interfaceC6988n)), O1.q.s(interfaceC6988n, R.string.mark_end_tag), O1.q.s(interfaceC6988n, R.string.font_color_end_tag)), "\\n", O1.q.s(interfaceC6988n, R.string.line_break_tag));
        interfaceC6988n.J();
        return strB;
    }

    public static void d(C1812w navCtrl, MusicSummariesMilestones milestone, String str, Integer num, Integer num2) {
        Artwork artwork;
        Artwork lightFlavor;
        Artwork artwork2;
        Artwork darkFlavor;
        kotlin.jvm.internal.l.g(navCtrl, "navCtrl");
        kotlin.jvm.internal.l.g(milestone, "milestone");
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
        MilestoneFullScreenFragment.a aVar = new MilestoneFullScreenFragment.a(kind, dateReached, url, url2, str, id2, num, num2, attributes5 != null ? attributes5.getValue() : null);
        Bundle bundle = new Bundle();
        bundle.putSerializable("intent_key_milestones_data", aVar);
        M9.p.p(navCtrl, R.id.replay_milestone_full_screen_fragment, bundle, null, null, 12);
    }

    public static ArrayList e(String viewId, List list) {
        Integer[] months;
        kotlin.jvm.internal.l.g(viewId, "viewId");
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
        List<MediaEntity> listM0 = list != null ? v.M0(list) : null;
        HashMap map = new HashMap();
        if (listM0 != null) {
            for (MediaEntity mediaEntity2 : listM0) {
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
        kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
        List listM1 = v.M0(collectionValues);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM1) {
            if (((MediaEntity) obj2).getAttributes() != null) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
