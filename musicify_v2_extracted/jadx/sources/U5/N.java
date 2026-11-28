package U5;

import H.C1151a;
import Sa.L;
import X0.a;
import X0.b;
import X0.c;
import Y0.e;
import Y0.g;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.ViewOnLayoutChangeListenerC3630m;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p202ja.Y;
import p338q8.AbstractC6111s8;
import p338q8.T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22107b;

    public /* synthetic */ N(Object obj, int i10) {
        this.f22106a = i10;
        this.f22107b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        T0 t9;
        MaterialCardView materialCardView;
        Object obj2 = this.f22107b;
        switch (this.f22106a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 1:
                L0.n nVar = (L0.n) obj2;
                return Boolean.valueOf(nVar != null ? nVar.a(obj) : true);
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).notifyActivityOfEvent(57, (J9.a) obj);
                return Unit.f62964a;
            case 3:
                return BaseActivityFragment.onViewCreated$lambda$7((BaseActivityFragment) obj2, (com.apple.android.music.viewmodel.h) obj);
            case 4:
                p252m1.A a10 = (p252m1.A) obj;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj2;
                View view = libraryDetailsPageFragment.f43815j0;
                if (view != null) {
                    if (!view.isLaidOut() || view.isLayoutRequested()) {
                        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3630m(libraryDetailsPageFragment, a10));
                    } else {
                        AbstractC6111s8 abstractC6111s8 = libraryDetailsPageFragment.f43820o0;
                        if (abstractC6111s8 != null && (t9 = abstractC6111s8.f73446g0) != null && (materialCardView = t9.f71144X) != null) {
                            libraryDetailsPageFragment.configureTooltipPointer(materialCardView, libraryDetailsPageFragment.f43815j0, null, a10);
                        }
                        Y.w();
                    }
                }
                return Unit.f62964a;
            case 5:
                Throwable th3 = (Throwable) obj;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj2;
                libraryTabbedContentFragment.f44140L = null;
                if (th3 == null) {
                    new Handler(Looper.getMainLooper()).post(new X3.x(libraryTabbedContentFragment, 2));
                } else {
                    th3.toString();
                }
                return Unit.f62964a;
            case 6:
                MediaPlayerTrackInfo availableTrack = (MediaPlayerTrackInfo) obj;
                int i10 = FullScreenVideoActivity.f47214n0;
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) obj2;
                if (availableTrack != null && availableTrack.getId() == -1) {
                    availableTrack = fullScreenVideoActivity.U().getAvailableTrack(availableTrack);
                }
                fullScreenVideoActivity.W(availableTrack);
                return Unit.f62964a;
            case 7:
                V0.M m10 = (V0.M) obj;
                m10.F(((p410u0.m) obj2).f76382e.a() - Float.intBitsToFloat((int) (m10.c() & 4294967295L)));
                return Unit.f62964a;
            default:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                final long jB = (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)))) & 4294967295L) | (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)))) << 32);
                final Y0.e eVar = (Y0.e) obj2;
                return drawWithCache.d(new p308oi.l() { // from class: v7.n
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        c onDrawWithContent = (c) obj3;
                        l.g(onDrawWithContent, "$this$onDrawWithContent");
                        L l = new L(onDrawWithContent, 8);
                        long j10 = jB;
                        e eVar2 = eVar;
                        onDrawWithContent.h1(j10, eVar2, l);
                        a.b bVarE1 = onDrawWithContent.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            b bVar = bVarE1.f25374a;
                            float fB = p347qi.a.b(Float.intBitsToFloat((int) (bVar.f25377a.d() >> 32))) / 2.0f;
                            float f10 = C6336a.f77456a;
                            bVar.b(1.0f, -1.0f, (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
                            g.a(onDrawWithContent, eVar2);
                            bVarE1.a().g();
                            bVarE1.h(jD);
                            g.a(onDrawWithContent, eVar2);
                            return Unit.f62964a;
                        } catch (Throwable th4) {
                            C1151a.i(bVarE1, jD);
                            throw th4;
                        }
                    }
                });
        }
    }
}
