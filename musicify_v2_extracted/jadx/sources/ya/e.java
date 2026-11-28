package ya;

import X8.ViewOnClickListenerC2722f;
import X8.ViewOnLongClickListenerC2723g;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.v1;
import p338q8.Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements b0<v1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f85126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f85129d;

    public e(k kVar, C3492t0 c3492t0, MediaEntity mediaEntity, String str) {
        this.f85126a = kVar;
        this.f85127b = c3492t0;
        this.f85128c = mediaEntity;
        this.f85129d = str;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            int iB = this.f85126a.b(i10);
            C3492t0 c3492t0 = this.f85127b;
            MediaEntity mediaEntity = this.f85128c;
            String str = this.f85129d;
            ViewOnClickListenerC2722f viewOnClickListenerC2722f = new ViewOnClickListenerC2722f(c3492t0, mediaEntity, iB, str, 1);
            ConstraintLayout constraintLayout = me2.f70586c0;
            constraintLayout.setOnClickListener(viewOnClickListenerC2722f);
            constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC2723g(c3492t0, mediaEntity, iB, str, 1));
        }
    }
}
