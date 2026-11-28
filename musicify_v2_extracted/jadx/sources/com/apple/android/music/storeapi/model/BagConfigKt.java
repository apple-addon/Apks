package com.apple.android.music.storeapi.model;

import D1.v;
import Gj.A;
import J3.C1334e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"replaceCookie", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BagConfigKt {
    public static final String replaceCookie(String str) {
        l.g(str, "<this>");
        if (A.O(str, "{", 0, false, 6) == -1 || A.O(str, "}", 0, false, 6) == -1) {
            return str;
        }
        String strI0 = A.i0(A.e0(str, "{"), "}");
        String strI1 = A.i0(strI0, "$");
        String strE0 = A.e0(A.e0(strI0, "$"), "$");
        String strI2 = A.i0(A.e0(strI0, "$"), "$");
        Cookie cookieFindCookieByName = v.e().e().findCookieByName(strI2, v.e().a().dsid());
        String value = cookieFindCookieByName != null ? cookieFindCookieByName.getValue() : null;
        return A.X(str, A.O(str, "{", 0, false, 6), A.O(str, "}", 0, false, 6) + 1, (value == null || value.length() == 0 || strI2.length() <= 0) ? "" : C1334e.a(strI1, value, strE0)).toString();
    }
}
