package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements android.widget.AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p330q.K f68703a;

    public J(p330q.K r1) {
            r0 = this;
            r0.<init>()
            r0.f68703a = r1
            return
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            r1 = -1
            if (r3 == r1) goto Ld
            q.K r0 = r0.f68703a
            q.G r0 = r0.f68719c
            if (r0 == 0) goto Ld
            r1 = 0
            r0.setListSelectionHidden(r1)
        Ld:
            return
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(android.widget.AdapterView<?> r1) {
            r0 = this;
            return
    }
}
