package com.apple.mediaservices.amsuikit.utils;

import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1456e;
import p128Fj.C1471t;
import p149Gj.C1708A;
import p377S.C5649z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m26487d2 = {"extractResourceType", "Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPResourceTypeKt {
    public static final HTTPResourceType extractResourceType(HTTPResponse response) {
        Object next;
        C19981l.m26525g(response, "response");
        String str = (String) C1471t.m2513E(response.getHeader(AppleHeaderName.ContentType));
        if (str == null) {
            return new HTTPResourceType(null, null);
        }
        List listM2870a0 = C1708A.m2870a0(str, new String[]{";"}, 6);
        String str2 = (String) C10083v.m14449e0(0, listM2870a0);
        C1456e.a aVar = new C1456e.a(C1471t.m2517I(C1471t.m2509A(C10083v.m14430Q(listM2870a0), 1), new C5649z1(5)));
        do {
            if (!aVar.hasNext()) {
                next = null;
                break;
            }
            next = aVar.next();
        } while (!C19981l.m26521c(((Pair) next).getFirst(), "charset"));
        Pair pair = (Pair) next;
        return new HTTPResourceType(str2, pair != null ? (String) pair.getSecond() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair extractResourceType$lambda$2(String it) {
        C19981l.m26525g(it, "it");
        List listM2870a0 = C1708A.m2870a0(it, new String[]{"="}, 6);
        if (listM2870a0.size() <= 0) {
            return null;
        }
        String string = C1708A.m2880k0((String) listM2870a0.get(0)).toString();
        if (1 < listM2870a0.size()) {
            return new Pair(string, C1708A.m2880k0((String) listM2870a0.get(1)).toString());
        }
        return null;
    }
}
