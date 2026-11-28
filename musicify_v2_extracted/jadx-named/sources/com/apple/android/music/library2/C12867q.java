package com.apple.android.music.library2;

import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.ListPreferenceFragment;
import kotlin.Unit;
import lb.C20307b;
import p292Nj.C4101g;
import p610e0.InterfaceC18222g;
import p713jb.C19494s;
import p740l0.C20052b1;
import p740l0.C20052b1.a;
import p803oi.InterfaceC21222a;
import p984z0.C25506A0;

/* JADX INFO: renamed from: com.apple.android.music.library2.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12867q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45519a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45520b;

    public /* synthetic */ C12867q(Object obj, int i10) {
        this.f45519a = i10;
        this.f45520b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f45520b;
        switch (this.f45519a) {
            case 0:
                return Boolean.valueOf(LibraryRecyclerContentFragment.m16627w1((LibraryRecyclerContentFragment) obj));
            case 1:
                return new C25506A0(((ListPreferenceFragment) obj).f50807c);
            case 2:
                return "Error declining follow request " + ((String) obj);
            case 3:
                ((InterfaceC18222g) obj).close();
                return Unit.f64582a;
            case 4:
                C20052b1 c20052b1 = (C20052b1) obj;
                C4101g.m6221c(c20052b1.m6437f2(), null, null, c20052b1.new a(null), 3);
                return Boolean.TRUE;
            case 5:
                return (C19494s) ((C20307b) obj).f65943i.getValue();
            default:
                int i10 = ReplayInAppFragment.f49762e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
        }
    }
}
