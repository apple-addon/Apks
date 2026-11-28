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
import p064Ck.C0656D;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p603dc.C18088c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$resetAndInitializeLibrary$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {1361, 1377}, m24906m = "invokeSuspend")
public final class C12845Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f45447a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f45448b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC12784J f45449c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12845Q(InterfaceC12784J interfaceC12784J, Continuation<? super C12845Q> continuation) {
        super(2, continuation);
        this.f45449c = interfaceC12784J;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C12845Q c12845q = new C12845Q(this.f45449c, continuation);
        c12845q.f45448b = obj;
        return c12845q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12845Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[Catch: all -> 0x006e, TryCatch #1 {all -> 0x006e, blocks: (B:19:0x0048, B:21:0x0052, B:23:0x0062, B:25:0x0071, B:16:0x0039), top: B:61:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 A[Catch: all -> 0x006e, TryCatch #1 {all -> 0x006e, blocks: (B:19:0x0048, B:21:0x0052, B:23:0x0062, B:25:0x0071, B:16:0x0039), top: B:61:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #1 {all -> 0x006e, blocks: (B:19:0x0048, B:21:0x0052, B:23:0x0062, B:25:0x0071, B:16:0x0039), top: B:61:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x00f4, TryCatch #0 {all -> 0x00f4, blocks: (B:7:0x0017, B:29:0x008f, B:31:0x0099, B:33:0x00b1, B:35:0x00bd, B:37:0x00da, B:39:0x00e0, B:42:0x00e9), top: B:59:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[Catch: all -> 0x00f4, TryCatch #0 {all -> 0x00f4, blocks: (B:7:0x0017, B:29:0x008f, B:31:0x0099, B:33:0x00b1, B:35:0x00bd, B:37:0x00da, B:39:0x00e0, B:42:0x00e9), top: B:59:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da A[Catch: all -> 0x00f4, TryCatch #0 {all -> 0x00f4, blocks: (B:7:0x0017, B:29:0x008f, B:31:0x0099, B:33:0x00b1, B:35:0x00bd, B:37:0x00da, B:39:0x00e0, B:42:0x00e9), top: B:59:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2;
        Object objRecreateMediaLibraryInstance$app_fuseRelease;
        SVMediaError sVMediaError;
        Object objReinitializeMediaLibraryInstance$app_fuseRelease;
        MediaLibrary mediaLibraryM15114d0;
        SVMediaError sVMediaError2;
        MediaLibrary mediaLibraryM15114d1;
        Boolean boolValueOf;
        MediaLibrary mediaLibraryM15114d2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f45447a;
        InterfaceC12784J interfaceC12784J = this.f45449c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f45448b;
            try {
                LibraryViewModel libraryViewModel = interfaceC12784J.getLibraryViewModel();
                this.f45448b = interfaceC4052G;
                this.f45447a = 1;
                objRecreateMediaLibraryInstance$app_fuseRelease = libraryViewModel.recreateMediaLibraryInstance$app_fuseRelease(this);
                if (objRecreateMediaLibraryInstance$app_fuseRelease != enumC18475a) {
                    sVMediaError = (SVMediaError) objRecreateMediaLibraryInstance$app_fuseRelease;
                    if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
                        interfaceC12784J.getClass();
                        Objects.toString(sVMediaError.code());
                        if (C4054H.m6148g(interfaceC4052G)) {
                            SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                            C19981l.m26524f(enumC10513aCode, "code(...)");
                            interfaceC12784J.m16571a1(enumC10513aCode);
                        }
                    } else {
                        interfaceC12784J.getClass();
                        interfaceC12784J.m16573b1(new C0656D(interfaceC12784J, 2));
                        LibraryViewModel libraryViewModel2 = interfaceC12784J.getLibraryViewModel();
                        this.f45448b = interfaceC4052G;
                        this.f45447a = 2;
                        objReinitializeMediaLibraryInstance$app_fuseRelease = libraryViewModel2.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                        if (objReinitializeMediaLibraryInstance$app_fuseRelease != enumC18475a) {
                            InterfaceC4052G interfaceC4052G3 = interfaceC4052G;
                            obj = objReinitializeMediaLibraryInstance$app_fuseRelease;
                            interfaceC4052G2 = interfaceC4052G3;
                            sVMediaError2 = (SVMediaError) obj;
                            if (sVMediaError2.code() != SVMediaError.EnumC10513a.NoError) {
                                interfaceC12784J.getClass();
                                Objects.toString(sVMediaError2.code());
                                String strName = sVMediaError2.code().name();
                                mediaLibraryM15114d1 = C10503a.m15114d0();
                                if (mediaLibraryM15114d1 != null) {
                                    boolValueOf = Boolean.valueOf(((C10503a) mediaLibraryM15114d1).mo2670E());
                                } else {
                                    boolValueOf = null;
                                }
                                C18088c.m24077d("LVM_Reset", strName + "/ " + boolValueOf, true);
                                if (C4054H.m6148g(interfaceC4052G2)) {
                                    SVMediaError.EnumC10513a enumC10513aCode2 = sVMediaError2.code();
                                    C19981l.m26524f(enumC10513aCode2, "code(...)");
                                    interfaceC12784J.m16571a1(enumC10513aCode2);
                                }
                            }
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable unused) {
                interfaceC4052G2 = interfaceC4052G;
                MediaLibrary mediaLibraryM15114d3 = C10503a.m15114d0();
                if (mediaLibraryM15114d3 != null) {
                }
                C18088c.m24077d("LVM_Reset", "Error.. " + (mediaLibraryM15114d3 != null ? Boolean.valueOf(((C10503a) mediaLibraryM15114d3).mo2670E()) : null), true);
                interfaceC12784J.getClass();
                if (C4054H.m6148g(interfaceC4052G2)) {
                    interfaceC12784J.m16562U();
                } else {
                    interfaceC12784J.m16562U();
                }
            }
        } else if (i10 == 1) {
            InterfaceC4052G interfaceC4052G4 = (InterfaceC4052G) this.f45448b;
            try {
                C8541r.m11034b(obj);
                objRecreateMediaLibraryInstance$app_fuseRelease = obj;
                interfaceC4052G = interfaceC4052G4;
                sVMediaError = (SVMediaError) objRecreateMediaLibraryInstance$app_fuseRelease;
                if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
                    interfaceC12784J.getClass();
                    interfaceC12784J.m16573b1(new C0656D(interfaceC12784J, 2));
                    LibraryViewModel libraryViewModel3 = interfaceC12784J.getLibraryViewModel();
                    this.f45448b = interfaceC4052G;
                    this.f45447a = 2;
                    objReinitializeMediaLibraryInstance$app_fuseRelease = libraryViewModel3.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                    if (objReinitializeMediaLibraryInstance$app_fuseRelease != enumC18475a) {
                        InterfaceC4052G interfaceC4052G5 = interfaceC4052G;
                        obj = objReinitializeMediaLibraryInstance$app_fuseRelease;
                        interfaceC4052G2 = interfaceC4052G5;
                        sVMediaError2 = (SVMediaError) obj;
                        if (sVMediaError2.code() != SVMediaError.EnumC10513a.NoError) {
                            interfaceC12784J.getClass();
                            Objects.toString(sVMediaError2.code());
                            String strName2 = sVMediaError2.code().name();
                            mediaLibraryM15114d1 = C10503a.m15114d0();
                            if (mediaLibraryM15114d1 != null) {
                                boolValueOf = Boolean.valueOf(((C10503a) mediaLibraryM15114d1).mo2670E());
                            } else {
                                boolValueOf = null;
                            }
                            C18088c.m24077d("LVM_Reset", strName2 + "/ " + boolValueOf, true);
                            if (C4054H.m6148g(interfaceC4052G2)) {
                                SVMediaError.EnumC10513a enumC10513aCode3 = sVMediaError2.code();
                                C19981l.m26524f(enumC10513aCode3, "code(...)");
                                interfaceC12784J.m16571a1(enumC10513aCode3);
                            }
                        }
                    }
                    return enumC18475a;
                }
                interfaceC12784J.getClass();
                Objects.toString(sVMediaError.code());
                if (C4054H.m6148g(interfaceC4052G)) {
                    SVMediaError.EnumC10513a enumC10513aCode4 = sVMediaError.code();
                    C19981l.m26524f(enumC10513aCode4, "code(...)");
                    interfaceC12784J.m16571a1(enumC10513aCode4);
                }
            } catch (Throwable unused2) {
                interfaceC4052G2 = interfaceC4052G4;
                MediaLibrary mediaLibraryM15114d4 = C10503a.m15114d0();
                if (mediaLibraryM15114d4 != null) {
                }
                C18088c.m24077d("LVM_Reset", "Error.. " + (mediaLibraryM15114d4 != null ? Boolean.valueOf(((C10503a) mediaLibraryM15114d4).mo2670E()) : null), true);
                interfaceC12784J.getClass();
                if (C4054H.m6148g(interfaceC4052G2)) {
                    interfaceC12784J.m16562U();
                } else {
                    interfaceC12784J.m16562U();
                }
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G2 = (InterfaceC4052G) this.f45448b;
            try {
                C8541r.m11034b(obj);
                sVMediaError2 = (SVMediaError) obj;
                if (sVMediaError2.code() != SVMediaError.EnumC10513a.NoError) {
                    interfaceC12784J.getClass();
                    Objects.toString(sVMediaError2.code());
                    String strName3 = sVMediaError2.code().name();
                    mediaLibraryM15114d1 = C10503a.m15114d0();
                    if (mediaLibraryM15114d1 != null) {
                        boolValueOf = Boolean.valueOf(((C10503a) mediaLibraryM15114d1).mo2670E());
                    } else {
                        boolValueOf = null;
                    }
                    C18088c.m24077d("LVM_Reset", strName3 + "/ " + boolValueOf, true);
                    if (C4054H.m6148g(interfaceC4052G2) && ((mediaLibraryM15114d2 = C10503a.m15114d0()) == null || !((C10503a) mediaLibraryM15114d2).mo2670E())) {
                        SVMediaError.EnumC10513a enumC10513aCode5 = sVMediaError2.code();
                        C19981l.m26524f(enumC10513aCode5, "code(...)");
                        interfaceC12784J.m16571a1(enumC10513aCode5);
                    }
                }
            } catch (Throwable unused3) {
                MediaLibrary mediaLibraryM15114d5 = C10503a.m15114d0();
                C18088c.m24077d("LVM_Reset", "Error.. " + (mediaLibraryM15114d5 != null ? Boolean.valueOf(((C10503a) mediaLibraryM15114d5).mo2670E()) : null), true);
                interfaceC12784J.getClass();
                if (C4054H.m6148g(interfaceC4052G2) || ((mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).mo2670E())) {
                    interfaceC12784J.m16562U();
                } else {
                    interfaceC12784J.m16571a1(SVMediaError.EnumC10513a.Unknown);
                }
            }
        }
        return Unit.f64582a;
    }
}
