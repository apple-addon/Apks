package com.apple.android.music.icloud2.fragment;

import android.os.Bundle;
import com.apple.android.music.R;
import kotlin.Metadata;
import p010Aa.C0100f;
import p295O1.C4303q;
import p548a9.C8452i;
import p548a9.C8456m;
import p567b9.AbstractC9876b;
import p567b9.C9852D;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationStartFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44577e = 0;

    @Override // p567b9.AbstractC9876b, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        if (bundle == null) {
            m14175t1().setChildAccountToCreate(null);
        }
        super.onCreate(bundle);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-308748762);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.create_child_id_actionbar);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        interfaceC25604n.mo31810P(2057047974);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(this)) || (i10 & 6) == 4;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C0100f(this, 3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, false, new C8452i(strM6520s2, true, (InterfaceC21222a) objMo31795A), C9852D.f35953a, interfaceC25604n, 196608, 22);
        interfaceC25604n.mo31804J();
    }
}
