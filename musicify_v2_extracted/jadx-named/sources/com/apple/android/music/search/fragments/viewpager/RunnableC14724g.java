package com.apple.android.music.search.fragments.viewpager;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.google.android.material.search.SearchView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import p196J4.C2554D;
import p196J4.C2806x;
import p692ia.C19132a;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC14724g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50375b;

    public /* synthetic */ RunnableC14724g(Object obj, int i10) {
        this.f50374a = i10;
        this.f50375b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f50374a) {
            case 0:
                int i10 = Search2ResultsPagerFragment.f50285u0;
                Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) this.f50375b;
                Search2ResultsPageFragment search2ResultsPageFragmentM18904J1 = search2ResultsPagerFragment.m18904J1();
                if (search2ResultsPageFragmentM18904J1 != null) {
                    int i11 = search2ResultsPagerFragment.f50289i0;
                    Objects.toString(search2ResultsPageFragmentM18904J1.f50273g0);
                    search2ResultsPageFragmentM18904J1.refreshViews();
                    if (!search2ResultsPageFragmentM18904J1.f50278l0) {
                        search2ResultsPageFragmentM18904J1.f50278l0 = true;
                        search2ResultsPageFragmentM18904J1.onPageContentReady(null);
                    }
                    search2ResultsPageFragmentM18904J1.f50278l0 = true;
                    String strM32191e = search2ResultsPageFragmentM18904J1.f50273g0.m32191e();
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.filter;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    map.put("id", strM32191e);
                    map.put("locationType", "searchController");
                    map.put("locationPosition", Integer.valueOf(i11));
                    map.put("name", strM32191e);
                    map.put("kind", "filter");
                    arrayList.add(map);
                    EnumC13331b.m16921t(search2ResultsPageFragmentM18904J1.requireContext(), clickTargetType, clickActionType, strM32191e, null, arrayList, null);
                }
                break;
            case 1:
                try {
                    C19132a.f61314f = (C2806x) ((C2554D) this.f50375b).get();
                    C19132a.f61309a.getClass();
                    C19132a.m25375d();
                } catch (InterruptedException e10) {
                    C19132a.f61310b = false;
                    e10.getMessage();
                    C19132a.f61309a.getClass();
                    C19132a.m25376e();
                    return;
                } catch (ExecutionException e11) {
                    C19132a.f61310b = false;
                    e11.getMessage();
                    C19132a.f61309a.getClass();
                    C19132a.m25376e();
                    return;
                }
                break;
            default:
                ((SearchView) this.f50375b).m22459k();
                break;
        }
    }
}
