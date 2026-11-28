package p888u1;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import p112F3.C1255m;
import p758m2.C20565g;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: u1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23396a {
    /* JADX INFO: renamed from: a */
    public static final long m29690a(InterfaceC25604n interfaceC25604n, int i10) {
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        Resources resources = (Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        Resources.Theme theme = context.getTheme();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        return C1255m.m2189c(resources.getColor(i10, theme));
    }
}
