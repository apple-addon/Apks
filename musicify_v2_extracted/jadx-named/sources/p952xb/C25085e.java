package p952xb;

import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p149Gj.C1708A;
import p326Pb.C4603e;

/* JADX INFO: renamed from: xb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25085e {
    /* JADX INFO: renamed from: a */
    public static final Map<String, Object> m31180a(Response response) {
        String strContentType;
        if (!C19981l.m26521c(response.getBodyStream(), Response.INSTANCE.getEmptyStream()) && response.getBody().length == 0 && (strContentType = response.contentType()) != null && (C1708A.m2849F(strContentType, "xml", false) || C1708A.m2849F(strContentType, "json", false) || C1708A.m2849F(strContentType, "plist", false))) {
            response.setBody(C1255m.m2182G(response.getBodyStream()));
            response.setBodyStream(new ByteArrayInputStream(response.getBody()));
        }
        try {
            return C4603e.m6904e(new ByteArrayInputStream(response.getBody()));
        } catch (Exception unused) {
            List<InterfaceC25084d.b> list = C25088h.f85603a;
            List<InterfaceC25084d.b> list2 = C25088h.f85603a;
            return null;
        }
    }
}
