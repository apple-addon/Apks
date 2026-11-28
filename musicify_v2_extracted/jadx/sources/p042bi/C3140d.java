package p042bi;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.fragments.RunnableC3633p;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.V0;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.G;
import java.util.Map;
import kotlin.Unit;
import p132g0.C4984b;
import p202ja.Y;
import p308oi.a;
import p308oi.l;
import p338q8.eg;

/* JADX INFO: renamed from: bi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C3140d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36244b;

    public /* synthetic */ C3140d(V0 v9, int i10) {
        this.f36243a = 3;
        this.f36244b = v9;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 1;
        Object obj2 = this.f36244b;
        switch (this.f36243a) {
            case 0:
                Map.Entry it = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(it, "it");
                AbstractC3141e abstractC3141e = (AbstractC3141e) obj2;
                StringBuilder sb2 = new StringBuilder();
                Object key = it.getKey();
                sb2.append(key == abstractC3141e ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = it.getValue();
                sb2.append(value != abstractC3141e ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            case 1:
                return AddMusicSuggestionsViewModel.suggestedTracksResult$lambda$5((AddMusicSuggestionsViewModel) obj2, (Boolean) obj);
            case 2:
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                    eg egVar = vocalAttenuationControl.f42506e;
                    if (egVar.f72273a0.getVisibility() == 0 && egVar.f72273a0.isActivated()) {
                        vocalAttenuationControl.q(false);
                    }
                } else {
                    int i11 = VocalAttenuationControl.f42483T;
                    th2.toString();
                }
                return Unit.f62964a;
            case 3:
                V0 v9 = (V0) obj2;
                v9.getClass();
                Property property = View.SCALE_X;
                float f10 = v9.f46261v;
                float f11 = v9.f46260u;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((TextView) obj, PropertyValuesHolder.ofFloat((Property<?, Float>) property, f10, f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10, f11));
                objectAnimatorOfPropertyValuesHolder.setStartDelay(BR.friendsSetting);
                objectAnimatorOfPropertyValuesHolder.setDuration(500);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(G.f51112i);
                return objectAnimatorOfPropertyValuesHolder;
            case 4:
                return Boolean.valueOf(Search2PageResultsViewModel.removeItemForSearchSection$lambda$5$lambda$3((RemoveFromLibrarySuccessMLEvent) obj2, (MediaEntity) obj));
            case 5:
                a aVar = (a) obj;
                C4984b c4984b = (C4984b) obj2;
                Handler handler = c4984b.f58392a.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.invoke();
                } else {
                    Handler handler2 = c4984b.f58392a.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC3633p(aVar, i10));
                    }
                }
                return Unit.f62964a;
            case 6:
                kotlin.jvm.internal.l.g((LibrarySections) obj, "it");
                Y.f60604a.getClass();
                return (Boolean) Y.j().d(Y.b((LibrarySections) obj2), Boolean.FALSE);
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = ArtistFragment.f47871f;
                ((ArtistFragment) obj2).onOptionsItemSelected(new MenuItemC3531b0(iIntValue));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C3140d(Object obj, int i10) {
        this.f36243a = i10;
        this.f36244b = obj;
    }
}
