package p253M0;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.ActivityC9033t;
import androidx.room.C9502u;
import com.apple.android.music.AMApplicationObserver;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13632V0;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.C15495G;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p089E1.C0953M;
import p108F.C1180G;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p558b0.InterfaceC9632R0;
import p648g0.C18596b;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p812p5.InterfaceC21518b;
import p829q8.AbstractC22598q4;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: M0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3586s implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12062a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12063b;

    public /* synthetic */ C3586s(C13632V0 c13632v0, int i10) {
        this.f12062a = 7;
        this.f12063b = c13632v0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        ActivityC9033t activity;
        switch (this.f12062a) {
            case 0:
                C3587t c3587t = (C3587t) this.f12063b;
                c3587t.getClass();
                synchronized (c3587t.f12070g) {
                    C3587t.a aVar = c3587t.f12072i;
                    C19981l.m26522d(aVar);
                    Object obj2 = aVar.f12075b;
                    C19981l.m26522d(obj2);
                    int i10 = aVar.f12077d;
                    C1180G<Object> c1180g = aVar.f12076c;
                    if (c1180g == null) {
                        c1180g = new C1180G<>((Object) null);
                        aVar.f12076c = c1180g;
                        aVar.f12079f.m2046m(obj2, c1180g);
                        Unit unit = Unit.f64582a;
                    }
                    aVar.m5566b(obj, i10, obj2, c1180g);
                }
                return Unit.f64582a;
            case 1:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                ((InterfaceC21222a) this.f12063b).invoke();
                return Unit.f64582a;
            case 2:
                InterfaceC21518b db2 = (InterfaceC21518b) obj;
                C19981l.m26525g(db2, "db");
                ((C9502u) this.f12063b).f34323g = db2;
                return Unit.f64582a;
            case 3:
                PushNotificationsHandler.sendRegistrationToServer(((AMApplicationObserver) this.f12063b).f38455a, (String) obj, true);
                return Unit.f64582a;
            case 4:
                String str = DialogHostFragment.f39579d;
                ((AbstractC22598q4) this.f12063b).f74958d0.setEnabled(((Boolean) obj).booleanValue());
                return Unit.f64582a;
            case 5:
                return AddMusicSuggestionsViewModel.likedTracksResult$lambda$6((AddMusicSuggestionsViewModel) this.f12063b, (Boolean) obj);
            case 6:
                C11155i c11155i = (C11155i) obj;
                int i11 = AlbumPageFragment.f40849k;
                c11155i.f40798a.name();
                int[] iArr = AlbumPageFragment.C11184k.f40913a;
                EnumC11154h enumC11154h = c11155i.f40798a;
                int i12 = iArr[enumC11154h.ordinal()];
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.f12063b;
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 == 4 || i12 == 5) {
                                albumPageFragment.f40857h.setValue(enumC11154h);
                            }
                        } else if (c11155i.m15597a() != null) {
                            C0953M.m1666g(albumPageFragment).m6721f();
                        }
                    } else if (c11155i.m15597a() != null) {
                        albumPageFragment.showContextualUpsell(albumPageFragment.m15607y1().getData());
                    }
                } else if (c11155i.m15597a() != null && (activity = albumPageFragment.getActivity()) != null) {
                    C11931r.m16059u0(activity);
                }
                return Unit.f64582a;
            case 7:
                C13632V0 c13632v0 = (C13632V0) this.f12063b;
                c13632v0.getClass();
                Property property = View.SCALE_X;
                float f10 = c13632v0.f47529u;
                float f11 = c13632v0.f47530v;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((TextView) obj, PropertyValuesHolder.ofFloat((Property<?, Float>) property, f10, f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10, f11));
                objectAnimatorOfPropertyValuesHolder.setStartDelay(50);
                objectAnimatorOfPropertyValuesHolder.setDuration(C13449BR.queueItem);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(C15495G.f52490i);
                return objectAnimatorOfPropertyValuesHolder;
            case 8:
                View view = (View) obj;
                String str2 = PlayerSongViewFragment.f47959t0;
                C19981l.m26525g(view, "view");
                view.toString();
                ((FrameLayout) this.f12063b).removeView(view);
                return Unit.f64582a;
            case 9:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) this.f12063b).setValue(it);
                return Unit.f64582a;
            case 10:
                ((InterfaceC0136b) this.f12063b).dispose();
                return Unit.f64582a;
            case 11:
                ActionMode actionMode = ((C18596b) this.f12063b).f59950h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Unit.f64582a;
            case 12:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) this.f12063b).mo10035Z1();
                return Unit.f64582a;
            default:
                InterfaceC20458A lc2 = (InterfaceC20458A) obj;
                C19981l.m26525g(lc2, "lc");
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f12063b;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(lc2);
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C3586s(Object obj, int i10) {
        this.f12062a = i10;
        this.f12063b = obj;
    }
}
