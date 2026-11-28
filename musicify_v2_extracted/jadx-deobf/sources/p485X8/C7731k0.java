package p485X8;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10561F1;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import p829q8.AbstractC21986Ge;

/* JADX INFO: renamed from: X8.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7731k0 implements InterfaceC10427i0<C10561F1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f26386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7735m0 f26387b;

    public C7731k0(C7735m0 c7735m0, MediaEntity mediaEntity) {
        this.f26386a = mediaEntity;
        this.f26387b = c7735m0;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
            if (abstractC21986Ge != null) {
                Object tag = abstractC21986Ge.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = this.f26386a;
                C13332c.m16932c(mediaEntity, abstractC21986Ge.f31017d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                this.f26387b.getClass();
            }
        }
    }
}
