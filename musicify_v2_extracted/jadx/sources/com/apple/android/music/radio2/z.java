package com.apple.android.music.radio2;

import X8.n0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
public final class z implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f48256b = p020ai.l.b(new M.b(2));

    @Override // X8.n0
    public final void a(MediaEntity[] mediaEntityArr) {
        String kind;
        for (MediaEntity mediaEntity : mediaEntityArr) {
            if ((mediaEntity instanceof EditorialElement) && (kind = ((EditorialElement) mediaEntity).getKind()) != null && Integer.parseInt(kind) == 488) {
                this.f48255a = true;
            }
        }
    }

    @Override // X8.n0
    public final boolean isValidFcKind(int i10) {
        boolean zIsValidFcKind = ((MultiplyFcStructureTypeAdapter) this.f48256b.getValue()).isValidFcKind(i10);
        if (zIsValidFcKind || i10 != 316 || this.f48255a) {
            return zIsValidFcKind;
        }
        return true;
    }
}
