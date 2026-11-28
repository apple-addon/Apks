package com.google.android.gms.dynamite;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.gms.dynamite.DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0629b a(android.content.Context r4, java.lang.String r5, com.google.android.gms.dynamite.DynamiteModule.b.a r6) throws com.google.android.gms.dynamite.DynamiteModule.a {
            r3 = this;
            com.google.android.gms.dynamite.DynamiteModule$b$b r3 = new com.google.android.gms.dynamite.DynamiteModule$b$b
            r3.<init>()
            int r0 = r6.b(r4, r5)
            r3.f52857a = r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L16
            int r4 = r6.a(r4, r5, r2)
            r3.f52858b = r4
            goto L1c
        L16:
            int r4 = r6.a(r4, r5, r1)
            r3.f52858b = r4
        L1c:
            int r5 = r3.f52857a
            if (r5 != 0) goto L24
            if (r4 != 0) goto L25
            r1 = r2
            goto L28
        L24:
            r2 = r5
        L25:
            if (r2 < r4) goto L28
            r1 = -1
        L28:
            r3.f52859c = r1
            return r3
    }
}
