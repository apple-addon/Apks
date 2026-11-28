package p424U5;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.ViewOnLayoutChangeListenerC12756m;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p201J9.InterfaceC2854a;
import p234L0.InterfaceC3421n;
import p378S0.C5656f;
import p388Sa.C5775L;
import p438V0.InterfaceC6967M;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.InterfaceC7566c;
import p481X3.RunnableC7657x;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p712ja.C19412Y;
import p757m1.InterfaceC20458A;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22192T0;
import p829q8.AbstractC22636s8;
import p837qi.C22829a;
import p887u0.C23394m;

/* JADX INFO: renamed from: U5.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6630N implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22389a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22390b;

    public /* synthetic */ C6630N(Object obj, int i10) {
        this.f22389a = i10;
        this.f22390b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        AbstractC22192T0 abstractC22192T0;
        MaterialCardView materialCardView;
        Object obj2 = this.f22390b;
        switch (this.f22389a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 1:
                InterfaceC3421n interfaceC3421n = (InterfaceC3421n) obj2;
                return Boolean.valueOf(interfaceC3421n != null ? interfaceC3421n.mo5327a(obj) : true);
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).notifyActivityOfEvent(57, (InterfaceC2854a) obj);
                return Unit.f64582a;
            case 3:
                return BaseActivityFragment.onViewCreated$lambda$7((BaseActivityFragment) obj2, (EnumC15621h) obj);
            case 4:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj2;
                View view = libraryDetailsPageFragment.f45041j0;
                if (view != null) {
                    if (!view.isLaidOut() || view.isLayoutRequested()) {
                        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC12756m(libraryDetailsPageFragment, interfaceC20458A));
                    } else {
                        AbstractC22636s8 abstractC22636s8 = libraryDetailsPageFragment.f45046o0;
                        if (abstractC22636s8 != null && (abstractC22192T0 = abstractC22636s8.f75154g0) != null && (materialCardView = abstractC22192T0.f72852X) != null) {
                            libraryDetailsPageFragment.configureTooltipPointer(materialCardView, libraryDetailsPageFragment.f45041j0, null, interfaceC20458A);
                        }
                        C19412Y.m25753w();
                    }
                }
                return Unit.f64582a;
            case 5:
                Throwable th3 = (Throwable) obj;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj2;
                libraryTabbedContentFragment.f45368L = null;
                if (th3 == null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC7657x(libraryTabbedContentFragment, 2));
                } else {
                    th3.toString();
                }
                return Unit.f64582a;
            case 6:
                MediaPlayerTrackInfo availableTrack = (MediaPlayerTrackInfo) obj;
                int i10 = FullScreenVideoActivity.f48494n0;
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) obj2;
                if (availableTrack != null && availableTrack.getId() == -1) {
                    availableTrack = fullScreenVideoActivity.m17534U().getAvailableTrack(availableTrack);
                }
                fullScreenVideoActivity.m17536W(availableTrack);
                return Unit.f64582a;
            case 7:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                interfaceC6967M.mo9340F(((C23394m) obj2).f78128e.mo31756a() - Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)));
                return Unit.f64582a;
            default:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                final long jM29134b = (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)))) & 4294967295L) | (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)))) << 32);
                final C7880e c7880e = (C7880e) obj2;
                return drawWithCache.m8254d(new InterfaceC21233l() { // from class: v7.n
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj3;
                        C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                        C5775L c5775l = new C5775L(onDrawWithContent, 8);
                        long j10 = jM29134b;
                        C7880e c7880e2 = c7880e;
                        onDrawWithContent.mo10051h1(j10, c7880e2, c5775l);
                        C7564a.b bVarMo10004E1 = onDrawWithContent.mo10004E1();
                        long jM10022d = bVarMo10004E1.m10022d();
                        bVarMo10004E1.m10019a().save();
                        try {
                            C7565b c7565b = bVarMo10004E1.f25717a;
                            float fM29134b = C22829a.m29134b(Float.intBitsToFloat((int) (c7565b.f25720a.m10022d() >> 32))) / 2.0f;
                            float f10 = C23686a.f79214a;
                            c7565b.mo10028b(1.0f, -1.0f, (((long) Float.floatToRawIntBits(fM29134b)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
                            C7882g.m10332a(onDrawWithContent, c7880e2);
                            bVarMo10004E1.m10019a().mo9412g();
                            bVarMo10004E1.m10026h(jM10022d);
                            C7882g.m10332a(onDrawWithContent, c7880e2);
                            return Unit.f64582a;
                        } catch (Throwable th4) {
                            C1787a.m3023i(bVarMo10004E1, jM10022d);
                            throw th4;
                        }
                    }
                });
        }
    }
}
