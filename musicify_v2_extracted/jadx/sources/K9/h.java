package K9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p298o8.b<g> f10723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f10724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f10725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<MediaEntity> f10726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, MediaApiResponse> f10727f;

    public h() {
        this(null, null, null, 63);
    }

    public final ArrayList a() {
        List<g> listB = this.f10723b.b();
        ArrayList arrayList = new ArrayList(p.A(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(((g) it.next()).f10719c);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return l.c(this.f10722a, hVar.f10722a) && l.c(this.f10723b, hVar.f10723b) && l.c(this.f10724c, hVar.f10724c) && l.c(this.f10725d, hVar.f10725d) && l.c(this.f10726e, hVar.f10726e) && l.c(this.f10727f, hVar.f10727f);
    }

    public final int hashCode() {
        String str = this.f10722a;
        return this.f10727f.hashCode() + ((this.f10726e.hashCode() + ((this.f10725d.hashCode() + ((this.f10724c.hashCode() + ((this.f10723b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlaylistEditSessionData(containerId=" + this.f10722a + ", playlistItems=" + this.f10723b + ", mediaIdToPlaylistEditItem=" + this.f10724c + ", mediaIdToPersistentId=" + this.f10725d + ", mediaEntitiesToImport=" + this.f10726e + ", containerIdToContainerData=" + this.f10727f + ")";
    }

    public h(String str, p298o8.b playlistItems, LinkedHashMap linkedHashMap, HashMap map, ArrayList arrayList, Map containerIdToContainerData) {
        l.g(playlistItems, "playlistItems");
        l.g(containerIdToContainerData, "containerIdToContainerData");
        this.f10722a = str;
        this.f10723b = playlistItems;
        this.f10724c = linkedHashMap;
        this.f10725d = map;
        this.f10726e = arrayList;
        this.f10727f = containerIdToContainerData;
    }

    public h(String str, p298o8.i iVar, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new p298o8.i(new p298o8.e(new LinkedHashMap(), new LinkedHashMap(), new ArrayList(), new ArrayList(), BR.negativeOptionDrawable)) : iVar, new LinkedHashMap(), new HashMap(), new ArrayList(), (i10 & 32) != 0 ? new HashMap() : linkedHashMap);
    }
}
