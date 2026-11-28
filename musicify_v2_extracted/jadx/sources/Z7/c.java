package Z7;

import I3.C1300v;
import com.apple.android.music.common.D0;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements o<Map<String, CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ah.b f28232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f28233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.a f28234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1300v f28237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f28238g;

    public c(d dVar, ArrayList arrayList, d.a aVar, int i10, int i11, C1300v c1300v) {
        this.f28238g = dVar;
        this.f28233b = arrayList;
        this.f28234c = aVar;
        this.f28235d = i10;
        this.f28236e = i11;
        this.f28237f = c1300v;
    }

    @Override // p522zh.o
    public final void a(Ah.b bVar) {
        this.f28232a = bVar;
    }

    @Override // p522zh.o
    public final void onError(Throwable th2) {
        try {
            D0 d10 = new D0();
            d10.f40435a = this.f28237f;
            d10.a().accept(th2);
        } catch (Throwable unused) {
        }
        this.f28234c.b(this.f28238g.r(this.f28235d, this.f28236e, Collections.EMPTY_LIST));
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(Object obj) throws Exception {
        Map map = (Map) obj;
        ArrayList arrayList = this.f28233b;
        d dVar = this.f28238g;
        try {
            dVar.getClass();
            for (String str : map.keySet()) {
                CollectionItemView collectionItemView = (CollectionItemView) map.get(str);
                HashMap<String, CollectionItemView> map2 = dVar.f28242e;
                map2.put(str, collectionItemView);
                map2.put(d.k(collectionItemView), collectionItemView);
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.removeAll(map.keySet());
            d.i(dVar, dVar.f28240c, arrayList2);
            this.f28234c.b(dVar.r(this.f28235d, this.f28236e, dVar.q(arrayList)));
            this.f28232a.dispose();
        } catch (Exception e10) {
            Ah.b bVar = this.f28232a;
            if (bVar != null && !bVar.e()) {
                throw e10;
            }
        }
    }
}
