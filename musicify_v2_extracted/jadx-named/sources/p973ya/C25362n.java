package p973ya;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10592S0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p485X8.ViewOnClickListenerC7730k;
import p485X8.ViewOnLongClickListenerC7732l;
import p829q8.AbstractC22305Zb;

/* JADX INFO: renamed from: ya.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25362n implements InterfaceC10411b0<C10592S0, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25368t f87056a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11950t0 f87057b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f87058c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f87059d;

    public C25362n(C11950t0 c11950t0, MediaEntity mediaEntity, String str, C25368t c25368t) {
        this.f87056a = c25368t;
        this.f87057b = c11950t0;
        this.f87058c = mediaEntity;
        this.f87059d = str;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22305Zb abstractC22305Zb = viewDataBinding instanceof AbstractC22305Zb ? (AbstractC22305Zb) viewDataBinding : null;
        if (abstractC22305Zb != null) {
            int iM31388b = this.f87056a.m31388b(i10);
            MediaEntity mediaEntity = this.f87058c;
            C11950t0 c11950t0 = this.f87057b;
            String str = this.f87059d;
            ViewOnClickListenerC7730k viewOnClickListenerC7730k = new ViewOnClickListenerC7730k(c11950t0, mediaEntity, iM31388b, str, 1);
            View view = abstractC22305Zb.f31017d;
            view.setOnClickListener(viewOnClickListenerC7730k);
            view.setOnLongClickListener(new ViewOnLongClickListenerC7732l(c11950t0, mediaEntity, iM31388b, str, 1));
        }
    }
}
