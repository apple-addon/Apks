package Ba;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.utils.C4175t0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Ba.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0959b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1079c;

    public /* synthetic */ C0959b(int i10, int i11, Object obj, Object obj2) {
        this.f1077a = i11;
        this.f1078b = obj;
        this.f1079c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1077a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C) this.f1078b).j((U.L) this.f1079c, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(49));
                break;
            default:
                ViewDataBinding charBinding = (ViewDataBinding) obj;
                CharSequence charText = (CharSequence) obj2;
                kotlin.jvm.internal.l.g(charBinding, "charBinding");
                kotlin.jvm.internal.l.g(charText, "charText");
                ((LinkedHashMap) this.f1079c).put(charBinding, new C4175t0(0, Integer.valueOf(((FullWidthAlphaGradientFlexboxLayout) this.f1078b).getFlexItemCount() - 1)));
                charText.toString();
                break;
        }
        return Unit.f62964a;
    }
}
