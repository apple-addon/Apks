package p159h7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class a extends com.apple.android.music.typeadapter.FcStructureTypeAdapter implements X8.n0 {
    @Override // X8.n0
    public final void a(com.apple.android.music.mediaapi.models.MediaEntity[] r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.typeadapter.FcStructureTypeAdapter
    public final boolean isValidFcKind(int r2) {
            r1 = this;
            r0 = 322(0x142, float:4.51E-43)
            if (r2 == r0) goto Ld
            r0 = 323(0x143, float:4.53E-43)
            if (r2 == r0) goto Ld
            boolean r1 = super.isValidFcKind(r2)
            return r1
        Ld:
            r1 = 0
            return r1
    }
}
