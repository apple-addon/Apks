package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: q8.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6007m5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f72944X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final RecyclerView f72945Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Float f72946Z;

    public AbstractC6007m5(f fVar, View view, View view2, RecyclerView recyclerView) {
        super(fVar, view, 0);
        this.f72944X = view2;
        this.f72945Y = recyclerView;
    }

    public abstract void o0(Float f10);
}
