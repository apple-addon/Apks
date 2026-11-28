package p196J4;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p485X8.C7735m0;
import p829q8.AbstractC21986Ge;
import p987z3.AbstractC25706G;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2620Q0 implements C0549w.a, C2672a3.g, InterfaceC0540o, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8324b;

    public /* synthetic */ C2620Q0(Object obj, Object obj2) {
        this.f8323a = obj;
        this.f8324b = obj2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        C2572G2 c2572g2 = ((BinderC2721i4) this.f8323a).f8723g.get();
        if (c2572g2 == null || c2572g2.m4226p()) {
            return;
        }
        c2572g2.m4223m((C2767q2.e) this.f8324b, false);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        C2572G2 c2572g2 = ((C2672a3) this.f8323a).f8482f;
        C25744w c25744wM4525m0 = c2572g2.f8187t.m4525m0();
        if (c25744wM4525m0 == null) {
            return;
        }
        c2572g2.f8172e.mo4598d(c2572g2.f8178k, c2572g2.m4235z(eVar), c25744wM4525m0.f88925a, (AbstractC25706G) this.f8324b);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
            if (abstractC21986Ge != null) {
                Object tag = abstractC21986Ge.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = (MediaEntity) this.f8323a;
                C13332c.m16932c(mediaEntity, abstractC21986Ge.f31017d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                ((C7735m0) this.f8324b).getClass();
            }
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        C2745m4 c2745m4 = (C2745m4) this.f8323a;
        ((InterfaceC25705F.c) obj).onPlayWhenReadyChanged(c2745m4.f8920v, ((Integer) this.f8324b).intValue());
    }
}
