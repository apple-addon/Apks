package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"replaceCookie", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BagConfigKt {
    public static final java.lang.String replaceCookie(java.lang.String r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "{"
            r1 = 0
            r2 = 6
            int r3 = Gj.A.O(r10, r0, r1, r1, r2)
            r4 = -1
            if (r3 == r4) goto L7f
            java.lang.String r3 = "}"
            int r5 = Gj.A.O(r10, r3, r1, r1, r2)
            if (r5 != r4) goto L19
            goto L7f
        L19:
            java.lang.String r4 = Gj.A.e0(r10, r0)
            java.lang.String r4 = Gj.A.i0(r4, r3)
            java.lang.String r5 = "$"
            java.lang.String r6 = Gj.A.i0(r4, r5)
            java.lang.String r7 = Gj.A.e0(r4, r5)
            java.lang.String r7 = Gj.A.e0(r7, r5)
            java.lang.String r4 = Gj.A.e0(r4, r5)
            java.lang.String r4 = Gj.A.i0(r4, r5)
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r5 = r5.e()
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            long r8 = r8.dsid()
            com.apple.android.music.storeapi.model.Cookie r5 = r5.findCookieByName(r4, r8)
            if (r5 == 0) goto L56
            java.lang.String r5 = r5.getValue()
            goto L57
        L56:
            r5 = 0
        L57:
            if (r5 == 0) goto L6b
            int r8 = r5.length()
            if (r8 != 0) goto L60
            goto L6b
        L60:
            int r4 = r4.length()
            if (r4 <= 0) goto L6b
            java.lang.String r4 = J3.C1334e.a(r6, r5, r7)
            goto L6d
        L6b:
            java.lang.String r4 = ""
        L6d:
            int r0 = Gj.A.O(r10, r0, r1, r1, r2)
            int r1 = Gj.A.O(r10, r3, r1, r1, r2)
            int r1 = r1 + 1
            java.lang.StringBuilder r10 = Gj.A.X(r10, r0, r1, r4)
            java.lang.String r10 = r10.toString()
        L7f:
            return r10
    }
}
