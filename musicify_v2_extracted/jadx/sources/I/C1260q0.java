package I;

import android.content.Context;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayInAppViewModel;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4172s;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Unit;

/* JADX INFO: renamed from: I.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1260q0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6834b;

    public /* synthetic */ C1260q0(Object obj, int i10) {
        this.f6833a = i10;
        this.f6834b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        boolean zExists;
        boolean z10 = true;
        boolean z11 = false;
        String string = null;
        obj = null;
        Object obj = null;
        string = null;
        switch (this.f6833a) {
            case 0:
                ((C1253n) this.f6834b).f6807f = false;
                return Unit.f62964a;
            case 1:
                return new U5.y((WorkDatabase_Impl) this.f6834b);
            case 2:
                return Yb.i.viewController_delegate$lambda$0((Yb.i) this.f6834b);
            case 3:
                int i10 = LibraryRecyclerContentFragment.f44101d0;
                boolean zT = F9.o.t();
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) this.f6834b;
                if (zT) {
                    libraryRecyclerContentFragment.F();
                } else {
                    libraryRecyclerContentFragment.Z0();
                }
                libraryRecyclerContentFragment.u();
                return Unit.f62964a;
            case 4:
                String str = NewPlayerQueueViewFragment.f46482J0;
                Context contextRequireContext = ((NewPlayerQueueViewFragment) this.f6834b).requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                return new p100ea.b(new M0.k(contextRequireContext));
            case 5:
                int i11 = SocialProfileFollowRequestsFragment.f50059b;
                return new p184ic.b(new PageRenderEvent((SocialProfileFollowRequestsFragment) this.f6834b));
            case 6:
                E1.M.g((SharePlaylistStepFragment) this.f6834b).f();
                return Unit.f62964a;
            case 7:
                p308oi.a<Unit> aVar = ((com.apple.android.music.ui.modal.Z) this.f6834b).f50834d;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 8:
                C4172s c4172s = (C4172s) this.f6834b;
                Thread.currentThread().getName();
                C4172s.f51408f.clear();
                c4172s.getClass();
                androidx.lifecycle.N.f31455h.f31461f.d(c4172s);
                return Unit.f62964a;
            case 9:
                return A.b.e("loadUserProfileWithHandleSuggestion() failed: ", ((IllegalStateException) this.f6834b).getMessage());
            case 10:
                p088dk.f fVar = (p088dk.f) this.f6834b;
                return Integer.valueOf(O2.j.h(fVar, fVar.f56971k));
            case 11:
                int i12 = SongCreditsFragment.f50525d;
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.f6834b;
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
                return new SongCreditsViewModel.b(string);
            case 12:
                p243lb.a aVar2 = (p243lb.a) this.f6834b;
                File fileI = Oc.c.h().i();
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                String strI = h3.b(BagConfig.class).i();
                if (strI == null) {
                    strI = PlaybackSource.UNKNOWN;
                }
                File file = new File(fileI, strI.concat(".json"));
                p203jb.n.f61073a.getClass();
                file.getAbsolutePath();
                synchronized (BagConfig.class) {
                    zExists = file.exists();
                }
                if (zExists) {
                    try {
                        File fileI2 = Oc.c.h().i();
                        String strI2 = h3.b(BagConfig.class).i();
                        if (strI2 == null) {
                            strI2 = PlaybackSource.UNKNOWN;
                        }
                        File file2 = new File(fileI2, strI2.concat(".json"));
                        file2.getAbsolutePath();
                        synchronized (BagConfig.class) {
                            if (file2.exists()) {
                                try {
                                    Charset UTF_8 = StandardCharsets.UTF_8;
                                    kotlin.jvm.internal.l.f(UTF_8, "UTF_8");
                                    String strJ = li.d.j(file2, UTF_8);
                                    if (strJ.length() == 0) {
                                        file2.getAbsolutePath();
                                    } else {
                                        try {
                                            Object objFromJson = p203jb.n.c().fromJson(strJ, (Class<Object>) BagConfig.class);
                                            obj = objFromJson != null ? objFromJson : null;
                                        } catch (Exception e10) {
                                            p203jb.n.f61073a.getClass();
                                            p203jb.n.d("Failed to parse JSON", e10, file2, true, strJ);
                                            FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strJ), e10));
                                            FirebaseCrashlytics.getInstance().sendUnsentReports();
                                            E.a.e(file2);
                                            throw e10;
                                        }
                                    }
                                } catch (Exception e11) {
                                    p203jb.n.e(p203jb.n.f61073a, "Failed to read preferences file", e11, file2, 24);
                                    E.a.e(file2);
                                    throw e11;
                                }
                            } else {
                                file2.getAbsolutePath();
                            }
                        }
                        BagConfig bagConfig = (BagConfig) obj;
                        if (bagConfig != null) {
                            String storeVersionCode = bagConfig.getStoreVersionCode();
                            aVar2.k();
                            if (kotlin.jvm.internal.l.c(storeVersionCode, "1626")) {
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
                p263mc.H h10 = (p263mc.H) this.f6834b;
                String str2 = h10.f65232b;
                p263mc.O.k(p263mc.O.f65263a, h10.f65234d, 0, false, 6);
                return Unit.f62964a;
            case 14:
                int i13 = ReplayInAppFragment.f48404e;
                Bundle arguments4 = ((ReplayInAppFragment) this.f6834b).getArguments();
                return new ReplayInAppViewModel.a(arguments4 != null ? arguments4.getString("item_id") : null);
            case 15:
                Boolean bool = (Boolean) ((D7.r) this.f6834b).f2740a.getValue();
                bool.getClass();
                return bool;
            default:
                ((p506z0.U0) this.f6834b).H();
                return Unit.f62964a;
        }
    }
}
