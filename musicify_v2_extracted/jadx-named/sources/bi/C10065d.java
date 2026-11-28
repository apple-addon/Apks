package bi;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.fragments.RunnableC12759p;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13632V0;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.C15495G;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p648g0.C18596b;
import p712ja.C19412Y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22399eg;

/* JADX INFO: renamed from: bi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C10065d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36804a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36805b;

    public /* synthetic */ C10065d(C13632V0 c13632v0, int i10) {
        this.f36804a = 3;
        this.f36805b = c13632v0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 1;
        Object obj2 = this.f36805b;
        switch (this.f36804a) {
            case 0:
                Map.Entry it = (Map.Entry) obj;
                C19981l.m26525g(it, "it");
                AbstractC10066e abstractC10066e = (AbstractC10066e) obj2;
                StringBuilder sb2 = new StringBuilder();
                Object key = it.getKey();
                sb2.append(key == abstractC10066e ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = it.getValue();
                sb2.append(value != abstractC10066e ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            case 1:
                return AddMusicSuggestionsViewModel.suggestedTracksResult$lambda$5((AddMusicSuggestionsViewModel) obj2, (Boolean) obj);
            case 2:
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                    AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                    if (abstractC22399eg.f73981a0.getVisibility() == 0 && abstractC22399eg.f73981a0.isActivated()) {
                        vocalAttenuationControl.m16191q(false);
                    }
                } else {
                    int i11 = VocalAttenuationControl.f43685T;
                    th2.toString();
                }
                return Unit.f64582a;
            case 3:
                C13632V0 c13632v0 = (C13632V0) obj2;
                c13632v0.getClass();
                Property property = View.SCALE_X;
                float f10 = c13632v0.f47530v;
                float f11 = c13632v0.f47529u;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((TextView) obj, PropertyValuesHolder.ofFloat((Property<?, Float>) property, f10, f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10, f11));
                objectAnimatorOfPropertyValuesHolder.setStartDelay(C13449BR.friendsSetting);
                objectAnimatorOfPropertyValuesHolder.setDuration(500);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(C15495G.f52490i);
                return objectAnimatorOfPropertyValuesHolder;
            case 4:
                return Boolean.valueOf(Search2PageResultsViewModel.removeItemForSearchSection$lambda$5$lambda$3((RemoveFromLibrarySuccessMLEvent) obj2, (MediaEntity) obj));
            case 5:
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
                C18596b c18596b = (C18596b) obj2;
                Handler handler = c18596b.f59943a.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC21222a.invoke();
                } else {
                    Handler handler2 = c18596b.f59943a.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC12759p(interfaceC21222a, i10));
                    }
                }
                return Unit.f64582a;
            case 6:
                C19981l.m26525g((LibrarySections) obj, "it");
                C19412Y.f62180a.getClass();
                return (Boolean) C19412Y.m25741j().m25679d(C19412Y.m25735b((LibrarySections) obj2), Boolean.FALSE);
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = ArtistFragment.f49161f;
                ((ArtistFragment) obj2).onOptionsItemSelected(new MenuItemC12124b0(iIntValue));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C10065d(Object obj, int i10) {
        this.f36804a = i10;
        this.f36805b = obj;
    }
}
