package p600d9;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C12175x;
import java.util.BitSet;
import p524Z6.C8237d;
import p524Z6.InterfaceC8239f;
import p638f9.InterfaceC18430i;

/* JADX INFO: renamed from: d9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18069d extends C8237d implements InterfaceC18072g {

    /* JADX INFO: renamed from: s */
    public InterfaceC18430i f58177s;

    /* JADX INFO: renamed from: t */
    public InterfaceC18073h f58178t;

    /* JADX INFO: renamed from: u */
    public BitSet f58179u;

    /* JADX INFO: renamed from: v */
    public RecyclerView f58180v;

    /* JADX INFO: renamed from: w */
    public Handler f58181w;

    /* JADX INFO: renamed from: x */
    public boolean f58182x;

    public C18069d(Context context, C11909g c11909g, C12175x c12175x) {
        super(context, c11909g, c12175x, null);
        this.f58177s = c11909g;
    }

    @Override // p524Z6.C8237d
    /* JADX INFO: renamed from: A */
    public final void mo10766A(InterfaceC8239f interfaceC8239f) {
        super.mo10766A(interfaceC8239f);
        if (interfaceC8239f instanceof InterfaceC18430i) {
            this.f58177s = (InterfaceC18430i) interfaceC8239f;
        }
    }

    @Override // p524Z6.C8237d
    /* JADX INFO: renamed from: B */
    public final void mo10767B(boolean z10) {
        super.mo10767B(z10);
        this.f58182x = z10;
    }

    @Override // p524Z6.C8237d, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: k */
    public final void mo195k(RecyclerView recyclerView) {
        super.mo195k(recyclerView);
        this.f58180v = recyclerView;
    }

    @Override // p524Z6.C8237d, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void mo196l(C8237d.b bVar, int i10) {
        super.mo196l(bVar, i10);
        Boolean boolValueOf = Boolean.valueOf(this.f58182x);
        ViewDataBinding viewDataBinding = bVar.f28620u;
        viewDataBinding.mo11688j0(120, boolValueOf);
        View viewFindViewById = viewDataBinding.f31017d.findViewById(R.id.list_right_icon);
        if (viewFindViewById == null || !this.f28606g) {
            return;
        }
        viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC18068c(this, bVar));
    }
}
