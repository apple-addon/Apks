package p303O9;

import android.os.Bundle;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20238f2;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p930wa.C24644y0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4420l implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15048a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15049b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15050c;

    public /* synthetic */ C4420l(int i10, int i11, Object obj, Object obj2) {
        this.f15048a = i11;
        this.f15049b = obj;
        this.f15050c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15048a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) ((C19964F) this.f15050c).f64587a);
                ((InterfaceC21238q) this.f15049b).invoke(num, entitiesInShelf, bundle);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C20238f2.m26745a((Concert) this.f15049b, (InterfaceC4280i) this.f15050c, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(385);
                C24644y0.m30680b((InterfaceC4280i.a) this.f15049b, (List) this.f15050c, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C4420l(InterfaceC21238q interfaceC21238q, C19964F c19964f) {
        this.f15048a = 0;
        this.f15049b = interfaceC21238q;
        this.f15050c = c19964f;
    }
}
