package p808p1;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: p1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21455j implements InterfaceC21465m0 {

    /* JADX INFO: renamed from: a */
    public final ClipboardManager f69626a;

    public C21455j(Context context) {
        Object systemService = context.getSystemService("clipboard");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f69626a = (ClipboardManager) systemService;
    }
}
