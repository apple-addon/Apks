package p035bb;

import I.C0;
import O1.l;
import U0.c;
import com.apple.android.music.R;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import kotlin.Unit;
import p242la.C5328d;
import p251m0.C5426f;
import p251m0.C5429i;
import p251m0.q;
import p308oi.a;
import p338q8.AbstractC5942i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35596b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f35595a = i10;
        this.f35596b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35596b;
        switch (this.f35595a) {
            case 0:
                AbstractC5942i7 abstractC5942i7 = ((com.apple.android.music.social.lightidentity.a) obj).f50289b;
                if (abstractC5942i7 != null) {
                    abstractC5942i7.o0(null);
                }
                return Unit.f62964a;
            case 1:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC3996m.OVERFLOW.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f62964a;
            case 2:
                return CuratorViewModel.fetchAppleCuratorGrouping$lambda$3((String) obj);
            case 3:
                int i10 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj).v1(false);
                return Unit.f62964a;
            case 4:
                ((C5328d) obj).f63903m.invoke(Integer.valueOf(R.id.action_overflow));
                return Unit.f62964a;
            case 5:
                return (CookieStoreInterface) ((p243lb.b) obj).f64299f.getValue();
            case 6:
                C5429i c5429i = (C5429i) obj;
                return (c5429i.f64707V || ((q.a) c5429i.f64705T.f64756r.getValue()) == q.a.Touch) ? new c(C5426f.a(c5429i.f64704Q, c5429i.f64705T, c5429i.f64706U, ((l) c5429i.f64708W.getValue()).f14406a)) : new c(9205357640488583168L);
            case 7:
                ((a) obj).invoke();
                return Boolean.TRUE;
            default:
                return Boolean.valueOf(((Number) ((C0.d) obj).f6585h.getValue()).floatValue() > 0.0f);
        }
    }
}
