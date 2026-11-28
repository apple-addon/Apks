package com.apple.android.music.library2;

import ai.C8541r;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p603dc.C18088c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$reinitializeLibrary$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {1309}, m24906m = "invokeSuspend")
public final class C12844P extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f45445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12784J f45446b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12844P(InterfaceC12784J interfaceC12784J, Continuation<? super C12844P> continuation) {
        super(2, continuation);
        this.f45446b = interfaceC12784J;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12844P(this.f45446b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12844P) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f45445a;
        InterfaceC12784J interfaceC12784J = this.f45446b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryViewModel libraryViewModel = interfaceC12784J.getLibraryViewModel();
                this.f45445a = 1;
                obj = libraryViewModel.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            SVMediaError sVMediaError = (SVMediaError) obj;
            if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                C18088c.m24077d("LVM_ReInit", sVMediaError.code().name(), false);
                interfaceC12784J.getClass();
                Objects.toString(sVMediaError.code());
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo2670E()) {
                    SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                    C19981l.m26524f(enumC10513aCode, "code(...)");
                    interfaceC12784J.m16571a1(enumC10513aCode);
                }
            }
        } catch (Throwable unused) {
            C18088c.m24077d("LVM_ReInit", "Error: ", false);
            interfaceC12784J.getClass();
            if (interfaceC12784J.getContext() != null) {
                if (interfaceC12784J.canLoadContent()) {
                    interfaceC12784J.m16562U();
                } else {
                    interfaceC12784J.m16591r();
                }
            }
        }
        return Unit.f64582a;
    }
}
