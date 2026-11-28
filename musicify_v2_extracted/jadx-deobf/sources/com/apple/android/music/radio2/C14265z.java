package com.apple.android.music.radio2;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8527d;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter;
import p252M.C3564b;
import p485X8.InterfaceC7737n0;

/* JADX INFO: renamed from: com.apple.android.music.radio2.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
public final class C14265z implements InterfaceC7737n0 {

    /* JADX INFO: renamed from: a */
    public boolean f49556a;

    /* JADX INFO: renamed from: b */
    public final C8543t f49557b = C8535l.m11031b(new C3564b(2));

    @Override // p485X8.InterfaceC7737n0
    /* JADX INFO: renamed from: a */
    public final void mo10229a(MediaEntity[] mediaEntityArr) {
        String kind;
        for (MediaEntity mediaEntity : mediaEntityArr) {
            if ((mediaEntity instanceof EditorialElement) && (kind = ((EditorialElement) mediaEntity).getKind()) != null && Integer.parseInt(kind) == 488) {
                this.f49556a = true;
            }
        }
    }

    @Override // p485X8.InterfaceC7737n0
    public final boolean isValidFcKind(int i10) {
        boolean zIsValidFcKind = ((MultiplyFcStructureTypeAdapter) this.f49557b.getValue()).isValidFcKind(i10);
        if (zIsValidFcKind || i10 != 316 || this.f49556a) {
            return zIsValidFcKind;
        }
        return true;
    }
}
