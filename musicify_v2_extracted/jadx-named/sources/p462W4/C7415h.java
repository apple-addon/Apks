package p462W4;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: W4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7415h extends RecyclerView.AbstractC9399D {

    /* JADX INFO: renamed from: u */
    public final Drawable f25102u;

    /* JADX INFO: renamed from: v */
    public final ColorStateList f25103v;

    /* JADX INFO: renamed from: w */
    public final SparseArray<View> f25104w;

    /* JADX INFO: renamed from: x */
    public boolean f25105x;

    /* JADX INFO: renamed from: y */
    public boolean f25106y;

    public C7415h(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.f25104w = sparseArray;
        TextView textView = (TextView) view.findViewById(R.id.title);
        sparseArray.put(R.id.title, textView);
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        sparseArray.put(com.apple.android.music.R.id.icon_frame, view.findViewById(com.apple.android.music.R.id.icon_frame));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
        this.f25102u = view.getBackground();
        if (textView != null) {
            this.f25103v = textView.getTextColors();
        }
    }

    /* JADX INFO: renamed from: s */
    public final View m9857s(int i10) {
        SparseArray<View> sparseArray = this.f25104w;
        View view = sparseArray.get(i10);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f33718a.findViewById(i10);
        if (viewFindViewById != null) {
            sparseArray.put(i10, viewFindViewById);
        }
        return viewFindViewById;
    }
}
