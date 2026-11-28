package com.apple.android.music.library2;

import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryState$1", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<MediaLibrary.MediaLibraryState, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f44090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f44091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R4.n f44092c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(J j10, R4.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f44091b = j10;
        this.f44092c = nVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        K k10 = new K(this.f44091b, this.f44092c, continuation);
        k10.f44090a = obj;
        return k10;
    }

    @Override // p308oi.p
    public final Object invoke(MediaLibrary.MediaLibraryState mediaLibraryState, Continuation<? super Unit> continuation) {
        return ((K) create(mediaLibraryState, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        MediaLibrary.MediaLibraryState mediaLibraryState = (MediaLibrary.MediaLibraryState) this.f44090a;
        this.f44091b.getClass();
        Objects.toString(mediaLibraryState);
        this.f44092c.invoke(mediaLibraryState);
        return Unit.f62964a;
    }
}
