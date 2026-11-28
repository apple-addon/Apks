package p127Fi;

import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.viewmodel.EnumC15618e;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1108D;
import p324P9.C4589a;
import p803oi.InterfaceC21233l;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Fi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1439e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4461a;

    /* JADX INFO: renamed from: b */
    public final Object f4462b;

    public /* synthetic */ C1439e(Object obj, int i10) {
        this.f4461a = i10;
        this.f4462b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f4461a) {
            case 0:
                InterfaceC1108D module = (InterfaceC1108D) obj;
                C19981l.m26525g(module, "module");
                return module.mo1816j().m777i(EnumC23596p0.INVARIANT, ((AbstractC0422m) this.f4462b).m788v());
            default:
                C4589a c4589a = (C4589a) obj;
                if (c4589a == null) {
                    return Unit.f64582a;
                }
                if (c4589a.f15516a == EnumC15618e.ACCOUNT_CHANGE && C0001b.m7g()) {
                    ((BaseActivity) this.f4462b).mo15976W0(false);
                }
                return Unit.f64582a;
        }
    }
}
