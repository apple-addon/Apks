package W4;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends RecyclerView.D {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Drawable f24774u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ColorStateList f24775v;
    public final SparseArray<View> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f24776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f24777y;

    public h(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.w = sparseArray;
        TextView textView = (TextView) view.findViewById(R.id.title);
        sparseArray.put(R.id.title, textView);
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        sparseArray.put(com.apple.android.music.R.id.icon_frame, view.findViewById(com.apple.android.music.R.id.icon_frame));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
        this.f24774u = view.getBackground();
        if (textView != null) {
            this.f24775v = textView.getTextColors();
        }
    }

    public final View s(int i10) {
        SparseArray<View> sparseArray = this.w;
        View view = sparseArray.get(i10);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f33215a.findViewById(i10);
        if (viewFindViewById != null) {
            sparseArray.put(i10, viewFindViewById);
        }
        return viewFindViewById;
    }
}
