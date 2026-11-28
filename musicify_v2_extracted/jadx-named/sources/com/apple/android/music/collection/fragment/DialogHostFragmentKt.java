package com.apple.android.music.collection.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library3.librarypin.C13018p;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogHostFragmentKt {

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragmentKt$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10669a {
    }

    /* JADX INFO: renamed from: a */
    public static final void m15258a(Bundle bundle, Class<?> cls) {
        C19981l.m26525g(bundle, "<this>");
        bundle.putSerializable(DialogHostFragment.f39579d, cls);
        bundle.putInt(DialogHostFragment.f39580e, R.style.AppTheme_DialogFlowDialog);
        bundle.putInt(DialogHostFragment.f39581f, R.dimen.dialog_flow_container_width);
        bundle.putInt(DialogHostFragment.f39582g, R.dimen.dialog_flow_container_height);
    }

    /* JADX INFO: renamed from: b */
    public static final void m15259b(Bundle bundle) {
        C19981l.m26525g(bundle, "<this>");
        bundle.putBoolean("intent_key_is_dialog_flow", true);
        bundle.putBoolean("intent_key_is_dialog_flow_origin", true);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15260c(Bundle bundle) {
        C19981l.m26525g(bundle, "<this>");
        return bundle.getBoolean("intent_key_is_dialog_flow");
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m15261d(View view) {
        C19981l.m26525g(view, "<this>");
        try {
            Bundle arguments = ((BaseActivityFragment) C13018p.m16744g(view)).getArguments();
            return arguments != null && m15260c(arguments);
        } catch (IllegalStateException unused) {
            Method enclosingMethod = C10669a.class.getEnclosingMethod();
            if (enclosingMethod != null) {
                enclosingMethod.getName();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m15262e(View view, Bundle bundle) {
        C19981l.m26525g(view, "<this>");
        try {
            m15263f(C13018p.m16744g(view), bundle);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m15263f(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle) {
        C19981l.m26525g(componentCallbacksC9028o, "<this>");
        Bundle arguments = componentCallbacksC9028o.getArguments();
        bundle.putBoolean("intent_key_is_dialog_flow", arguments != null ? arguments.getBoolean("intent_key_is_dialog_flow") : false);
    }
}
