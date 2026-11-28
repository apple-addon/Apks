package com.apple.mediaservices.amsuikit.utils;

import Fj.e;
import Fj.t;
import Gj.A;
import S.z1;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"extractResourceType", "Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HTTPResourceTypeKt {
    public static final HTTPResourceType extractResourceType(HTTPResponse response) {
        Object next;
        l.g(response, "response");
        String str = (String) t.E(response.getHeader(AppleHeaderName.ContentType));
        if (str == null) {
            return new HTTPResourceType(null, null);
        }
        List listA0 = A.a0(str, new String[]{";"}, 6);
        String str2 = (String) v.e0(0, listA0);
        e.a aVar = new e.a(t.I(t.A(v.Q(listA0), 1), new z1(5)));
        do {
            if (!aVar.hasNext()) {
                next = null;
                break;
            }
            next = aVar.next();
        } while (!l.c(((Pair) next).getFirst(), "charset"));
        Pair pair = (Pair) next;
        return new HTTPResourceType(str2, pair != null ? (String) pair.getSecond() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair extractResourceType$lambda$2(String it) {
        l.g(it, "it");
        List listA0 = A.a0(it, new String[]{"="}, 6);
        if (listA0.size() <= 0) {
            return null;
        }
        String string = A.k0((String) listA0.get(0)).toString();
        if (1 < listA0.size()) {
            return new Pair(string, A.k0((String) listA0.get(1)).toString());
        }
        return null;
    }
}
