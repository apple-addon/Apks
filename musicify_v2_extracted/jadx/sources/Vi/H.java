package Vi;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.profiles.C4010b;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24256b;

    public /* synthetic */ H(Object obj, int i10) {
        this.f24255a = i10;
        this.f24256b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        float f10;
        Object obj2 = this.f24256b;
        switch (this.f24255a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) obj2, Q.f24269b);
                function.c(p249lj.c.BOOLEAN);
                break;
            default:
                View view = (View) obj;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                MaterialCardView materialCardView = playerLyricsViewFragment.f46566l0.f71514n0.f71144X;
                Bf.f fVar = materialCardView.getShapeAppearanceModel().f1358k;
                boolean z10 = fVar instanceof V7.a;
                if (z10) {
                    f10 = ((V7.a) fVar).f23513b;
                } else {
                    f10 = fVar instanceof C4010b ? ((C4010b) fVar).f47699a : 0.0f;
                }
                String str = PlayerLyricsViewFragment.f46527o1;
                if (f10 < 0.0f) {
                    boolean z11 = view.getResources().getBoolean(R.bool.isrtl);
                    float width = (((view.getWidth() - view.getPaddingStart()) - view.getPaddingEnd()) / 2.0f) + view.getPaddingStart();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    float marginStart = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
                    if (!z11) {
                        View view2 = (View) view.getParent();
                        marginStart = ((view2.getWidth() - view2.getPaddingStart()) - view2.getPaddingEnd()) - marginStart;
                    }
                    float fA = (marginStart - materialCardView.getShapeAppearanceModel().f1354g.a(new RectF())) - playerLyricsViewFragment.f46566l0.f71514n0.f71146Z.getPaddingRight();
                    if (z10) {
                        ((V7.a) fVar).f23513b = fA;
                    } else if (fVar instanceof C4010b) {
                        ((C4010b) fVar).f47699a = fA;
                    }
                    materialCardView.setShapeAppearanceModel(materialCardView.getShapeAppearanceModel());
                }
                break;
        }
        return Unit.f62964a;
    }
}
