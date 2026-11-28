package com.apple.android.music.icloud2.fragment;

import O1.q;
import android.os.Bundle;
import com.apple.android.music.R;
import kotlin.Metadata;
import p011a9.m;
import p033b9.AbstractC3088b;
import p033b9.D;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationStartFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43359e = 0;

    @Override // p033b9.AbstractC3088b, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        if (bundle == null) {
            t1().setChildAccountToCreate(null);
        }
        super.onCreate(bundle);
    }

    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-308748762);
        String strS = q.s(interfaceC6988n, R.string.create_child_id_actionbar);
        String strS2 = q.s(interfaceC6988n, R.string.next);
        interfaceC6988n.P(2057047974);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(this)) || (i10 & 6) == 4;
        Object objA = interfaceC6988n.A();
        if (z10 || objA == InterfaceC6988n.a.f86081a) {
            objA = new Aa.f(this, 3);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        m.a(strS, null, false, new p011a9.i(strS2, true, (p308oi.a) objA), D.f35406a, interfaceC6988n, 196608, 22);
        interfaceC6988n.J();
    }
}
