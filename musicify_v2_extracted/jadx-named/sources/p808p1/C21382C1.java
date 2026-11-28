package p808p1;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import java.util.LinkedHashMap;
import p292Nj.C4054H;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p984z0.AbstractC25634x;

/* JADX INFO: renamed from: p1.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21382C1 {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f69467a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4899x0 m28144a(Context context) {
        InterfaceC4899x0 interfaceC4899x0;
        LinkedHashMap linkedHashMap = f69467a;
        synchronized (linkedHashMap) {
            try {
                Object objM16667E = linkedHashMap.get(context);
                if (objM16667E == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
                    objM16667E = C12947Q0.m16667E(new C4877m0(new C21376A1(contentResolver, uriFor, new C21379B1(c4677cM6971a, Handler.createAsync(Looper.getMainLooper())), c4677cM6971a, context, null)), C4054H.m6143b(), InterfaceC4893u0.a.m7129a(3), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objM16667E);
                }
                interfaceC4899x0 = (InterfaceC4899x0) objM16667E;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC4899x0;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC25634x m28145b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC25634x) {
            return (AbstractC25634x) tag;
        }
        return null;
    }
}
