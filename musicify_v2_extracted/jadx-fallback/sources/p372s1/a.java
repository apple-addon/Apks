package p372s1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Q0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.contentcapture.ContentCaptureSession f75172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f75173b;

    public a(android.view.contentcapture.ContentCaptureSession r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f75172a = r1
            r0.f75173b = r2
            return
    }

    @Override // Q0.f
    public final p372s1.b a(android.view.autofill.AutofillId r1, long r2) {
            r0 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r0.f75172a
            android.view.ViewStructure r0 = r0.newVirtualViewStructure(r1, r2)
            s1.b r1 = new s1.b
            r1.<init>(r0)
            return r1
    }

    @Override // Q0.f
    public final void b(android.view.autofill.AutofillId r1) {
            r0 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r0.f75172a
            r0.notifyViewDisappeared(r1)
            return
    }

    @Override // Q0.f
    public final void c(android.view.autofill.AutofillId r1, java.lang.String r2) {
            r0 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r0.f75172a
            r0.notifyViewTextChanged(r1, r2)
            return
    }

    @Override // Q0.f
    public final void d(android.view.ViewStructure r1) {
            r0 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r0.f75172a
            r0.notifyViewAppeared(r1)
            return
    }

    @Override // Q0.f
    public final android.view.autofill.AutofillId e(long r2) {
            r1 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r1.f75172a
            android.view.View r1 = r1.f75173b
            android.view.autofill.AutofillId r1 = r1.getAutofillId()
            android.view.autofill.AutofillId r1 = r0.newAutofillId(r1, r2)
            return r1
    }

    @Override // Q0.f
    public final void flush() {
            r5 = this;
            android.view.contentcapture.ContentCaptureSession r0 = r5.f75172a
            android.view.View r5 = r5.f75173b
            android.view.autofill.AutofillId r5 = r5.getAutofillId()
            r1 = 1
            long[] r1 = new long[r1]
            r2 = -9223372036854775808
            r4 = 0
            r1[r4] = r2
            r0.notifyViewsDisappeared(r5, r1)
            return
    }
}
