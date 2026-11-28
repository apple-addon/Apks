package p525Z7;

import com.apple.android.music.common.C11497D0;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p174I3.C2248v;

/* JADX INFO: renamed from: Z7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8244c implements InterfaceC25929o<Map<String, CollectionItemView>> {

    /* JADX INFO: renamed from: a */
    public InterfaceC0136b f28634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f28635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8245d.a f28636c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f28637d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f28638e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2248v f28639f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC8245d f28640g;

    public C8244c(AbstractC8245d abstractC8245d, ArrayList arrayList, AbstractC8245d.a aVar, int i10, int i11, C2248v c2248v) {
        this.f28640g = abstractC8245d;
        this.f28635b = arrayList;
        this.f28636c = aVar;
        this.f28637d = i10;
        this.f28638e = i11;
        this.f28639f = c2248v;
    }

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public final void mo1545a(InterfaceC0136b interfaceC0136b) {
        this.f28634a = interfaceC0136b;
    }

    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable th2) {
        try {
            C11497D0 c11497d0 = new C11497D0();
            c11497d0.f41620a = this.f28639f;
            c11497d0.m15767a().accept(th2);
        } catch (Throwable unused) {
        }
        this.f28636c.mo3616b(this.f28640g.mo10789r(this.f28637d, this.f28638e, Collections.EMPTY_LIST));
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(Object obj) throws Exception {
        Map map = (Map) obj;
        ArrayList arrayList = this.f28635b;
        AbstractC8245d abstractC8245d = this.f28640g;
        try {
            abstractC8245d.getClass();
            for (String str : map.keySet()) {
                CollectionItemView collectionItemView = (CollectionItemView) map.get(str);
                HashMap<String, CollectionItemView> map2 = abstractC8245d.f28644e;
                map2.put(str, collectionItemView);
                map2.put(AbstractC8245d.m10779k(collectionItemView), collectionItemView);
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.removeAll(map.keySet());
            AbstractC8245d.m10778i(abstractC8245d, abstractC8245d.f28642c, arrayList2);
            this.f28636c.mo3616b(abstractC8245d.mo10789r(this.f28637d, this.f28638e, abstractC8245d.m10788q(arrayList)));
            this.f28634a.dispose();
        } catch (Exception e10) {
            InterfaceC0136b interfaceC0136b = this.f28634a;
            if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
                throw e10;
            }
        }
    }
}
