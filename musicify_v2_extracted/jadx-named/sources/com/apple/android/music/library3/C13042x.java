package com.apple.android.music.library3;

import ai.C8541r;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13042x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryComposeContentFragment f46036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f46037b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13042x(LibraryComposeContentFragment libraryComposeContentFragment, Throwable th2, Continuation<? super C13042x> continuation) {
        super(2, continuation);
        this.f46036a = libraryComposeContentFragment;
        this.f46037b = th2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13042x(this.f46036a, this.f46037b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13042x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        LibraryComposeContentFragment libraryComposeContentFragment = this.f46036a;
        libraryComposeContentFragment.getClass();
        List<MediaEntity> value = libraryComposeContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue();
        if (value != null && value.isEmpty()) {
            libraryComposeContentFragment.m16571a1(SVMediaError.EnumC10513a.Unknown);
        }
        return Unit.f64582a;
    }
}
