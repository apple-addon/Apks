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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class F extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f40068a = 0;

    public final boolean d1(androidx.fragment.app.G g10) {
        ActivityC2871t activity = getActivity();
        return (activity == null || !activity.isFinishing() || isAdded()) && !(g10 != null && g10.Q());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        if (d1(null)) {
            super.dismiss();
        }
        h1(null);
    }

    public void e1() {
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

    public void f1() {
        if (getDialog() != null) {
            Window window = getDialog().getWindow();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            Resources resources = getResources();
            int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
            int dimension2 = (int) resources.getDimension(R.dimen.dialog_height_tablet);
            int i10 = displayMetrics.heightPixels;
            int i11 = f1.i(getActivity());
            if (i11 == 0) {
                i11 = ((int) displayMetrics.density) * 21;
            }
            window.setLayout(dimension, Math.min(i10 - (i11 * 2), dimension2));
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            window.setAttributes(attributes);
        }
    }

    public void g1(Error error) {
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
        StoreListener.a value = StoreListener.a.DISMISS_SIGNIN_DIALOG;
        kotlin.jvm.internal.l.g(value, "value");
        value.toString();
        SingleLiveEventObservable<StoreListener.a> singleLiveEventObservable2 = StoreListener.f51176f;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.postEvent(value);
        }
    }

    public Loader getLoader() {
        return null;
    }

    public final void h1(Intent intent) {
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

    public final void i1(Intent intent) {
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

    public void j1() {
        if (p248lh.b.b().e(this)) {
            return;
        }
        p248lh.b.b().j(2, this, false);
    }

    public final void k1(String str, String str2, ArrayList arrayList, boolean z10) {
        if (getActivity().isFinishing()) {
            return;
        }
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = str;
        cVar.f40224b = str2;
        cVar.f40225c = arrayList;
        cVar.f40226d = z10;
        C3368b.e1(cVar).show(getActivity().M(), "b");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1003) {
            getActivity();
            if (i11 == -1) {
                showLoader(false);
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new J0();
        if (getActivity().getIntent().getExtras() != null) {
            Iterator<String> it = getActivity().getIntent().getExtras().keySet().iterator();
            while (it.hasNext()) {
                Object obj = getActivity().getIntent().getExtras().get(it.next());
                toString();
                Objects.toString(obj);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        StoreListener.f51173c.observe(getViewLifecycleOwner(), new E(this, 0));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
        StoreListener.a(getViewLifecycleOwner());
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
        super.onPause();
        h1(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrimaryNavigationFragmentChanged(boolean z10) {
        toString();
        super.onPrimaryNavigationFragmentChanged(z10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (f1.j(getActivity())) {
            f1();
        } else {
            e1();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        j1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        if (p248lh.b.b().e(this)) {
            try {
                p248lh.b.b().l(this);
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int show(androidx.fragment.app.S s10, String str) {
        if (d1(null)) {
            return super.show(s10, str);
        }
        Objects.toString(s10);
        return 0;
    }

    public final void showLoader(boolean z10) {
        Loader loader = getLoader();
        if (loader != null) {
            if (z10) {
                loader.e(true);
            } else {
                loader.b();
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void startActivity(Intent intent) {
        super.startActivity(intent);
        i1(intent);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void startActivityForResult(Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
        i1(intent);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(androidx.fragment.app.G g10, String str) {
        if (d1(g10)) {
            super.show(g10, str);
        } else {
            Objects.toString(g10);
        }
    }

    public void onSignInCancelled() {
    }
}
