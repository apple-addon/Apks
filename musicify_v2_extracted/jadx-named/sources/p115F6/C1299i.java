package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: F6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1299i extends AbstractC1304n<MediaLibrary.EnumC10496a> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f3943g = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f3944f;

    public C1299i(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a, int i10) {
        super(i10, "i", c10503a);
        this.f3944f = sVMediaLibraryPtr;
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super MediaLibrary.EnumC10496a> interfaceC25929o) {
        m1455r(interfaceC25929o, MediaLibrary.EnumC10496a.m15102a(this.f3944f.get().getAddToFavoritesBehavior()), null);
    }
}
