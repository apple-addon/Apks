package com.apple.android.music.library2;

import ai.C8541r;
import android.util.Log;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p355Qj.InterfaceC4866h;
import p361R4.C5017n;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.library2.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryState$2", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12786L extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super MediaLibrary.MediaLibraryState>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Throwable f45320a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12784J f45321b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5017n f45322c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12786L(InterfaceC12784J interfaceC12784J, C5017n c5017n, Continuation continuation) {
        super(3, continuation);
        this.f45321b = interfaceC12784J;
        this.f45322c = c5017n;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super MediaLibrary.MediaLibraryState> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
        C5017n c5017n = this.f45322c;
        C12786L c12786l = new C12786L(this.f45321b, c5017n, continuation);
        c12786l.f45320a = th2;
        return c12786l.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Throwable th2 = this.f45320a;
        InterfaceC12784J interfaceC12784J = this.f45321b;
        if (th2 == null) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
            interfaceC12784J.getClass();
            Objects.toString(mediaLibraryState);
            if (mediaLibraryState != null) {
                this.f45322c.invoke(mediaLibraryState);
            }
        } else {
            C4060K.m6151c(Log.w(interfaceC12784J.mo16572b0(), "listenToMediaLibraryState(): canceled before MediaLibrary was successfully initialized!", th2));
        }
        return Unit.f64582a;
    }
}
