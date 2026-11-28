package com.apple.android.music.player;

import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45960b;

    public /* synthetic */ H(int i10, int i11) {
        this.f45959a = i11;
        this.f45960b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45959a) {
            case 0:
                int[] gradientToUse = (int[]) obj;
                List highlightIndices = (List) obj2;
                kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                kotlin.jvm.internal.l.g(highlightIndices, "highlightIndices");
                int size = highlightIndices.size();
                for (int i10 = 0; i10 < size; i10++) {
                    gradientToUse[((Number) highlightIndices.get(i10)).intValue()] = this.f45960b;
                }
                return Unit.f62964a;
            default:
                int iIntValue = ((Integer) obj2).intValue();
                return LargeButtonKt.LargeButtonLoadingPreview$lambda$12(this.f45960b, (InterfaceC6988n) obj, iIntValue);
        }
    }
}
