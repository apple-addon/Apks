package com.apple.android.music.player;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p073D7.C0808n;
import p281N7.C3926b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13827j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48242b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48243c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f48244d;

    public /* synthetic */ C13827j(Object obj, Object obj2, Object obj3, int i10) {
        this.f48241a = i10;
        this.f48242b = obj;
        this.f48243c = obj2;
        this.f48244d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f48241a) {
            case 0:
                for (ViewDataBinding viewDataBinding : (List) this.f48242b) {
                    float translationY = viewDataBinding.f31017d.getTranslationY();
                    C13583A c13583a = (C13583A) this.f48243c;
                    if (translationY != c13583a.f47080J) {
                        View view = viewDataBinding.f31017d;
                        C3926b c3926bM17153f0 = C13583A.m17153f0(view.getTranslationY(), c13583a.f47080J, view);
                        if (c3926bM17153f0 != null) {
                            ((ArrayList) this.f48244d).add(c3926bM17153f0);
                        }
                    }
                }
                break;
            default:
                ((InterfaceC21237p) ((InterfaceC25623t0) this.f48244d).getValue()).invoke((C0808n) this.f48242b, this.f48243c);
                break;
        }
        return Unit.f64582a;
    }
}
