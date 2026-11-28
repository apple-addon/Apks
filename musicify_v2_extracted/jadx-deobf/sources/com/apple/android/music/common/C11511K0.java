package com.apple.android.music.common;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.navigation.fragment.NavHostFragment;
import java.util.Objects;
import p728k5.InterfaceC19679e;

/* JADX INFO: renamed from: com.apple.android.music.common.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11511K0 extends NavHostFragment {
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        InterfaceC19679e interfaceC19679e = getChildFragmentManager().f31362y;
        if (!z10 && interfaceC19679e != null) {
            if (interfaceC19679e instanceof BaseActivityFragment) {
                ((BaseActivityFragment) interfaceC19679e).onFragmentChange(true);
            }
            if (interfaceC19679e instanceof InterfaceC11509J0) {
                ((InterfaceC11509J0) interfaceC19679e).mo15785P();
            }
        }
        if (interfaceC19679e instanceof BaseActivityFragment) {
            ((BaseActivityFragment) interfaceC19679e).onFragmentHidden(z10);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void setArguments(Bundle bundle) {
        if (getContext() == null || getChildFragmentManager() == null) {
            return;
        }
        ComponentCallbacksC9028o componentCallbacksC9028o = getChildFragmentManager().f31362y;
        Objects.toString(componentCallbacksC9028o);
        Objects.toString(bundle);
        if (componentCallbacksC9028o == null || !(componentCallbacksC9028o instanceof BaseActivityFragment)) {
            return;
        }
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        ((BaseActivityFragment) componentCallbacksC9028o).onNewIntent(intent);
    }
}
