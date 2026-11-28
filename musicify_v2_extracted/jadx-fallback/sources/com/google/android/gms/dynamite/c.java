package com.google.android.gms.dynamite;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.gms.dynamite.DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0629b a(android.content.Context r2, java.lang.String r3, com.google.android.gms.dynamite.DynamiteModule.b.a r4) throws com.google.android.gms.dynamite.DynamiteModule.a {
            r1 = this;
            com.google.android.gms.dynamite.DynamiteModule$b$b r1 = new com.google.android.gms.dynamite.DynamiteModule$b$b
            r1.<init>()
            int r0 = r4.b(r2, r3)
            r1.f52857a = r0
            r0 = 1
            int r2 = r4.a(r2, r3, r0)
            r1.f52858b = r2
            int r3 = r1.f52857a
            if (r3 != 0) goto L1b
            r3 = 0
            if (r2 != 0) goto L1b
            r0 = r3
            goto L1e
        L1b:
            if (r3 < r2) goto L1e
            r0 = -1
        L1e:
            r1.f52859c = r0
            return r1
    }
}
