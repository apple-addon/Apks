package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: q8.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6058p5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f73180X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final RelativeLayout f73181Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final RecyclerView f73182Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Float f73183a0;

    public AbstractC6058p5(f fVar, View view, LinearLayout linearLayout, RelativeLayout relativeLayout, RecyclerView recyclerView) {
        super(fVar, view, 0);
        this.f73180X = linearLayout;
        this.f73181Y = relativeLayout;
        this.f73182Z = recyclerView;
    }

    public abstract void o0(Float f10);
}
