package p046C2;

import ai.C8537n;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.InterfaceC8995M;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10415d0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11152f;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p075D9.C0832i;
import p083Dh.InterfaceC0873e;
import p196J4.C2754o1;
import p292Nj.C4068O;
import p399T1.C6265c;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p452Ve.InterfaceC7197g;
import p502Y4.C7916a;
import p753lh.C20390b;
import p987z3.C25738q;
import p987z3.InterfaceC25705F;
import vg.AbstractC23765C;
import vg.C23780S;

/* JADX INFO: renamed from: C2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0479e implements InterfaceC7197g, InterfaceC0873e, C0549w.b, C6265c.c, InterfaceC8995M, InterfaceC10415d0, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1592a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1593b;

    public /* synthetic */ C0479e(Object obj, int i10) {
        this.f1592a = i10;
        this.f1593b = obj;
    }

    @Override // p047C3.C0549w.b
    /* JADX INFO: renamed from: a */
    public void mo830a(Object obj, C25738q c25738q) {
        ((InterfaceC25705F.c) obj).onEvents(((C2754o1) this.f1593b).mo4053h(), new InterfaceC25705F.b(c25738q));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        switch (this.f1592a) {
            case 1:
                C19981l.m26525g(throwable, "throwable");
                throwable.getMessage();
                ((C0832i) this.f1593b).mo1477a();
                break;
            default:
                C20390b.m26863b().m26867f(new SnackBarEvent(R.string.snackbar_error, 0, (View.OnClickListener) null));
                View view = (View) this.f1593b;
                if (view instanceof CustomTextToggleButton) {
                    CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) view;
                    customTextToggleButton.setChecked(!customTextToggleButton.isChecked());
                }
                break;
        }
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String str, Bundle bundle) {
        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
        bundle.getString("collab_url");
        bundle.toString();
        String string = bundle.getString("collab_upsell_type");
        if (string != null) {
            EnumC11152f enumC11152fValueOf = EnumC11152f.valueOf(string);
            Objects.toString(enumC11152fValueOf);
            int i10 = PlaylistFragment.C10904k.a.f40133a[enumC11152fValueOf.ordinal()];
            PlaylistFragment playlistFragment = (PlaylistFragment) this.f1593b;
            if (i10 == 1) {
                if (bundle.containsKey("action_approve_collaborator")) {
                    C19981l.m26522d(bundle.getString("key_profile_id"));
                    bundle.getBoolean("action_approve_collaborator");
                    PlaylistViewModel playlistViewModelM15531B1 = playlistFragment.m15531B1();
                    String string2 = bundle.getString("key_profile_id");
                    C19981l.m26522d(string2);
                    playlistViewModelM15531B1.actOnCollabRequest(string2, bundle.getBoolean("action_approve_collaborator"));
                    return;
                }
                return;
            }
            if (i10 == 2 || i10 == 3) {
                long j10 = bundle.getLong("collab_new_PID");
                if (j10 != 0) {
                    playlistFragment.m15531B1().observeUserPlaylistUpdate();
                    playlistFragment.m15540K1(j10, true);
                    return;
                }
                return;
            }
            if (i10 != 4) {
                throw new C8537n();
            }
            playlistFragment.m15540K1(bundle.getLong("collab_new_PID"), false);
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

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        boolean z10;
        ((C23780S) this.f1593b).getClass();
        if (abstractC7201k.mo9675o()) {
            AbstractC23765C abstractC23765C = (AbstractC23765C) abstractC7201k.mo9671k();
            abstractC23765C.getClass();
            Log.isLoggable("FirebaseCrashlytics", 3);
            File fileMo30124b = abstractC23765C.mo30124b();
            if (fileMo30124b.delete()) {
                fileMo30124b.getPath();
                Log.isLoggable("FirebaseCrashlytics", 3);
            } else {
                fileMo30124b.getPath();
            }
            z10 = true;
        } else {
            abstractC7201k.mo9670j();
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10415d0
    /* JADX INFO: renamed from: d */
    public void mo832d(AbstractC10469w abstractC10469w, Object obj, CompoundButton compoundButton, boolean z10, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$2((LibraryEditEpoxyController) this.f1593b, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, compoundButton, z10, i10);
    }

    @Override // p399T1.C6265c.c
    /* JADX INFO: renamed from: g */
    public Object mo833g(C6265c.a aVar) {
        C4068O c4068o = (C4068O) this.f1593b;
        c4068o.mo6129G(new C7916a(aVar, c4068o));
        return "Deferred.asListenableFuture";
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30998c;
        ((C0486l) this.f1593b).invoke(obj);
    }
}
