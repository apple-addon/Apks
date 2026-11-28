package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.airbnb.epoxy.EpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Bc extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f69658X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f69659Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final EpoxyRecyclerView f69660Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f69661a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final LinearLayout f69662b0;

    public Bc(f fVar, View view, ImageView imageView, FrameLayout frameLayout, EpoxyRecyclerView epoxyRecyclerView, ImageView imageView2, LinearLayout linearLayout) {
        super(fVar, view, 0);
        this.f69658X = imageView;
        this.f69659Y = frameLayout;
        this.f69660Z = epoxyRecyclerView;
        this.f69661a0 = imageView2;
        this.f69662b0 = linearLayout;
    }
}
