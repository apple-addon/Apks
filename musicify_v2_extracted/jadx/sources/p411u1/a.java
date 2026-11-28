package p411u1;

import F3.m;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p253m2.g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final long a(InterfaceC6988n interfaceC6988n, int i10) {
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        Resources resources = (Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c);
        Resources.Theme theme = context.getTheme();
        ThreadLocal<TypedValue> threadLocal = g.f65057a;
        return m.c(resources.getColor(i10, theme));
    }
}
