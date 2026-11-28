package Ta;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5328d;
import p446w0.C6505u0;
import p446w0.N4;
import p446w0.T4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21243d;

    public /* synthetic */ V(Serializable serializable, Object obj, int i10, int i11) {
        this.f21240a = i11;
        this.f21242c = serializable;
        this.f21243d = obj;
        this.f21241b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f21243d;
        Object obj4 = this.f21242c;
        int i10 = this.f21241b;
        switch (this.f21240a) {
            case 0:
                ((Integer) obj2).getClass();
                p308oi.a aVar = (p308oi.a) obj4;
                a0.a(aVar, (AbstractC2383h) obj3, i10, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                return Unit.f62964a;
            case 1:
                ((Integer) obj2).intValue();
                Va.u.d((Pair) obj4, (r) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                return Unit.f62964a;
            case 2:
                return SMSInputKt.SMSInputError$lambda$1((String) obj4, (O0.i) obj3, i10, (InterfaceC6988n) obj, ((Integer) obj2).intValue());
            case 3:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                kotlin.jvm.internal.l.g(list, "list");
                ((C5328d) obj4).f63900i.invoke(Integer.valueOf(i10), (Relationship) obj3, list.get(iIntValue), num);
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                H0.h hVar = C6505u0.f79792a;
                T4.a((N4) obj4, (O0.i) obj3, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ V(C5328d c5328d, int i10, Relationship relationship) {
        this.f21240a = 3;
        this.f21242c = c5328d;
        this.f21241b = i10;
        this.f21243d = relationship;
    }

    public /* synthetic */ V(p308oi.a aVar, AbstractC2383h abstractC2383h, int i10, int i11) {
        this.f21240a = 0;
        this.f21242c = aVar;
        this.f21243d = abstractC2383h;
        this.f21241b = i10;
    }

    public /* synthetic */ V(N4 n10, O0.i iVar, int i10) {
        this.f21240a = 4;
        H0.h hVar = C6505u0.f79792a;
        this.f21242c = n10;
        this.f21243d = iVar;
        this.f21241b = i10;
    }
}
