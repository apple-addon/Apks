package p046C2;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.utils.C15495G;
import ke.C19921b;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p068D2.C0772a;
import p076Da.AbstractC0841a;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p089E1.C0953M;
import p196J4.C2754o1;
import p230Kh.C3328i;
import p262M9.C3671p;
import p452Ve.InterfaceC7196f;
import p843r2.C22902c;
import p911v6.C23672c;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: C2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0482h implements InterfaceC7196f, C0549w.a, InterfaceC8995M, InterfaceC0873e, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f1596a;

    public /* synthetic */ C0482h(Object obj) {
        this.f1596a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((LibraryItemPlaybackQueueItemProvider) this.f1596a).lambda$listenForEntityChangeNotifications$3((C23672c) obj);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) throws Throwable {
        Throwable throwable = (Throwable) obj;
        int i10 = SearchActivityBaseFragment.f50314x;
        C19981l.m26525g(throwable, "throwable");
        throwable.getStackTrace();
        boolean zEquals = "ignore_search".equals(throwable.getMessage());
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) this.f1596a;
        if (!zEquals && searchActivityBaseFragment.m18909t1() != null) {
            C14719b c14719bM18909t1 = searchActivityBaseFragment.m18909t1();
            C19981l.m26522d(c14719bM18909t1);
            c14719bM18909t1.m1497G1(throwable, AbstractC0841a.a.STORE);
        }
        searchActivityBaseFragment.m18913x1();
        return C3328i.f11205a;
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String str, Bundle bundle) {
        int i10 = FamilyInfoFragment.f44578e;
        C19981l.m26525g(str, "<unused var>");
        String str2 = C15495G.f52484c;
        String string = bundle.getString(str2);
        if (string == null) {
            return;
        }
        FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.f1596a;
        C3671p.m5699p(C0953M.m1666g(familyInfoFragment), R.id.family_add_new_member_fragment, C22902c.m29230a(new Pair(str2, string), new Pair(C15495G.f52485d, Boolean.valueOf(familyInfoFragment.m16377z1().getState().getValue().f44720d))), null, null, 12);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onIsPlayingChanged(((C2754o1.c) this.f1596a).f8969a.f8922x);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30998c;
        String str = ((exc instanceof C19921b) && C0772a.f2538a.contains(Integer.valueOf(((C19921b) exc).f64474a.f54261a))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1596a;
        ResultReceiver resultReceiver = hiddenActivity.f30999a;
        C19981l.m26522d(resultReceiver);
        hiddenActivity.m11668a(resultReceiver, str, "During begin sign in, failure response from one tap: " + exc.getMessage());
    }
}
