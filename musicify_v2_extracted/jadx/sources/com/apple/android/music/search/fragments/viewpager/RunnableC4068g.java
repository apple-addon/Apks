package com.apple.android.music.search.fragments.viewpager;

import J4.C1483x;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.google.android.material.search.SearchView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC4068g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49008b;

    public /* synthetic */ RunnableC4068g(Object obj, int i10) {
        this.f49007a = i10;
        this.f49008b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49007a) {
            case 0:
                int i10 = Search2ResultsPagerFragment.f48920u0;
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) this.f49008b;
                Search2ResultsPageFragment search2ResultsPageFragmentJ1 = search2ResultsPagerFragment.J1();
                if (search2ResultsPageFragmentJ1 != null) {
                    int i11 = search2ResultsPagerFragment.f48924i0;
                    Objects.toString(search2ResultsPageFragmentJ1.f48908g0);
                    search2ResultsPageFragmentJ1.refreshViews();
                    if (!search2ResultsPageFragmentJ1.f48913l0) {
                        search2ResultsPageFragmentJ1.f48913l0 = true;
                        search2ResultsPageFragmentJ1.onPageContentReady(null);
                    }
                    search2ResultsPageFragmentJ1.f48913l0 = true;
                    String strE = search2ResultsPageFragmentJ1.f48908g0.e();
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.filter;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    map.put("id", strE);
                    map.put("locationType", "searchController");
                    map.put("locationPosition", Integer.valueOf(i11));
                    map.put("name", strE);
                    map.put("kind", "filter");
                    arrayList.add(map);
                    com.apple.android.music.metrics.b.t(search2ResultsPageFragmentJ1.requireContext(), clickTargetType, clickActionType, strE, null, arrayList, null);
                }
                break;
            case 1:
                try {
                    p182ia.a.f59746f = (C1483x) ((J4.D) this.f49008b).get();
                    p182ia.a.f59741a.getClass();
                    p182ia.a.d();
                } catch (InterruptedException e10) {
                    p182ia.a.f59742b = false;
                    e10.getMessage();
                    p182ia.a.f59741a.getClass();
                    p182ia.a.e();
                    return;
                } catch (ExecutionException e11) {
                    p182ia.a.f59742b = false;
                    e11.getMessage();
                    p182ia.a.f59741a.getClass();
                    p182ia.a.e();
                    return;
                }
                break;
            default:
                ((SearchView) this.f49008b).k();
                break;
        }
    }
}
