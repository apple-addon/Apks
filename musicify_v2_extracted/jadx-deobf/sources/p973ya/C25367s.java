package p973ya;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10550C1;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.ViewOnClickListenerC14743z;
import com.apple.android.music.search.fragments.viewpager.ViewOnLongClickListenerC14676A;
import p829q8.AbstractC22362cf;

/* JADX INFO: renamed from: ya.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25367s implements InterfaceC10411b0<C10550C1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25368t f87071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11950t0 f87072b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f87073c;

    public C25367s(C25368t c25368t, C11950t0 c11950t0, MediaEntity mediaEntity) {
        this.f87071a = c25368t;
        this.f87072b = c11950t0;
        this.f87073c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22362cf abstractC22362cf = viewDataBinding instanceof AbstractC22362cf ? (AbstractC22362cf) viewDataBinding : null;
        if (abstractC22362cf != null) {
            int iM31388b = this.f87071a.m31388b(i10);
            MediaEntity mediaEntity = this.f87073c;
            C11950t0 c11950t0 = this.f87072b;
            ViewOnClickListenerC14743z viewOnClickListenerC14743z = new ViewOnClickListenerC14743z(iM31388b, 1, c11950t0, mediaEntity);
            ConstraintLayout constraintLayout = abstractC22362cf.f73775b0;
            constraintLayout.setOnClickListener(viewOnClickListenerC14743z);
            constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC14676A(iM31388b, 1, c11950t0, mediaEntity));
        }
    }
}
