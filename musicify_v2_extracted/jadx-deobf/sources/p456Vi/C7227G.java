package p456Vi;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.profiles.C14080b;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0384f;
import p085Dj.C0908e;
import p445V7.C7048a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7227G implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24572a;

    /* JADX INFO: renamed from: b */
    public final Object f24573b;

    public /* synthetic */ C7227G(Object obj, int i10) {
        this.f24572a = i10;
        this.f24573b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        float f10;
        Object obj2 = this.f24573b;
        switch (this.f24572a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) obj2, C7237Q.f24587a);
                break;
            case 1:
                View view = (View) obj;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                MaterialCardView materialCardView = playerLyricsViewFragment.f47837l0.f73224p0.f72852X;
                C0384f c0384f = materialCardView.getShapeAppearanceModel().f1343k;
                boolean z10 = c0384f instanceof C7048a;
                if (z10) {
                    f10 = ((C7048a) c0384f).f23817b;
                } else {
                    f10 = c0384f instanceof C14080b ? ((C14080b) c0384f).f48987a : 0.0f;
                }
                String str = PlayerLyricsViewFragment.f47798o1;
                if (f10 < 0.0f) {
                    boolean z11 = view.getResources().getBoolean(R.bool.isrtl);
                    float width = (((view.getWidth() - view.getPaddingStart()) - view.getPaddingEnd()) / 2.0f) + view.getPaddingEnd();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    float marginEnd = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0);
                    if (z11) {
                        View view2 = (View) view.getParent();
                        marginEnd = ((view2.getWidth() - view2.getPaddingStart()) - view2.getPaddingEnd()) - marginEnd;
                    }
                    float fMo650a = (marginEnd - materialCardView.getShapeAppearanceModel().f1339g.mo650a(new RectF())) - playerLyricsViewFragment.f47837l0.f73224p0.f72854Z.getPaddingRight();
                    if (z10) {
                        ((C7048a) c0384f).f23817b = fMo650a;
                    } else if (c0384f instanceof C14080b) {
                        ((C14080b) c0384f).f48987a = fMo650a;
                    }
                    materialCardView.setShapeAppearanceModel(materialCardView.getShapeAppearanceModel());
                }
                break;
            default:
                C19981l.m26522d(obj);
                ((C0908e) obj2).add(obj);
                break;
        }
        return Unit.f64582a;
    }
}
