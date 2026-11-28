package p057cb;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p242la.C5328d;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36711a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36714d;

    public /* synthetic */ H(C5328d c5328d, int i10, Relationship relationship) {
        this.f36713c = c5328d;
        this.f36712b = i10;
        this.f36714d = relationship;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36711a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(this.f36712b | 1);
                a aVar = (a) this.f36713c;
                L.d(iM, (i) this.f36714d, aVar, (InterfaceC6988n) obj);
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                l.g(list, "list");
                ((C5328d) this.f36713c).f63900i.invoke(Integer.valueOf(this.f36712b), (Relationship) this.f36714d, list.get(iIntValue), num);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ H(a aVar, i iVar, int i10) {
        this.f36713c = aVar;
        this.f36714d = iVar;
        this.f36712b = i10;
    }
}
