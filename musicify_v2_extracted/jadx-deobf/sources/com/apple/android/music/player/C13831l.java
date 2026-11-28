package com.apple.android.music.player;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.C15588t0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p219K6.C3241b;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p869s7.C23092J;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13831l implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48251c;

    public /* synthetic */ C13831l(int i10, int i11, Object obj, Object obj2) {
        this.f48249a = i11;
        this.f48250b = obj;
        this.f48251c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f48249a) {
            case 0:
                ViewDataBinding charBinding = (ViewDataBinding) obj;
                CharSequence charText = (CharSequence) obj2;
                C19981l.m26525g(charBinding, "charBinding");
                C19981l.m26525g(charText, "charText");
                ((LinkedHashMap) this.f48251c).put(charBinding, new C15588t0(0, Integer.valueOf(((FullWidthAlphaGradientFlexboxLayout) this.f48250b).getFlexItemCount() - 1)));
                charText.toString();
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C23092J.m29396a((InterfaceC4280i) this.f48250b, (C3241b) this.f48251c, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
