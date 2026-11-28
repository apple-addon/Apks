package D9;

import I6.C1309e;
import I6.V;
import Nj.G;
import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.D0;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog;
import com.apple.android.music.utils.C4153i;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$addToLibrary$1", f = "AddToLibraryMLAction.kt", l = {BR.elapsedTimeFormatted}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AddToLibraryMLAction f2792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f2793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseContentItem f2794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AddToLibraryMLAction f2796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2797f;

    /* JADX INFO: renamed from: D9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0029a<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0029a<T, R> f2798a = new C0029a<>();

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            com.apple.android.medialibrary.results.c svChangeRequestResult = (com.apple.android.medialibrary.results.c) obj;
            kotlin.jvm.internal.l.g(svChangeRequestResult, "svChangeRequestResult");
            return svChangeRequestResult.f37816a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AddToLibraryMLAction addToLibraryMLAction, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f2796e = addToLibraryMLAction;
        this.f2797f = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f2796e, this.f2797f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00d1, please report this as an issue */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        BaseContentItem baseContentItem;
        d dVar;
        AddToLibraryMLAction addToLibraryMLAction;
        BaseContentItem baseContentItem2;
        d dVar2;
        ArrayList arrayList;
        MediaLibrary mediaLibraryD0;
        com.apple.android.medialibrary.library.a aVar;
        p522zh.m mVarE;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2795d;
        if (i10 == 0) {
            r.b(obj);
            AddToLibraryMLAction addToLibraryMLAction2 = this.f2796e;
            baseContentItem = addToLibraryMLAction2.f45393g;
            if (baseContentItem != null) {
                int contentType = baseContentItem.getContentType();
                dVar = this.f2797f;
                if (contentType == 30 || baseContentItem.getContentType() == 27) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    this.f2792a = addToLibraryMLAction2;
                    this.f2793b = dVar;
                    this.f2794c = baseContentItem;
                    this.f2795d = 1;
                    Object objB = C4153i.b(baseContentItem, contextA, false, false, this);
                    if (objB == aVar2) {
                        return aVar2;
                    }
                    obj = objB;
                    addToLibraryMLAction = addToLibraryMLAction2;
                    baseContentItem2 = baseContentItem;
                    dVar2 = dVar;
                } else {
                    arrayList = new ArrayList();
                    arrayList.add(baseContentItem);
                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null) {
                        aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                        if (aVar.isReady()) {
                            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
                            C1309e c1309e = new C1309e(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "e", aVar);
                            c1309e.f7288f = sVMediaLibraryPtr;
                            c1309e.f7289g = arrayList;
                            c1309e.f7290h = true;
                            ExecutorService executorService = V.f7270e;
                            Oh.o oVar = Wh.a.f25060a;
                            Mh.o oVarL = c1309e.l(new Oh.d(executorService));
                            E6.a aVar3 = aVar.f37775d;
                            mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(c1309e, aVar3)), new G6.h(c1309e, aVar3)), new G6.j(c1309e, aVar3));
                        } else {
                            mVarE = p522zh.m.e(new A6.b("addToLibrary error, state = " + aVar.f37779h));
                        }
                        mVarE.h(C0029a.f2798a).j(dVar, new D0().a());
                    }
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        baseContentItem2 = this.f2794c;
        dVar2 = this.f2793b;
        addToLibraryMLAction = this.f2792a;
        r.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            p248lh.b.b().f(new ShowDownloadShowsMoviesRatingDialog());
            addToLibraryMLAction.f2833e = false;
            try {
                dVar2.accept(new SVMediaError());
            } catch (Throwable unused) {
            }
            return Unit.f62964a;
        }
        dVar = dVar2;
        baseContentItem = baseContentItem2;
        arrayList = new ArrayList();
        arrayList.add(baseContentItem);
        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (aVar.isReady()) {
                SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr2 = aVar.f37778g;
                C1309e c1309e2 = new C1309e(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "e", aVar);
                c1309e2.f7288f = sVMediaLibraryPtr2;
                c1309e2.f7289g = arrayList;
                c1309e2.f7290h = true;
                ExecutorService executorService2 = V.f7270e;
                Oh.o oVar2 = Wh.a.f25060a;
                Mh.o oVarL2 = c1309e2.l(new Oh.d(executorService2));
                E6.a aVar4 = aVar.f37775d;
                mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL2, new G6.i(c1309e2, aVar4)), new G6.h(c1309e2, aVar4)), new G6.j(c1309e2, aVar4));
            } else {
                mVarE = p522zh.m.e(new A6.b("addToLibrary error, state = " + aVar.f37779h));
            }
            mVarE.h(C0029a.f2798a).j(dVar, new D0().a());
        }
        return Unit.f62964a;
    }
}
