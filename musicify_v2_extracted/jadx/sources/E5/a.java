package E5;

import B3.h;
import O4.C1808s;
import O4.C1809t;
import O4.J;
import O4.S;
import O4.T;
import R4.g;
import R4.m;
import Wb.A;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.G;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.f0;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.j;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.room.MultiRoomFragment;
import com.apple.android.music.settings2.model.CrossfadeSettingsViewModel;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.C3148l;
import p042bi.H;
import p446w0.N4;
import p506z0.A0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3193b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f3192a = i10;
        this.f3193b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        Bundle bundle;
        AbstractC2922u lifecycle;
        boolean z10 = true;
        Object obj = this.f3193b;
        switch (this.f3192a) {
            case 0:
                b bVar = (b) obj;
                Class<?> clsLoadClass = ((ClassLoader) bVar.f3194a).loadClass("androidx.window.extensions.WindowExtensionsProvider");
                l.f(clsLoadClass, "loadClass(...)");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> clsLoadClass2 = ((ClassLoader) bVar.f3194a).loadClass("androidx.window.extensions.WindowExtensions");
                l.f(clsLoadClass2, "loadClass(...)");
                l.d(declaredMethod);
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            case 1:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$0((CrossfadeSettingsViewModel) obj);
            case 2:
                return (j) ((InterfaceC7000t0) obj).getValue();
            case 3:
                A a10 = (A) obj;
                return Integer.valueOf(a10.e() == 0.0f ? 0 : p425ui.j.h((int) ((-a10.f24848e.a()) / a10.e()), 0, a10.f24846c.p()));
            case 4:
                final NavHostFragment navHostFragment = (NavHostFragment) obj;
                Context context = navHostFragment.getContext();
                if (context == null) {
                    throw new IllegalStateException("NavController cannot be created before the fragment is attached");
                }
                final J j10 = new J(context);
                m mVar = j10.f14735b;
                mVar.getClass();
                if (!navHostFragment.equals(mVar.f16901n)) {
                    C c10 = mVar.f16901n;
                    g gVar = mVar.f16905r;
                    if (c10 != null && (lifecycle = c10.getLifecycle()) != null) {
                        lifecycle.d(gVar);
                    }
                    mVar.f16901n = navHostFragment;
                    navHostFragment.getLifecycle().a(gVar);
                }
                f0 viewModelStore = navHostFragment.getViewModelStore();
                l.f(viewModelStore, "<get-viewModelStore>(...)");
                NavControllerViewModel navControllerViewModel = mVar.f16902o;
                NavControllerViewModel.INSTANCE.getClass();
                if (!l.c(navControllerViewModel, NavControllerViewModel.Companion.a(viewModelStore))) {
                    if (!mVar.f16894f.isEmpty()) {
                        throw new IllegalStateException("ViewModelStore should be set before setGraph call");
                    }
                    mVar.f16902o = NavControllerViewModel.Companion.a(viewModelStore);
                }
                Context contextRequireContext = navHostFragment.requireContext();
                l.f(contextRequireContext, "requireContext(...)");
                G childFragmentManager = navHostFragment.getChildFragmentManager();
                l.f(childFragmentManager, "getChildFragmentManager(...)");
                androidx.navigation.fragment.b bVar2 = new androidx.navigation.fragment.b(contextRequireContext, childFragmentManager);
                T t9 = mVar.f16906s;
                t9.a(bVar2);
                Context contextRequireContext2 = navHostFragment.requireContext();
                l.f(contextRequireContext2, "requireContext(...)");
                G childFragmentManager2 = navHostFragment.getChildFragmentManager();
                l.f(childFragmentManager2, "getChildFragmentManager(...)");
                int id2 = navHostFragment.getId();
                if (id2 == 0 || id2 == -1) {
                    id2 = R.id.nav_host_fragment_container;
                }
                t9.a(new FragmentNavigator(contextRequireContext2, childFragmentManager2, id2));
                Bundle bundleA = navHostFragment.getSavedStateRegistry().a("android-support-nav:fragment:navControllerState");
                if (bundleA != null) {
                    bundleA.setClassLoader(context.getClassLoader());
                    mVar.f16892d = bundleA.containsKey("android-support-nav:controller:navigatorState") ? p218k5.b.b("android-support-nav:controller:navigatorState", bundleA) : null;
                    mVar.f16893e = bundleA.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) p218k5.b.c("android-support-nav:controller:backStack", bundleA).toArray(new Bundle[0]) : null;
                    LinkedHashMap linkedHashMap = mVar.f16900m;
                    linkedHashMap.clear();
                    if (bundleA.containsKey("android-support-nav:controller:backStackDestIds") && bundleA.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundleA.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            h.n("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundleA.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            h.n("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            int i12 = i11 + 1;
                            boolean z11 = z10;
                            mVar.l.put(Integer.valueOf(intArray[i10]), !l.c(stringArrayList.get(i11), "") ? stringArrayList.get(i11) : null);
                            i10++;
                            i11 = i12;
                            z10 = z11;
                        }
                    }
                    boolean z12 = z10;
                    bundle = null;
                    if (bundleA.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            h.n("android-support-nav:controller:backStackStates");
                            throw null;
                        }
                        for (String str : stringArrayList2) {
                            String key = "android-support-nav:controller:backStackStates:" + str;
                            l.g(key, "key");
                            if (bundleA.containsKey(key)) {
                                ArrayList arrayListC = p218k5.b.c("android-support-nav:controller:backStackStates:" + str, bundleA);
                                C3148l c3148l = new C3148l(arrayListC.size());
                                Iterator it = arrayListC.iterator();
                                while (it.hasNext()) {
                                    c3148l.addLast(new C1809t((Bundle) it.next()));
                                }
                                linkedHashMap.put(str, c3148l);
                            }
                        }
                    }
                    boolean z13 = bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z13 || bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", z12) != z12) ? Boolean.valueOf(z13) : null;
                    j10.f14738e = boolValueOf != null ? boolValueOf.booleanValue() : false;
                } else {
                    bundle = null;
                }
                navHostFragment.getSavedStateRegistry().c("android-support-nav:fragment:navControllerState", new k5.c.b() { // from class: androidx.navigation.fragment.h
                    @Override // k5.c.b
                    public final Bundle a() {
                        Bundle bundleA2;
                        J j11 = j10;
                        m mVar2 = j11.f14735b;
                        mVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        Bundle bundleA3 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        for (Map.Entry entry : H.z(mVar2.f16906s.f14697a).entrySet()) {
                            String str2 = (String) entry.getKey();
                            Bundle bundleH = ((S) entry.getValue()).h();
                            if (bundleH != null) {
                                arrayList.add(str2);
                                p218k5.f.b(bundleA3, str2, bundleH);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            bundleA2 = null;
                        } else {
                            bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            p218k5.f.c("android-support-nav:controller:navigatorState:names", arrayList, bundleA3);
                            p218k5.f.b(bundleA2, "android-support-nav:controller:navigatorState", bundleA3);
                        }
                        C3148l<C1808s> c3148l2 = mVar2.f16894f;
                        if (!c3148l2.isEmpty()) {
                            if (bundleA2 == null) {
                                bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            for (C1808s entry2 : c3148l2) {
                                l.g(entry2, "entry");
                                R4.d dVar = new R4.d(entry2, entry2.f14721b.f14633b.f16919e);
                                Bundle bundleA4 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                String value = dVar.f16862a;
                                l.g(value, "value");
                                bundleA4.putString("nav-entry-state:id", value);
                                bundleA4.putInt("nav-entry-state:destination-id", dVar.f16863b);
                                Bundle bundleA5 = dVar.f16864c;
                                if (bundleA5 == null) {
                                    bundleA5 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                }
                                p218k5.f.b(bundleA4, "nav-entry-state:args", bundleA5);
                                p218k5.f.b(bundleA4, "nav-entry-state:saved-state", dVar.f16865d);
                                arrayList2.add(bundleA4);
                            }
                            bundleA2.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                        }
                        LinkedHashMap linkedHashMap2 = mVar2.l;
                        if (!linkedHashMap2.isEmpty()) {
                            if (bundleA2 == null) {
                                bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            int[] iArr = new int[linkedHashMap2.size()];
                            ArrayList arrayList3 = new ArrayList();
                            int i13 = 0;
                            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                int iIntValue = ((Number) entry3.getKey()).intValue();
                                String str3 = (String) entry3.getValue();
                                int i14 = i13 + 1;
                                iArr[i13] = iIntValue;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                arrayList3.add(str3);
                                i13 = i14;
                            }
                            bundleA2.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                            p218k5.f.c("android-support-nav:controller:backStackIds", arrayList3, bundleA2);
                        }
                        LinkedHashMap linkedHashMap3 = mVar2.f16900m;
                        if (!linkedHashMap3.isEmpty()) {
                            if (bundleA2 == null) {
                                bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                                String str4 = (String) entry4.getKey();
                                C3148l c3148l3 = (C3148l) entry4.getValue();
                                arrayList4.add(str4);
                                ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                                Iterator<E> it2 = c3148l3.iterator();
                                while (it2.hasNext()) {
                                    R4.d dVar2 = ((C1809t) it2.next()).f14728a;
                                    dVar2.getClass();
                                    Bundle bundleA6 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                    String value2 = dVar2.f16862a;
                                    l.g(value2, "value");
                                    bundleA6.putString("nav-entry-state:id", value2);
                                    bundleA6.putInt("nav-entry-state:destination-id", dVar2.f16863b);
                                    Bundle bundleA7 = dVar2.f16864c;
                                    if (bundleA7 == null) {
                                        bundleA7 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                    }
                                    p218k5.f.b(bundleA6, "nav-entry-state:args", bundleA7);
                                    p218k5.f.b(bundleA6, "nav-entry-state:saved-state", dVar2.f16865d);
                                    arrayList5.add(bundleA6);
                                }
                                String key2 = "android-support-nav:controller:backStackStates:" + str4;
                                l.g(key2, "key");
                                bundleA2.putParcelableArrayList(key2, arrayList5);
                            }
                            p218k5.f.c("android-support-nav:controller:backStackStates", arrayList4, bundleA2);
                        }
                        if (j11.f14738e) {
                            if (bundleA2 == null) {
                                bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            bundleA2.putBoolean("android-support-nav:controller:deepLinkHandled", j11.f14738e);
                        }
                        if (bundleA2 != null) {
                            return bundleA2;
                        }
                        Bundle EMPTY = Bundle.EMPTY;
                        l.f(EMPTY, "EMPTY");
                        return EMPTY;
                    }
                });
                Bundle bundleA2 = navHostFragment.getSavedStateRegistry().a("android-support-nav:fragment:graphId");
                if (bundleA2 != null) {
                    navHostFragment.f32416c = bundleA2.getInt("android-support-nav:fragment:graphId");
                }
                navHostFragment.getSavedStateRegistry().c("android-support-nav:fragment:graphId", new k5.c.b() { // from class: androidx.navigation.fragment.i
                    @Override // k5.c.b
                    public final Bundle a() {
                        int i13 = navHostFragment.f32416c;
                        if (i13 != 0) {
                            return p352r2.c.a(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i13)));
                        }
                        Bundle bundle2 = Bundle.EMPTY;
                        l.d(bundle2);
                        return bundle2;
                    }
                });
                int i13 = navHostFragment.f32416c;
                if (i13 != 0) {
                    mVar.r(j10.c().b(i13), bundle);
                } else {
                    Bundle bundle2 = bundle;
                    Bundle arguments = navHostFragment.getArguments();
                    int i14 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
                    Bundle bundle3 = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : bundle2;
                    if (i14 != 0) {
                        mVar.r(j10.c().b(i14), bundle3);
                    }
                }
                return j10;
            case 5:
                LibraryAttributes libraryAttributes = ((MediaEntity) obj).getLibraryAttributes();
                return new A0(libraryAttributes != null ? libraryAttributes.getPinAction() : 0);
            case 6:
                int i15 = MultiRoomFragment.f48582f;
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj;
                multiRoomFragment.getFloatingElementsViewModel().setTopGradientVisible(true);
                multiRoomFragment.getFloatingElementsViewModel().setSystemBarAppearance(com.apple.android.music.viewmodel.h.AUTO);
                return Unit.f62964a;
            case 7:
                return AmsApiImpl.iCloudCoordinator_delegate$lambda$5$lambda$4((AmsApiImpl) obj);
            case 8:
                return Integer.valueOf(HTTPResponse.statusCode_delegate$lambda$5((HTTPResponse) obj));
            case 9:
                ((N4) obj).b();
                return Unit.f62964a;
            default:
                return ReplayRoomFragment.onOptionsItemSelected$lambda$9((ReplayRoomFragment) obj);
        }
    }
}
