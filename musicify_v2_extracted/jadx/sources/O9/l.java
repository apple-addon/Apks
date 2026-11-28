package O9;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p242la.f2;
import p308oi.p;
import p308oi.q;
import p456wa.y0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14861c;

    public /* synthetic */ l(int i10, int i11, Object obj, Object obj2) {
        this.f14859a = i11;
        this.f14860b = obj;
        this.f14861c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14859a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) ((F) this.f14861c).f62969a);
                ((q) this.f14860b).invoke(num, entitiesInShelf, bundle);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                f2.a((Concert) this.f14860b, (O0.i) this.f14861c, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(385);
                y0.b((O0.i.a) this.f14860b, (List) this.f14861c, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ l(q qVar, F f10) {
        this.f14859a = 0;
        this.f14860b = qVar;
        this.f14861c = f10;
    }
}
