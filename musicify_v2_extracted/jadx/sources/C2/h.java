package C2;

import C3.C1004w;
import J4.C1441o1;
import M9.p;
import Ve.InterfaceC2603f;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import androidx.fragment.app.M;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.utils.G;
import kotlin.Pair;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements InterfaceC2603f, C1004w.a, M, Dh.e, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1603a;

    public /* synthetic */ h(Object obj) {
        this.f1603a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((LibraryItemPlaybackQueueItemProvider) this.f1603a).lambda$listenForEntityChangeNotifications$3((p434v6.c) obj);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) throws Throwable {
        Throwable throwable = (Throwable) obj;
        int i10 = SearchActivityBaseFragment.f48948x;
        kotlin.jvm.internal.l.g(throwable, "throwable");
        throwable.getStackTrace();
        boolean zEquals = "ignore_search".equals(throwable.getMessage());
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) this.f1603a;
        if (!zEquals && searchActivityBaseFragment.t1() != null) {
            C4063b c4063bT1 = searchActivityBaseFragment.t1();
            kotlin.jvm.internal.l.d(c4063bT1);
            c4063bT1.G1(throwable, Da.a.EnumC0030a.STORE);
        }
        searchActivityBaseFragment.x1();
        return Kh.i.f11080a;
    }

    @Override // androidx.fragment.app.M
    public void b(String str, Bundle bundle) {
        int i10 = FamilyInfoFragment.f43360e;
        kotlin.jvm.internal.l.g(str, "<unused var>");
        String str2 = G.f51106c;
        String string = bundle.getString(str2);
        if (string == null) {
            return;
        }
        FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.f1603a;
        p.p(E1.M.g(familyInfoFragment), R.id.family_add_new_member_fragment, p352r2.c.a(new Pair(str2, string), new Pair(G.f51107d, Boolean.valueOf(familyInfoFragment.z1().getState().getValue().f43502d))), null, null, 12);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onIsPlayingChanged(((C1441o1.c) this.f1603a).f8863a.f8818x);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30545c;
        String str = ((exc instanceof p227ke.b) && D2.a.f2539a.contains(Integer.valueOf(((p227ke.b) exc).f62858a.f52827a))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1603a;
        ResultReceiver resultReceiver = hiddenActivity.f30546a;
        kotlin.jvm.internal.l.d(resultReceiver);
        hiddenActivity.a(resultReceiver, str, "During begin sign in, failure response from one tap: " + exc.getMessage());
    }
}
