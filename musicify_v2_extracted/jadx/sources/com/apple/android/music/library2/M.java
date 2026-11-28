package com.apple.android.music.library2;

import Ck.C1036v;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$1", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<UpdateLibraryEvent, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f44208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f44209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1036v f44210c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(J j10, C1036v c1036v, Continuation continuation) {
        super(2, continuation);
        this.f44209b = j10;
        this.f44210c = c1036v;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M m10 = new M(this.f44209b, this.f44210c, continuation);
        m10.f44208a = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(UpdateLibraryEvent updateLibraryEvent, Continuation<? super Unit> continuation) {
        return ((M) create(updateLibraryEvent, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) this.f44208a;
        this.f44209b.getClass();
        int i10 = updateLibraryEvent.f37761a;
        this.f44210c.invoke(updateLibraryEvent);
        return Unit.f62964a;
    }
}
