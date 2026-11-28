package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Map;
import p035Bd.C0354c;
import p713jb.C19484i;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24664o implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public boolean f84118a;

    /* JADX INFO: renamed from: wb.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            Object obj = mapM31180a != null ? mapM31180a.get("invalidate-url-bags") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool == null) {
                return C10085x.f36819a;
            }
            boolean zBooleanValue = bool.booleanValue();
            C24664o c24664o = new C24664o();
            c24664o.f84118a = zBooleanValue;
            return C0354c.m568l(c24664o);
        }
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        if (this.f84118a) {
            C19484i.f62639a.getClass();
            C19484i.m25839a();
        }
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.InvalidateURLBags;
    }
}
