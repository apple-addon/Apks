package p476xb;

import F3.m;
import Gj.A;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final Map<String, Object> a(Response response) {
        String strContentType;
        if (!l.c(response.getBodyStream(), Response.INSTANCE.getEmptyStream()) && response.getBody().length == 0 && (strContentType = response.contentType()) != null && (A.F(strContentType, "xml", false) || A.F(strContentType, "json", false) || A.F(strContentType, "plist", false))) {
            response.setBody(m.G(response.getBodyStream()));
            response.setBodyStream(new ByteArrayInputStream(response.getBody()));
        }
        try {
            return Pb.e.e(new ByteArrayInputStream(response.getBody()));
        } catch (Exception unused) {
            List<d.b> list = h.f83749a;
            List<d.b> list2 = h.f83749a;
            return null;
        }
    }
}
