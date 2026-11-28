package p222K9;

import bi.C10077p;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p793o8.C21133e;
import p793o8.C21137i;
import p793o8.InterfaceC21130b;

/* JADX INFO: renamed from: K9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3251h {

    /* JADX INFO: renamed from: a */
    public final String f10844a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21130b<C3250g> f10845b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f10846c;

    /* JADX INFO: renamed from: d */
    public final HashMap f10847d;

    /* JADX INFO: renamed from: e */
    public final ArrayList<MediaEntity> f10848e;

    /* JADX INFO: renamed from: f */
    public final Map<String, MediaApiResponse> f10849f;

    public C3251h() {
        this(null, null, null, 63);
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m5102a() {
        List<C3250g> listMo27837b = this.f10845b.mo27837b();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo27837b, 10));
        Iterator<T> it = listMo27837b.iterator();
        while (it.hasNext()) {
            arrayList.add(((C3250g) it.next()).f10841c);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3251h)) {
            return false;
        }
        C3251h c3251h = (C3251h) obj;
        return C19981l.m26521c(this.f10844a, c3251h.f10844a) && C19981l.m26521c(this.f10845b, c3251h.f10845b) && C19981l.m26521c(this.f10846c, c3251h.f10846c) && C19981l.m26521c(this.f10847d, c3251h.f10847d) && C19981l.m26521c(this.f10848e, c3251h.f10848e) && C19981l.m26521c(this.f10849f, c3251h.f10849f);
    }

    public final int hashCode() {
        String str = this.f10844a;
        return this.f10849f.hashCode() + ((this.f10848e.hashCode() + ((this.f10847d.hashCode() + ((this.f10846c.hashCode() + ((this.f10845b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlaylistEditSessionData(containerId=" + this.f10844a + ", playlistItems=" + this.f10845b + ", mediaIdToPlaylistEditItem=" + this.f10846c + ", mediaIdToPersistentId=" + this.f10847d + ", mediaEntitiesToImport=" + this.f10848e + ", containerIdToContainerData=" + this.f10849f + ")";
    }

    public C3251h(String str, InterfaceC21130b playlistItems, LinkedHashMap linkedHashMap, HashMap map, ArrayList arrayList, Map containerIdToContainerData) {
        C19981l.m26525g(playlistItems, "playlistItems");
        C19981l.m26525g(containerIdToContainerData, "containerIdToContainerData");
        this.f10844a = str;
        this.f10845b = playlistItems;
        this.f10846c = linkedHashMap;
        this.f10847d = map;
        this.f10848e = arrayList;
        this.f10849f = containerIdToContainerData;
    }

    public C3251h(String str, C21137i c21137i, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new C21137i(new C21133e(new LinkedHashMap(), new LinkedHashMap(), new ArrayList(), new ArrayList(), C13449BR.negativeOptionDrawable)) : c21137i, new LinkedHashMap(), new HashMap(), new ArrayList(), (i10 & 32) != 0 ? new HashMap() : linkedHashMap);
    }
}
