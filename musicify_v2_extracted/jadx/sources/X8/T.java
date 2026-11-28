package X8;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.u1;
import kotlin.Unit;
import p338q8.Ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements com.airbnb.epoxy.b0<u1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f25952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f25953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25954d;

    public T(MediaEntity mediaEntity, m0 m0Var, C3492t0 c3492t0, String str) {
        this.f25951a = mediaEntity;
        this.f25952b = m0Var;
        this.f25953c = c3492t0;
        this.f25954d = str;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Ke ke2 = viewDataBinding instanceof Ke ? (Ke) viewDataBinding : null;
        if (ke2 != null) {
            final C3492t0 c3492t0 = this.f25953c;
            final MediaEntity mediaEntity = this.f25951a;
            final String str = this.f25954d;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bundle bundleB = A.b.b(view);
                    bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f62964a;
                    c3492t0.j(mediaEntity, view, i10, bundleB);
                }
            };
            View view = ke2.f30564d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new S(c3492t0, mediaEntity, i10, 0));
            com.apple.android.music.metrics.c.c(mediaEntity, ke2.f30564d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            this.f25952b.getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
