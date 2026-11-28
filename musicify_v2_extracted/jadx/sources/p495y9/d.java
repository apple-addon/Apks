package p495y9;

import J3.B;
import Nj.C1699g;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.Objects;
import jk.A;
import jk.D;
import jk.u;
import jk.v;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import nk.c;
import ok.f;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements v {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f85106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f85107b;

        public a(String str, String str2) {
            this.f85106a = str;
            this.f85107b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f85106a, aVar.f85106a) && l.c(this.f85107b, aVar.f85107b);
        }

        public final int hashCode() {
            String str = this.f85106a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f85107b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnisetteSignature(mid=");
            sb2.append(this.f85106a);
            sb2.append(", otp=");
            return B.a(sb2, this.f85107b, ")");
        }
    }

    static {
        G.f62970a.b(d.class).i();
    }

    @Override // jk.v
    public final D a(f fVar) {
        synchronized (this) {
            A a10 = fVar.f67438e;
            System.currentTimeMillis();
            u uVar = a10.f61278a;
            c cVar = fVar.f67437d;
            Objects.toString(cVar != null ? cVar.f66162f : null);
            D dB = fVar.b(a10);
            boolean z10 = true;
            boolean z11 = D.b(AppleHeaderName.XAppleAmdAction, dB) != null;
            if (D.b(AppleHeaderName.XAppleAmdData, dB) == null) {
                z10 = false;
            }
            if (!z11 || !z10) {
                Objects.toString(dB.f61298f);
                u uVar2 = dB.f61293a.f61278a;
                System.currentTimeMillis();
                return dB;
            }
            dB.close();
            a aVar = (a) C1699g.d(p108ei.f.f57341a, new f(this, null));
            A.a aVarB = a10.b();
            String str = aVar.f85106a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            aVarB.a(AppleHeaderName.XAppleAMDM, str);
            String str3 = aVar.f85107b;
            if (str3 != null) {
                str2 = str3;
            }
            aVarB.a(AppleHeaderName.XAppleAMD, str2);
            return fVar.b(aVarB.b());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p150gi.c cVar) {
        e eVar;
        Request request;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f85111d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f85111d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f85109b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f85111d;
        if (i11 == 0) {
            r.b(obj);
            Request requestBuild = new Request.Builder().build();
            p420ub.a aVar2 = new p420ub.a();
            eVar.f85108a = requestBuild;
            eVar.f85111d = 1;
            if (aVar2.a(requestBuild, eVar) == aVar) {
                return aVar;
            }
            request = requestBuild;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            request = eVar.f85108a;
            r.b(obj);
        }
        return new a(request.getHeaders().get(AppleHeaderName.XAppleAMDM), request.getHeaders().get(AppleHeaderName.XAppleAMD));
    }
}
