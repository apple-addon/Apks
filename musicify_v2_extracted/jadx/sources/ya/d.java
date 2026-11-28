package ya;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.R0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements b0<R0, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f85123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85125c;

    public d(k kVar, C3492t0 c3492t0, MediaEntity mediaEntity) {
        this.f85123a = kVar;
        this.f85124b = c3492t0;
        this.f85125c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Xb xb2 = viewDataBinding instanceof Xb ? (Xb) viewDataBinding : null;
        if (xb2 != null) {
            final int iB = this.f85123a.b(i10);
            final C3492t0 c3492t0 = this.f85124b;
            final MediaEntity mediaEntity = this.f85125c;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kotlin.jvm.internal.l.d(view);
                    c3492t0.j(mediaEntity, view, iB, null);
                }
            };
            View view = xb2.f30564d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: ya.c
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    kotlin.jvm.internal.l.d(view2);
                    return c3492t0.q(mediaEntity, view2, iB, null);
                }
            });
        }
    }
}
