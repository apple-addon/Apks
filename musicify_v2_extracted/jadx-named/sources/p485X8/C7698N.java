package p485X8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p829q8.AbstractC22398ef;

/* JADX INFO: renamed from: X8.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7698N implements InterfaceC10411b0, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Serializable f26283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26285c;

    public /* synthetic */ C7698N(Serializable serializable, Object obj, Object obj2) {
        this.f26283a = serializable;
        this.f26284b = obj;
        this.f26285c = obj2;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        Relationship relationship;
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f26285c;
        String str = (String) this.f26283a;
        if (i10 != 4) {
            if (str == null || C1708A.m2860Q(str)) {
                return;
            }
            baseProfileEpoxyController.onLogItemDurationOnScreenById(str);
            baseProfileEpoxyController.onRemoveFromCurrentlyVisibleIds(str);
            return;
        }
        if (str == null || C1708A.m2860Q(str) || (relationship = (Relationship) this.f26284b) == null) {
            return;
        }
        baseProfileEpoxyController.onConfigureHeaderImpressions(str, relationship, 0, null);
        baseProfileEpoxyController.onAddToCurrentlyVisibleIds(str);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, final int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22398ef abstractC22398ef = viewDataBinding instanceof AbstractC22398ef ? (AbstractC22398ef) viewDataBinding : null;
        if (abstractC22398ef != null) {
            final C11950t0 c11950t0 = (C11950t0) this.f26285c;
            final MediaEntity mediaEntity = (MediaEntity) this.f26283a;
            ViewOnClickListenerC7688D viewOnClickListenerC7688D = new ViewOnClickListenerC7688D(c11950t0, mediaEntity, i10, 0);
            View view = abstractC22398ef.f31017d;
            view.setOnClickListener(viewOnClickListenerC7688D);
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.E
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    C19981l.m26522d(view2);
                    return c11950t0.mo2721q(mediaEntity, view2, i10, null);
                }
            });
            C13332c.m16932c(mediaEntity, abstractC22398ef.f31017d, i10, "ShelfItem", mediaEntity.getId(), null, 96);
            ((C7735m0) this.f26284b).getClass();
            view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }
}
