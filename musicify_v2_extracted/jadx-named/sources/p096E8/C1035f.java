package p096E8;

import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p603dc.C18088c;
import p870s8.InterfaceC23124f;

/* JADX INFO: renamed from: E8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1035f<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public static final C1035f<T> f3289a = new C1035f<>();

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        InterfaceC23124f it = (InterfaceC23124f) obj;
        C19981l.m26525g(it, "it");
        C18088c.m24075b("DownloadManagerV3handleDownloadQueueEvent() ON_QUEUE_RESTORED EMPTY QUEUE cancelling all...");
        it.mo29412a();
    }
}
