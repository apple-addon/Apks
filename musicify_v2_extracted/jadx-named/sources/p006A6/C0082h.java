package p006A6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.collection.mediaapi.viewmodel.C11168v;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0869a;
import p083Dh.InterfaceC0877i;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2293f;
import p259M6.C3651d;
import p270Mh.C3749c;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: A6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0082h implements InterfaceC0877i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10503a f299a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11168v f300b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3651d f301c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f302d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f303e;

    public /* synthetic */ C0082h(C10503a c10503a, C11168v c11168v, C3651d c3651d, List list, String str) {
        this.f299a = c10503a;
        this.f300b = c11168v;
        this.f301c = c3651d;
        this.f302d = list;
        this.f303e = str;
    }

    @Override // p083Dh.InterfaceC0877i
    public final Object get() {
        AbstractC25927m abstractC25927mM32286e;
        final C10503a c10503a = this.f299a;
        PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin = c10503a.f38363C;
        final C11168v c11168v = this.f300b;
        if (!playlistDialogJNIConnectorKotlin.tryAcquire(c11168v)) {
            return C0087m.m225a("addItemsToPlaylist: another add-with-dialog is already in progress");
        }
        if (c10503a.isReady()) {
            int i10 = C2293f.f7367k;
            SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
            C19981l.m26525g(library, "library");
            C3651d playlist = this.f301c;
            C19981l.m26525g(playlist, "playlist");
            List list = this.f302d;
            C1002a operationManager = c10503a.f38368d;
            C19981l.m26525g(operationManager, "operationManager");
            C1000b idGenerator = c10503a.f38369e;
            C19981l.m26525g(idGenerator, "idGenerator");
            C2293f c2293f = new C2293f(library, playlist, list, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement(), this.f303e);
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2293f.m32296l(new C4507d(executorService)), new C1570i(c2293f, operationManager)), new C1569h(c2293f, operationManager)), new C1571j(c2293f, operationManager));
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("addItemToPlaylist error, state = " + c10503a.f38372h));
        }
        return new C3749c(abstractC25927mM32286e, new InterfaceC0869a() { // from class: A6.l
            @Override // p083Dh.InterfaceC0869a
            public final void run() {
                c10503a.f38363C.release(c11168v);
            }
        });
    }
}
