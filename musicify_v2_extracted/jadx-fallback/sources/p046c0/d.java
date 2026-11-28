package p046c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final void a(p068d0.a r14, android.content.Context r15, boolean r16, java.lang.CharSequence r17, long r18) {
            boolean r0 = p507z1.W.d(r18)
            if (r0 != 0) goto L5e
            int r0 = r17.length()
            if (r0 != 0) goto Ld
            goto L5e
        Ld:
            android.content.pm.PackageManager r0 = r15.getPackageManager()
            I.J0 r1 = p046c0.b.f36358a
            java.lang.Object r1 = r1.invoke(r15)
            java.util.List r1 = (java.util.List) r1
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L20
            goto L5e
        L20:
            r14.a()
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L2c:
            if (r4 >= r2) goto L5b
            java.lang.Object r5 = r1.get(r4)
            r8 = r5
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            e0.a r5 = new e0.a
            r5.<init>(r4)
            java.lang.CharSequence r6 = r8.loadLabel(r0)
            java.lang.String r13 = r6.toString()
            c0.c r6 = new c0.c
            r7 = r15
            r9 = r16
            r10 = r17
            r11 = r18
            r6.<init>(r7, r8, r9, r10, r11)
            e0.d r7 = new e0.d
            r7.<init>(r5, r13, r3, r6)
            F.H<e0.b> r5 = r14.f56508a
            r5.g(r7)
            int r4 = r4 + 1
            goto L2c
        L5b:
            r14.a()
        L5e:
            return
    }
}
