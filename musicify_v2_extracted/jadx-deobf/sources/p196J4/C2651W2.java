package p196J4;

import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.mediaapi.models.Link;
import p047C3.C0550x;
import p217K4.C3232y;
import p485X8.C7735m0;
import p485X8.ViewOnClickListenerC7690F;
import p829q8.AbstractC22145Q3;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: J4.W2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2651W2 implements C2672a3.g, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8418a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8419b;

    public /* synthetic */ C2651W2(Object obj, Object obj2) {
        this.f8418a = obj;
        this.f8419b = obj2;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        C2672a3 c2672a3 = (C2672a3) this.f8418a;
        c2672a3.getClass();
        String str = ((C3232y) this.f8419b).f10794a;
        if (TextUtils.isEmpty(str)) {
            C0550x.m1062g("onRemoveQueueItem(): Media ID shouldn't be null");
            return;
        }
        C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
        if (!c2751n4.mo4110h(17)) {
            C0550x.m1062g("Can't remove item by ID without COMMAND_GET_TIMELINE being available");
            return;
        }
        AbstractC25712M currentTimeline = c2751n4.getCurrentTimeline();
        AbstractC25712M.d dVar = new AbstractC25712M.d();
        for (int i10 = 0; i10 < currentTimeline.mo3618o(); i10++) {
            if (TextUtils.equals(currentTimeline.mo3571m(i10, dVar, 0L).f88455c.f88925a, str)) {
                c2751n4.mo4132t(i10);
                return;
            }
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22145Q3 abstractC22145Q3 = viewDataBinding instanceof AbstractC22145Q3 ? (AbstractC22145Q3) viewDataBinding : null;
        if (abstractC22145Q3 != null) {
            abstractC22145Q3.f31017d.setOnClickListener(new ViewOnClickListenerC7690F((Link) this.f8418a, 0, (C7735m0) this.f8419b));
        }
    }
}
