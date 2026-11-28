package p138G8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.radio2.RunnableC14258s;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kg.C19945f;
import kotlin.jvm.internal.C19981l;
import mg.InterfaceC20656a;
import p025B3.C0230b;
import p038Bg.C0402g;
import p047C3.C0549w;
import p060Cg.RunnableC0641d;
import p082Dg.C0857a;
import p082Dg.C0859c;
import p082Dg.C0860d;
import p082Dg.C0863g;
import p082Dg.C0864h;
import p082Dg.C0865i;
import p082Dg.C0867k;
import p082Dg.EnumC0861e;
import p083Dh.InterfaceC0873e;
import p104Eg.C1096a;
import p104Eg.C1097b;
import p118F9.C1364j;
import p174I3.C2243s0;
import p195J3.C2495e;
import p195J3.C2523s;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2615P0;
import p196J4.C2745m4;
import p196J4.C2767q2;
import p196J4.RunnableC2616P1;
import p268Mf.C3725e;
import p282N8.CallableC3937i;
import p331Pg.InterfaceC4661a;
import p352Qg.InterfaceC4796g;
import p371Re.C5173M;
import p434Uf.C6809l0;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p513Yg.InterfaceC7994a;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p649g1.C18623c;
import p829q8.AbstractC21959F4;
import p856rg.C22987a;
import p935wg.C24697a;
import p935wg.C24705i;
import p935wg.ExecutorC24698b;
import p957xg.C25125f;
import p957xg.C25134o;
import p987z3.InterfaceC25705F;
import pg.C21658t;
import pg.C21660v;
import pg.InterfaceC21642d;
import sg.C23199c;
import sg.C23200d;
import sg.C23204h;
import sg.InterfaceC23197a;
import vg.C23763A;
import vg.C23766D;
import vg.C23767E;
import vg.C23773K;
import vg.C23780S;
import vg.C23782a;
import vg.C23786e;
import vg.C23788g;
import vg.C23789h;
import vg.C23793l;
import vg.C23795n;
import vg.C23802u;
import vg.C23807z;
import vg.EnumC23768F;

/* JADX INFO: renamed from: G8.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1598s implements InterfaceC0873e, C0549w.a, BinderC2721i4.f, SwipeRefreshLayout.InterfaceC9513f, InterfaceC21642d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5157a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5158b;

    public /* synthetic */ C1598s(Object obj, int i10) {
        this.f5157a = i10;
        this.f5158b = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
    /* JADX INFO: renamed from: a */
    public void mo2680a() {
        int i10 = LibraryRecyclerContentFragment.f45328d0;
        LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) this.f5158b;
        boolean zCanLoadContent = libraryRecyclerContentFragment.canLoadContent();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
        Objects.toString(mediaLibraryState);
        boolean z10 = mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR;
        if (zCanLoadContent && z10) {
            libraryRecyclerContentFragment.m16628A1();
            return;
        }
        AbstractC21959F4 abstractC21959F4 = libraryRecyclerContentFragment.f45349x;
        if (abstractC21959F4 != null) {
            abstractC21959F4.f71623a0.setRefreshing(false);
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l it = (AbstractC10525l) obj;
        C19981l.m26525g(it, "it");
        C1603x c1603x = (C1603x) this.f5158b;
        if (!c1603x.getWritableDatabase().isOpen()) {
            c1603x.m2688k("removeDownloadablePlaylist ERROR DB is not open");
            return;
        }
        it.getItemCount();
        it.toString();
        if (!(it instanceof C10517d)) {
            c1603x.m2688k("removeDownloadablePlaylist ERROR invalid collection results type " + it);
            return;
        }
        C10517d c10517d = (C10517d) it;
        CollectionItemView collectionItemView = c10517d.f38413f;
        if (!(collectionItemView instanceof PlaylistCollectionItem)) {
            c1603x.m2688k("removeDownloadablePlaylist ERROR invalid collection EntityType " + collectionItemView);
            return;
        }
        AbstractC10525l abstractC10525l = c10517d.f38414g;
        int itemCount = abstractC10525l.getItemCount();
        PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
        playlistCollectionItem.getPersistentId();
        playlistCollectionItem.getTitle();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                c1603x.m2697w((BasePlaybackItem) itemAtIndex);
            }
        }
        c10517d.release();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0383  */
    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        String str;
        int i10;
        FirebaseCrashlytics firebaseCrashlytics;
        String str2;
        String str3;
        C7190F c7190f;
        AbstractC7201k abstractC7201kMo9677q;
        boolean z10;
        NetworkInfo activeNetworkInfo;
        Resources resources;
        C0860d c0860dM1524a;
        int i11 = CrashlyticsRegistrar.f57024d;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.f5158b;
        crashlyticsRegistrar.getClass();
        C24705i.f84181d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C19945f c19945f = (C19945f) c21660v.mo28302a(C19945f.class);
        InterfaceC4796g interfaceC4796g = (InterfaceC4796g) c21660v.mo28302a(InterfaceC4796g.class);
        InterfaceC4661a interfaceC4661aM28318h = c21660v.m28318h(InterfaceC23197a.class);
        InterfaceC4661a interfaceC4661aM28318h2 = c21660v.m28318h(InterfaceC20656a.class);
        InterfaceC4661a interfaceC4661aM28318h3 = c21660v.m28318h(InterfaceC7994a.class);
        ExecutorService executorService = (ExecutorService) c21660v.mo28306e(crashlyticsRegistrar.f57025a);
        ExecutorService executorService2 = (ExecutorService) c21660v.mo28306e(crashlyticsRegistrar.f57026b);
        ExecutorService executorService3 = (ExecutorService) c21660v.mo28306e(crashlyticsRegistrar.f57027c);
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        String packageName = context.getPackageName();
        C24705i c24705i = new C24705i(executorService, executorService2);
        C0402g c0402g = new C0402g(context);
        C23767E c23767e = new C23767E(c19945f);
        C23773K c23773k = new C23773K(context, packageName, interfaceC4796g, c23767e);
        C23199c c23199c = new C23199c(interfaceC4661aM28318h);
        C22987a c22987a = new C22987a(interfaceC4661aM28318h2);
        C23793l c23793l = new C23793l(c23767e, c0402g);
        C8515a c8515a = C8515a.f29489a;
        InterfaceC8517c.a aVar = InterfaceC8517c.a.CRASHLYTICS;
        C8515a c8515a2 = C8515a.f29489a;
        int i12 = 1;
        C8515a.a aVarM11024a = C8515a.m11024a(aVar);
        if (aVarM11024a.f29492b != null) {
            Objects.toString(aVar);
        } else {
            aVarM11024a.f29492b = c23793l;
            Objects.toString(aVar);
            aVarM11024a.f29491a.mo10874b(null);
        }
        C23807z c23807z = new C23807z(c19945f, c23773k, c23199c, c23767e, new C1595p(c22987a, 9), new C2615P0(c22987a, 5), c0402g, c23793l, new C23204h(interfaceC4661aM28318h3), c24705i);
        C24705i c24705i2 = c23807z.f79643p;
        c19945f.m26416a();
        String str4 = c19945f.f64512c.f64524b;
        int iM30151e = C23789h.m30151e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM30151e == 0) {
            iM30151e = C23789h.m30151e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = iM30151e != 0 ? context.getResources().getString(iM30151e) : null;
        ArrayList arrayList = new ArrayList();
        int iM30151e2 = C23789h.m30151e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM30151e3 = C23789h.m30151e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM30151e4 = C23789h.m30151e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM30151e2 == 0 || iM30151e3 == 0 || iM30151e4 == 0) {
            str = str4;
            String.format("Could not find resources: %d %d %d", Integer.valueOf(iM30151e2), Integer.valueOf(iM30151e3), Integer.valueOf(iM30151e4));
            i10 = 3;
            Log.isLoggable("FirebaseCrashlytics", 3);
        } else {
            String[] stringArray = context.getResources().getStringArray(iM30151e2);
            String[] stringArray2 = context.getResources().getStringArray(iM30151e3);
            String[] stringArray3 = context.getResources().getStringArray(iM30151e4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i13 = 0;
                while (i13 < stringArray3.length) {
                    int i14 = i13;
                    arrayList.add(new C23786e(stringArray[i13], stringArray2[i14], stringArray3[i14]));
                    i13 = i14 + 1;
                    str4 = str4;
                }
                str = str4;
            } else {
                str = str4;
                String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                Log.isLoggable("FirebaseCrashlytics", 3);
            }
            i10 = 3;
        }
        Log.isLoggable("FirebaseCrashlytics", i10);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str5 = ((C23786e) it.next()).f79570a;
            Log.isLoggable("FirebaseCrashlytics", i10);
            i10 = 3;
        }
        C23200d c23200d = new C23200d(context);
        try {
            String packageName2 = context.getPackageName();
            String strM30134d = c23773k.m30134d();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
            String string2 = Long.toString(packageInfo.getLongVersionCode());
            String str6 = packageInfo.versionName;
            if (str6 == null) {
                str6 = "0.0";
            }
            String str7 = str6;
            C23782a c23782a = new C23782a(str, string, arrayList, strM30134d, packageName2, string2, str7, c23200d);
            String str8 = str;
            Log.isLoggable("FirebaseCrashlytics", 2);
            C3725e c3725e = new C3725e(i12);
            String strM30134d2 = c23773k.m30134d();
            C18623c c18623c = new C18623c(10);
            C0865i c0865i = new C0865i(c18623c);
            C0857a c0857a = new C0857a(c0402g);
            Locale locale = Locale.US;
            C0859c c0859c = new C0859c(C1364j.m2297c("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str8, "/settings"), c3725e);
            String str9 = Build.MANUFACTURER;
            String str10 = C23773K.f79536h;
            String strM3980a = C2495e.m3980a(str9.replaceAll(str10, ""), "/", Build.MODEL.replaceAll(str10, ""));
            String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str10, "");
            String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str10, "");
            int iM30151e5 = C23789h.m30151e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iM30151e5 == 0) {
                iM30151e5 = C23789h.m30151e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {iM30151e5 != 0 ? context.getResources().getString(iM30151e5) : null, str8, str7, string2};
            ArrayList arrayList2 = new ArrayList();
            int i15 = 0;
            while (true) {
                str3 = str8;
                if (i15 >= 4) {
                    break;
                }
                String str11 = strArr[i15];
                Context context2 = context;
                if (str11 != null) {
                    arrayList2.add(str11.replace("-", "").toLowerCase(Locale.US));
                }
                i15++;
                str8 = str3;
                context = context2;
            }
            Context context3 = context;
            Collections.sort(arrayList2);
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                sb2.append((String) it2.next());
            }
            String string3 = sb2.toString();
            C0867k c0867k = new C0867k(str3, strM3980a, strReplaceAll, strReplaceAll2, c23773k, string3.length() > 0 ? C23789h.m30155i(string3) : null, str7, string2, (strM30134d2 != null ? EnumC23768F.APP_STORE : EnumC23768F.DEVELOPER).getId());
            str2 = "FirebaseCrashlytics";
            C0864h c0864h = new C0864h(context3, c0867k, c18623c, c0865i, c0857a, c0859c, c23767e);
            EnumC0861e enumC0861e = EnumC0861e.USE_CACHE;
            boolean zEquals = c0864h.f2882a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(c0864h.f2883b.f2897f);
            AtomicReference<C7202l<C0860d>> atomicReference = c0864h.f2890i;
            AtomicReference<C0860d> atomicReference2 = c0864h.f2889h;
            if (!zEquals || (c0860dM1524a = c0864h.m1524a(enumC0861e)) == null) {
                C0860d c0860dM1524a2 = c0864h.m1524a(EnumC0861e.IGNORE_CACHE_EXPIRATION);
                if (c0860dM1524a2 != null) {
                    atomicReference2.set(c0860dM1524a2);
                    atomicReference.get().m9688d(c0860dM1524a2);
                }
                C23767E c23767e2 = c0864h.f2888g;
                C7190F c7190f2 = c23767e2.f79525g.f24506a;
                synchronized (c23767e2.f79521c) {
                    c7190f = c23767e2.f79522d.f24506a;
                }
                abstractC7201kMo9677q = C24697a.m30702a(c7190f2, c7190f).mo9677q(c24705i.f84182a, new C0863g(c0864h, c24705i));
            } else {
                atomicReference2.set(c0860dM1524a);
                atomicReference.get().m9688d(c0860dM1524a);
                abstractC7201kMo9677q = C7204n.m9693e(null);
            }
            abstractC7201kMo9677q.mo9665e(executorService3, new C0230b());
            C0402g c0402g2 = c23807z.f79637j;
            Context context4 = c23807z.f79628a;
            if (context4 == null || (resources = context4.getResources()) == null) {
                z10 = true;
            } else {
                int iM30151e6 = C23789h.m30151e(context4, "com.crashlytics.RequireBuildId", "bool");
                if (iM30151e6 > 0) {
                    z10 = resources.getBoolean(iM30151e6);
                } else {
                    int iM30151e7 = C23789h.m30151e(context4, "com.crashlytics.RequireBuildId", "string");
                    if (iM30151e7 > 0) {
                        z10 = Boolean.parseBoolean(context4.getString(iM30151e7));
                    } else {
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                Log.isLoggable(str2, 2);
            } else if (TextUtils.isEmpty(c23782a.f79557b)) {
                throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
            }
            String str12 = new C23788g().f79578a;
            try {
                c23807z.f79633f = new C23763A("crash_marker", c0402g2);
                c23807z.f79632e = new C23763A("initialization_marker", c0402g2);
                C25134o c25134o = new C25134o(str12, c0402g2, c24705i2);
                C25125f c25125f = new C25125f(c0402g2);
                C1096a c1096a = new C1096a(new C1097b(0));
                C23204h c23204h = c23807z.f79642o;
                c23204h.getClass();
                new C5173M(8);
                ((C21658t) c23204h.f77433a).m28316a(new C2523s());
                c23807z.f79635h = new C23802u(c23807z.f79628a, c23807z.f79636i, c23807z.f79629b, c23807z.f79637j, c23807z.f79633f, c23782a, c25134o, c25125f, C23780S.m30141c(c23807z.f79628a, c23807z.f79636i, c23807z.f79637j, c23782a, c25125f, c25134o, c1096a, c0864h, c23807z.f79630c, c23807z.f79640m, c23807z.f79643p), c23807z.f79641n, c23807z.f79639l, c23807z.f79640m, c23807z.f79643p);
                C23763A c23763a = c23807z.f79632e;
                String str13 = c23763a.f79505a;
                C0402g c0402g3 = c23763a.f79506b;
                c0402g3.getClass();
                boolean zExists = new File(c0402g3.f1424c, str13).exists();
                try {
                    c23807z.f79634g = Boolean.TRUE.equals((Boolean) c24705i2.f84182a.f84175a.submit(new CallableC3937i(c23807z, 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    c23807z.f79634g = false;
                }
                C23802u c23802u = c23807z.f79635h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                c23802u.f79604e.f84182a.m30703a(new RunnableC2616P1(c23802u, 5, str12));
                C23766D c23766d = new C23766D(new C23795n(c23802u), c0864h, defaultUncaughtExceptionHandler, c23802u.f79609j);
                c23802u.f79613n = c23766d;
                Thread.setDefaultUncaughtExceptionHandler(c23766d);
                ExecutorC24698b executorC24698b = c24705i2.f84182a;
                if (!zExists || (context4.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context4.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    Log.isLoggable(str2, 3);
                    executorC24698b.m30703a(new RunnableC14258s(c23807z, 1, c0864h));
                } else {
                    Log.isLoggable(str2, 3);
                    Future<?> futureSubmit = executorC24698b.f84175a.submit(new RunnableC0641d(c23807z, 5, c0864h));
                    Log.isLoggable(str2, 3);
                    try {
                        futureSubmit.get(3L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    } catch (ExecutionException | TimeoutException unused3) {
                    }
                }
            } catch (Exception unused4) {
                c23807z.f79635h = null;
            }
            firebaseCrashlytics = new FirebaseCrashlytics(c23807z);
        } catch (PackageManager.NameNotFoundException unused5) {
            firebaseCrashlytics = null;
            str2 = "FirebaseCrashlytics";
        }
        if (System.currentTimeMillis() - jCurrentTimeMillis > 16) {
            Log.isLoggable(str2, 3);
        }
        return firebaseCrashlytics;
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return c2572g2.m4227r(eVar, (C6809l0) this.f5158b);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f5157a) {
            case 1:
                C2243s0 c2243s0 = (C2243s0) this.f5158b;
                cVar.onPlayerStateChanged(c2243s0.f7223l, c2243s0.f7216e);
                break;
            default:
                cVar.onIsLoadingChanged(((C2745m4) this.f5158b).f8923y);
                break;
        }
    }
}
