package androidx.paging;

import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.paging.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9302W<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4864g<AbstractC9281C<T>> f33134a;

    /* JADX INFO: renamed from: b */
    public final C9284F.c f33135b;

    /* JADX INFO: renamed from: c */
    public final C9284F.b f33136c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<AbstractC9281C.b<T>> f33137d;

    public C9302W(InterfaceC4864g interfaceC4864g, C9284F.c uiReceiver, C9284F.b hintReceiver, InterfaceC21222a cachedPageEvent) {
        C19981l.m26525g(uiReceiver, "uiReceiver");
        C19981l.m26525g(hintReceiver, "hintReceiver");
        C19981l.m26525g(cachedPageEvent, "cachedPageEvent");
        this.f33134a = interfaceC4864g;
        this.f33135b = uiReceiver;
        this.f33136c = hintReceiver;
        this.f33137d = cachedPageEvent;
    }
}
