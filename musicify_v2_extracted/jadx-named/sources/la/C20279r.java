package la;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.replayinapp.C14512e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p897uc.C23450G;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20279r implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65778a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65779b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f65780c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f65781d;

    public /* synthetic */ C20279r(int i10, int i11, Object obj, Object obj2) {
        this.f65778a = i11;
        this.f65780c = obj;
        this.f65781d = obj2;
        this.f65779b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f65778a) {
            case 0:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) this.f65780c).f65534i.invoke(Integer.valueOf(this.f65779b), (Relationship) this.f65781d, list.get(iIntValue), num);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iM16738m = C13017o.m16738m(this.f65779b | 1);
                C20274p0.m26759b((C20704w) this.f65780c, (C20223c) this.f65781d, (InterfaceC25604n) obj, iM16738m);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(7);
                String str = (String) this.f65781d;
                int i10 = this.f65779b;
                C23450G.m29733e((ArrayList) this.f65780c, str, (InterfaceC25604n) obj, iM16738m2, i10);
                break;
            default:
                ((Integer) obj2).intValue();
                int iM16738m3 = C13017o.m16738m(this.f65779b | 1);
                C14512e.m18816b((MediaEntity) this.f65780c, (InterfaceC21222a) this.f65781d, (InterfaceC25604n) obj, iM16738m3);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C20279r(ArrayList arrayList, String str, int i10, int i11) {
        this.f65778a = 2;
        this.f65780c = arrayList;
        this.f65781d = str;
        this.f65779b = i11;
    }

    public /* synthetic */ C20279r(C20227d c20227d, int i10, Relationship relationship) {
        this.f65778a = 0;
        this.f65780c = c20227d;
        this.f65779b = i10;
        this.f65781d = relationship;
    }
}
