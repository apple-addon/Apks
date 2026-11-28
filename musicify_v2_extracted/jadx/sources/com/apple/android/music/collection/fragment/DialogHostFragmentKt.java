package com.apple.android.music.collection.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library3.librarypin.p;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogHostFragmentKt {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public static final void a(Bundle bundle, Class<?> cls) {
        l.g(bundle, "<this>");
        bundle.putSerializable(DialogHostFragment.f38410d, cls);
        bundle.putInt(DialogHostFragment.f38411e, R.style.AppTheme_DialogFlowDialog);
        bundle.putInt(DialogHostFragment.f38412f, R.dimen.dialog_flow_container_width);
        bundle.putInt(DialogHostFragment.f38413g, R.dimen.dialog_flow_container_height);
    }

    public static final void b(Bundle bundle) {
        l.g(bundle, "<this>");
        bundle.putBoolean("intent_key_is_dialog_flow", true);
        bundle.putBoolean("intent_key_is_dialog_flow_origin", true);
    }

    public static final boolean c(Bundle bundle) {
        l.g(bundle, "<this>");
        return bundle.getBoolean("intent_key_is_dialog_flow");
    }

    public static final boolean d(View view) {
        l.g(view, "<this>");
        try {
            Bundle arguments = ((BaseActivityFragment) p.g(view)).getArguments();
            return arguments != null && c(arguments);
        } catch (IllegalStateException unused) {
            Method enclosingMethod = a.class.getEnclosingMethod();
            if (enclosingMethod != null) {
                enclosingMethod.getName();
            }
            return false;
        }
    }

    public static final void e(View view, Bundle bundle) {
        l.g(view, "<this>");
        try {
            f(p.g(view), bundle);
        } catch (IllegalStateException unused) {
        }
    }

    public static final void f(ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle) {
        l.g(componentCallbacksC2867o, "<this>");
        Bundle arguments = componentCallbacksC2867o.getArguments();
        bundle.putBoolean("intent_key_is_dialog_flow", arguments != null ? arguments.getBoolean("intent_key_is_dialog_flow") : false);
    }
}
