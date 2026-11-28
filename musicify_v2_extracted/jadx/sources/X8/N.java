package X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.io.Serializable;
import p338q8.AbstractC5882ef;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements com.airbnb.epoxy.b0, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Serializable f25934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25936c;

    public /* synthetic */ N(Serializable serializable, Object obj, Object obj2) {
        this.f25934a = serializable;
        this.f25935b = obj;
        this.f25936c = obj2;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        Relationship relationship;
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f25936c;
        String str = (String) this.f25934a;
        if (i10 != 4) {
            if (str == null || Gj.A.Q(str)) {
                return;
            }
            baseProfileEpoxyController.onLogItemDurationOnScreenById(str);
            baseProfileEpoxyController.onRemoveFromCurrentlyVisibleIds(str);
            return;
        }
        if (str == null || Gj.A.Q(str) || (relationship = (Relationship) this.f25935b) == null) {
            return;
        }
        baseProfileEpoxyController.onConfigureHeaderImpressions(str, relationship, 0, null);
        baseProfileEpoxyController.onAddToCurrentlyVisibleIds(str);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, final int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC5882ef abstractC5882ef = viewDataBinding instanceof AbstractC5882ef ? (AbstractC5882ef) viewDataBinding : null;
        if (abstractC5882ef != null) {
            final C3492t0 c3492t0 = (C3492t0) this.f25936c;
            final MediaEntity mediaEntity = (MediaEntity) this.f25934a;
            D d10 = new D(c3492t0, mediaEntity, i10, 0);
            View view = abstractC5882ef.f30564d;
            view.setOnClickListener(d10);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.E
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    kotlin.jvm.internal.l.d(view2);
                    return c3492t0.q(mediaEntity, view2, i10, null);
                }
            });
            com.apple.android.music.metrics.c.c(mediaEntity, abstractC5882ef.f30564d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            ((m0) this.f25935b).getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
