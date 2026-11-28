package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s extends androidx.fragment.app.DialogFragment {
    public s() {
            r0 = this;
            r0.<init>()
            return
    }

    public s(int r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            k.r r2 = new k.r
            android.content.Context r0 = r1.getContext()
            int r1 = r1.getTheme()
            r2.<init>(r0, r1)
            return r2
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setupDialog(android.app.Dialog r3, int r4) {
            r2 = this;
            boolean r0 = r3 instanceof p212k.r
            if (r0 == 0) goto L22
            r2 = r3
            k.r r2 = (p212k.r) r2
            r0 = 1
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L1a
            r1 = 3
            if (r4 == r1) goto L11
            return
        L11:
            android.view.Window r3 = r3.getWindow()
            r4 = 24
            r3.addFlags(r4)
        L1a:
            k.f r2 = r2.c()
            r2.n(r0)
            return
        L22:
            super.setupDialog(r3, r4)
            return
    }
}
