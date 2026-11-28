package com.apple.android.music.library2;

import Nj.C1699g;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.ListPreferenceFragment;
import kotlin.Unit;
import l0.b1.a;
import p233l0.b1;
import p506z0.A0;

/* JADX INFO: renamed from: com.apple.android.music.library2.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3659q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44291b;

    public /* synthetic */ C3659q(Object obj, int i10) {
        this.f44290a = i10;
        this.f44291b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f44291b;
        switch (this.f44290a) {
            case 0:
                return Boolean.valueOf(LibraryRecyclerContentFragment.w1((LibraryRecyclerContentFragment) obj));
            case 1:
                return new A0(((ListPreferenceFragment) obj).f49437c);
            case 2:
                return "Error declining follow request " + ((String) obj);
            case 3:
                ((p090e0.g) obj).close();
                return Unit.f62964a;
            case 4:
                b1 b1Var = (b1) obj;
                C1699g.c(b1Var.f2(), null, null, b1Var.new a(null), 3);
                return Boolean.TRUE;
            case 5:
                return (p203jb.s) ((p243lb.b) obj).f64302i.getValue();
            default:
                int i10 = ReplayInAppFragment.f48404e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
        }
    }
}
