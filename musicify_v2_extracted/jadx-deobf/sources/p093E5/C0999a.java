package p093E5;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.AbstractC8989G;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.fragment.C9270b;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10056H;
import bi.C10073l;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.room.MultiRoomFragment;
import com.apple.android.music.settings2.model.CrossfadeSettingsViewModel;
import com.apple.android.music.viewmodel.EnumC15621h;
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
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p298O4.AbstractC4361S;
import p298O4.C4353J;
import p298O4.C4362T;
import p298O4.C4386s;
import p298O4.C4387t;
import p361R4.C5007d;
import p361R4.C5010g;
import p361R4.C5016m;
import p469Wb.C7435A;
import p728k5.C19676b;
import p728k5.C19677c;
import p728k5.C19680f;
import p803oi.InterfaceC21222a;
import p843r2.C22902c;
import p902ui.C23539j;
import p920w0.InterfaceC23960N4;
import p984z0.C25506A0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: E5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0999a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3198b;

    public /* synthetic */ C0999a(Object obj, int i10) {
        this.f3197a = i10;
        this.f3198b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        Bundle bundle;
        AbstractC9187u lifecycle;
        boolean z10 = true;
        Object obj = this.f3198b;
        switch (this.f3197a) {
            case 0:
                C1000b c1000b = (C1000b) obj;
                Class<?> clsLoadClass = ((ClassLoader) c1000b.f3199a).loadClass("androidx.window.extensions.WindowExtensionsProvider");
                C19981l.m26524f(clsLoadClass, "loadClass(...)");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> clsLoadClass2 = ((ClassLoader) c1000b.f3199a).loadClass("androidx.window.extensions.WindowExtensions");
                C19981l.m26524f(clsLoadClass2, "loadClass(...)");
                C19981l.m26522d(declaredMethod);
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            case 1:
                return CrossfadeSettingsViewModel.getPreferenceItems$lambda$0((CrossfadeSettingsViewModel) obj);
            case 2:
                return (EnumC11156j) ((InterfaceC25623t0) obj).getValue();
            case 3:
                C7435A c7435a = (C7435A) obj;
                return Integer.valueOf(c7435a.m9884e() == 0.0f ? 0 : C23539j.m29860h((int) ((-c7435a.f25182e.mo31756a()) / c7435a.m9884e()), 0, c7435a.f25180c.mo31950p()));
            case 4:
                final NavHostFragment navHostFragment = (NavHostFragment) obj;
                Context context = navHostFragment.getContext();
                if (context == null) {
                    throw new IllegalStateException("NavController cannot be created before the fragment is attached");
                }
                final C4353J c4353j = new C4353J(context);
                C5016m c5016m = c4353j.f14923b;
                c5016m.getClass();
                if (!navHostFragment.equals(c5016m.f17116n)) {
                    InterfaceC9131C interfaceC9131C = c5016m.f17116n;
                    C5010g c5010g = c5016m.f17120r;
                    if (interfaceC9131C != null && (lifecycle = interfaceC9131C.getLifecycle()) != null) {
                        lifecycle.mo12772d(c5010g);
                    }
                    c5016m.f17116n = navHostFragment;
                    navHostFragment.getLifecycle().mo12769a(c5010g);
                }
                C9167f0 viewModelStore = navHostFragment.getViewModelStore();
                C19981l.m26524f(viewModelStore, "<get-viewModelStore>(...)");
                NavControllerViewModel navControllerViewModel = c5016m.f17117o;
                NavControllerViewModel.INSTANCE.getClass();
                if (!C19981l.m26521c(navControllerViewModel, NavControllerViewModel.Companion.m13106a(viewModelStore))) {
                    if (!c5016m.f17108f.isEmpty()) {
                        throw new IllegalStateException("ViewModelStore should be set before setGraph call");
                    }
                    c5016m.f17117o = NavControllerViewModel.Companion.m13106a(viewModelStore);
                }
                Context contextRequireContext = navHostFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                AbstractC8989G childFragmentManager = navHostFragment.getChildFragmentManager();
                C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
                C9270b c9270b = new C9270b(contextRequireContext, childFragmentManager);
                C4362T c4362t = c5016m.f17121s;
                c4362t.m6696a(c9270b);
                Context contextRequireContext2 = navHostFragment.requireContext();
                C19981l.m26524f(contextRequireContext2, "requireContext(...)");
                AbstractC8989G childFragmentManager2 = navHostFragment.getChildFragmentManager();
                C19981l.m26524f(childFragmentManager2, "getChildFragmentManager(...)");
                int id2 = navHostFragment.getId();
                if (id2 == 0 || id2 == -1) {
                    id2 = R.id.nav_host_fragment_container;
                }
                c4362t.m6696a(new FragmentNavigator(contextRequireContext2, childFragmentManager2, id2));
                Bundle bundleM26258a = navHostFragment.getSavedStateRegistry().m26258a("android-support-nav:fragment:navControllerState");
                if (bundleM26258a != null) {
                    bundleM26258a.setClassLoader(context.getClassLoader());
                    c5016m.f17106d = bundleM26258a.containsKey("android-support-nav:controller:navigatorState") ? C19676b.m26254b("android-support-nav:controller:navigatorState", bundleM26258a) : null;
                    c5016m.f17107e = bundleM26258a.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) C19676b.m26255c("android-support-nav:controller:backStack", bundleM26258a).toArray(new Bundle[0]) : null;
                    LinkedHashMap linkedHashMap = c5016m.f17115m;
                    linkedHashMap.clear();
                    if (bundleM26258a.containsKey("android-support-nav:controller:backStackDestIds") && bundleM26258a.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundleM26258a.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            C0236h.m493n("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundleM26258a.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            C0236h.m493n("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            int i12 = i11 + 1;
                            boolean z11 = z10;
                            c5016m.f17114l.put(Integer.valueOf(intArray[i10]), !C19981l.m26521c(stringArrayList.get(i11), "") ? stringArrayList.get(i11) : null);
                            i10++;
                            i11 = i12;
                            z10 = z11;
                        }
                    }
                    boolean z12 = z10;
                    bundle = null;
                    if (bundleM26258a.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundleM26258a.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            C0236h.m493n("android-support-nav:controller:backStackStates");
                            throw null;
                        }
                        for (String str : stringArrayList2) {
                            String key = "android-support-nav:controller:backStackStates:" + str;
                            C19981l.m26525g(key, "key");
                            if (bundleM26258a.containsKey(key)) {
                                ArrayList arrayListM26255c = C19676b.m26255c("android-support-nav:controller:backStackStates:" + str, bundleM26258a);
                                C10073l c10073l = new C10073l(arrayListM26255c.size());
                                Iterator it = arrayListM26255c.iterator();
                                while (it.hasNext()) {
                                    c10073l.addLast(new C4387t((Bundle) it.next()));
                                }
                                linkedHashMap.put(str, c10073l);
                            }
                        }
                    }
                    boolean z13 = bundleM26258a.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z13 || bundleM26258a.getBoolean("android-support-nav:controller:deepLinkHandled", z12) != z12) ? Boolean.valueOf(z13) : null;
                    c4353j.f14926e = boolValueOf != null ? boolValueOf.booleanValue() : false;
                } else {
                    bundle = null;
                }
                navHostFragment.getSavedStateRegistry().m26260c("android-support-nav:fragment:navControllerState", new C19677c.b() { // from class: androidx.navigation.fragment.h
                    @Override // p728k5.C19677c.b
                    /* JADX INFO: renamed from: a */
                    public final Bundle mo12148a() {
                        Bundle bundleM29230a;
                        C4353J c4353j2 = c4353j;
                        C5016m c5016m2 = c4353j2.f14923b;
                        c5016m2.getClass();
                        ArrayList arrayList = new ArrayList();
                        Bundle bundleM29230a2 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        for (Map.Entry entry : C10056H.m14331z(c5016m2.f17121s.f14885a).entrySet()) {
                            String str2 = (String) entry.getKey();
                            Bundle bundleMo6694h = ((AbstractC4361S) entry.getValue()).mo6694h();
                            if (bundleMo6694h != null) {
                                arrayList.add(str2);
                                C19680f.m26265b(bundleM29230a2, str2, bundleMo6694h);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            bundleM29230a = null;
                        } else {
                            bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            C19680f.m26266c("android-support-nav:controller:navigatorState:names", arrayList, bundleM29230a2);
                            C19680f.m26265b(bundleM29230a, "android-support-nav:controller:navigatorState", bundleM29230a2);
                        }
                        C10073l<C4386s> c10073l2 = c5016m2.f17108f;
                        if (!c10073l2.isEmpty()) {
                            if (bundleM29230a == null) {
                                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            for (C4386s entry2 : c10073l2) {
                                C19981l.m26525g(entry2, "entry");
                                C5007d c5007d = new C5007d(entry2, entry2.f14909b.f14820b.f17135e);
                                Bundle bundleM29230a3 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                String value = c5007d.f17076a;
                                C19981l.m26525g(value, "value");
                                bundleM29230a3.putString("nav-entry-state:id", value);
                                bundleM29230a3.putInt("nav-entry-state:destination-id", c5007d.f17077b);
                                Bundle bundleM29230a4 = c5007d.f17078c;
                                if (bundleM29230a4 == null) {
                                    bundleM29230a4 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                }
                                C19680f.m26265b(bundleM29230a3, "nav-entry-state:args", bundleM29230a4);
                                C19680f.m26265b(bundleM29230a3, "nav-entry-state:saved-state", c5007d.f17079d);
                                arrayList2.add(bundleM29230a3);
                            }
                            bundleM29230a.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                        }
                        LinkedHashMap linkedHashMap2 = c5016m2.f17114l;
                        if (!linkedHashMap2.isEmpty()) {
                            if (bundleM29230a == null) {
                                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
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
                            bundleM29230a.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                            C19680f.m26266c("android-support-nav:controller:backStackIds", arrayList3, bundleM29230a);
                        }
                        LinkedHashMap linkedHashMap3 = c5016m2.f17115m;
                        if (!linkedHashMap3.isEmpty()) {
                            if (bundleM29230a == null) {
                                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                                String str4 = (String) entry4.getKey();
                                C10073l c10073l3 = (C10073l) entry4.getValue();
                                arrayList4.add(str4);
                                ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                                Iterator<E> it2 = c10073l3.iterator();
                                while (it2.hasNext()) {
                                    C5007d c5007d2 = ((C4387t) it2.next()).f14916a;
                                    c5007d2.getClass();
                                    Bundle bundleM29230a5 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                    String value2 = c5007d2.f17076a;
                                    C19981l.m26525g(value2, "value");
                                    bundleM29230a5.putString("nav-entry-state:id", value2);
                                    bundleM29230a5.putInt("nav-entry-state:destination-id", c5007d2.f17077b);
                                    Bundle bundleM29230a6 = c5007d2.f17078c;
                                    if (bundleM29230a6 == null) {
                                        bundleM29230a6 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                                    }
                                    C19680f.m26265b(bundleM29230a5, "nav-entry-state:args", bundleM29230a6);
                                    C19680f.m26265b(bundleM29230a5, "nav-entry-state:saved-state", c5007d2.f17079d);
                                    arrayList5.add(bundleM29230a5);
                                }
                                String key2 = "android-support-nav:controller:backStackStates:" + str4;
                                C19981l.m26525g(key2, "key");
                                bundleM29230a.putParcelableArrayList(key2, arrayList5);
                            }
                            C19680f.m26266c("android-support-nav:controller:backStackStates", arrayList4, bundleM29230a);
                        }
                        if (c4353j2.f14926e) {
                            if (bundleM29230a == null) {
                                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            }
                            bundleM29230a.putBoolean("android-support-nav:controller:deepLinkHandled", c4353j2.f14926e);
                        }
                        if (bundleM29230a != null) {
                            return bundleM29230a;
                        }
                        Bundle EMPTY = Bundle.EMPTY;
                        C19981l.m26524f(EMPTY, "EMPTY");
                        return EMPTY;
                    }
                });
                Bundle bundleM26258a2 = navHostFragment.getSavedStateRegistry().m26258a("android-support-nav:fragment:graphId");
                if (bundleM26258a2 != null) {
                    navHostFragment.f32909c = bundleM26258a2.getInt("android-support-nav:fragment:graphId");
                }
                navHostFragment.getSavedStateRegistry().m26260c("android-support-nav:fragment:graphId", new C19677c.b() { // from class: androidx.navigation.fragment.i
                    @Override // p728k5.C19677c.b
                    /* JADX INFO: renamed from: a */
                    public final Bundle mo12148a() {
                        int i13 = navHostFragment.f32909c;
                        if (i13 != 0) {
                            return C22902c.m29230a(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i13)));
                        }
                        Bundle bundle2 = Bundle.EMPTY;
                        C19981l.m26522d(bundle2);
                        return bundle2;
                    }
                });
                int i13 = navHostFragment.f32909c;
                if (i13 != 0) {
                    c5016m.m7318r(c4353j.m6718c().m6677b(i13), bundle);
                } else {
                    Bundle bundle2 = bundle;
                    Bundle arguments = navHostFragment.getArguments();
                    int i14 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
                    Bundle bundle3 = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : bundle2;
                    if (i14 != 0) {
                        c5016m.m7318r(c4353j.m6718c().m6677b(i14), bundle3);
                    }
                }
                return c4353j;
            case 5:
                LibraryAttributes libraryAttributes = ((MediaEntity) obj).getLibraryAttributes();
                return new C25506A0(libraryAttributes != null ? libraryAttributes.getPinAction() : 0);
            case 6:
                int i15 = MultiRoomFragment.f49942f;
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj;
                multiRoomFragment.getFloatingElementsViewModel().setTopGradientVisible(true);
                multiRoomFragment.getFloatingElementsViewModel().setSystemBarAppearance(EnumC15621h.AUTO);
                return Unit.f64582a;
            case 7:
                return AmsApiImpl.iCloudCoordinator_delegate$lambda$5$lambda$4((AmsApiImpl) obj);
            case 8:
                return Integer.valueOf(HTTPResponse.statusCode_delegate$lambda$5((HTTPResponse) obj));
            case 9:
                ((InterfaceC23960N4) obj).mo30310b();
                return Unit.f64582a;
            default:
                return ReplayRoomFragment.onOptionsItemSelected$lambda$9((ReplayRoomFragment) obj);
        }
    }
}
