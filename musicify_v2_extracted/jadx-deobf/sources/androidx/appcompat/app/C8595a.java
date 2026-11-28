package androidx.appcompat.app;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: renamed from: androidx.appcompat.app.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8595a extends ArrayAdapter<CharSequence> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertController.RecycleListView f29752a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlertController.C8592b f29753b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8595a(AlertController.C8592b c8592b, ContextThemeWrapper contextThemeWrapper, int i10, CharSequence[] charSequenceArr, AlertController.RecycleListView recycleListView) {
        super(contextThemeWrapper, i10, R.id.text1, charSequenceArr);
        this.f29753b = c8592b;
        this.f29752a = recycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        boolean[] zArr = this.f29753b.f29746p;
        if (zArr != null && zArr[i10]) {
            this.f29752a.setItemChecked(i10, true);
        }
        return view2;
    }
}
