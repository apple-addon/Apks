package p312p1;

import android.content.ClipData;
import android.content.ClipboardManager;
import kotlin.Unit;

/* JADX INFO: renamed from: p1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5662i implements InterfaceC5669l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5664j f67929a;

    public C5662i(C5664j c5664j) {
        this.f67929a = c5664j;
    }

    @Override // p312p1.InterfaceC5669l0
    public final Unit a(C5665j0 c5665j0) {
        ClipboardManager clipboardManager = this.f67929a.f67941a;
        if (c5665j0 == null) {
            clipboardManager.clearPrimaryClip();
        } else {
            clipboardManager.setPrimaryClip(c5665j0.f67942a);
        }
        return Unit.f62964a;
    }

    @Override // p312p1.InterfaceC5669l0
    public final C5665j0 b() {
        ClipData primaryClip = this.f67929a.f67941a.getPrimaryClip();
        if (primaryClip != null) {
            return new C5665j0(primaryClip);
        }
        return null;
    }

    @Override // p312p1.InterfaceC5669l0
    public final ClipboardManager c() {
        return this.f67929a.f67941a;
    }
}
