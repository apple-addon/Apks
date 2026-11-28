package com.apple.android.music.library2;

import ai.C8541r;
import com.apple.android.medialibrary.library.MediaLibrary;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p361R4.C5017n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryState$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12785K extends AbstractC18781i implements InterfaceC21237p<MediaLibrary.MediaLibraryState, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f45317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12784J f45318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5017n f45319c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12785K(InterfaceC12784J interfaceC12784J, C5017n c5017n, Continuation continuation) {
        super(2, continuation);
        this.f45318b = interfaceC12784J;
        this.f45319c = c5017n;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C12785K c12785k = new C12785K(this.f45318b, this.f45319c, continuation);
        c12785k.f45317a = obj;
        return c12785k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(MediaLibrary.MediaLibraryState mediaLibraryState, Continuation<? super Unit> continuation) {
        return ((C12785K) create(mediaLibraryState, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        MediaLibrary.MediaLibraryState mediaLibraryState = (MediaLibrary.MediaLibraryState) this.f45317a;
        this.f45318b.getClass();
        Objects.toString(mediaLibraryState);
        this.f45319c.invoke(mediaLibraryState);
        return Unit.f64582a;
    }
}
