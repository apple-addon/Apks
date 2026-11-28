package Ck;

import K.AbstractC1526c;
import K.B0;
import K.E0;
import K.I0;
import com.apple.android.music.settings2.fragment.DownloadedMusicFragment;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import fk.C4958b0;
import fk.C4960c0;
import kotlin.Unit;
import p291o1.C5567i;
import p291o1.InterfaceC5569j;
import p466x0.C6752v;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2202b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f2201a = i10;
        this.f2202b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC5569j interfaceC5569j;
        p044bk.c<?>[] cVarArrChildSerializers;
        Object obj = this.f2202b;
        switch (this.f2201a) {
            case 0:
                return Boolean.valueOf(((K) obj).f2228k.getValue() != 0);
            case 1:
                AbstractC1526c abstractC1526c = (AbstractC1526c) obj;
                B0 b10 = (B0) C5567i.a(abstractC1526c, E0.f9438a);
                if (!(b10 instanceof I0)) {
                    R.d.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + b10);
                }
                I0 i10 = abstractC1526c.f9591a0;
                I0 i11 = (I0) b10;
                abstractC1526c.f9591a0 = i11;
                if (i10 != null && !kotlin.jvm.internal.l.c(i11, i10) && ((interfaceC5569j = abstractC1526c.f9593c0) != null || !abstractC1526c.f9600j0)) {
                    if (interfaceC5569j != null) {
                        abstractC1526c.s2(interfaceC5569j);
                    }
                    abstractC1526c.f9593c0 = null;
                    abstractC1526c.B2();
                }
                return Unit.f62964a;
            case 2:
                ((E) obj).invoke();
                return Unit.f62964a;
            case 3:
                String uriPattern = (String) obj;
                kotlin.jvm.internal.l.g(uriPattern, "uriPattern");
                return new O4.E(uriPattern, null, null);
            case 4:
                com.apple.android.music.library2.J.a aVar = com.apple.android.music.library2.J.f44065t;
                if (A.b.g()) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.j()) {
                        ((com.apple.android.music.library2.J) obj).B0();
                    }
                }
                return Unit.f62964a;
            case 5:
                int i12 = DownloadedMusicFragment.f49362b;
                ((DownloadedMusicFragment) obj).s1().setEditMode(true);
                return Unit.f62964a;
            case 6:
                E1.M.g((FollowFriendsStepFragment) obj).f();
                return Unit.f62964a;
            case 7:
                fk.C<?> c10 = ((C4958b0) obj).f58298b;
                return (c10 == null || (cVarArrChildSerializers = c10.childSerializers()) == null) ? C4960c0.f58308a : cVarArrChildSerializers;
            default:
                C6752v c6752v = (C6752v) obj;
                T value = c6752v.l.getValue();
                if (value != 0) {
                    return value;
                }
                float fA = c6752v.f82718j.a();
                boolean zIsNaN = Float.isNaN(fA);
                C0 c11 = c6752v.f82715g;
                return !zIsNaN ? c6752v.c(fA, 0.0f, c11.getValue()) : c11.getValue();
        }
    }
}
