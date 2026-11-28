package p262M9;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.Iterator;
import p067D1.C0767v;

/* JADX INFO: renamed from: M9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3664i {

    /* JADX INFO: renamed from: a */
    public static C3664i f12495a;

    /* JADX INFO: renamed from: a */
    public static C3664i m5668a() {
        if (f12495a == null) {
            f12495a = new C3664i();
        }
        return f12495a;
    }

    /* JADX INFO: renamed from: b */
    public static void m5669b(Context context, ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle, C3672q c3672q) {
        BaseActivity baseActivityM1398j = C0767v.m1398j(context);
        if (baseActivityM1398j == null) {
            baseActivityM1398j = null;
        }
        if (baseActivityM1398j == null) {
            return;
        }
        C8990H c8990hM12337M = baseActivityM1398j.m12337M();
        if (c8990hM12337M.m12166Q() && c3672q.f12517a) {
            return;
        }
        BaseActivity baseActivityM1398j2 = C0767v.m1398j(context);
        if (baseActivityM1398j2 == null) {
            baseActivityM1398j2 = null;
        }
        if (baseActivityM1398j2 == null || c8990hM12337M.m12166Q()) {
            return;
        }
        componentCallbacksC9028o.setArguments(bundle);
        int i10 = bundle.getInt("startEnterTransition");
        int i11 = bundle.getInt("startExitTransition");
        int i12 = bundle.getInt("finishEnterTransition", 0);
        int i13 = bundle.getInt("finishExitTransition", 0);
        if (i10 == 0) {
            i10 = R.anim.activity_fade_in;
        }
        if (i11 == 0) {
            i11 = R.anim.activity_hold;
        }
        if (i12 == 0) {
            i12 = R.anim.activity_hold;
        }
        if (i13 == 0) {
            i13 = R.anim.activity_fade_out;
        }
        C9008a c9008a = new C9008a(c8990hM12337M);
        if (c3672q.f12517a) {
            C9008a c9008a2 = new C9008a(c8990hM12337M);
            Iterator<ComponentCallbacksC9028o> it = baseActivityM1398j2.m12337M().f31340c.m12262f().iterator();
            while (it.hasNext()) {
                c9008a2.m12302m(it.next());
                c8990hM12337M.m12169T();
            }
            try {
                c9008a2.m12299j();
            } catch (IllegalStateException unused) {
            }
        } else {
            ComponentCallbacksC9028o componentCallbacksC9028oM12157D = c8990hM12337M.m12157D(R.id.dialog_view);
            if (componentCallbacksC9028oM12157D != null && !componentCallbacksC9028oM12157D.isRemoving()) {
                c9008a.f31440b = i10;
                c9008a.f31441c = i11;
                c9008a.f31442d = i12;
                c9008a.f31443e = i13;
                c9008a.m12301l(componentCallbacksC9028oM12157D);
            }
        }
        c9008a.f31440b = i10;
        c9008a.f31441c = i11;
        c9008a.f31442d = i12;
        c9008a.f31443e = i13;
        c9008a.mo12268d(R.id.dialog_view, componentCallbacksC9028o, null, 1);
        c9008a.m12267c(null);
        c9008a.m12304o(componentCallbacksC9028o);
        try {
            c9008a.m12297h(true);
        } catch (IllegalStateException unused2) {
        }
    }
}
