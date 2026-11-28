package p372s1;

import Q0.f;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentCaptureSession f75172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f75173b;

    public a(ContentCaptureSession contentCaptureSession, View view) {
        this.f75172a = contentCaptureSession;
        this.f75173b = view;
    }

    @Override // Q0.f
    public final b a(AutofillId autofillId, long j10) {
        return new b(this.f75172a.newVirtualViewStructure(autofillId, j10));
    }

    @Override // Q0.f
    public final void b(AutofillId autofillId) {
        this.f75172a.notifyViewDisappeared(autofillId);
    }

    @Override // Q0.f
    public final void c(AutofillId autofillId, String str) {
        this.f75172a.notifyViewTextChanged(autofillId, str);
    }

    @Override // Q0.f
    public final void d(ViewStructure viewStructure) {
        this.f75172a.notifyViewAppeared(viewStructure);
    }

    @Override // Q0.f
    public final AutofillId e(long j10) {
        return this.f75172a.newAutofillId(this.f75173b.getAutofillId(), j10);
    }

    @Override // Q0.f
    public final void flush() {
        this.f75172a.notifyViewsDisappeared(this.f75173b.getAutofillId(), new long[]{Long.MIN_VALUE});
    }
}
