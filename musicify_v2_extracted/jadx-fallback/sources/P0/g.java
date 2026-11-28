package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements P0.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.autofill.AutofillValue f15265a;

    public g(android.view.autofill.AutofillValue r1) {
            r0 = this;
            r0.<init>()
            r0.f15265a = r1
            return
    }

    @Override // P0.p
    public final java.lang.CharSequence a() {
            r1 = this;
            android.view.autofill.AutofillValue r1 = r1.f15265a
            boolean r0 = r1.isText()
            if (r0 == 0) goto Ld
            java.lang.CharSequence r1 = r1.getTextValue()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // P0.p
    public final java.lang.Boolean b() {
            r1 = this;
            android.view.autofill.AutofillValue r1 = r1.f15265a
            boolean r0 = r1.isToggle()
            if (r0 == 0) goto L11
            boolean r1 = r1.getToggleValue()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L11:
            r1 = 0
            return r1
    }
}
