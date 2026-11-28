package p670h9;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.utils.C10530b;
import p047C3.C0517c0;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p280N6.C3918f;

/* JADX INFO: renamed from: h9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18887b implements InterfaceC0875g<SVMediaError, AbstractC25927m<C10530b<AbstractC10525l>>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3651d f60645a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18888c f60646b;

    public C18887b(C18888c c18888c, C3651d c3651d) {
        this.f60646b = c18888c;
        this.f60645a = c3651d;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final AbstractC25927m<C10530b<AbstractC10525l>> mo32311apply(SVMediaError sVMediaError) throws Throwable {
        if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
            return AbstractC25927m.m32287g(new C10530b(null));
        }
        C3918f.a aVar = new C3918f.a();
        aVar.f13347f = this.f60646b.f42894h;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32287g(new C10530b(null));
        }
        return ((C10503a) mediaLibraryM15114d0).mo15082e(this.f60645a, new C3918f(aVar)).m32293h(new C0517c0());
    }
}
