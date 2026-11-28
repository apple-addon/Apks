package p046C2;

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
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10574K;
import com.apple.android.music.C12564k0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import ke.C19921b;
import kotlin.jvm.internal.C19981l;
import p047C3.C0519d0;
import p068D2.C0772a;
import p075D9.C0837n;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p196J4.C2694e1;
import p196J4.InterfaceC2770r;
import p282N8.C3931c;
import p282N8.C3932d;
import p452Ve.InterfaceC7196f;
import p521Z3.AbstractC8191e;
import p521Z3.C8208v;
import p821q.C21713k;
import p870s8.C23128j;
import p911v6.C23672c;
import p943x2.C24861E;
import p943x2.C24881c;
import p986z2.C25699d;
import p986z2.InterfaceC25698c;
import p993z9.EnumC25768f;

/* JADX INFO: renamed from: C2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0480f implements InterfaceC7196f, InterfaceC0873e, C2694e1.c, InterfaceC10411b0, InterfaceC0876h, C17681c.b, AbstractC8191e.d, InterfaceC10423g0, InterfaceC25698c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f1594a;

    public /* synthetic */ C0480f(Object obj) {
        this.f1594a = obj;
    }

    @Override // p986z2.InterfaceC25698c
    /* JADX INFO: renamed from: a */
    public boolean mo834a(C25699d c25699d, int i10, Bundle bundle) {
        C24881c.b aVar;
        if ((i10 & 1) != 0) {
            try {
                c25699d.f88350a.f88351a.requestPermission();
                InputContentInfo inputContentInfo = c25699d.f88350a.f88351a;
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription description = c25699d.f88350a.f88351a.getDescription();
        C25699d.a aVar2 = c25699d.f88350a;
        ClipData clipData = new ClipData(description, new ClipData.Item(aVar2.f88351a.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new C24881c.a(clipData, 2);
        } else {
            C24881c.c cVar = new C24881c.c();
            cVar.f84693a = clipData;
            cVar.f84694b = 2;
            aVar = cVar;
        }
        aVar.mo31030b(aVar2.f88351a.getLinkUri());
        aVar.mo31029a(bundle);
        return C24861E.m30923h((C21713k) this.f1594a, aVar.build()) == null;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Long l = (Long) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f1594a;
        removeOfflineAvailableMLAction.getClass();
        if (l.longValue() == 0) {
            removeOfflineAvailableMLAction.mo1477a();
            return;
        }
        long jLongValue = l.longValue();
        Context context = removeOfflineAvailableMLAction.f2808b;
        C0837n c0837n = new C0837n(removeOfflineAvailableMLAction);
        C23128j.m29421b(context, jLongValue, removeOfflineAvailableMLAction.f46650j, removeOfflineAvailableMLAction.f46652l, c0837n);
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        String upperCase;
        int i11 = Search2ResultsPagerFragment.f50285u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) this.f1594a;
        Objects.toString(search2ResultsPagerFragment.f50293m0);
        HashMap<Integer, String> map = search2ResultsPagerFragment.f50294n0;
        String str = map.get(Integer.valueOf(i10));
        if (str != null) {
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            upperCase = str.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        c17675g.m22525b(upperCase);
        ViewPager2 viewPager2 = search2ResultsPagerFragment.f50287g0;
        RecyclerView.AbstractC9405f adapter = viewPager2 != null ? viewPager2.getAdapter() : null;
        C19981l.m26523e(adapter, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter");
        HashMap<Integer, EnumC25768f> map2 = ((Search2ResultsPagerFragment.C14698a) adapter).f50303n;
        EnumC25768f enumC25768f = map2 != null ? map2.get(Integer.valueOf(i10)) : null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String strM32191e = enumC25768f != null ? enumC25768f.m32191e() : null;
        String str2 = map.get(Integer.valueOf(i10));
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = strM32191e;
        c3931c.f13380b = 0;
        c3931c.f13381c = "filter";
        c3931c.f13382d = null;
        c3931c.f13383e = i10;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = str2;
        c3931c.f13393o = null;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        C3932d c3932d = search2ResultsPagerFragment.f2848e0;
        if (c3932d != null) {
            c3932d.m6035h(c3931c, "filters");
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$43((AlbumPageController) this.f1594a, (C10574K) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4445t1(((C2694e1) this.f1594a).f8594c, i10);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30998c;
        String str = ((exc instanceof C19921b) && C0772a.f2538a.contains(Integer.valueOf(((C19921b) exc).f64474a.f54261a))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1594a;
        ResultReceiver resultReceiver = hiddenActivity.f30999a;
        C19981l.m26522d(resultReceiver);
        hiddenActivity.m11668a(resultReceiver, str, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$5((LibraryEditEpoxyController) this.f1594a, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        return ((LibraryItemPlaybackQueueItemProvider) this.f1594a).lambda$listenForEntityChangeNotifications$1((C23672c) obj);
    }

    @Override // p521Z3.AbstractC8191e.d
    public long timeUsToTargetTime(long j10) {
        C8208v c8208v = (C8208v) this.f1594a;
        return C0519d0.m997k((j10 * ((long) c8208v.f28525e)) / 1000000, 0L, c8208v.f28530j - 1);
    }
}
