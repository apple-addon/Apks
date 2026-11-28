package p218K5;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import kotlin.jvm.internal.C19981l;
import p135G5.C1559o;

/* JADX INFO: renamed from: K5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3239f implements InterfaceC3237d {

    /* JADX INFO: renamed from: a */
    public static final C3239f f10813a = new C3239f();

    @Override // p218K5.InterfaceC3237d
    /* JADX INFO: renamed from: a */
    public final C1559o mo5099a(Context context, InterfaceC3234a densityCompatHelper) {
        C19981l.m26525g(densityCompatHelper, "densityCompatHelper");
        WindowManager windowManager = context.isUiContext() ? (WindowManager) context.getSystemService(WindowManager.class) : (WindowManager) context.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        C19981l.m26524f(bounds, "getBounds(...)");
        return new C1559o(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }
}
