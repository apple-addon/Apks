package p398T0;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import p108F.C1185L;
import p108F.C1197Y;

/* JADX INFO: renamed from: T0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6249m {

    /* JADX INFO: renamed from: a */
    public final C6255s f20982a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f20983b;

    /* JADX INFO: renamed from: c */
    public final C1185L<C6228J> f20984c = C1197Y.m2083a();

    /* JADX INFO: renamed from: d */
    public final C1185L<InterfaceC6246j> f20985d = C1197Y.m2083a();

    /* JADX INFO: renamed from: e */
    public boolean f20986e;

    public C6249m(C6255s c6255s, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        this.f20982a = c6255s;
        this.f20983b = viewTreeObserverOnGlobalLayoutListenerC8824a;
    }

    /* JADX INFO: renamed from: a */
    public final void m8554a() {
        if (this.f20986e) {
            return;
        }
        this.f20983b.m11464I(new C6248l(0, this, C6249m.class, "invalidateNodes", "invalidateNodes()V", 0));
        this.f20986e = true;
    }
}
