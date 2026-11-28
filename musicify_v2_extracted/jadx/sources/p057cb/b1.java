package p057cb;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p132g0.u;
import p242la.C5328d;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36938a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36941d;

    public /* synthetic */ b1(i iVar, h hVar, int i10) {
        this.f36939b = iVar;
        this.f36941d = hVar;
        this.f36940c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36938a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(this.f36940c | 1);
                a aVar = (a) this.f36941d;
                d1.b(iM, (i) this.f36939b, aVar, (InterfaceC6988n) obj);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM2 = o.m(this.f36940c | 1);
                h hVar = (h) this.f36941d;
                u.a((i) this.f36939b, hVar, (InterfaceC6988n) obj, iM2);
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                l.g(list, "list");
                ((C5328d) this.f36941d).f63900i.invoke(Integer.valueOf(this.f36940c), (Relationship) this.f36939b, list.get(iIntValue), num);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ b1(C5328d c5328d, int i10, Relationship relationship) {
        this.f36941d = c5328d;
        this.f36940c = i10;
        this.f36939b = relationship;
    }

    public /* synthetic */ b1(a aVar, i iVar, int i10) {
        this.f36941d = aVar;
        this.f36939b = iVar;
        this.f36940c = i10;
    }
}
