package p457wb;

import Bd.c;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import p042bi.x;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<?, ?> f82259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Double f82260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f82261c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map<String, Object> mapA = e.a(response);
            Object obj = mapA != null ? mapA.get("DelayedGoto") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(TtmlNode.TAG_BODY) : null;
            Map<?, ?> map2 = obj2 instanceof Map ? (Map) obj2 : null;
            Object obj3 = map != null ? map.get("delay") : null;
            Double d10 = obj3 instanceof Double ? (Double) obj3 : null;
            Object obj4 = map != null ? map.get("apnsToken") : null;
            String str = obj4 instanceof String ? (String) obj4 : null;
            boolean z10 = (map != null ? map.get("url") : null) instanceof String;
            if (map == null) {
                return x.f36258a;
            }
            i iVar = new i();
            iVar.f82259a = map2;
            iVar.f82260b = d10;
            iVar.f82261c = str;
            return c.l(iVar);
        }
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) throws InterruptedException {
        if (this.f82261c != null) {
            Double d10 = this.f82260b;
            Thread.sleep(d10 != null ? (long) d10.doubleValue() : 30L);
        }
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.DelayedGoto;
    }
}
