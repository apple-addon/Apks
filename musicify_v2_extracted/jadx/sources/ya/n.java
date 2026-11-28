package ya;

import X8.ViewOnClickListenerC2727k;
import X8.ViewOnLongClickListenerC2728l;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.S0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.Zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements b0<S0, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f85164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f85167d;

    public n(C3492t0 c3492t0, MediaEntity mediaEntity, String str, t tVar) {
        this.f85164a = tVar;
        this.f85165b = c3492t0;
        this.f85166c = mediaEntity;
        this.f85167d = str;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Zb zb2 = viewDataBinding instanceof Zb ? (Zb) viewDataBinding : null;
        if (zb2 != null) {
            int iB = this.f85164a.b(i10);
            MediaEntity mediaEntity = this.f85166c;
            C3492t0 c3492t0 = this.f85165b;
            String str = this.f85167d;
            ViewOnClickListenerC2727k viewOnClickListenerC2727k = new ViewOnClickListenerC2727k(c3492t0, mediaEntity, iB, str, 1);
            View view = zb2.f30564d;
            view.setOnClickListener(viewOnClickListenerC2727k);
            view.setOnLongClickListener(new ViewOnLongClickListenerC2728l(c3492t0, mediaEntity, iB, str, 1));
        }
    }
}
