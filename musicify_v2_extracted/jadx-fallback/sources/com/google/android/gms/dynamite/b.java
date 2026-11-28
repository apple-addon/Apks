package com.google.android.gms.dynamite;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.gms.dynamite.DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0629b a(android.content.Context r3, java.lang.String r4, com.google.android.gms.dynamite.DynamiteModule.b.a r5) throws com.google.android.gms.dynamite.DynamiteModule.a {
            r2 = this;
            com.google.android.gms.dynamite.DynamiteModule$b$b r2 = new com.google.android.gms.dynamite.DynamiteModule$b$b
            r2.<init>()
            r0 = 1
            int r1 = r5.a(r3, r4, r0)
            r2.f52858b = r1
            if (r1 == 0) goto L11
            r2.f52859c = r0
            return r2
        L11:
            int r3 = r5.b(r3, r4)
            r2.f52857a = r3
            if (r3 == 0) goto L1c
            r3 = -1
            r2.f52859c = r3
        L1c:
            return r2
    }
}
