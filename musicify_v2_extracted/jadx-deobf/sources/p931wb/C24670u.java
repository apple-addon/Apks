package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p161Hb.C1934v;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24670u implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84128a;

    /* JADX INFO: renamed from: wb.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            C10085x c10085x = C10085x.f36819a;
            if (mapM31180a != null) {
                Object obj = mapM31180a.get("kind");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (C19981l.m26521c((String) obj, "purchase")) {
                    Object obj2 = mapM31180a.get("buyParams");
                    String str = (String) (obj2 instanceof String ? obj2 : null);
                    if (str != null) {
                        return C0354c.m568l(new C24670u(str));
                    }
                }
            }
            return c10085x;
        }
    }

    public C24670u(String str) {
        this.f84128a = str;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        c25081a.f85583a.setBody(C1934v.m3223a(this.f84128a));
        return InterfaceC25084d.a.ReExecute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24670u.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.PurchaseAction");
        return C19981l.m26521c(this.f84128a, ((C24670u) obj).f84128a);
    }

    public final int hashCode() {
        return this.f84128a.hashCode();
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.Purchase;
    }
}
