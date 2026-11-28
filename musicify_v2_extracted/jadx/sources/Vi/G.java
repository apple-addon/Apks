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
public final class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24254b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f24253a = i10;
        this.f24254b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        float f10;
        Object obj2 = this.f24254b;
        switch (this.f24253a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) obj2, Q.f24268a);
                break;
            case 1:
                View view = (View) obj;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                MaterialCardView materialCardView = playerLyricsViewFragment.f46566l0.f71516p0.f71144X;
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
                    float width = (((view.getWidth() - view.getPaddingStart()) - view.getPaddingEnd()) / 2.0f) + view.getPaddingEnd();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    float marginEnd = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0);
                    if (z11) {
                        View view2 = (View) view.getParent();
                        marginEnd = ((view2.getWidth() - view2.getPaddingStart()) - view2.getPaddingEnd()) - marginEnd;
                    }
                    float fA = (marginEnd - materialCardView.getShapeAppearanceModel().f1354g.a(new RectF())) - playerLyricsViewFragment.f46566l0.f71516p0.f71146Z.getPaddingRight();
                    if (z10) {
                        ((V7.a) fVar).f23513b = fA;
                    } else if (fVar instanceof C4010b) {
                        ((C4010b) fVar).f47699a = fA;
                    }
                    materialCardView.setShapeAppearanceModel(materialCardView.getShapeAppearanceModel());
                }
                break;
            default:
                kotlin.jvm.internal.l.d(obj);
                ((Dj.e) obj2).add(obj);
                break;
        }
        return Unit.f62964a;
    }
}
