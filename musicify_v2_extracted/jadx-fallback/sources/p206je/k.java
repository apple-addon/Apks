package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class k extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.app.AlertDialog f61164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.DialogInterface.OnCancelListener f61165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.app.AlertDialog f61166c;

    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r1) {
            r0 = this;
            android.content.DialogInterface$OnCancelListener r0 = r0.f61165b
            if (r0 == 0) goto L7
            r0.onCancel(r1)
        L7:
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            android.app.AlertDialog r2 = r1.f61164a
            if (r2 != 0) goto L21
            r2 = 0
            r1.setShowsDialog(r2)
            android.app.AlertDialog r2 = r1.f61166c
            if (r2 != 0) goto L1e
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
            android.content.Context r0 = r1.getContext()
            p283ne.C5538m.h(r0)
            r2.<init>(r0)
            android.app.AlertDialog r2 = r2.create()
            r1.f61166c = r2
        L1e:
            android.app.AlertDialog r1 = r1.f61166c
            return r1
        L21:
            return r2
    }
}
