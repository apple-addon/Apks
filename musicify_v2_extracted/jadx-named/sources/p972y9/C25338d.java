package p972y9;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Objects;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p292Nj.C4101g;
import p625ei.C18311f;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19600u;
import p721jk.InterfaceC19601v;
import p783nk.C20911c;
import p805ok.C21259f;
import p896ub.C23438a;

/* JADX INFO: renamed from: y9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25338d implements InterfaceC19601v {

    /* JADX INFO: renamed from: y9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f86998a;

        /* JADX INFO: renamed from: b */
        public final String f86999b;

        public a(String str, String str2) {
            this.f86998a = str;
            this.f86999b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f86998a, aVar.f86998a) && C19981l.m26521c(this.f86999b, aVar.f86999b);
        }

        public final int hashCode() {
            String str = this.f86998a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f86999b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnisetteSignature(mid=");
            sb2.append(this.f86998a);
            sb2.append(", otp=");
            return C2446B.m3847a(sb2, this.f86999b, ")");
        }
    }

    static {
        C19965G.f64588a.mo26494b(C25338d.class).mo26515i();
    }

    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) {
        synchronized (this) {
            C19572A c19572a = c21259f.f69116e;
            System.currentTimeMillis();
            C19600u c19600u = c19572a.f62867a;
            C20911c c20911c = c21259f.f69115d;
            Objects.toString(c20911c != null ? c20911c.f67823f : null);
            C19575D c19575dMo26058b = c21259f.mo26058b(c19572a);
            boolean z10 = true;
            boolean z11 = C19575D.m25973b(AppleHeaderName.XAppleAmdAction, c19575dMo26058b) != null;
            if (C19575D.m25973b(AppleHeaderName.XAppleAmdData, c19575dMo26058b) == null) {
                z10 = false;
            }
            if (!z11 || !z10) {
                Objects.toString(c19575dMo26058b.f62887f);
                C19600u c19600u2 = c19575dMo26058b.f62882a.f62867a;
                System.currentTimeMillis();
                return c19575dMo26058b;
            }
            c19575dMo26058b.close();
            a aVar = (a) C4101g.m6222d(C18311f.f58862a, new C25340f(this, null));
            C19572A.a aVarM25962b = c19572a.m25962b();
            String str = aVar.f86998a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            aVarM25962b.m25963a(AppleHeaderName.XAppleAMDM, str);
            String str3 = aVar.f86999b;
            if (str3 != null) {
                str2 = str3;
            }
            aVarM25962b.m25963a(AppleHeaderName.XAppleAMD, str2);
            return c21259f.mo26058b(aVarM25962b.m25964b());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m31384b(AbstractC18775c abstractC18775c) {
        C25339e c25339e;
        Request request;
        if (abstractC18775c instanceof C25339e) {
            c25339e = (C25339e) abstractC18775c;
            int i10 = c25339e.f87003d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25339e.f87003d = i10 - Integer.MIN_VALUE;
            } else {
                c25339e = new C25339e(this, abstractC18775c);
            }
        } else {
            c25339e = new C25339e(this, abstractC18775c);
        }
        Object obj = c25339e.f87001b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25339e.f87003d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Request requestBuild = new Request.Builder().build();
            C23438a c23438a = new C23438a();
            c25339e.f87000a = requestBuild;
            c25339e.f87003d = 1;
            if (c23438a.mo29726a(requestBuild, c25339e) == enumC18475a) {
                return enumC18475a;
            }
            request = requestBuild;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            request = c25339e.f87000a;
            C8541r.m11034b(obj);
        }
        return new a(request.getHeaders().get(AppleHeaderName.XAppleAMDM), request.getHeaders().get(AppleHeaderName.XAppleAMD));
    }
}
