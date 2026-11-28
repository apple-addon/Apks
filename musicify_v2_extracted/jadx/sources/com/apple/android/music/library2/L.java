package com.apple.android.music.library2;

import Qj.InterfaceC1833h;
import android.util.Log;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryState$2", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.q<InterfaceC1833h<? super MediaLibrary.MediaLibraryState>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f44093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f44094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R4.n f44095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(J j10, R4.n nVar, Continuation continuation) {
        super(3, continuation);
        this.f44094b = j10;
        this.f44095c = nVar;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super MediaLibrary.MediaLibraryState> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
        R4.n nVar = this.f44095c;
        L l = new L(this.f44094b, nVar, continuation);
        l.f44093a = th2;
        return l.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Throwable th2 = this.f44093a;
        J j10 = this.f44094b;
        if (th2 == null) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
            j10.getClass();
            Objects.toString(mediaLibraryState);
            if (mediaLibraryState != null) {
                this.f44095c.invoke(mediaLibraryState);
            }
        } else {
            Nj.K.c(Log.w(j10.b0(), "listenToMediaLibraryState(): canceled before MediaLibrary was successfully initialized!", th2));
        }
        return Unit.f62964a;
    }
}
