package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements java.util.function.Function {
    @Override // java.util.function.Function
    public final java.lang.Object apply(java.lang.Object r4) {
            r3 = this;
            java.util.List r4 = (java.util.List) r4
            L4.f r3 = new L4.f
            r3.<init>()
            r4.sort(r3)
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            r3.<init>()
            java.util.Iterator r0 = r4.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            B3.a r1 = (B3.a) r1
            int r2 = r3.length()
            if (r2 <= 0) goto L2a
            java.lang.String r2 = "\n"
            r3.append(r2)
        L2a:
            java.lang.CharSequence r1 = r1.f834a
            r3.append(r1)
            goto L13
        L30:
            r0 = 1
            java.lang.Object r4 = J3.C1366x.b(r0, r4)
            B3.a r4 = (B3.a) r4
            B3.a$a r4 = r4.a()
            r4.f851a = r3
            r3 = 0
            r4.f852b = r3
            B3.a r3 = r4.a()
            return r3
    }
}
