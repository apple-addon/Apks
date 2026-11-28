package com.apple.android.music.social.fragments;

import E1.M;
import android.os.Bundle;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50132a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50133b;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f50133b;
        switch (this.f50132a) {
            case 0:
                Bundle bundle = (Bundle) obj2;
                int i10 = SocialProfileFragment.f50066g;
                kotlin.jvm.internal.l.g((String) obj, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj3;
                if (bundle.getBoolean("social_edit_profile_deleted")) {
                    M.g(socialProfileFragment).f();
                } else {
                    socialProfileFragment.t1().reload(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p162hb.n.a((p308oi.a) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ o(SocialProfileFragment socialProfileFragment) {
        this.f50133b = socialProfileFragment;
    }
}
