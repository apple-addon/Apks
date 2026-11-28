package p077d9;

import Z6.f;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.C3568x;
import java.util.BitSet;
import p120f9.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends Z6.d implements g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f56673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public h f56674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BitSet f56675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RecyclerView f56676v;
    public Handler w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f56677x;

    public d(Context context, C3466g c3466g, C3568x c3568x) {
        super(context, c3466g, c3568x, null);
        this.f56673s = c3466g;
    }

    @Override // Z6.d
    public final void A(f fVar) {
        super.A(fVar);
        if (fVar instanceof i) {
            this.f56673s = (i) fVar;
        }
    }

    @Override // Z6.d
    public final void B(boolean z10) {
        super.B(z10);
        this.f56677x = z10;
    }

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    public final void k(RecyclerView recyclerView) {
        super.k(recyclerView);
        this.f56676v = recyclerView;
    }

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: y */
    public final void l(Z6.d.b bVar, int i10) {
        super.l(bVar, i10);
        Boolean boolValueOf = Boolean.valueOf(this.f56677x);
        ViewDataBinding viewDataBinding = bVar.f28219u;
        viewDataBinding.j0(120, boolValueOf);
        View viewFindViewById = viewDataBinding.f30564d.findViewById(R.id.list_right_icon);
        if (viewFindViewById == null || !this.f28206g) {
            return;
        }
        viewFindViewById.setOnTouchListener(new c(this, bVar));
    }
}
