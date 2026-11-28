package p808p1;

import android.content.ClipData;
import android.content.ClipboardManager;
import kotlin.Unit;

/* JADX INFO: renamed from: p1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21452i implements InterfaceC21462l0 {

    /* JADX INFO: renamed from: a */
    public final C21455j f69614a;

    public C21452i(C21455j c21455j) {
        this.f69614a = c21455j;
    }

    @Override // p808p1.InterfaceC21462l0
    /* JADX INFO: renamed from: a */
    public final Unit mo28187a(C21456j0 c21456j0) {
        ClipboardManager clipboardManager = this.f69614a.f69626a;
        if (c21456j0 == null) {
            clipboardManager.clearPrimaryClip();
        } else {
            clipboardManager.setPrimaryClip(c21456j0.f69627a);
        }
        return Unit.f64582a;
    }

    @Override // p808p1.InterfaceC21462l0
    /* JADX INFO: renamed from: b */
    public final C21456j0 mo28188b() {
        ClipData primaryClip = this.f69614a.f69626a.getPrimaryClip();
        if (primaryClip != null) {
            return new C21456j0(primaryClip);
        }
        return null;
    }

    @Override // p808p1.InterfaceC21462l0
    /* JADX INFO: renamed from: c */
    public final ClipboardManager mo28189c() {
        return this.f69614a.f69626a;
    }
}
