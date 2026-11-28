package com.apple.android.music.common;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p105Eh.EnumC1101b;
import p167Hh.C1976i;
import p803oi.InterfaceC21233l;
import p926w6.C24320c;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11490C<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11422B f41585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C24320c, Unit> f41586b;

    /* JADX WARN: Multi-variable type inference failed */
    public C11490C(C11422B c11422b, InterfaceC21233l<? super C24320c, Unit> interfaceC21233l) {
        this.f41585a = c11422b;
        this.f41586b = interfaceC21233l;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        C1976i c1976i;
        MediaLibrary.MediaLibraryState mediaLibraryState = (MediaLibrary.MediaLibraryState) obj;
        C19981l.m26525g(mediaLibraryState, "mediaLibraryState");
        boolean z10 = mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED;
        C11422B c11422b = this.f41585a;
        String str = c11422b.f41515d;
        mediaLibraryState.toString();
        if (!z10) {
            if (MediaLibrary.MediaLibraryState.ERROR != mediaLibraryState || (c1976i = c11422b.f41512a) == null) {
                return;
            }
            EnumC1101b.m1809a(c1976i);
            return;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        InterfaceC21233l<C24320c, Unit> interfaceC21233l = this.f41586b;
        if (mediaLibraryM15114d0 == null) {
            interfaceC21233l.invoke(null);
        } else {
            c11422b.f41513b = ((C10503a) mediaLibraryM15114d0).f38382r.m32278i(C25431a.m31570a()).m32279j(new C11418A(c11422b, interfaceC21233l), new C11497D0().m15767a());
        }
        C1976i c1976i2 = c11422b.f41512a;
        if (c1976i2 != null) {
            EnumC1101b.m1809a(c1976i2);
        }
    }
}
