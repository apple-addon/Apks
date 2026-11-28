package com.apple.android.music.player;

import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13597H implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f47225b;

    public /* synthetic */ C13597H(int i10, int i11) {
        this.f47224a = i11;
        this.f47225b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47224a) {
            case 0:
                int[] gradientToUse = (int[]) obj;
                List highlightIndices = (List) obj2;
                C19981l.m26525g(gradientToUse, "gradientToUse");
                C19981l.m26525g(highlightIndices, "highlightIndices");
                int size = highlightIndices.size();
                for (int i10 = 0; i10 < size; i10++) {
                    gradientToUse[((Number) highlightIndices.get(i10)).intValue()] = this.f47225b;
                }
                return Unit.f64582a;
            default:
                int iIntValue = ((Integer) obj2).intValue();
                return LargeButtonKt.LargeButtonLoadingPreview$lambda$12(this.f47225b, (InterfaceC25604n) obj, iIntValue);
        }
    }
}
