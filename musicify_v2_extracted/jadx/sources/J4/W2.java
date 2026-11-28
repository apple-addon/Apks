package J4;

import C3.C1005x;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.mediaapi.models.Link;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W2 implements C1373a3.g, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8326b;

    public /* synthetic */ W2(Object obj, Object obj2) {
        this.f8325a = obj;
        this.f8326b = obj2;
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        C1373a3 c1373a3 = (C1373a3) this.f8325a;
        c1373a3.getClass();
        String str = ((K4.y) this.f8326b).f10672a;
        if (TextUtils.isEmpty(str)) {
            C1005x.g("onRemoveQueueItem(): Media ID shouldn't be null");
            return;
        }
        n4 n4Var = c1373a3.f8389f.f8095t;
        if (!n4Var.h(17)) {
            C1005x.g("Can't remove item by ID without COMMAND_GET_TIMELINE being available");
            return;
        }
        p509z3.M currentTimeline = n4Var.getCurrentTimeline();
        z3.M.d dVar = new z3.M.d();
        for (int i10 = 0; i10 < currentTimeline.o(); i10++) {
            if (TextUtils.equals(currentTimeline.m(i10, dVar, 0L).f86534c.f86989a, str)) {
                n4Var.t(i10);
                return;
            }
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        p338q8.Q3 q10 = viewDataBinding instanceof p338q8.Q3 ? (p338q8.Q3) viewDataBinding : null;
        if (q10 != null) {
            q10.f30564d.setOnClickListener(new X8.F((Link) this.f8325a, 0, (X8.m0) this.f8326b));
        }
    }
}
