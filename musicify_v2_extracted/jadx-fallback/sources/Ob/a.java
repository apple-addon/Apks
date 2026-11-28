package Ob;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Ob.c {
    @Override // Ob.c
    public final java.lang.String a(p243lb.a r3) {
            r2 = this;
            r3.b()
            r3.l()
            r3.h()
            java.lang.String r2 = android.os.Build.VERSION.RELEASE
            java.lang.String r0 = "RELEASE"
            kotlin.jvm.internal.l.f(r2, r0)
            int r1 = r2.length()
            if (r1 <= 0) goto L23
            r3.h()
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "Music/7.0.3 Android/"
            java.lang.String r2 = r0.concat(r2)
            goto L25
        L23:
            java.lang.String r2 = "Music/7.0.3"
        L25:
            java.lang.String r0 = r3.c()
            int r0 = r0.length()
            if (r0 <= 0) goto L39
            java.lang.String r0 = r3.c()
            java.lang.String r1 = " model/"
            java.lang.String r2 = J3.C1334e.a(r2, r1, r0)
        L39:
            boolean r0 = r3.m()
            if (r0 == 0) goto L4f
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r1 = android.os.Build.MANUFACTURER
            if (r0 != 0) goto L49
            kotlin.jvm.internal.l.d(r1)
            r0 = r1
        L49:
            java.lang.String r1 = " brand/"
            java.lang.String r2 = J3.C1334e.a(r2, r1, r0)
        L4f:
            r3.k()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " build/1626"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            lb.b r3 = D1.v.e()
            lb.b$b r3 = r3.h()
            com.apple.android.music.foothill.impl.c r3 = r3.f64310a
            int r3 = r3.a()
            if (r3 == 0) goto L8c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = " (dt:"
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
        L8c:
            return r2
    }
}
