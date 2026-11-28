package p808p1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p984z0.C25512C0;

/* JADX INFO: renamed from: p1.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21396J0 implements InterfaceC21481r1 {

    /* JADX INFO: renamed from: a */
    public ViewTreeObserverOnGlobalLayoutListenerC8824a.j f69494a;

    /* JADX INFO: renamed from: b */
    public C25512C0 f69495b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f69496c = C0558f.m1093h(Boolean.FALSE);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p808p1.InterfaceC21481r1
    /* JADX INFO: renamed from: a */
    public final long mo28150a() {
        if (this.f69495b == null) {
            ViewTreeObserverOnGlobalLayoutListenerC8824a.j jVar = this.f69494a;
            this.f69495b = C0558f.m1093h(jVar != null ? C21424Y.m28163a(ViewTreeObserverOnGlobalLayoutListenerC8824a.this) : C21477q0.f69697c);
            this.f69494a = null;
        }
        C25512C0 c25512c0 = this.f69495b;
        C19981l.m26522d(c25512c0);
        return ((C21477q0) c25512c0.getValue()).f69698a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p808p1.InterfaceC21481r1
    /* JADX INFO: renamed from: b */
    public final boolean mo28151b() {
        return ((Boolean) this.f69496c.getValue()).booleanValue();
    }
}
