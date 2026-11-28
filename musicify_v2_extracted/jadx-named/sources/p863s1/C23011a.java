package p863s1;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import p336Q0.InterfaceC4718f;

/* JADX INFO: renamed from: s1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23011a implements InterfaceC4718f {

    /* JADX INFO: renamed from: a */
    public final ContentCaptureSession f76898a;

    /* JADX INFO: renamed from: b */
    public final View f76899b;

    public C23011a(ContentCaptureSession contentCaptureSession, View view) {
        this.f76898a = contentCaptureSession;
        this.f76899b = view;
    }

    @Override // p336Q0.InterfaceC4718f
    /* JADX INFO: renamed from: a */
    public final C23012b mo7002a(AutofillId autofillId, long j10) {
        return new C23012b(this.f76898a.newVirtualViewStructure(autofillId, j10));
    }

    @Override // p336Q0.InterfaceC4718f
    /* JADX INFO: renamed from: b */
    public final void mo7003b(AutofillId autofillId) {
        this.f76898a.notifyViewDisappeared(autofillId);
    }

    @Override // p336Q0.InterfaceC4718f
    /* JADX INFO: renamed from: c */
    public final void mo7004c(AutofillId autofillId, String str) {
        this.f76898a.notifyViewTextChanged(autofillId, str);
    }

    @Override // p336Q0.InterfaceC4718f
    /* JADX INFO: renamed from: d */
    public final void mo7005d(ViewStructure viewStructure) {
        this.f76898a.notifyViewAppeared(viewStructure);
    }

    @Override // p336Q0.InterfaceC4718f
    /* JADX INFO: renamed from: e */
    public final AutofillId mo7006e(long j10) {
        return this.f76898a.newAutofillId(this.f76899b.getAutofillId(), j10);
    }

    @Override // p336Q0.InterfaceC4718f
    public final void flush() {
        this.f76898a.notifyViewsDisappeared(this.f76899b.getAutofillId(), new long[]{Long.MIN_VALUE});
    }
}
