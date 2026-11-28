package p821q;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: q.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21682J implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21683K f70396a;

    public C21682J(C21683K c21683k) {
        this.f70396a = c21683k;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        C21679G c21679g;
        if (i10 == -1 || (c21679g = this.f70396a.f70412c) == null) {
            return;
        }
        c21679g.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
