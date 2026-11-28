package p507Y9;

import android.content.Intent;
import android.view.ActionMode;
import androidx.room.AbstractC9504w;
import androidx.room.C9484c;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.ActivityC11817y;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.fragment.C13761V;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p052C8.C0568c;
import p282N8.C3931c;
import p282N8.C3932d;
import p347Qb.C4777a;
import p363R6.C5033b;
import p438V0.AbstractC7014v;
import p478X0.InterfaceC7568e;
import p648g0.C18596b;
import p712ja.C19412Y;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22598q4;
import p913v8.C23713b;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p927w7.C24356f;
import p927w7.C24357f0;
import p984z0.C25549S;
import p992z8.C25762h;

/* JADX INFO: renamed from: Y9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7958i implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27252a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27253b;

    public /* synthetic */ C7958i(Object obj, int i10) {
        this.f27252a = i10;
        this.f27253b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10;
        Object obj2 = this.f27253b;
        switch (this.f27252a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackStateUpdated((C7955f) obj2);
                return Unit.f64582a;
            case 1:
                return AbstractC9504w.createConnectionManager$lambda$1((AbstractC9504w) obj2, (C9484c) obj);
            case 2:
                String str = DialogHostFragment.f39579d;
                ((AbstractC22598q4) obj2).f74958d0.setVisibility(((Boolean) obj).booleanValue() ? 0 : 4);
                return Unit.f64582a;
            case 3:
                return AddMusicSuggestionsViewModel.recentlyPlayedResult$lambda$7((AddMusicSuggestionsViewModel) obj2, (List) obj);
            case 4:
                ((AlbumPageFragment) obj2).f40853d.m1727a();
                return Unit.f64582a;
            case 5:
                int i11 = ActivityC11817y.f42528X0;
                ActivityC11817y activityC11817y = (ActivityC11817y) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intent intent = activityC11817y.getIntent();
                C5033b.m7330f("y", "gotoMainActivity, consumptionOnlyModeLaunched = " + zBooleanValue + ", this = " + activityC11817y, false);
                if (zBooleanValue) {
                    activityC11817y.finish();
                } else {
                    if (C0001b.m7g()) {
                        C4777a.f15977a.getClass();
                        if (C4777a.m7054h()) {
                            i10 = R.id.top_level_home_page;
                        } else {
                            i10 = R.id.top_level_new_page;
                        }
                    } else {
                        i10 = R.id.top_level_new_page;
                    }
                    Intent intent2 = new Intent(activityC11817y, (Class<?>) MainContentActivity.class);
                    intent2.putExtra("intent_destination_id", i10);
                    if (intent != null && intent.getExtras() != null) {
                        intent2.putExtras(intent.getExtras());
                    }
                    intent2.putExtra("startEnterTransition", R.anim.activity_fade_in);
                    intent2.putExtra("startExitTransition", R.anim.activity_hold);
                    intent2.putExtra("finishEnterTransition", R.anim.activity_hold);
                    intent2.putExtra("finishExitTransition", R.anim.activity_fade_out);
                    activityC11817y.startActivity(intent2);
                }
                activityC11817y.f42531U0 = true;
                return null;
            case 6:
                int i12 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                vocalAttenuationControl.f43708e.f73980Z.setActivated(true);
                vocalAttenuationControl.f43708e.f73981a0.setActivated(true);
                if (vocalAttenuationControl.f43702M) {
                    vocalAttenuationControl.f43703Q = vocalAttenuationControl.m16190p();
                }
                VocalAttenuationControl.InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
                if (interfaceC12107b != null) {
                    ((C13761V) interfaceC12107b).m17430a(VocalAttenuationControl.EnumC12109d.f43717ON);
                }
                return Unit.f64582a;
            case 7:
                String newName = (String) obj;
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                C19981l.m26525g(newName, "newName");
                SocialEditProfileOptionsFragment.m19137h1((SocialEditProfileOptionsFragment) obj2, newName, null, 2);
                return Unit.f64582a;
            case 8:
                InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                C19981l.m26525g(Canvas, "$this$Canvas");
                InterfaceC7568e.m10037J1(Canvas, AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf((Pair[]) obj2, 3), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f64582a;
            case 9:
                ActionMode actionMode = ((C18596b) obj2).f59950h;
                if (actionMode != null) {
                    actionMode.invalidateContentRect();
                }
                return Unit.f64582a;
            case 10:
                LibrarySections it = (LibrarySections) obj;
                C19981l.m26525g(it, "it");
                C19412Y.f62180a.getClass();
                return (Integer) C19412Y.m25741j().m25679d(C19412Y.m25756z((LibrarySections) obj2), -1);
            case 11:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C3931c.b bVar = new C3931c.b();
                bVar.f13401a = null;
                bVar.f13402b = "ShelfItem";
                bVar.m6023b(System.currentTimeMillis());
                C3932d c3932d = (C3932d) obj2;
                if (c3932d != null) {
                    c3932d.m6038k(bVar.m6022a(), null);
                }
                return new C24357f0();
            case 12:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                C24249H.m30471k(interfaceC24253L, 1);
                C24249H.m30472l((String) obj2, interfaceC24253L);
                return Unit.f64582a;
            default:
                C0568c event = (C0568c) obj;
                C19981l.m26525g(event, "event");
                C23713b c23713b = ((C25762h) obj2).f89231h;
                if (c23713b == null) {
                    return null;
                }
                c23713b.m30069g(event);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C7958i(C24356f c24356f, C3932d c3932d) {
        this.f27252a = 11;
        this.f27253b = c3932d;
    }
}
