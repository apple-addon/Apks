package J4;

import C3.C1004w;
import C3.InterfaceC0997o;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.Ge;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q0 implements C1004w.a, C1373a3.g, InterfaceC0997o, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8231b;

    public /* synthetic */ Q0(Object obj, Object obj2) {
        this.f8230a = obj;
        this.f8231b = obj2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        G2 g10 = ((i4) this.f8230a).f8625g.get();
        if (g10 == null || g10.p()) {
            return;
        }
        g10.m((C1452q2.e) this.f8231b, false);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        G2 g10 = ((C1373a3) this.f8230a).f8389f;
        C7059w c7059wM0 = g10.f8095t.m0();
        if (c7059wM0 == null) {
            return;
        }
        g10.f8081e.d(g10.f8087k, g10.z(eVar), c7059wM0.f86989a, (p509z3.G) this.f8231b);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
            if (ge2 != null) {
                Object tag = ge2.f30564d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = (MediaEntity) this.f8230a;
                com.apple.android.music.metrics.c.c(mediaEntity, ge2.f30564d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                ((X8.m0) this.f8231b).getClass();
            }
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        m4 m4Var = (m4) this.f8230a;
        ((z3.F.c) obj).onPlayWhenReadyChanged(m4Var.f8817v, ((Integer) this.f8231b).intValue());
    }
}
