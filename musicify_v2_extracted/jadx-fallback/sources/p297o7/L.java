package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements android.text.TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p297o7.N f66898a;

    public L(p297o7.N r1) {
            r0 = this;
            r0.<init>()
            r0.f66898a = r1
            return
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(android.text.Editable r3) {
            r2 = this;
            java.lang.String r3 = java.lang.String.valueOf(r3)
            o7.N r2 = r2.f66898a
            r2.f66905e = r3
            long r0 = java.lang.System.currentTimeMillis()
            r2.f66904d = r0
            android.os.Handler r3 = r2.f66902b
            r0 = 1000(0x3e8, double:4.94E-321)
            o7.K r2 = r2.f66906f
            r3.postDelayed(r2, r0)
            return
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            o7.N r0 = r0.f66898a
            android.os.Handler r1 = r0.f66902b
            o7.K r0 = r0.f66906f
            r1.removeCallbacks(r0)
            return
    }
}
