package p312p1;

import Nj.H;
import Pj.c;
import Pj.k;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import java.util.LinkedHashMap;
import p506z0.AbstractC7007x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f67783a = new LinkedHashMap();

    public static final x0 a(Context context) {
        x0 x0Var;
        LinkedHashMap linkedHashMap = f67783a;
        synchronized (linkedHashMap) {
            try {
                Object objE = linkedHashMap.get(context);
                if (objE == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    c cVarA = k.a(-1, 6, null);
                    objE = Q0.E(new m0(new A1(contentResolver, uriFor, new B1(cVarA, Handler.createAsync(Looper.getMainLooper())), cVarA, context, null)), H.b(), u0.a.a(3), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objE);
                }
                x0Var = (x0) objE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return x0Var;
    }

    public static final AbstractC7007x b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC7007x) {
            return (AbstractC7007x) tag;
        }
        return null;
    }
}
