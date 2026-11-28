package p180I9;

import ai.C8541r;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p280N6.C3918f;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryIds$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1590}, m24906m = "invokeSuspend")
public final class C2334p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC10525l>, Object> {

    /* JADX INFO: renamed from: a */
    public int f7585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList<C3651d> f7586b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3918f.a f7587c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2322d f7588d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<String> f7589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2334p(ArrayList<C3651d> arrayList, C3918f.a aVar, C2322d c2322d, List<String> list, Continuation<? super C2334p> continuation) {
        super(2, continuation);
        this.f7586b = arrayList;
        this.f7587c = aVar;
        this.f7588d = c2322d;
        this.f7589e = list;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2334p(this.f7586b, this.f7587c, this.f7588d, this.f7589e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC10525l> continuation) {
        return ((C2334p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7585a;
        C2322d c2322d = this.f7588d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                throw new IllegalStateException((c2322d.f7479g + " : queryIds: MediaLibrary is null").toString());
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mM15128j0 = ((C10503a) mediaLibraryM15114d0).m15128j0(this.f7586b, new C3918f(this.f7587c));
            this.f7585a = 1;
            obj = C15515P0.m19376a(abstractC25927mM15128j0, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C19981l.m26524f(obj, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        String str = c2322d.f7479g;
        abstractC10525l.getItemCount();
        this.f7589e.size();
        abstractC10525l.m15164j();
        return abstractC10525l;
    }
}
