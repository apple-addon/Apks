package p485X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10558E1;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22434gf;

/* JADX INFO: renamed from: X8.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7719e0 implements InterfaceC10411b0<C10558E1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f26343a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7735m0 f26344b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f26345c;

    public C7719e0(MediaEntity mediaEntity, C7735m0 c7735m0, C11950t0 c11950t0) {
        this.f26343a = mediaEntity;
        this.f26344b = c7735m0;
        this.f26345c = c11950t0;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22434gf abstractC22434gf = viewDataBinding instanceof AbstractC22434gf ? (AbstractC22434gf) viewDataBinding : null;
        if (abstractC22434gf != null) {
            final C11950t0 c11950t0 = this.f26345c;
            final MediaEntity mediaEntity = this.f26343a;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C19981l.m26522d(view);
                    c11950t0.mo2719j(mediaEntity, view, i10, null);
                }
            };
            View view = abstractC22434gf.f31017d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.d0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    C19981l.m26522d(view2);
                    return c11950t0.mo2721q(mediaEntity, view2, i10, null);
                }
            });
            C13332c.m16932c(mediaEntity, abstractC22434gf.f31017d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f26344b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
