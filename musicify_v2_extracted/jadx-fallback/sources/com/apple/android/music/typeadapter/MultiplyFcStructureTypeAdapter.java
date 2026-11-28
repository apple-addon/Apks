package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MultiplyFcStructureTypeAdapter extends com.apple.android.music.typeadapter.FcStructureTypeAdapter {
    public MultiplyFcStructureTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.typeadapter.FcStructureTypeAdapter
    public boolean isValidFcKind(int r2) {
            r1 = this;
            r0 = 316(0x13c, float:4.43E-43)
            if (r2 == r0) goto L13
            r0 = 488(0x1e8, float:6.84E-43)
            if (r2 == r0) goto L11
            r0 = 489(0x1e9, float:6.85E-43)
            if (r2 == r0) goto L11
            boolean r1 = super.isValidFcKind(r2)
            return r1
        L11:
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }
}
