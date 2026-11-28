package p973ya;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10590R0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22271Xb;

/* JADX INFO: renamed from: ya.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25352d implements InterfaceC10411b0<C10590R0, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25359k f87015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11950t0 f87016b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f87017c;

    public C25352d(C25359k c25359k, C11950t0 c11950t0, MediaEntity mediaEntity) {
        this.f87015a = c25359k;
        this.f87016b = c11950t0;
        this.f87017c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22271Xb abstractC22271Xb = viewDataBinding instanceof AbstractC22271Xb ? (AbstractC22271Xb) viewDataBinding : null;
        if (abstractC22271Xb != null) {
            final int iM31388b = this.f87015a.m31388b(i10);
            final C11950t0 c11950t0 = this.f87016b;
            final MediaEntity mediaEntity = this.f87017c;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C19981l.m26522d(view);
                    c11950t0.mo2719j(mediaEntity, view, iM31388b, null);
                }
            };
            View view = abstractC22271Xb.f31017d;
            view.setOnClickListener(onClickListener);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: ya.c
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    C19981l.m26522d(view2);
                    return c11950t0.mo2721q(mediaEntity, view2, iM31388b, null);
                }
            });
        }
    }
}
