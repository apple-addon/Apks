package p485X8;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C15359u1;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import p829q8.AbstractC22054Ke;

/* JADX INFO: renamed from: X8.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7704U implements InterfaceC10427i0<C15359u1, AbstractC10432l.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f26304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7735m0 f26305b;

    public C7704U(C7735m0 c7735m0, MediaEntity mediaEntity) {
        this.f26304a = mediaEntity;
        this.f26305b = c7735m0;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
        AbstractC10432l.a aVar2 = aVar;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22054Ke abstractC22054Ke = viewDataBinding instanceof AbstractC22054Ke ? (AbstractC22054Ke) viewDataBinding : null;
            if (abstractC22054Ke != null) {
                Object tag = abstractC22054Ke.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = this.f26304a;
                C13332c.m16932c(mediaEntity, abstractC22054Ke.f31017d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                this.f26305b.getClass();
            }
        }
    }
}
