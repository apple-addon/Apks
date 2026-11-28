package p973ya;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C15624w1;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import kotlin.Unit;
import p000A.C0001b;
import p829q8.AbstractC22122Oe;

/* JADX INFO: renamed from: ya.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25357i implements InterfaceC10411b0<C15624w1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25359k f87032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f87033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f87034c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f87035d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ MutableLiveData<String[]> f87036e;

    public C25357i(C25359k c25359k, MediaEntity mediaEntity, C11950t0 c11950t0, String str, MutableLiveData<String[]> mutableLiveData) {
        this.f87032a = c25359k;
        this.f87033b = mediaEntity;
        this.f87034c = c11950t0;
        this.f87035d = str;
        this.f87036e = mutableLiveData;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
        AbstractC22122Oe abstractC22122Oe = viewDataBinding instanceof AbstractC22122Oe ? (AbstractC22122Oe) viewDataBinding : null;
        if (abstractC22122Oe != null) {
            C25359k c25359k = this.f87032a;
            final int iM31388b = c25359k.m31388b(i10);
            final C11950t0 c11950t0 = this.f87034c;
            final MediaEntity mediaEntity = this.f87033b;
            final String str = this.f87035d;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bundle bundleM2b = C0001b.m2b(view);
                    bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f64582a;
                    c11950t0.mo2719j(mediaEntity, view, iM31388b, bundleM2b);
                }
            };
            ConstraintLayout constraintLayout = abstractC22122Oe.f72477a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: ya.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    Bundle bundleM2b = C0001b.m2b(view);
                    bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                    Unit unit = Unit.f64582a;
                    return c11950t0.mo2721q(mediaEntity, view, iM31388b, bundleM2b);
                }
            });
            if (mediaEntity.getPersistentId() != null) {
                abstractC22122Oe.mo11685g0(c25359k.f87040b);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, this.f87036e, false, 4, null));
                }
            }
        }
    }
}
