package G8;

import C3.C1004w;
import I3.s0;
import J3.C1334e;
import J3.C1361s;
import J4.C1452q2;
import J4.G2;
import J4.P0;
import J4.P1;
import J4.i4;
import J4.m4;
import Re.M;
import Uf.l0;
import Ve.F;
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
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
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
import p338q8.F4;
import p443vg.C6346a;
import p443vg.C6350e;
import p443vg.C6352g;
import p443vg.C6353h;
import p443vg.C6357l;
import p443vg.C6359n;
import p443vg.D;
import p443vg.E;
import p443vg.K;
import p443vg.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements Dh.e, C1004w.a, i4.f, SwipeRefreshLayout.f, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5120b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f5119a = i10;
        this.f5120b = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public void a() {
        int i10 = LibraryRecyclerContentFragment.f44101d0;
        LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) this.f5120b;
        boolean zCanLoadContent = libraryRecyclerContentFragment.canLoadContent();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
        Objects.toString(mediaLibraryState);
        boolean z10 = mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR;
        if (zCanLoadContent && z10) {
            libraryRecyclerContentFragment.A1();
            return;
        }
        F4 f10 = libraryRecyclerContentFragment.f44121x;
        if (f10 != null) {
            f10.f69915a0.setRefreshing(false);
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
        kotlin.jvm.internal.l.g(it, "it");
        x xVar = (x) this.f5120b;
        if (!xVar.getWritableDatabase().isOpen()) {
            xVar.k("removeDownloadablePlaylist ERROR DB is not open");
            return;
        }
        it.getItemCount();
        it.toString();
        if (!(it instanceof com.apple.android.medialibrary.results.d)) {
            xVar.k("removeDownloadablePlaylist ERROR invalid collection results type " + it);
            return;
        }
        com.apple.android.medialibrary.results.d dVar = (com.apple.android.medialibrary.results.d) it;
        CollectionItemView collectionItemView = dVar.f37818f;
        if (!(collectionItemView instanceof PlaylistCollectionItem)) {
            xVar.k("removeDownloadablePlaylist ERROR invalid collection EntityType " + collectionItemView);
            return;
        }
        com.apple.android.medialibrary.results.l lVar = dVar.f37819g;
        int itemCount = lVar.getItemCount();
        PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
        playlistCollectionItem.getPersistentId();
        playlistCollectionItem.getTitle();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                xVar.w((BasePlaybackItem) itemAtIndex);
            }
        }
        dVar.release();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0383  */
    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        String str;
        int i10;
        FirebaseCrashlytics firebaseCrashlytics;
        String str2;
        String str3;
        F f10;
        Ve.k kVarQ;
        boolean z10;
        NetworkInfo activeNetworkInfo;
        Resources resources;
        Dg.d dVarA;
        int i11 = CrashlyticsRegistrar.f55550d;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.f5120b;
        crashlyticsRegistrar.getClass();
        p462wg.i.f82337d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p229kg.f fVar = (p229kg.f) vVar.a(p229kg.f.class);
        Qg.g gVar = (Qg.g) vVar.a(Qg.g.class);
        Pg.a aVarH = vVar.h(p385sg.a.class);
        Pg.a aVarH2 = vVar.h(p267mg.a.class);
        Pg.a aVarH3 = vVar.h(Yg.a.class);
        ExecutorService executorService = (ExecutorService) vVar.e(crashlyticsRegistrar.f55551a);
        ExecutorService executorService2 = (ExecutorService) vVar.e(crashlyticsRegistrar.f55552b);
        ExecutorService executorService3 = (ExecutorService) vVar.e(crashlyticsRegistrar.f55553c);
        fVar.a();
        Context context = fVar.f62893a;
        String packageName = context.getPackageName();
        p462wg.i iVar = new p462wg.i(executorService, executorService2);
        Bg.g gVar2 = new Bg.g(context);
        E e10 = new E(fVar);
        K k10 = new K(context, packageName, gVar, e10);
        p385sg.c cVar = new p385sg.c(aVarH);
        p366rg.a aVar = new p366rg.a(aVarH2);
        C6357l c6357l = new C6357l(e10, gVar2);
        p019ah.a aVar2 = p019ah.a.f29075a;
        ah.c.a aVar3 = ah.c.a.CRASHLYTICS;
        p019ah.a aVar4 = p019ah.a.f29075a;
        int i12 = 1;
        p019ah.a.C0335a c0335aA = p019ah.a.a(aVar3);
        if (c0335aA.f29078b != null) {
            Objects.toString(aVar3);
        } else {
            c0335aA.f29078b = c6357l;
            Objects.toString(aVar3);
            c0335aA.f29077a.b(null);
        }
        p443vg.z zVar = new p443vg.z(fVar, k10, cVar, e10, new p(aVar, 9), new P0(aVar, 5), gVar2, c6357l, new p385sg.h(aVarH3), iVar);
        p462wg.i iVar2 = zVar.f77879p;
        fVar.a();
        String str4 = fVar.f62895c.f62907b;
        int iE = C6353h.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iE == 0) {
            iE = C6353h.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = iE != 0 ? context.getResources().getString(iE) : null;
        ArrayList arrayList = new ArrayList();
        int iE2 = C6353h.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iE3 = C6353h.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iE4 = C6353h.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iE2 == 0 || iE3 == 0 || iE4 == 0) {
            str = str4;
            String.format("Could not find resources: %d %d %d", Integer.valueOf(iE2), Integer.valueOf(iE3), Integer.valueOf(iE4));
            i10 = 3;
            Log.isLoggable("FirebaseCrashlytics", 3);
        } else {
            String[] stringArray = context.getResources().getStringArray(iE2);
            String[] stringArray2 = context.getResources().getStringArray(iE3);
            String[] stringArray3 = context.getResources().getStringArray(iE4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i13 = 0;
                while (i13 < stringArray3.length) {
                    int i14 = i13;
                    arrayList.add(new C6350e(stringArray[i13], stringArray2[i14], stringArray3[i14]));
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
            String str5 = ((C6350e) it.next()).f77808a;
            Log.isLoggable("FirebaseCrashlytics", i10);
            i10 = 3;
        }
        p385sg.d dVar = new p385sg.d(context);
        try {
            String packageName2 = context.getPackageName();
            String strD = k10.d();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
            String string2 = Long.toString(packageInfo.getLongVersionCode());
            String str6 = packageInfo.versionName;
            if (str6 == null) {
                str6 = "0.0";
            }
            String str7 = str6;
            C6346a c6346a = new C6346a(str, string, arrayList, strD, packageName2, string2, str7, dVar);
            String str8 = str;
            Log.isLoggable("FirebaseCrashlytics", 2);
            Mf.e eVar = new Mf.e(i12);
            String strD2 = k10.d();
            p133g1.c cVar2 = new p133g1.c(10);
            Dg.i iVar3 = new Dg.i(cVar2);
            Dg.a aVar5 = new Dg.a(gVar2);
            Locale locale = Locale.US;
            Dg.c cVar3 = new Dg.c(F9.j.c("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str8, "/settings"), eVar);
            String str9 = Build.MANUFACTURER;
            String str10 = K.f77774h;
            String strA = C1334e.a(str9.replaceAll(str10, ""), "/", Build.MODEL.replaceAll(str10, ""));
            String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str10, "");
            String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str10, "");
            int iE5 = C6353h.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iE5 == 0) {
                iE5 = C6353h.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {iE5 != 0 ? context.getResources().getString(iE5) : null, str8, str7, string2};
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
            Dg.k kVar = new Dg.k(str3, strA, strReplaceAll, strReplaceAll2, k10, string3.length() > 0 ? C6353h.i(string3) : null, str7, string2, (strD2 != null ? p443vg.F.APP_STORE : p443vg.F.DEVELOPER).getId());
            str2 = "FirebaseCrashlytics";
            Dg.h hVar = new Dg.h(context3, kVar, cVar2, iVar3, aVar5, cVar3, e10);
            Dg.e eVar2 = Dg.e.USE_CACHE;
            boolean zEquals = hVar.f2880a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(hVar.f2881b.f2895f);
            AtomicReference<Ve.l<Dg.d>> atomicReference = hVar.f2888i;
            AtomicReference<Dg.d> atomicReference2 = hVar.f2887h;
            if (!zEquals || (dVarA = hVar.a(eVar2)) == null) {
                Dg.d dVarA2 = hVar.a(Dg.e.IGNORE_CACHE_EXPIRATION);
                if (dVarA2 != null) {
                    atomicReference2.set(dVarA2);
                    atomicReference.get().d(dVarA2);
                }
                E e11 = hVar.f2886g;
                F f11 = e11.f77763g.f24187a;
                synchronized (e11.f77759c) {
                    f10 = e11.f77760d.f24187a;
                }
                kVarQ = p462wg.a.a(f11, f10).q(iVar.f82338a, new Dg.g(hVar, iVar));
            } else {
                atomicReference2.set(dVarA);
                atomicReference.get().d(dVarA);
                kVarQ = Ve.n.e(null);
            }
            kVarQ.e(executorService3, new B3.b());
            Bg.g gVar3 = zVar.f77874j;
            Context context4 = zVar.f77865a;
            if (context4 == null || (resources = context4.getResources()) == null) {
                z10 = true;
            } else {
                int iE6 = C6353h.e(context4, "com.crashlytics.RequireBuildId", "bool");
                if (iE6 > 0) {
                    z10 = resources.getBoolean(iE6);
                } else {
                    int iE7 = C6353h.e(context4, "com.crashlytics.RequireBuildId", "string");
                    if (iE7 > 0) {
                        z10 = Boolean.parseBoolean(context4.getString(iE7));
                    } else {
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                Log.isLoggable(str2, 2);
            } else if (TextUtils.isEmpty(c6346a.f77795b)) {
                throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
            }
            String str12 = new C6352g().f77816a;
            try {
                zVar.f77870f = new p443vg.A("crash_marker", gVar3);
                zVar.f77869e = new p443vg.A("initialization_marker", gVar3);
                p481xg.o oVar = new p481xg.o(str12, gVar3, iVar2);
                p481xg.f fVar2 = new p481xg.f(gVar3);
                Eg.a aVar6 = new Eg.a(new Eg.b(0));
                p385sg.h hVar2 = zVar.f77878o;
                hVar2.getClass();
                new M(8);
                ((p326pg.t) hVar2.f75699a).a(new C1361s());
                zVar.f77872h = new p443vg.u(zVar.f77865a, zVar.f77873i, zVar.f77866b, zVar.f77874j, zVar.f77870f, c6346a, oVar, fVar2, S.c(zVar.f77865a, zVar.f77873i, zVar.f77874j, c6346a, fVar2, oVar, aVar6, hVar, zVar.f77867c, zVar.f77876m, zVar.f77879p), zVar.f77877n, zVar.l, zVar.f77876m, zVar.f77879p);
                p443vg.A a10 = zVar.f77869e;
                String str13 = a10.f77743a;
                Bg.g gVar4 = a10.f77744b;
                gVar4.getClass();
                boolean zExists = new File(gVar4.f1436c, str13).exists();
                try {
                    zVar.f77871g = Boolean.TRUE.equals((Boolean) iVar2.f82338a.f82331a.submit(new N8.i(zVar, 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    zVar.f77871g = false;
                }
                p443vg.u uVar = zVar.f77872h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                uVar.f77842e.f82338a.a(new P1(uVar, 5, str12));
                D d10 = new D(new C6359n(uVar), hVar, defaultUncaughtExceptionHandler, uVar.f77847j);
                uVar.f77850n = d10;
                Thread.setDefaultUncaughtExceptionHandler(d10);
                p462wg.b bVar = iVar2.f82338a;
                if (!zExists || (context4.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context4.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    Log.isLoggable(str2, 3);
                    bVar.a(new com.apple.android.music.radio2.s(zVar, 1, hVar));
                } else {
                    Log.isLoggable(str2, 3);
                    Future<?> futureSubmit = bVar.f82331a.submit(new Cg.d(zVar, 5, hVar));
                    Log.isLoggable(str2, 3);
                    try {
                        futureSubmit.get(3L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    } catch (ExecutionException | TimeoutException unused3) {
                    }
                }
            } catch (Exception unused4) {
                zVar.f77872h = null;
            }
            firebaseCrashlytics = new FirebaseCrashlytics(zVar);
        } catch (PackageManager.NameNotFoundException unused5) {
            firebaseCrashlytics = null;
            str2 = "FirebaseCrashlytics";
        }
        if (System.currentTimeMillis() - jCurrentTimeMillis > 16) {
            Log.isLoggable(str2, 3);
        }
        return firebaseCrashlytics;
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return g10.r(eVar, (l0) this.f5120b);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f5119a) {
            case 1:
                s0 s0Var = (s0) this.f5120b;
                cVar.onPlayerStateChanged(s0Var.l, s0Var.f7144e);
                break;
            default:
                cVar.onIsLoadingChanged(((m4) this.f5120b).f8819y);
                break;
        }
    }
}
