package p312p1;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5664j implements InterfaceC5671m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f67941a;

    public C5664j(Context context) {
        Object systemService = context.getSystemService("clipboard");
        l.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f67941a = (ClipboardManager) systemService;
    }
}
