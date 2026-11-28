package p931wb;

import android.net.Uri;
import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24661l implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84111a;

    /* JADX INFO: renamed from: wb.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            Object obj = mapM31180a != null ? mapM31180a.get("action") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get("kind") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map != null ? map.get("url") : null;
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (!C19981l.m26521c(str, "Goto") || str2 == null) {
                return C10085x.f36819a;
            }
            return C1708A.m2849F(str2, "finance-app", false) ? C0354c.m568l(new C24667r(str2)) : C0354c.m568l(new C24661l(str2));
        }
    }

    public C24661l() {
        this(null);
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        Uri uri;
        String str = this.f84111a;
        if (str != null && (uri = Uri.parse(str)) != null) {
            Objects.toString(c25081a.f85583a.getUri());
            uri.toString();
            Request request = c25081a.f85583a;
            request.setUri(uri);
            request.getHeaders().remove("host");
            InterfaceC25084d.a aVar = InterfaceC25084d.a.ReExecute;
            if (aVar != null) {
                return aVar;
            }
        }
        return InterfaceC25084d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24661l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToAction");
        return C19981l.m26521c(this.f84111a, ((C24661l) obj).f84111a);
    }

    public final int hashCode() {
        String str = this.f84111a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.GoTo;
    }

    public C24661l(String str) {
        this.f84111a = str;
    }
}
