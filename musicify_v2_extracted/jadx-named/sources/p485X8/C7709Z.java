package p485X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C15656x1;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22156Qe;

/* JADX INFO: renamed from: X8.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7709Z implements InterfaceC10411b0<C15656x1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f26319a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7735m0 f26320b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f26321c;

    public C7709Z(MediaEntity mediaEntity, C7735m0 c7735m0, C11950t0 c11950t0) {
        this.f26319a = mediaEntity;
        this.f26320b = c7735m0;
        this.f26321c = c11950t0;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22156Qe abstractC22156Qe = viewDataBinding instanceof AbstractC22156Qe ? (AbstractC22156Qe) viewDataBinding : null;
        if (abstractC22156Qe != null) {
            final MediaEntity mediaEntity = this.f26319a;
            final C11950t0 c11950t0 = this.f26321c;
            ViewOnClickListenerC7707X viewOnClickListenerC7707X = new ViewOnClickListenerC7707X(i10, 0, mediaEntity, c11950t0);
            View view = abstractC22156Qe.f31017d;
            view.setOnClickListener(viewOnClickListenerC7707X);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.Y
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MediaEntity mediaEntity2 = mediaEntity;
                    mediaEntity2.getTitle();
                    mediaEntity2.getId();
                    C19981l.m26522d(view2);
                    return c11950t0.mo2721q(mediaEntity2, view2, i10, null);
                }
            });
            C13332c.m16932c(mediaEntity, abstractC22156Qe.f31017d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f26320b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
