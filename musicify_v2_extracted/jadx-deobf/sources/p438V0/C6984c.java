package p438V0;

import android.graphics.Canvas;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: V0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6984c {

    /* JADX INFO: renamed from: a */
    public static final Canvas f23518a = new Canvas();

    /* JADX INFO: renamed from: a */
    public static final C6982b m9426a(Canvas canvas) {
        C6982b c6982b = new C6982b();
        c6982b.f23514a = canvas;
        return c6982b;
    }

    /* JADX INFO: renamed from: b */
    public static final Canvas m9427b(InterfaceC7016x interfaceC7016x) {
        C19981l.m26523e(interfaceC7016x, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((C6982b) interfaceC7016x).f23514a;
    }
}
