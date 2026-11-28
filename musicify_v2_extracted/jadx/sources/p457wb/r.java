package p457wb;

import Nj.C1709l;
import Vi.C2617n;
import com.apple.android.music.library3.W;
import com.apple.android.music.utils.S;
import kotlin.jvm.internal.l;
import p150gi.c;
import p476xb.a;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82282b = r.class.getSimpleName();

    public r(String str) {
        this.f82281a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p476xb.d
    public final Object a(a aVar, c cVar) throws Throwable {
        p pVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f82278d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f82278d = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object objR = pVar.f82276b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = pVar.f82278d;
        if (i11 == 0) {
            p020ai.r.b(objR);
            Oc.c.h().e();
            pVar.f82275a = this;
            pVar.f82278d = 1;
            C1709l c1709l = new C1709l(1, W.c(pVar));
            c1709l.s();
            c1709l.u(new C2617n(this, 1));
            com.apple.android.music.utils.W.a(new S(this.f82281a, new q(this, c1709l)));
            objR = c1709l.r();
            if (objR == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = pVar.f82275a;
            p020ai.r.b(objR);
        }
        d.a aVar3 = (d.a) objR;
        String str = this.f82282b;
        return aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!r.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction");
        return l.c(this.f82281a, ((r) obj).f82281a);
    }

    public final int hashCode() {
        return this.f82281a.hashCode();
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.OpenCommerceURL;
    }
}
