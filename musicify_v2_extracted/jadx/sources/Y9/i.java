package Y9;

import V0.AbstractC2555v;
import android.content.Intent;
import android.view.ActionMode;
import androidx.room.C2969c;
import androidx.room.w;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.y;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.fragment.V;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p132g0.C4984b;
import p202ja.Y;
import p338q8.AbstractC6074q4;
import p447w1.H;
import p447w1.L;
import p453w7.C6569f;
import p453w7.f0;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26887b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f26886a = i10;
        this.f26887b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10;
        Object obj2 = this.f26887b;
        switch (this.f26886a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackStateUpdated((f) obj2);
                return Unit.f62964a;
            case 1:
                return w.createConnectionManager$lambda$1((w) obj2, (C2969c) obj);
            case 2:
                String str = DialogHostFragment.f38410d;
                ((AbstractC6074q4) obj2).f73250d0.setVisibility(((Boolean) obj).booleanValue() ? 0 : 4);
                return Unit.f62964a;
            case 3:
                return AddMusicSuggestionsViewModel.recentlyPlayedResult$lambda$7((AddMusicSuggestionsViewModel) obj2, (List) obj);
            case 4:
                ((AlbumPageFragment) obj2).f39675d.a();
                return Unit.f62964a;
            case 5:
                int i11 = y.f41336X0;
                y yVar = (y) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intent intent = yVar.getIntent();
                R6.b.f("y", "gotoMainActivity, consumptionOnlyModeLaunched = " + zBooleanValue + ", this = " + yVar, false);
                if (zBooleanValue) {
                    yVar.finish();
                } else {
                    if (A.b.g()) {
                        Qb.a.f15781a.getClass();
                        if (Qb.a.h()) {
                            i10 = R.id.top_level_home_page;
                        } else {
                            i10 = R.id.top_level_new_page;
                        }
                    } else {
                        i10 = R.id.top_level_new_page;
                    }
                    Intent intent2 = new Intent(yVar, (Class<?>) MainContentActivity.class);
                    intent2.putExtra("intent_destination_id", i10);
                    if (intent != null && intent.getExtras() != null) {
                        intent2.putExtras(intent.getExtras());
                    }
                    intent2.putExtra("startEnterTransition", R.anim.activity_fade_in);
                    intent2.putExtra("startExitTransition", R.anim.activity_hold);
                    intent2.putExtra("finishEnterTransition", R.anim.activity_hold);
                    intent2.putExtra("finishExitTransition", R.anim.activity_fade_out);
                    yVar.startActivity(intent2);
                }
                yVar.f41339U0 = true;
                return null;
            case 6:
                int i12 = VocalAttenuationControl.f42483T;
                Objects.toString((Throwable) obj);
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                vocalAttenuationControl.f42506e.f72272Z.setActivated(true);
                vocalAttenuationControl.f42506e.f72273a0.setActivated(true);
                if (vocalAttenuationControl.f42500M) {
                    vocalAttenuationControl.f42501Q = vocalAttenuationControl.p();
                }
                VocalAttenuationControl.b bVar = vocalAttenuationControl.onStateTransitionListener;
                if (bVar != null) {
                    ((V) bVar).a(VocalAttenuationControl.d.ON);
                }
                return Unit.f62964a;
            case 7:
                String newName = (String) obj;
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                kotlin.jvm.internal.l.g(newName, "newName");
                SocialEditProfileOptionsFragment.h1((SocialEditProfileOptionsFragment) obj2, newName, null, 2);
                return Unit.f62964a;
            case 8:
                X0.e Canvas = (X0.e) obj;
                kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                X0.e.J1(Canvas, AbstractC2555v.a.h((Pair[]) Arrays.copyOf((Pair[]) obj2, 3), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f62964a;
            case 9:
                ActionMode actionMode = ((C4984b) obj2).f58399h;
                if (actionMode != null) {
                    actionMode.invalidateContentRect();
                }
                return Unit.f62964a;
            case 10:
                LibrarySections it = (LibrarySections) obj;
                kotlin.jvm.internal.l.g(it, "it");
                Y.f60604a.getClass();
                return (Integer) Y.j().d(Y.z((LibrarySections) obj2), -1);
            case 11:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                N8.c.b bVar2 = new N8.c.b();
                bVar2.f13233a = null;
                bVar2.f13234b = "ShelfItem";
                bVar2.b(System.currentTimeMillis());
                N8.d dVar = (N8.d) obj2;
                if (dVar != null) {
                    dVar.k(bVar2.a(), null);
                }
                return new f0();
            case 12:
                L l = (L) obj;
                H.k(l, 1);
                H.l((String) obj2, l);
                return Unit.f62964a;
            default:
                C8.c event = (C8.c) obj;
                kotlin.jvm.internal.l.g(event, "event");
                p436v8.b bVar3 = ((p514z8.h) obj2).f87285h;
                if (bVar3 == null) {
                    return null;
                }
                bVar3.g(event);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ i(C6569f c6569f, N8.d dVar) {
        this.f26886a = 11;
        this.f26887b = dVar;
    }
}
