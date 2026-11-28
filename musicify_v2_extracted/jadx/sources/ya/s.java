package ya;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C1;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.A;
import com.apple.android.music.search.fragments.viewpager.z;
import p338q8.AbstractC5848cf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements b0<C1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f85179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85181c;

    public s(t tVar, C3492t0 c3492t0, MediaEntity mediaEntity) {
        this.f85179a = tVar;
        this.f85180b = c3492t0;
        this.f85181c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        AbstractC5848cf abstractC5848cf = viewDataBinding instanceof AbstractC5848cf ? (AbstractC5848cf) viewDataBinding : null;
        if (abstractC5848cf != null) {
            int iB = this.f85179a.b(i10);
            MediaEntity mediaEntity = this.f85181c;
            C3492t0 c3492t0 = this.f85180b;
            z zVar = new z(iB, 1, c3492t0, mediaEntity);
            ConstraintLayout constraintLayout = abstractC5848cf.f72067b0;
            constraintLayout.setOnClickListener(zVar);
            constraintLayout.setOnLongClickListener(new A(iB, 1, c3492t0, mediaEntity));
        }
    }
}
