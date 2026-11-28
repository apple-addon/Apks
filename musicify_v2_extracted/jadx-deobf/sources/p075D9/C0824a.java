package p075D9;

import ai.C8541r;
import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p083Dh.InterfaceC0875g;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2292e;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p292Nj.InterfaceC4052G;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p753lh.C20390b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: D9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$addToLibrary$1", m24904f = "AddToLibraryMLAction.kt", m24905l = {C13449BR.elapsedTimeFormatted}, m24906m = "invokeSuspend")
public final class C0824a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public AddToLibraryMLAction f2794a;

    /* JADX INFO: renamed from: b */
    public C0827d f2795b;

    /* JADX INFO: renamed from: c */
    public BaseContentItem f2796c;

    /* JADX INFO: renamed from: d */
    public int f2797d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AddToLibraryMLAction f2798e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0827d f2799f;

    /* JADX INFO: renamed from: D9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements InterfaceC0875g {

        /* JADX INFO: renamed from: a */
        public static final a<T, R> f2800a = new a<>();

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            C10516c svChangeRequestResult = (C10516c) obj;
            C19981l.m26525g(svChangeRequestResult, "svChangeRequestResult");
            return svChangeRequestResult.f38411a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0824a(AddToLibraryMLAction addToLibraryMLAction, C0827d c0827d, Continuation continuation) {
        super(2, continuation);
        this.f2798e = addToLibraryMLAction;
        this.f2799f = c0827d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0824a(this.f2798e, this.f2799f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0824a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00d1, please report this as an issue */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        BaseContentItem baseContentItem;
        C0827d c0827d;
        AddToLibraryMLAction addToLibraryMLAction;
        BaseContentItem baseContentItem2;
        C0827d c0827d2;
        ArrayList arrayList;
        MediaLibrary mediaLibraryM15114d0;
        C10503a c10503a;
        AbstractC25927m abstractC25927mM32286e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2797d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AddToLibraryMLAction addToLibraryMLAction2 = this.f2798e;
            baseContentItem = addToLibraryMLAction2.f46634g;
            if (baseContentItem != null) {
                int contentType = baseContentItem.getContentType();
                c0827d = this.f2799f;
                if (contentType == 30 || baseContentItem.getContentType() == 27) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    this.f2794a = addToLibraryMLAction2;
                    this.f2795b = c0827d;
                    this.f2796c = baseContentItem;
                    this.f2797d = 1;
                    Object objM19420b = C15564i.m19420b(baseContentItem, contextM15193a, false, false, this);
                    if (objM19420b == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM19420b;
                    addToLibraryMLAction = addToLibraryMLAction2;
                    baseContentItem2 = baseContentItem;
                    c0827d2 = c0827d;
                } else {
                    arrayList = new ArrayList();
                    arrayList.add(baseContentItem);
                    mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        c10503a = (C10503a) mediaLibraryM15114d0;
                        if (c10503a.isReady()) {
                            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                            C2292e c2292e = new C2292e(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "e", c10503a);
                            c2292e.f7363f = sVMediaLibraryPtr;
                            c2292e.f7364g = arrayList;
                            c2292e.f7365h = true;
                            ExecutorService executorService = AbstractC2287V.f7345e;
                            C4518o c4518o = C7482a.f25397a;
                            C3761o c3761oM32296l = c2292e.m32296l(new C4507d(executorService));
                            C1002a c1002a = c10503a.f38368d;
                            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2292e, c1002a)), new C1569h(c2292e, c1002a)), new C1571j(c2292e, c1002a));
                        } else {
                            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("addToLibrary error, state = " + c10503a.f38372h));
                        }
                        abstractC25927mM32286e.m32293h(a.f2800a).m32295j(c0827d, new C11497D0().m15767a());
                    }
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        baseContentItem2 = this.f2796c;
        c0827d2 = this.f2795b;
        addToLibraryMLAction = this.f2794a;
        C8541r.m11034b(obj);
        if (!((Boolean) obj).booleanValue()) {
            C20390b.m26863b().m26867f(new ShowDownloadShowsMoviesRatingDialog());
            addToLibraryMLAction.f2835e = false;
            try {
                c0827d2.accept(new SVMediaError());
            } catch (Throwable unused) {
            }
            return Unit.f64582a;
        }
        c0827d = c0827d2;
        baseContentItem = baseContentItem2;
        arrayList = new ArrayList();
        arrayList.add(baseContentItem);
        mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            c10503a = (C10503a) mediaLibraryM15114d0;
            if (c10503a.isReady()) {
                SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr2 = c10503a.f38371g;
                C2292e c2292e2 = new C2292e(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "e", c10503a);
                c2292e2.f7363f = sVMediaLibraryPtr2;
                c2292e2.f7364g = arrayList;
                c2292e2.f7365h = true;
                ExecutorService executorService2 = AbstractC2287V.f7345e;
                C4518o c4518o2 = C7482a.f25397a;
                C3761o c3761oM32296l2 = c2292e2.m32296l(new C4507d(executorService2));
                C1002a c1002a2 = c10503a.f38368d;
                abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l2, new C1570i(c2292e2, c1002a2)), new C1569h(c2292e2, c1002a2)), new C1571j(c2292e2, c1002a2));
            } else {
                abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("addToLibrary error, state = " + c10503a.f38372h));
            }
            abstractC25927mM32286e.m32293h(a.f2800a).m32295j(c0827d, new C11497D0().m15767a());
        }
        return Unit.f64582a;
    }
}
