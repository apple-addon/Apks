package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Map;
import p035Bd.C0354c;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24658i implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public Map<?, ?> f84103a;

    /* JADX INFO: renamed from: b */
    public Double f84104b;

    /* JADX INFO: renamed from: c */
    public String f84105c;

    /* JADX INFO: renamed from: wb.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            Object obj = mapM31180a != null ? mapM31180a.get("DelayedGoto") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(TtmlNode.TAG_BODY) : null;
            Map<?, ?> map2 = obj2 instanceof Map ? (Map) obj2 : null;
            Object obj3 = map != null ? map.get("delay") : null;
            Double d10 = obj3 instanceof Double ? (Double) obj3 : null;
            Object obj4 = map != null ? map.get("apnsToken") : null;
            String str = obj4 instanceof String ? (String) obj4 : null;
            boolean z10 = (map != null ? map.get("url") : null) instanceof String;
            if (map == null) {
                return C10085x.f36819a;
            }
            C24658i c24658i = new C24658i();
            c24658i.f84103a = map2;
            c24658i.f84104b = d10;
            c24658i.f84105c = str;
            return C0354c.m568l(c24658i);
        }
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) throws InterruptedException {
        if (this.f84105c != null) {
            Double d10 = this.f84104b;
            Thread.sleep(d10 != null ? (long) d10.doubleValue() : 30L);
        }
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.DelayedGoto;
    }
}
