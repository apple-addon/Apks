package ya;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.w1;
import kotlin.Unit;
import p338q8.Oe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements b0<w1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f85140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f85143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData<String[]> f85144e;

    public i(k kVar, MediaEntity mediaEntity, C3492t0 c3492t0, String str, MutableLiveData<String[]> mutableLiveData) {
        this.f85140a = kVar;
        this.f85141b = mediaEntity;
        this.f85142c = c3492t0;
        this.f85143d = str;
        this.f85144e = mutableLiveData;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
        Oe oe2 = viewDataBinding instanceof Oe ? (Oe) viewDataBinding : null;
        if (oe2 != null) {
            k kVar = this.f85140a;
            final int iB = kVar.b(i10);
            final C3492t0 c3492t0 = this.f85142c;
            final MediaEntity mediaEntity = this.f85141b;
            final String str = this.f85143d;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bundle bundleB = A.b.b(view);
                    bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f62964a;
                    c3492t0.j(mediaEntity, view, iB, bundleB);
                }
            };
            ConstraintLayout constraintLayout = oe2.f70769a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: ya.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    Bundle bundleB = A.b.b(view);
                    bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f62964a;
                    return c3492t0.q(mediaEntity, view, iB, bundleB);
                }
            });
            if (mediaEntity.getPersistentId() != null) {
                oe2.g0(kVar.f85148b);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, this.f85144e, false, 4, null));
                }
            }
        }
    }
}
