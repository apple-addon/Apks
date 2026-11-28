package K;

import O4.C1808s;
import android.content.Intent;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import kotlin.Unit;
import p024b0.J1;
import p263mc.AbstractC5502v;
import p291o1.C5571k;
import p291o1.C5583s;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9483b;

    public /* synthetic */ L0(Object obj, int i10) {
        this.f9482a = i10;
        this.f9483b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f9483b;
        switch (this.f9482a) {
            case 0:
                return new U0.c(((M0) obj).f9500e0);
            case 1:
                R4.c cVar = ((C1808s) obj).f14727h;
                if (!cVar.f16857i) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (cVar.f16858j.f31431d != AbstractC2922u.b.DESTROYED) {
                    return ((R4.c.a) androidx.lifecycle.e0.b.a(cVar.f16849a, (androidx.lifecycle.e0.c) cVar.f16860m.getValue(), 4).b(kotlin.jvm.internal.G.f62970a.b(R4.c.a.class))).f16861a;
                }
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
            case 2:
                Z.i iVar = (Z.i) obj;
                iVar.f27487q0.invoke(Boolean.valueOf(!iVar.f27486p0));
                return Unit.f62964a;
            case 3:
                return Boolean.valueOf(((J1) obj).f34272a.a() > 0.0f);
            case 4:
                int i10 = GenericProfileFragment.f47608y;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                return new p184ic.c(genericProfileFragment.getActivity(), genericProfileFragment.getArguments());
            case 5:
                int i11 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                String profileShareUrl = socialProfileFragment.t1().getProfileShareUrl();
                if (profileShareUrl != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(AppleHeaderName.ContentTypePlainText);
                    intent.putExtra("android.intent.extra.TEXT", profileShareUrl);
                    socialProfileFragment.startActivity(Intent.createChooser(intent, null));
                }
                return Unit.f62964a;
            case 6:
                return Float.valueOf(((Number) ((D1) obj).getValue()).floatValue());
            case 7:
                return (U0.d) ((p251m0.q) obj).f64762y.getValue();
            case 8:
                ((AbstractC5502v) obj).d1();
                return Unit.f62964a;
            default:
                p290o0.o oVar = (p290o0.o) obj;
                oVar.f66415g0 = null;
                C5571k.g(oVar).Q();
                C5571k.g(oVar).P();
                C5583s.a(oVar);
                return Boolean.TRUE;
        }
    }
}
