package com.apple.android.music.social.fragments;

import android.os.Bundle;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p672hb.C18910n;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15165o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51503a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f51504b;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f51504b;
        switch (this.f51503a) {
            case 0:
                Bundle bundle = (Bundle) obj2;
                int i10 = SocialProfileFragment.f51437g;
                C19981l.m26525g((String) obj, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj3;
                if (bundle.getBoolean("social_edit_profile_deleted")) {
                    C0953M.m1666g(socialProfileFragment).m6721f();
                } else {
                    socialProfileFragment.m19142t1().reload(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                C18910n.m25130a((InterfaceC21222a) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C15165o(SocialProfileFragment socialProfileFragment) {
        this.f51504b = socialProfileFragment;
    }
}
