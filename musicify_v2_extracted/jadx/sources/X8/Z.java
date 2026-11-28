package X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.x1;
import p338q8.Qe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements com.airbnb.epoxy.b0<x1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f25971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f25972c;

    public Z(MediaEntity mediaEntity, m0 m0Var, C3492t0 c3492t0) {
        this.f25970a = mediaEntity;
        this.f25971b = m0Var;
        this.f25972c = c3492t0;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Qe qe2 = viewDataBinding instanceof Qe ? (Qe) viewDataBinding : null;
        if (qe2 != null) {
            final MediaEntity mediaEntity = this.f25970a;
            final C3492t0 c3492t0 = this.f25972c;
            X x10 = new X(i10, 0, mediaEntity, c3492t0);
            View view = qe2.f30564d;
            view.setOnClickListener(x10);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.Y
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MediaEntity mediaEntity2 = mediaEntity;
                    mediaEntity2.getTitle();
                    mediaEntity2.getId();
                    kotlin.jvm.internal.l.d(view2);
                    return c3492t0.q(mediaEntity2, view2, i10, null);
                }
            });
            com.apple.android.music.metrics.c.c(mediaEntity, qe2.f30564d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f25971b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
