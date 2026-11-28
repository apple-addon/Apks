package Ei;

import Hi.AbstractC1211j;
import Nj.C1709l;
import Vi.C2611h;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import java.util.List;
import kotlin.Unit;
import p348qj.C6251n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3404b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f3403a = i10;
        this.f3404b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        switch (this.f3403a) {
            case 0:
                H.a aVar = (H.a) obj;
                kotlin.jvm.internal.l.g(aVar, "<destruct>");
                p087dj.b bVar = aVar.f3409a;
                if (bVar.f56895c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + bVar);
                }
                p087dj.b bVarE = bVar.e();
                List<Integer> list = aVar.f3410b;
                H h3 = (H) this.f3404b;
                InterfaceC1074g interfaceC1074gA = bVarE != null ? h3.a(bVarE, p042bi.v.V(list, 1)) : (InterfaceC1074g) ((tj.c.k) h3.f3407c).invoke(bVar.f56893a);
                boolean zG = bVar.g();
                p408tj.c cVar = h3.f3405a;
                p087dj.f fVarF = bVar.f();
                Integer num = (Integer) p042bi.v.d0(list);
                return new H.b(cVar, interfaceC1074gA, fVarF, zG, num != null ? num.intValue() : 0);
            case 1:
                p426uj.o0 o0Var = (p426uj.o0) obj;
                kotlin.jvm.internal.l.d(o0Var);
                if (p133g1.c.l(o0Var)) {
                    z10 = false;
                } else {
                    InterfaceC1075h interfaceC1075hD = o0Var.n0().d();
                    if (!(interfaceC1075hD instanceof g0) || kotlin.jvm.internal.l.c(((g0) interfaceC1075hD).d(), (AbstractC1211j) this.f3404b)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                Vi.Z.a.C0253a function = (Vi.Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Vi.Q.f24269b;
                function.a((String) this.f3404b, c2611h, c2611h);
                function.c(p249lj.c.BOOLEAN);
                return Unit.f62964a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                C6251n c6251n = ((p348qj.N) this.f3404b).f74411a;
                p087dj.b bVarA = p348qj.F.a(c6251n.f74462b, iIntValue);
                if (!bVarA.f56895c) {
                    D d10 = c6251n.f74461a.f74442b;
                    kotlin.jvm.internal.l.g(d10, "<this>");
                    InterfaceC1075h interfaceC1075hB = C1087u.b(d10, bVarA);
                    if (interfaceC1075hB instanceof f0) {
                        return (f0) interfaceC1075hB;
                    }
                }
                return null;
            default:
                MediaRemoteMessageProtobuf receivedMsg = (MediaRemoteMessageProtobuf) obj;
                kotlin.jvm.internal.l.g(receivedMsg, "receivedMsg");
                ((C1709l) this.f3404b).resumeWith(receivedMsg);
                return Unit.f62964a;
        }
    }
}
