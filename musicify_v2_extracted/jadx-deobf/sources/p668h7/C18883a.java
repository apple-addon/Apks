package p668h7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.typeadapter.FcStructureTypeAdapter;
import p485X8.InterfaceC7737n0;

/* JADX INFO: renamed from: h7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C18883a extends FcStructureTypeAdapter implements InterfaceC7737n0 {
    @Override // com.apple.android.music.typeadapter.FcStructureTypeAdapter
    public final boolean isValidFcKind(int i10) {
        if (i10 == 322 || i10 == 323) {
            return false;
        }
        return super.isValidFcKind(i10);
    }

    @Override // p485X8.InterfaceC7737n0
    /* JADX INFO: renamed from: a */
    public final void mo10229a(MediaEntity[] mediaEntityArr) {
    }
}
