package com.apple.android.music.player;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.utils.C4175t0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3943l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46976c;

    public /* synthetic */ C3943l(int i10, int i11, Object obj, Object obj2) {
        this.f46974a = i11;
        this.f46975b = obj;
        this.f46976c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46974a) {
            case 0:
                ViewDataBinding charBinding = (ViewDataBinding) obj;
                CharSequence charText = (CharSequence) obj2;
                kotlin.jvm.internal.l.g(charBinding, "charBinding");
                kotlin.jvm.internal.l.g(charText, "charText");
                ((LinkedHashMap) this.f46976c).put(charBinding, new C4175t0(0, Integer.valueOf(((FullWidthAlphaGradientFlexboxLayout) this.f46975b).getFlexItemCount() - 1)));
                charText.toString();
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p378s7.J.a((O0.i) this.f46975b, (K6.b) this.f46976c, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }
}
