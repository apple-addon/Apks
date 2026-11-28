package com.apple.android.music.common.actionsheet;

import ai.C8541r;
import android.util.Log;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2298k;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p280N6.C3924l;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2", m24904f = "PlaylistSortFragment.kt", m24905l = {124, 128}, m24906m = "invokeSuspend")
public final class C11630O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3651d f42020b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42021c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3924l.b f42022d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11628M f42023e;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.O$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2$1", m24904f = "PlaylistSortFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f42024a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11628M f42025b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11628M c11628m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42025b = c11628m;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f42025b, continuation);
            aVar.f42024a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            BaseActivityFragment baseActivityFragmentMo15792Y0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ActivityC9033t activity = this.f42025b.getActivity();
            TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
            if (topNavigationActivity != null && (baseActivityFragmentMo15792Y0 = topNavigationActivity.mo15792Y0()) != null) {
                if (baseActivityFragmentMo15792Y0 instanceof PlaylistFragment) {
                    ((PlaylistFragment) baseActivityFragmentMo15792Y0).m15541L1();
                } else {
                    C4060K.m6151c(Log.e("M", "changeSortDescriptor(): ERROR: Fragment mismatch " + C19965G.f64588a.mo26494b(baseActivityFragmentMo15792Y0.getClass()).mo26515i()));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11630O(C3651d c3651d, int i10, C3924l.b bVar, C11628M c11628m, Continuation<? super C11630O> continuation) {
        super(2, continuation);
        this.f42020b = c3651d;
        this.f42021c = i10;
        this.f42022d = bVar;
        this.f42023e = c11628m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11630O(this.f42020b, this.f42021c, this.f42022d, this.f42023e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11630O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (p292Nj.C4101g.m6224f(r12, r1, r11) == r0) goto L25;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        AbstractC25927m abstractC25927mM32286e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42019a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return Unit.f64582a;
        }
        C3651d c3651d = this.f42020b;
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.isReady()) {
            int i11 = C2298k.f7395j;
            SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
            C19981l.m26525g(library, "library");
            C3924l.b sortOrdering = this.f42022d;
            C19981l.m26525g(sortOrdering, "sortOrdering");
            C1000b idGenerator = c10503a.f38369e;
            C19981l.m26525g(idGenerator, "idGenerator");
            C2298k c2298k = new C2298k(library, c3651d, this.f42021c, sortOrdering, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2298k.m32296l(new C4507d(executorService));
            C1002a c1002a = c10503a.f38368d;
            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2298k, c1002a)), new C1569h(c2298k, c1002a)), new C1571j(c2298k, c1002a));
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("changePlaylistSortDescriptor error, state = " + c10503a.f38372h));
        }
        this.f42019a = 1;
        obj = C15515P0.m19376a(abstractC25927mM32286e, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        C19981l.m26524f(obj, "toSuspendable(...)");
        if (((SVMediaError) obj).code() == SVMediaError.EnumC10513a.NoError) {
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e = C6890q.f23247a;
            a aVar = new a(this.f42023e, null);
            this.f42019a = 2;
        }
        return Unit.f64582a;
    }
}
