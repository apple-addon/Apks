package M0;

import E1.M;
import F.G;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.AMApplicationObserver;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.V0;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import kotlin.Unit;
import p024b0.R0;
import p132g0.C4984b;
import p338q8.AbstractC6074q4;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11923b;

    public /* synthetic */ s(V0 v9, int i10) {
        this.f11922a = 7;
        this.f11923b = v9;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        ActivityC2871t activity;
        switch (this.f11922a) {
            case 0:
                t tVar = (t) this.f11923b;
                tVar.getClass();
                synchronized (tVar.f11930g) {
                    t.a aVar = tVar.f11932i;
                    kotlin.jvm.internal.l.d(aVar);
                    Object obj2 = aVar.f11935b;
                    kotlin.jvm.internal.l.d(obj2);
                    int i10 = aVar.f11937d;
                    G<Object> g10 = aVar.f11936c;
                    if (g10 == null) {
                        g10 = new G<>((Object) null);
                        aVar.f11936c = g10;
                        aVar.f11939f.m(obj2, g10);
                        Unit unit = Unit.f62964a;
                    }
                    aVar.b(obj, i10, obj2, g10);
                }
                return Unit.f62964a;
            case 1:
                R0 KeyboardActions = (R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                ((p308oi.a) this.f11923b).invoke();
                return Unit.f62964a;
            case 2:
                p316p5.b db2 = (p316p5.b) obj;
                kotlin.jvm.internal.l.g(db2, "db");
                ((androidx.room.u) this.f11923b).f33808g = db2;
                return Unit.f62964a;
            case 3:
                PushNotificationsHandler.sendRegistrationToServer(((AMApplicationObserver) this.f11923b).f37858a, (String) obj, true);
                return Unit.f62964a;
            case 4:
                String str = DialogHostFragment.f38410d;
                ((AbstractC6074q4) this.f11923b).f73250d0.setEnabled(((Boolean) obj).booleanValue());
                return Unit.f62964a;
            case 5:
                return AddMusicSuggestionsViewModel.likedTracksResult$lambda$6((AddMusicSuggestionsViewModel) this.f11923b, (Boolean) obj);
            case 6:
                com.apple.android.music.collection.mediaapi.viewmodel.i iVar = (com.apple.android.music.collection.mediaapi.viewmodel.i) obj;
                int i11 = AlbumPageFragment.f39671k;
                iVar.f39620a.name();
                int[] iArr = AlbumPageFragment.k.f39733a;
                com.apple.android.music.collection.mediaapi.viewmodel.h hVar = iVar.f39620a;
                int i12 = iArr[hVar.ordinal()];
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.f11923b;
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 == 4 || i12 == 5) {
                                albumPageFragment.f39679h.setValue(hVar);
                            }
                        } else if (iVar.a() != null) {
                            M.g(albumPageFragment).f();
                        }
                    } else if (iVar.a() != null) {
                        albumPageFragment.showContextualUpsell(albumPageFragment.y1().getData());
                    }
                } else if (iVar.a() != null && (activity = albumPageFragment.getActivity()) != null) {
                    com.apple.android.music.common.r.u0(activity);
                }
                return Unit.f62964a;
            case 7:
                V0 v9 = (V0) this.f11923b;
                v9.getClass();
                Property property = View.SCALE_X;
                float f10 = v9.f46260u;
                float f11 = v9.f46261v;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((TextView) obj, PropertyValuesHolder.ofFloat((Property<?, Float>) property, f10, f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10, f11));
                objectAnimatorOfPropertyValuesHolder.setStartDelay(50);
                objectAnimatorOfPropertyValuesHolder.setDuration(BR.queueItem);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(com.apple.android.music.utils.G.f51112i);
                return objectAnimatorOfPropertyValuesHolder;
            case 8:
                View view = (View) obj;
                String str2 = PlayerSongViewFragment.f46687t0;
                kotlin.jvm.internal.l.g(view, "view");
                view.toString();
                ((FrameLayout) this.f11923b).removeView(view);
                return Unit.f62964a;
            case 9:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) this.f11923b).setValue(it);
                return Unit.f62964a;
            case 10:
                ((Ah.b) this.f11923b).dispose();
                return Unit.f62964a;
            case 11:
                ActionMode actionMode = ((C4984b) this.f11923b).f58399h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Unit.f62964a;
            case 12:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) this.f11923b).Z1();
                return Unit.f62964a;
            default:
                p252m1.A lc2 = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(lc2, "lc");
                p308oi.l lVar = (p308oi.l) this.f11923b;
                if (lVar != null) {
                    lVar.invoke(lc2);
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ s(Object obj, int i10) {
        this.f11922a = i10;
        this.f11923b = obj;
    }
}
