package p032Ba;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.C15588t0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.C6509L;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0305b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1061c;

    public /* synthetic */ C0305b(int i10, int i11, Object obj, Object obj2) {
        this.f1059a = i11;
        this.f1060b = obj;
        this.f1061c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1059a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C0280C) this.f1060b).m536j((C6509L) this.f1061c, (InterfaceC25604n) obj, C13017o.m16738m(49));
                break;
            default:
                ViewDataBinding charBinding = (ViewDataBinding) obj;
                CharSequence charText = (CharSequence) obj2;
                C19981l.m26525g(charBinding, "charBinding");
                C19981l.m26525g(charText, "charText");
                ((LinkedHashMap) this.f1061c).put(charBinding, new C15588t0(0, Integer.valueOf(((FullWidthAlphaGradientFlexboxLayout) this.f1060b).getFlexItemCount() - 1)));
                charText.toString();
                break;
        }
        return Unit.f64582a;
    }
}
