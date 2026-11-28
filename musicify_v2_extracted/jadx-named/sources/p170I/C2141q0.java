package p170I;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C9144N;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayInAppViewModel;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15585s;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dk.C18178f;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import li.C20405d;
import mc.C20611H;
import mc.C20618O;
import p000A.C0001b;
import p073D7.C0812r;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1369o;
import p253M0.C3578k;
import p296O2.C4315j;
import p306Oc.C4446c;
import p424U5.C6664y;
import p508Yb.AbstractC7975i;
import p620ea.C18262b;
import p694ic.C19138b;
import p713jb.C19489n;
import p803oi.InterfaceC21222a;
import p984z0.C25554U0;

/* JADX INFO: renamed from: I.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2141q0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6899b;

    public /* synthetic */ C2141q0(Object obj, int i10) {
        this.f6898a = i10;
        this.f6899b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean zExists;
        boolean z10 = true;
        boolean z11 = false;
        String string = null;
        obj = null;
        Object obj = null;
        string = null;
        switch (this.f6898a) {
            case 0:
                ((C2131n) this.f6899b).f6872f = false;
                return Unit.f64582a;
            case 1:
                return new C6664y((WorkDatabase_Impl) this.f6899b);
            case 2:
                return AbstractC7975i.viewController_delegate$lambda$0((AbstractC7975i) this.f6899b);
            case 3:
                int i10 = LibraryRecyclerContentFragment.f45328d0;
                boolean zM2323t = C1369o.m2323t();
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) this.f6899b;
                if (zM2323t) {
                    libraryRecyclerContentFragment.mo16542F();
                } else {
                    libraryRecyclerContentFragment.m16570Z0();
                }
                libraryRecyclerContentFragment.m16593u();
                return Unit.f64582a;
            case 4:
                String str = NewPlayerQueueViewFragment.f47753J0;
                Context contextRequireContext = ((NewPlayerQueueViewFragment) this.f6899b).requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                return new C18262b(new C3578k(contextRequireContext));
            case 5:
                int i11 = SocialProfileFollowRequestsFragment.f51430b;
                return new C19138b(new PageRenderEvent((SocialProfileFollowRequestsFragment) this.f6899b));
            case 6:
                C0953M.m1666g((SharePlaylistStepFragment) this.f6899b).m6721f();
                return Unit.f64582a;
            case 7:
                InterfaceC21222a<Unit> interfaceC21222a = ((C15410Z) this.f6899b).f52210d;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 8:
                C15585s c15585s = (C15585s) this.f6899b;
                Thread.currentThread().getName();
                C15585s.f52791f.clear();
                c15585s.getClass();
                C9144N.f31920h.f31926f.mo12772d(c15585s);
                return Unit.f64582a;
            case 9:
                return C0001b.m5e("loadUserProfileWithHandleSuggestion() failed: ", ((IllegalStateException) this.f6899b).getMessage());
            case 10:
                C18178f c18178f = (C18178f) this.f6899b;
                return Integer.valueOf(C4315j.m6553h(c18178f, c18178f.f58482k));
            case 11:
                int i12 = SongCreditsFragment.f51896d;
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.f6899b;
                Bundle arguments = songCreditsFragment.getArguments();
                if (arguments == null || !arguments.containsKey("item_id")) {
                    Bundle arguments2 = songCreditsFragment.getArguments();
                    if (arguments2 != null) {
                        string = arguments2.getString("adamId");
                    }
                } else {
                    Bundle arguments3 = songCreditsFragment.getArguments();
                    if (arguments3 != null) {
                        string = arguments3.getString("item_id");
                    }
                }
                return new SongCreditsViewModel.C15318b(string);
            case 12:
                C20306a c20306a = (C20306a) this.f6899b;
                File fileM26784i = C4446c.m6770h().m26784i();
                C19966H c19966h = C19965G.f64588a;
                String strMo26515i = c19966h.mo26494b(BagConfig.class).mo26515i();
                if (strMo26515i == null) {
                    strMo26515i = PlaybackSource.UNKNOWN;
                }
                File file = new File(fileM26784i, strMo26515i.concat(".json"));
                C19489n.f62662a.getClass();
                file.getAbsolutePath();
                synchronized (BagConfig.class) {
                    zExists = file.exists();
                }
                if (zExists) {
                    try {
                        File fileM26784i2 = C4446c.m6770h().m26784i();
                        String strMo26515i2 = c19966h.mo26494b(BagConfig.class).mo26515i();
                        if (strMo26515i2 == null) {
                            strMo26515i2 = PlaybackSource.UNKNOWN;
                        }
                        File file2 = new File(fileM26784i2, strMo26515i2.concat(".json"));
                        file2.getAbsolutePath();
                        synchronized (BagConfig.class) {
                            try {
                                if (file2.exists()) {
                                    try {
                                        Charset UTF_8 = StandardCharsets.UTF_8;
                                        C19981l.m26524f(UTF_8, "UTF_8");
                                        String strM26884j = C20405d.m26884j(file2, UTF_8);
                                        if (strM26884j.length() == 0) {
                                            file2.getAbsolutePath();
                                        } else {
                                            try {
                                                Object objFromJson = C19489n.m25845c().fromJson(strM26884j, (Class<Object>) BagConfig.class);
                                                obj = objFromJson != null ? objFromJson : null;
                                            } catch (Exception e10) {
                                                C19489n.f62662a.getClass();
                                                C19489n.m25846d("Failed to parse JSON", e10, file2, true, strM26884j);
                                                FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strM26884j), e10));
                                                FirebaseCrashlytics.getInstance().sendUnsentReports();
                                                C0911a.m1573e(file2);
                                                throw e10;
                                            }
                                        }
                                    } catch (Exception e11) {
                                        C19489n.m25847e(C19489n.f62662a, "Failed to read preferences file", e11, file2, 24);
                                        C0911a.m1573e(file2);
                                        throw e11;
                                    }
                                } else {
                                    file2.getAbsolutePath();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        BagConfig bagConfig = (BagConfig) obj;
                        if (bagConfig != null) {
                            String storeVersionCode = bagConfig.getStoreVersionCode();
                            c20306a.m26785k();
                            if (C19981l.m26521c(storeVersionCode, "1626")) {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                    } catch (Exception unused) {
                    }
                    z11 = z10;
                }
                return Boolean.valueOf(z11);
            case 13:
                C20611H c20611h = (C20611H) this.f6899b;
                String str2 = c20611h.f66884b;
                C20618O.m27182k(C20618O.f66915a, c20611h.f66886d, 0, false, 6);
                return Unit.f64582a;
            case 14:
                int i13 = ReplayInAppFragment.f49762e;
                Bundle arguments4 = ((ReplayInAppFragment) this.f6899b).getArguments();
                return new ReplayInAppViewModel.C14475a(arguments4 != null ? arguments4.getString("item_id") : null);
            case 15:
                Boolean bool = (Boolean) ((C0812r) this.f6899b).f2742a.getValue();
                bool.getClass();
                return bool;
            default:
                ((C25554U0) this.f6899b).m31720H();
                return Unit.f64582a;
        }
    }
}
