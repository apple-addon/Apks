package C2;

import C3.d0;
import D9.n;
import J4.C1391e1;
import J4.r;
import Ve.InterfaceC2603f;
import Z3.AbstractC2797e;
import Z3.v;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.view.inputmethod.InputContentInfo;
import androidx.credentials.playservices.HiddenActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.K;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import p330q.C5732k;
import p468x2.C6759c;
import p468x2.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements InterfaceC2603f, Dh.e, C1391e1.c, b0, Dh.h, com.google.android.material.tabs.c.b, AbstractC2797e.d, g0, p508z2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1601a;

    public /* synthetic */ f(Object obj) {
        this.f1601a = obj;
    }

    @Override // p508z2.c
    public boolean a(p508z2.d dVar, int i10, Bundle bundle) {
        C6759c.b aVar;
        if ((i10 & 1) != 0) {
            try {
                dVar.f86432a.f86433a.requestPermission();
                InputContentInfo inputContentInfo = dVar.f86432a.f86433a;
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription description = dVar.f86432a.f86433a.getDescription();
        z2.d.a aVar2 = dVar.f86432a;
        ClipData clipData = new ClipData(description, new ClipData.Item(aVar2.f86433a.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new C6759c.a(clipData, 2);
        } else {
            C6759c.C0883c c0883c = new C6759c.C0883c();
            c0883c.f82844a = clipData;
            c0883c.f82845b = 2;
            aVar = c0883c;
        }
        aVar.b(aVar2.f86433a.getLinkUri());
        aVar.a(bundle);
        return E.h((C5732k) this.f1601a, aVar.build()) == null;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Long l = (Long) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f1601a;
        removeOfflineAvailableMLAction.getClass();
        if (l.longValue() == 0) {
            removeOfflineAvailableMLAction.a();
            return;
        }
        long jLongValue = l.longValue();
        Context context = removeOfflineAvailableMLAction.f2806b;
        n nVar = new n(removeOfflineAvailableMLAction);
        p379s8.j.b(context, jLongValue, removeOfflineAvailableMLAction.f45409j, removeOfflineAvailableMLAction.l, nVar);
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        String upperCase;
        int i11 = Search2ResultsPagerFragment.f48920u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) this.f1601a;
        Objects.toString(search2ResultsPagerFragment.f48928m0);
        HashMap<Integer, String> map = search2ResultsPagerFragment.f48929n0;
        String str = map.get(Integer.valueOf(i10));
        if (str != null) {
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.l.f(locale, "getDefault(...)");
            upperCase = str.toUpperCase(locale);
            kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        gVar.b(upperCase);
        ViewPager2 viewPager2 = search2ResultsPagerFragment.f48922g0;
        RecyclerView.f adapter = viewPager2 != null ? viewPager2.getAdapter() : null;
        kotlin.jvm.internal.l.e(adapter, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter");
        HashMap<Integer, p515z9.f> map2 = ((Search2ResultsPagerFragment.a) adapter).f48937n;
        p515z9.f fVar = map2 != null ? map2.get(Integer.valueOf(i10)) : null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String strE = fVar != null ? fVar.e() : null;
        String str2 = map.get(Integer.valueOf(i10));
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = strE;
        cVar.f13213b = 0;
        cVar.f13214c = "filter";
        cVar.f13215d = null;
        cVar.f13216e = i10;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = str2;
        cVar.f13225o = null;
        cVar.f13222k = arrayList2;
        cVar.f13226p = null;
        cVar.f13227q = null;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        N8.d dVar = search2ResultsPagerFragment.f2846e0;
        if (dVar != null) {
            dVar.h(cVar, "filters");
        }
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$43((AlbumPageController) this.f1601a, (K) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.t1(((C1391e1) this.f1601a).f8499c, i10);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30545c;
        String str = ((exc instanceof p227ke.b) && D2.a.f2539a.contains(Integer.valueOf(((p227ke.b) exc).f62858a.f52827a))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1601a;
        ResultReceiver resultReceiver = hiddenActivity.f30546a;
        kotlin.jvm.internal.l.d(resultReceiver);
        hiddenActivity.a(resultReceiver, str, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$5((LibraryEditEpoxyController) this.f1601a, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        return ((LibraryItemPlaybackQueueItemProvider) this.f1601a).lambda$listenForEntityChangeNotifications$1((p434v6.c) obj);
    }

    @Override // Z3.AbstractC2797e.d
    public long timeUsToTargetTime(long j10) {
        v vVar = (v) this.f1601a;
        return d0.k((j10 * ((long) vVar.f28128e)) / 1000000, 0L, vVar.f28133j - 1);
    }
}
