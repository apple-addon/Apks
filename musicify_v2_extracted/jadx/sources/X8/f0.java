package X8;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.E1;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.Ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements com.airbnb.epoxy.i0<E1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f26002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f26003b;

    public f0(m0 m0Var, MediaEntity mediaEntity) {
        this.f26002a = mediaEntity;
        this.f26003b = m0Var;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        AbstractC3235l.a aVar2 = aVar;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
            if (ge2 != null) {
                Object tag = ge2.f30564d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = this.f26002a;
                com.apple.android.music.metrics.c.c(mediaEntity, ge2.f30564d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                this.f26003b.getClass();
            }
        }
    }
}
