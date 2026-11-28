package p011a9;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p242la.C5328d;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28907a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28910d;

    public /* synthetic */ q(i iVar, h hVar, int i10, int i11) {
        this.f28909c = iVar;
        this.f28910d = hVar;
        this.f28908b = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28907a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(49);
                h hVar = (h) this.f28910d;
                int i10 = this.f28908b;
                s.a((i) this.f28909c, hVar, (InterfaceC6988n) obj, iM, i10);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                List list = (List) obj2;
                l.g(list, "list");
                ((C5328d) this.f28909c).f63899h.k("FEATURED_CONTENT", (String) this.f28910d, list, Integer.valueOf(this.f28908b), num);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ q(C5328d c5328d, String str, int i10) {
        this.f28909c = c5328d;
        this.f28910d = str;
        this.f28908b = i10;
    }
}
