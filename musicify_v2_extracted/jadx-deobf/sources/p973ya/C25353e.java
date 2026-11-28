package p973ya;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p485X8.ViewOnClickListenerC7720f;
import p485X8.ViewOnLongClickListenerC7722g;
import p829q8.AbstractC22088Me;

/* JADX INFO: renamed from: ya.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25353e implements InterfaceC10411b0<C15603v1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25359k f87018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11950t0 f87019b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f87020c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f87021d;

    public C25353e(C25359k c25359k, C11950t0 c11950t0, MediaEntity mediaEntity, String str) {
        this.f87018a = c25359k;
        this.f87019b = c11950t0;
        this.f87020c = mediaEntity;
        this.f87021d = str;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            int iM31388b = this.f87018a.m31388b(i10);
            C11950t0 c11950t0 = this.f87019b;
            MediaEntity mediaEntity = this.f87020c;
            String str = this.f87021d;
            ViewOnClickListenerC7720f viewOnClickListenerC7720f = new ViewOnClickListenerC7720f(c11950t0, mediaEntity, iM31388b, str, 1);
            ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
            constraintLayout.setOnClickListener(viewOnClickListenerC7720f);
            constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC7722g(c11950t0, mediaEntity, iM31388b, str, 1));
        }
    }
}
