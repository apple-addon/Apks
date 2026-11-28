package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC9000S;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p137G7.C1573a;
import p753lh.C20390b;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11320F extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f41248a = 0;

    /* JADX INFO: renamed from: d1 */
    public final boolean m15678d1(AbstractC8989G abstractC8989G) {
        ActivityC9033t activity = getActivity();
        return (activity == null || !activity.isFinishing() || isAdded()) && !(abstractC8989G != null && abstractC8989G.m12166Q());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        if (m15678d1(null)) {
            super.dismiss();
        }
        m15679h1(null);
    }

    /* JADX INFO: renamed from: e1 */
    public void mo15668e1() {
        if (getDialog() != null) {
            Window window = getDialog().getWindow();
            window.setLayout(-1, -1);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public void mo15669f1() {
        if (getDialog() != null) {
            Window window = getDialog().getWindow();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            Resources resources = getResources();
            int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
            int dimension2 = (int) resources.getDimension(R.dimen.dialog_height_tablet);
            int i10 = displayMetrics.heightPixels;
            int iM19405i = C15557f1.m19405i(getActivity());
            if (iM19405i == 0) {
                iM19405i = ((int) displayMetrics.density) * 21;
            }
            window.setLayout(dimension, Math.min(i10 - (iM19405i * 2), dimension2));
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: renamed from: g1 */
    public void mo15670g1(Error error) {
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.EnumC15521a value = StoreListener.EnumC15521a.DISMISS_SIGNIN_DIALOG;
        C19981l.m26525g(value, "value");
        value.toString();
        SingleLiveEventObservable<StoreListener.EnumC15521a> singleLiveEventObservable2 = StoreListener.f52556f;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.postEvent(value);
        }
    }

    public Loader getLoader() {
        return null;
    }

    /* JADX INFO: renamed from: h1 */
    public final void m15679h1(Intent intent) {
        int intExtra;
        int intExtra2;
        if (getActivity() != null) {
            Intent intent2 = getActivity().getIntent();
            if (intent2.hasExtra("finishEnterTransition") && intent2.hasExtra("finishExitTransition")) {
                intExtra = intent2.getIntExtra("finishEnterTransition", 0);
                intExtra2 = intent2.getIntExtra("finishExitTransition", 0);
            } else {
                intExtra = new int[]{0, 0, 0, 0}[2];
                intExtra2 = new int[]{0, 0, 0, 0}[3];
            }
            if (intExtra < 0 || intExtra2 < 0) {
                return;
            }
            getActivity().overridePendingTransition(intExtra, intExtra2);
        }
    }

    /* JADX INFO: renamed from: i1 */
    public final void m15680i1(Intent intent) {
        int intExtra;
        int intExtra2;
        if (intent.hasExtra("startEnterTransition") && intent.hasExtra("startExitTransition")) {
            intExtra = intent.getIntExtra("startEnterTransition", 0);
            intExtra2 = intent.getIntExtra("startExitTransition", 0);
        } else if (intent.getAction() != null) {
            intExtra = -1;
            intExtra2 = -1;
        } else {
            intExtra = new int[]{0, 0, 0, 0}[0];
            intExtra2 = new int[]{0, 0, 0, 0}[1];
        }
        if (intExtra < 0 || intExtra2 < 0) {
            return;
        }
        getActivity().overridePendingTransition(intExtra, intExtra2);
    }

    /* JADX INFO: renamed from: j1 */
    public void mo15681j1() {
        if (C20390b.m26863b().m26866e(this)) {
            return;
        }
        C20390b.m26863b().m26871j(2, this, false);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m15682k1(String str, String str2, ArrayList arrayList, boolean z10) {
        if (getActivity().isFinishing()) {
            return;
        }
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = str;
        cVar.f41407b = str2;
        cVar.f41408c = arrayList;
        cVar.f41409d = z10;
        C11378b.m15723e1(cVar).show(getActivity().m12337M(), "b");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1003) {
            getActivity();
            if (i11 == -1) {
                showLoader(false);
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new C15502J0();
        if (getActivity().getIntent().getExtras() != null) {
            Iterator<String> it = getActivity().getIntent().getExtras().keySet().iterator();
            while (it.hasNext()) {
                Object obj = getActivity().getIntent().getExtras().get(it.next());
                toString();
                Objects.toString(obj);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        StoreListener.f52553c.observe(getViewLifecycleOwner(), new C11319E(this, 0));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.m19377a(getViewLifecycleOwner());
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onPause() {
        super.onPause();
        m15679h1(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrimaryNavigationFragmentChanged(boolean z10) {
        toString();
        super.onPrimaryNavigationFragmentChanged(z10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (C15557f1.m19406j(getActivity())) {
            mo15669f1();
        } else {
            mo15668e1();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        mo15681j1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        if (C20390b.m26863b().m26866e(this)) {
            try {
                C20390b.m26863b().m26873l(this);
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int show(AbstractC9000S abstractC9000S, String str) {
        if (m15678d1(null)) {
            return super.show(abstractC9000S, str);
        }
        Objects.toString(abstractC9000S);
        return 0;
    }

    public final void showLoader(boolean z10) {
        Loader loader = getLoader();
        if (loader != null) {
            if (z10) {
                loader.m16163e(true);
            } else {
                loader.m16160b();
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void startActivity(Intent intent) {
        super.startActivity(intent);
        m15680i1(intent);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void startActivityForResult(Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
        m15680i1(intent);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(AbstractC8989G abstractC8989G, String str) {
        if (m15678d1(abstractC8989G)) {
            super.show(abstractC8989G, str);
        } else {
            Objects.toString(abstractC8989G);
        }
    }

    public void onSignInCancelled() {
    }
}
