package V0;

import android.graphics.Canvas;

/* JADX INFO: renamed from: V0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2537c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Canvas f23218a = new Canvas();

    public static final C2536b a(Canvas canvas) {
        C2536b c2536b = new C2536b();
        c2536b.f23214a = canvas;
        return c2536b;
    }

    public static final Canvas b(InterfaceC2557x interfaceC2557x) {
        kotlin.jvm.internal.l.e(interfaceC2557x, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((C2536b) interfaceC2557x).f23214a;
    }
}
