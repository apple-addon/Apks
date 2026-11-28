package C2;

import C3.C1004w;
import J4.C1441o1;
import Nj.O;
import Ve.InterfaceC2599b;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.M;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.d0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.Objects;
import p020ai.n;
import p443vg.C;
import p443vg.S;
import p509z3.C7054q;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Ve.g, Dh.e, C1004w.b, T1.c.InterfaceC0208c, M, d0, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1600b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f1599a = i10;
        this.f1600b = obj;
    }

    @Override // C3.C1004w.b
    public void a(Object obj, C7054q c7054q) {
        ((F.c) obj).onEvents(((C1441o1) this.f1600b).h(), new F.b(c7054q));
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        switch (this.f1599a) {
            case 1:
                kotlin.jvm.internal.l.g(throwable, "throwable");
                throwable.getMessage();
                ((D9.i) this.f1600b).a();
                break;
            default:
                p248lh.b.b().f(new SnackBarEvent(R.string.snackbar_error, 0, (View.OnClickListener) null));
                View view = (View) this.f1600b;
                if (view instanceof CustomTextToggleButton) {
                    CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) view;
                    customTextToggleButton.setChecked(!customTextToggleButton.isChecked());
                }
                break;
        }
    }

    @Override // androidx.fragment.app.M
    public void b(String str, Bundle bundle) {
        PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
        bundle.getString("collab_url");
        bundle.toString();
        String string = bundle.getString("collab_upsell_type");
        if (string != null) {
            com.apple.android.music.collection.mediaapi.viewmodel.f fVarValueOf = com.apple.android.music.collection.mediaapi.viewmodel.f.valueOf(string);
            Objects.toString(fVarValueOf);
            int i10 = PlaylistFragment.k.a.f38959a[fVarValueOf.ordinal()];
            PlaylistFragment playlistFragment = (PlaylistFragment) this.f1600b;
            if (i10 == 1) {
                if (bundle.containsKey("action_approve_collaborator")) {
                    kotlin.jvm.internal.l.d(bundle.getString("key_profile_id"));
                    bundle.getBoolean("action_approve_collaborator");
                    PlaylistViewModel playlistViewModelB1 = playlistFragment.B1();
                    String string2 = bundle.getString("key_profile_id");
                    kotlin.jvm.internal.l.d(string2);
                    playlistViewModelB1.actOnCollabRequest(string2, bundle.getBoolean("action_approve_collaborator"));
                    return;
                }
                return;
            }
            if (i10 == 2 || i10 == 3) {
                long j10 = bundle.getLong("collab_new_PID");
                if (j10 != 0) {
                    playlistFragment.B1().observeUserPlaylistUpdate();
                    playlistFragment.K1(j10, true);
                    return;
                }
                return;
            }
            if (i10 != 4) {
                throw new n();
            }
            playlistFragment.K1(bundle.getLong("collab_new_PID"), false);
            String string3 = bundle.getString("collab_url");
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(AppleHeaderName.ContentTypePlainText);
            intent.putExtra("android.intent.extra.TEXT", string3);
            intent.putExtra("android.intent.extra.SUBJECT", "");
            intent.putExtra("sms_body", string3);
            intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, "kkk"));
            intent.putExtra("android.intent.extra.TITLE", playlistFragment.getString(R.string.collab_menuitem));
            Intent intentCreateChooser = Intent.createChooser(intent, playlistFragment.getString(R.string.collab_menuitem));
            intentCreateChooser.addFlags(268435456);
            if (intent.resolveActivity(playlistFragment.requireContext().getPackageManager()) != null) {
                playlistFragment.requireContext().startActivity(intentCreateChooser);
            }
        }
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        boolean z10;
        ((S) this.f1600b).getClass();
        if (kVar.o()) {
            C c10 = (C) kVar.k();
            c10.getClass();
            Log.isLoggable("FirebaseCrashlytics", 3);
            File fileB = c10.b();
            if (fileB.delete()) {
                fileB.getPath();
                Log.isLoggable("FirebaseCrashlytics", 3);
            } else {
                fileB.getPath();
            }
            z10 = true;
        } else {
            kVar.j();
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    @Override // com.airbnb.epoxy.d0
    public void d(AbstractC3245w abstractC3245w, Object obj, CompoundButton compoundButton, boolean z10, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$2((LibraryEditEpoxyController) this.f1600b, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, compoundButton, z10, i10);
    }

    @Override // T1.c.InterfaceC0208c
    public Object g(T1.c.a aVar) {
        O o10 = (O) this.f1600b;
        o10.G(new Y4.a(aVar, o10));
        return "Deferred.asListenableFuture";
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30545c;
        ((l) this.f1600b).invoke(obj);
    }
}
