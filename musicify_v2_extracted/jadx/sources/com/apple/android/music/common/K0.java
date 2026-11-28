package com.apple.android.music.common;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.navigation.fragment.NavHostFragment;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class K0 extends NavHostFragment {
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        p218k5.e eVar = getChildFragmentManager().f30903y;
        if (!z10 && eVar != null) {
            if (eVar instanceof BaseActivityFragment) {
                ((BaseActivityFragment) eVar).onFragmentChange(true);
            }
            if (eVar instanceof J0) {
                ((J0) eVar).P();
            }
        }
        if (eVar instanceof BaseActivityFragment) {
            ((BaseActivityFragment) eVar).onFragmentHidden(z10);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void setArguments(Bundle bundle) {
        if (getContext() == null || getChildFragmentManager() == null) {
            return;
        }
        ComponentCallbacksC2867o componentCallbacksC2867o = getChildFragmentManager().f30903y;
        Objects.toString(componentCallbacksC2867o);
        Objects.toString(bundle);
        if (componentCallbacksC2867o == null || !(componentCallbacksC2867o instanceof BaseActivityFragment)) {
            return;
        }
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        ((BaseActivityFragment) componentCallbacksC2867o).onNewIntent(intent);
    }
}
