package p438vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final java.lang.Object a(tb.c.a r6, java.lang.String r7, java.lang.String r8, p150gi.c r9) {
            r0 = 0
            r1 = 1
            boolean r2 = r9 instanceof p438vb.d
            if (r2 == 0) goto L15
            r2 = r9
            vb.d r2 = (p438vb.d) r2
            int r3 = r2.f77600d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f77600d = r3
            goto L1a
        L15:
            vb.d r2 = new vb.d
            r2.<init>(r9)
        L1a:
            java.lang.Object r9 = r2.f77599c
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f77600d
            if (r4 == 0) goto L34
            if (r4 != r1) goto L2c
            java.lang.String r8 = r2.f77598b
            tb.c$a r6 = r2.f77597a
            p020ai.r.b(r9)
            goto L46
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r9)
            vb.c r9 = p438vb.c.f77592a
            r2.f77597a = r6
            r2.f77598b = r8
            r2.f77600d = r1
            java.lang.Object r9 = r9.b(r7, r2)
            if (r9 != r3) goto L46
            return r3
        L46:
            java.lang.String r9 = (java.lang.String) r9
            if (r8 == 0) goto L5e
            if (r9 == 0) goto L57
            char[] r7 = new char[r1]
            r1 = 47
            r7[r0] = r1
            java.lang.String r7 = Gj.A.l0(r9, r7)
            goto L58
        L57:
            r7 = 0
        L58:
            java.lang.String r9 = "/"
            java.lang.String r9 = J3.C1334e.a(r7, r9, r8)
        L5e:
            if (r9 == 0) goto L63
            r6.f(r9)
        L63:
            r6.f76190b = r0
            r6.f76191c = r0
            r6.f76192d = r0
            java.lang.String r7 = "X-MMe-Client-Info"
            java.lang.String r8 = b()
            r6.c(r7, r8)
            java.util.Locale r7 = java.util.Locale.getDefault()
            java.lang.String r7 = r7.getCountry()
            if (r7 == 0) goto L82
            int r8 = r7.length()
            if (r8 != 0) goto L84
        L82:
            java.lang.String r7 = "US"
        L84:
            java.lang.String r8 = "X-MMe-Country"
            r6.c(r8, r7)
            java.lang.String r7 = c()
            java.lang.String r8 = "Accept-Language"
            r6.c(r8, r7)
            return r6
    }

    public static final java.lang.String b() {
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.d()
            if (r0 != 0) goto Lc
            java.lang.String r0 = ""
        Lc:
            java.lang.String r1 = android.os.Build.VERSION.RELEASE
            java.lang.String r2 = "<"
            java.lang.String r3 = "><Android; "
            java.lang.String r4 = ";441323.1><com.apple.android.music>"
            java.lang.String r0 = J3.C1344j.e(r2, r0, r3, r1, r4)
            return r0
    }

    public static final java.lang.String c() {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "_"
            java.lang.String r2 = "-"
            java.lang.String r0 = Gj.w.B(r0, r1, r2)
            return r0
    }

    public static final void d(tb.c.a r4, java.lang.String r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "authToken"
            kotlin.jvm.internal.l.g(r5, r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L53
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ":"
            r2.append(r0)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r5 = r5.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r0 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Basic "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "Authorization"
            r4.c(r0, r5)
        L53:
            return
    }
}
