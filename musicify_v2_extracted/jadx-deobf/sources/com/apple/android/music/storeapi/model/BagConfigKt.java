package com.apple.android.music.storeapi.model;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0002"}, m26487d2 = {"replaceCookie", "", "StoreApi_musicRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagConfigKt {
    public static final String replaceCookie(String str) {
        C19981l.m26525g(str, "<this>");
        if (C1708A.m2858O(str, "{", 0, false, 6) == -1 || C1708A.m2858O(str, "}", 0, false, 6) == -1) {
            return str;
        }
        String strM2878i0 = C1708A.m2878i0(C1708A.m2874e0(str, "{"), "}");
        String strM2878i1 = C1708A.m2878i0(strM2878i0, "$");
        String strM2874e0 = C1708A.m2874e0(C1708A.m2874e0(strM2878i0, "$"), "$");
        String strM2878i2 = C1708A.m2878i0(C1708A.m2874e0(strM2878i0, "$"), "$");
        Cookie cookieFindCookieByName = C0767v.m1394e().m26793e().findCookieByName(strM2878i2, C0767v.m1394e().m26791a().dsid());
        String value = cookieFindCookieByName != null ? cookieFindCookieByName.getValue() : null;
        return C1708A.m2867X(str, C1708A.m2858O(str, "{", 0, false, 6), C1708A.m2858O(str, "}", 0, false, 6) + 1, (value == null || value.length() == 0 || strM2878i2.length() <= 0) ? "" : C2495e.m3980a(strM2878i1, value, strM2874e0)).toString();
    }
}
