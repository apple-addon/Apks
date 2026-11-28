package Q1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final java.util.ArrayList a(java.util.ArrayList r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            int r1 = r4.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L1c
            java.lang.Object r3 = r4.get(r2)
            if (r3 == 0) goto L19
            r0.add(r3)
        L19:
            int r2 = r2 + 1
            goto Le
        L1c:
            return r0
    }

    public static java.lang.String b(java.util.List r6, java.lang.String r7, I.U0 r8, int r9) {
            r0 = r9 & 1
            if (r0 == 0) goto L6
            java.lang.String r7 = ", "
        L6:
            r0 = r9 & 2
            java.lang.String r1 = ""
            if (r0 == 0) goto Le
            r0 = r1
            goto L10
        Le:
            java.lang.String r0 = "[\n\t"
        L10:
            r2 = r9 & 4
            if (r2 == 0) goto L15
            goto L17
        L15:
            java.lang.String r1 = "\n]"
        L17:
            r9 = r9 & 32
            if (r9 == 0) goto L1c
            r8 = 0
        L1c:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r2 = 0
            r3 = r2
        L2d:
            if (r2 >= r0) goto L6b
            java.lang.Object r4 = r6.get(r2)
            r5 = 1
            int r3 = r3 + r5
            if (r3 <= r5) goto L3a
            r9.append(r7)
        L3a:
            if (r8 == 0) goto L46
            java.lang.Object r4 = r8.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r9.append(r4)
            goto L68
        L46:
            if (r4 != 0) goto L49
            goto L4b
        L49:
            boolean r5 = r4 instanceof java.lang.CharSequence
        L4b:
            if (r5 == 0) goto L53
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r9.append(r4)
            goto L68
        L53:
            boolean r5 = r4 instanceof java.lang.Character
            if (r5 == 0) goto L61
            java.lang.Character r4 = (java.lang.Character) r4
            char r4 = r4.charValue()
            r9.append(r4)
            goto L68
        L61:
            java.lang.String r4 = r4.toString()
            r9.append(r4)
        L68:
            int r2 = r2 + 1
            goto L2d
        L6b:
            r9.append(r1)
            java.lang.String r6 = r9.toString()
            return r6
    }

    public static final java.lang.Void c(java.lang.String r1) {
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r1)
            throw r0
    }

    public static final void d(java.lang.String r1) {
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r1)
            throw r0
    }
}
