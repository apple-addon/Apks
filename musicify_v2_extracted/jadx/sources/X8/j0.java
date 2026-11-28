package X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.F1;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.AbstractC5966jf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements com.airbnb.epoxy.b0<F1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f26029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f26030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f26031c;

    public j0(MediaEntity mediaEntity, m0 m0Var, C3492t0 c3492t0) {
        this.f26029a = mediaEntity;
        this.f26030b = m0Var;
        this.f26031c = c3492t0;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        AbstractC5966jf abstractC5966jf = viewDataBinding instanceof AbstractC5966jf ? (AbstractC5966jf) viewDataBinding : null;
        if (abstractC5966jf != null) {
            final C3492t0 c3492t0 = this.f26031c;
            final MediaEntity mediaEntity = this.f26029a;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kotlin.jvm.internal.l.d(view);
                    c3492t0.j(mediaEntity, view, i10, null);
                }
            };
            View view = abstractC5966jf.f30564d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.i0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    kotlin.jvm.internal.l.d(view2);
                    return c3492t0.q(mediaEntity, view2, i10, null);
                }
            });
            com.apple.android.music.metrics.c.c(mediaEntity, abstractC5966jf.f30564d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f26030b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
