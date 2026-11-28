package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: F6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1298h extends AbstractC1304n<Boolean> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f3941g = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f3942f;

    public C1298h(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a, int i10) {
        super(i10, "h", c10503a);
        this.f3942f = sVMediaLibraryPtr;
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super Boolean> interfaceC25929o) {
        m1455r(interfaceC25929o, Boolean.valueOf(this.f3942f.get().pinLimitReached()), null);
    }
}
