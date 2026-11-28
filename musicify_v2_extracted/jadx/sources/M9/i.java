package M9;

import D1.v;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.H;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i f12343a;

    public static i a() {
        if (f12343a == null) {
            f12343a = new i();
        }
        return f12343a;
    }

    public static void b(Context context, ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle, q qVar) {
        BaseActivity baseActivityJ = v.j(context);
        if (baseActivityJ == null) {
            baseActivityJ = null;
        }
        if (baseActivityJ == null) {
            return;
        }
        H hM = baseActivityJ.M();
        if (hM.Q() && qVar.f12365a) {
            return;
        }
        BaseActivity baseActivityJ2 = v.j(context);
        if (baseActivityJ2 == null) {
            baseActivityJ2 = null;
        }
        if (baseActivityJ2 == null || hM.Q()) {
            return;
        }
        componentCallbacksC2867o.setArguments(bundle);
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
        C2853a c2853a = new C2853a(hM);
        if (qVar.f12365a) {
            C2853a c2853a2 = new C2853a(hM);
            Iterator<ComponentCallbacksC2867o> it = baseActivityJ2.M().f30883c.f().iterator();
            while (it.hasNext()) {
                c2853a2.m(it.next());
                hM.T();
            }
            try {
                c2853a2.j();
            } catch (IllegalStateException unused) {
            }
        } else {
            ComponentCallbacksC2867o componentCallbacksC2867oD = hM.D(R.id.dialog_view);
            if (componentCallbacksC2867oD != null && !componentCallbacksC2867oD.isRemoving()) {
                c2853a.f30980b = i10;
                c2853a.f30981c = i11;
                c2853a.f30982d = i12;
                c2853a.f30983e = i13;
                c2853a.l(componentCallbacksC2867oD);
            }
        }
        c2853a.f30980b = i10;
        c2853a.f30981c = i11;
        c2853a.f30982d = i12;
        c2853a.f30983e = i13;
        c2853a.d(R.id.dialog_view, componentCallbacksC2867o, null, 1);
        c2853a.c(null);
        c2853a.o(componentCallbacksC2867o);
        try {
            c2853a.h(true);
        } catch (IllegalStateException unused2) {
        }
    }
}
