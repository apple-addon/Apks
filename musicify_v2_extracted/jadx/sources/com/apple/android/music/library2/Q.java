package com.apple.android.music.library2;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$resetAndInitializeLibrary$1", f = "LibraryTopNavigationFragment.kt", l = {1361, 1377}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f44219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f44220c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(J j10, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f44220c = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Q q2 = new Q(this.f44220c, continuation);
        q2.f44219b = obj;
        return q2;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        Nj.G g11;
        Object objRecreateMediaLibraryInstance$app_fuseRelease;
        SVMediaError sVMediaError;
        Object objReinitializeMediaLibraryInstance$app_fuseRelease;
        MediaLibrary mediaLibraryD0;
        SVMediaError sVMediaError2;
        MediaLibrary mediaLibraryD1;
        Boolean boolValueOf;
        MediaLibrary mediaLibraryD2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44218a;
        J j10 = this.f44220c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            g10 = (Nj.G) this.f44219b;
            try {
                LibraryViewModel libraryViewModel = j10.getLibraryViewModel();
                this.f44219b = g10;
                this.f44218a = 1;
                objRecreateMediaLibraryInstance$app_fuseRelease = libraryViewModel.recreateMediaLibraryInstance$app_fuseRelease(this);
                if (objRecreateMediaLibraryInstance$app_fuseRelease != aVar) {
                    sVMediaError = (SVMediaError) objRecreateMediaLibraryInstance$app_fuseRelease;
                    if (sVMediaError.code() == SVMediaError.a.NoError) {
                        j10.getClass();
                        Objects.toString(sVMediaError.code());
                        if (Nj.H.g(g10)) {
                            SVMediaError.a aVarCode = sVMediaError.code();
                            kotlin.jvm.internal.l.f(aVarCode, "code(...)");
                            j10.a1(aVarCode);
                        }
                    } else {
                        j10.getClass();
                        j10.b1(new Ck.D(j10, 2));
                        LibraryViewModel libraryViewModel2 = j10.getLibraryViewModel();
                        this.f44219b = g10;
                        this.f44218a = 2;
                        objReinitializeMediaLibraryInstance$app_fuseRelease = libraryViewModel2.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                        if (objReinitializeMediaLibraryInstance$app_fuseRelease != aVar) {
                            Nj.G g12 = g10;
                            obj = objReinitializeMediaLibraryInstance$app_fuseRelease;
                            g11 = g12;
                            sVMediaError2 = (SVMediaError) obj;
                            if (sVMediaError2.code() != SVMediaError.a.NoError) {
                                j10.getClass();
                                Objects.toString(sVMediaError2.code());
                                String strName = sVMediaError2.code().name();
                                mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD1 != null) {
                                    boolValueOf = Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD1).E());
                                } else {
                                    boolValueOf = null;
                                }
                                p080dc.c.d("LVM_Reset", strName + "/ " + boolValueOf, true);
                                if (Nj.H.g(g11)) {
                                    SVMediaError.a aVarCode2 = sVMediaError2.code();
                                    kotlin.jvm.internal.l.f(aVarCode2, "code(...)");
                                    j10.a1(aVarCode2);
                                }
                            }
                        }
                    }
                }
                return aVar;
            } catch (Throwable unused) {
                g11 = g10;
                MediaLibrary mediaLibraryD3 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD3 != null) {
                }
                p080dc.c.d("LVM_Reset", "Error.. " + (mediaLibraryD3 != null ? Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD3).E()) : null), true);
                j10.getClass();
                if (Nj.H.g(g11)) {
                    j10.U();
                } else {
                    j10.U();
                }
            }
        } else if (i10 == 1) {
            Nj.G g13 = (Nj.G) this.f44219b;
            try {
                p020ai.r.b(obj);
                objRecreateMediaLibraryInstance$app_fuseRelease = obj;
                g10 = g13;
                sVMediaError = (SVMediaError) objRecreateMediaLibraryInstance$app_fuseRelease;
                if (sVMediaError.code() == SVMediaError.a.NoError) {
                    j10.getClass();
                    j10.b1(new Ck.D(j10, 2));
                    LibraryViewModel libraryViewModel3 = j10.getLibraryViewModel();
                    this.f44219b = g10;
                    this.f44218a = 2;
                    objReinitializeMediaLibraryInstance$app_fuseRelease = libraryViewModel3.reinitializeMediaLibraryInstance$app_fuseRelease(this);
                    if (objReinitializeMediaLibraryInstance$app_fuseRelease != aVar) {
                        Nj.G g14 = g10;
                        obj = objReinitializeMediaLibraryInstance$app_fuseRelease;
                        g11 = g14;
                        sVMediaError2 = (SVMediaError) obj;
                        if (sVMediaError2.code() != SVMediaError.a.NoError) {
                            j10.getClass();
                            Objects.toString(sVMediaError2.code());
                            String strName2 = sVMediaError2.code().name();
                            mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD1 != null) {
                                boolValueOf = Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD1).E());
                            } else {
                                boolValueOf = null;
                            }
                            p080dc.c.d("LVM_Reset", strName2 + "/ " + boolValueOf, true);
                            if (Nj.H.g(g11)) {
                                SVMediaError.a aVarCode3 = sVMediaError2.code();
                                kotlin.jvm.internal.l.f(aVarCode3, "code(...)");
                                j10.a1(aVarCode3);
                            }
                        }
                    }
                    return aVar;
                }
                j10.getClass();
                Objects.toString(sVMediaError.code());
                if (Nj.H.g(g10)) {
                    SVMediaError.a aVarCode4 = sVMediaError.code();
                    kotlin.jvm.internal.l.f(aVarCode4, "code(...)");
                    j10.a1(aVarCode4);
                }
            } catch (Throwable unused2) {
                g11 = g13;
                MediaLibrary mediaLibraryD4 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD4 != null) {
                }
                p080dc.c.d("LVM_Reset", "Error.. " + (mediaLibraryD4 != null ? Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD4).E()) : null), true);
                j10.getClass();
                if (Nj.H.g(g11)) {
                    j10.U();
                } else {
                    j10.U();
                }
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g11 = (Nj.G) this.f44219b;
            try {
                p020ai.r.b(obj);
                sVMediaError2 = (SVMediaError) obj;
                if (sVMediaError2.code() != SVMediaError.a.NoError) {
                    j10.getClass();
                    Objects.toString(sVMediaError2.code());
                    String strName3 = sVMediaError2.code().name();
                    mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD1 != null) {
                        boolValueOf = Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD1).E());
                    } else {
                        boolValueOf = null;
                    }
                    p080dc.c.d("LVM_Reset", strName3 + "/ " + boolValueOf, true);
                    if (Nj.H.g(g11) && ((mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0()) == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD2).E())) {
                        SVMediaError.a aVarCode5 = sVMediaError2.code();
                        kotlin.jvm.internal.l.f(aVarCode5, "code(...)");
                        j10.a1(aVarCode5);
                    }
                }
            } catch (Throwable unused3) {
                MediaLibrary mediaLibraryD5 = com.apple.android.medialibrary.library.a.d0();
                p080dc.c.d("LVM_Reset", "Error.. " + (mediaLibraryD5 != null ? Boolean.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD5).E()) : null), true);
                j10.getClass();
                if (Nj.H.g(g11) || ((mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E())) {
                    j10.U();
                } else {
                    j10.a1(SVMediaError.a.Unknown);
                }
            }
        }
        return Unit.f62964a;
    }
}
