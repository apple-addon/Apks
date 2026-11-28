package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import java.util.Objects;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2273G extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f7304h = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7305f;

    /* JADX INFO: renamed from: g */
    public final MediaLibrary.EnumC10496a f7306g;

    public C2273G(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, MediaLibrary.EnumC10496a enumC10496a, C10503a c10503a, int i10) {
        super(i10, "SetAddToFavoritesBehavior", c10503a);
        this.f7305f = sVMediaLibraryPtr;
        this.f7306g = enumC10496a;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        MediaLibrary.EnumC10496a enumC10496a = this.f7306g;
        enumC10496a.ordinal();
        Objects.toString(enumC10496a);
        m1455r(interfaceC25929o, new C10516c(this.f7305f.get().setAddToFavoritesBehavior(enumC10496a.ordinal())), null);
    }
}
