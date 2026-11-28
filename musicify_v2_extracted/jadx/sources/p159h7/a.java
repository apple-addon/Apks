package p159h7;

import X8.n0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.typeadapter.FcStructureTypeAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class a extends FcStructureTypeAdapter implements n0 {
    @Override // com.apple.android.music.typeadapter.FcStructureTypeAdapter
    public final boolean isValidFcKind(int i10) {
        if (i10 == 322 || i10 == 323) {
            return false;
        }
        return super.isValidFcKind(i10);
    }

    @Override // X8.n0
    public final void a(MediaEntity[] mediaEntityArr) {
    }
}
