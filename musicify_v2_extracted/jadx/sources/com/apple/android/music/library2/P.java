package com.apple.android.music.library2;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$reinitializeLibrary$1", f = "LibraryTopNavigationFragment.kt", l = {1309}, m = "invokeSuspend")
public final class P extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f44217b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(J j10, Continuation<? super P> continuation) {
        super(2, continuation);
        this.f44217b = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new P(this.f44217b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((P) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44216a;
        J j10 = this.f44217b;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryViewModel libraryViewModel = j10.getLibraryViewModel();
                this.f44216a = 1;
                obj = libraryViewModel.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            SVMediaError sVMediaError = (SVMediaError) obj;
            if (sVMediaError.code() != SVMediaError.a.NoError) {
                p080dc.c.d("LVM_ReInit", sVMediaError.code().name(), false);
                j10.getClass();
                Objects.toString(sVMediaError.code());
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).E()) {
                    SVMediaError.a aVarCode = sVMediaError.code();
                    kotlin.jvm.internal.l.f(aVarCode, "code(...)");
                    j10.a1(aVarCode);
                }
            }
        } catch (Throwable unused) {
            p080dc.c.d("LVM_ReInit", "Error: ", false);
            j10.getClass();
            if (j10.getContext() != null) {
                if (j10.canLoadContent()) {
                    j10.U();
                } else {
                    j10.r();
                }
            }
        }
        return Unit.f62964a;
    }
}
