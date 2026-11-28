package p212K;

import android.content.Intent;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9165e0;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import mc.AbstractC20647v;
import p298O4.C4386s;
import p361R4.C5006c;
import p419U0.C6543c;
import p419U0.C6544d;
import p508Yb.AbstractC7972f;
import p517Z.C8035i;
import p558b0.C9610J1;
import p694ic.C19139c;
import p756m0.C20448q;
import p785o0.C20945o;
import p786o1.C21008k;
import p786o1.C21024s;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: K.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2964L0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9595b;

    public /* synthetic */ C2964L0(Object obj, int i10) {
        this.f9594a = i10;
        this.f9595b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f9595b;
        switch (this.f9594a) {
            case 0:
                return new C6543c(((C2966M0) obj).f9612e0);
            case 1:
                C5006c c5006c = ((C4386s) obj).f14915h;
                if (!c5006c.f17070i) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (c5006c.f17071j.f31896d != AbstractC9187u.b.DESTROYED) {
                    return ((C5006c.a) C9165e0.b.m12815a(c5006c.f17062a, (C9165e0.c) c5006c.f17074m.getValue(), 4).m12813b(C19965G.f64588a.mo26494b(C5006c.a.class))).f17075a;
                }
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
            case 2:
                C8035i c8035i = (C8035i) obj;
                c8035i.f27874q0.invoke(Boolean.valueOf(!c8035i.f27873p0));
                return Unit.f64582a;
            case 3:
                return Boolean.valueOf(((C9610J1) obj).f34795a.mo31756a() > 0.0f);
            case 4:
                int i10 = GenericProfileFragment.f48895y;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                return new C19139c(genericProfileFragment.getActivity(), genericProfileFragment.getArguments());
            case 5:
                int i11 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                String profileShareUrl = socialProfileFragment.m19142t1().getProfileShareUrl();
                if (profileShareUrl != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(AppleHeaderName.ContentTypePlainText);
                    intent.putExtra("android.intent.extra.TEXT", profileShareUrl);
                    socialProfileFragment.startActivity(Intent.createChooser(intent, null));
                }
                return Unit.f64582a;
            case 6:
                return Float.valueOf(((Number) ((InterfaceC25516D1) obj).getValue()).floatValue());
            case 7:
                return (C6544d) ((C20448q) obj).f66412y.getValue();
            case 8:
                ((AbstractC20647v) obj).m27213d1();
                return Unit.f64582a;
            default:
                C20945o c20945o = (C20945o) obj;
                c20945o.f68084g0 = null;
                C21008k.m27770g(c20945o).m27572Q();
                C21008k.m27770g(c20945o).m27571P();
                C21024s.m27795a(c20945o);
                return Boolean.TRUE;
        }
    }
}
