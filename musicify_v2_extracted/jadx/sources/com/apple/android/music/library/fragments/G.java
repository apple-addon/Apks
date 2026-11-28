package com.apple.android.music.library.fragments;

import H.C1151a;
import K3.RunnableC1611n;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.f1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class G extends C3464a implements p077d9.h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f43754k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<Pair<Integer, Boolean>> f43755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Thread f43756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f43757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p120f9.a f43758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile BagConfig f43759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f43760f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f43761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.p f43762h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3466g f43763j;

    @Override // p077d9.h
    public final void L0(RecyclerView.D d10) {
        this.f43762h.t(d10);
    }

    public final Pair<List<Pair<LibrarySections, Boolean>>, List<Pair<Integer, Boolean>>> f1(boolean z10) {
        List<Pair<Integer, Boolean>> listL = p202ja.Y.l();
        if (this.f43759e == null) {
            this.f43759e = C1151a.b();
        }
        if (this.f43759e != null) {
            this.f43760f = this.f43759e.getIsVideoSupported();
        }
        Set<LibrarySections> defaultEnabledSections = LibrarySections.getDefaultEnabledSections(z10);
        if (listL != null) {
            ArrayList arrayList = new ArrayList(LibrarySections.values().length);
            for (Pair<Integer, Boolean> pair : listL) {
                LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(((Integer) pair.first).intValue());
                if (itemAtPosition != null && itemAtPosition != LibrarySections.DOWNLOADED && (this.f43760f || (itemAtPosition != LibrarySections.MUSICVIDEOS && itemAtPosition != LibrarySections.SHOWS))) {
                    arrayList.add(new Pair(itemAtPosition, (Boolean) pair.second));
                }
            }
            return new Pair<>(arrayList, listL);
        }
        ArrayList arrayList2 = new ArrayList(LibrarySections.values().length);
        LibrarySections[] librarySectionsArrValues = LibrarySections.values();
        int length = librarySectionsArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                return new Pair<>(arrayList2, null);
            }
            LibrarySections librarySections = librarySectionsArrValues[i10];
            if ((this.f43760f || (librarySections != LibrarySections.MUSICVIDEOS && librarySections != LibrarySections.SHOWS)) && (!z10 || librarySections != LibrarySections.DOWNLOADED)) {
                arrayList2.add(new Pair(librarySections, (!defaultEnabledSections.contains(librarySections) || librarySections == LibrarySections.MADEFORYOU) ? Boolean.FALSE : null));
            }
            i10++;
        }
    }

    public final void g1() {
        ArrayList arrayListN = this.f43758d.n();
        this.f43755a = arrayListN;
        p202ja.Y.y(arrayListN);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f43758d.o()).iterator();
        while (it.hasNext()) {
            arrayList.add(LibrarySections.getItemAtPosition(((Integer) it.next()).intValue()));
        }
        p202ja.Y.r(arrayList, LibraryState.NORMAL);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        ViewGroup viewGroup3 = (ViewGroup) layoutInflater.inflate(R.layout.library_edit_sections_fragment, viewGroup, false);
        this.rootView = viewGroup3;
        this.f43761g = (RecyclerView) viewGroup3.findViewById(R.id.edit_sections_list);
        setHasOptionsMenu(true);
        setRetainInstance(true);
        return this.rootView;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        Thread thread = this.f43756b;
        if (thread != null) {
            thread.interrupt();
            this.f43756b = null;
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        menu.clear();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(final View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            final boolean zJ = f1.j(getContext());
            Thread thread = new Thread(new Runnable() { // from class: com.apple.android.music.library.fragments.E
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z10 = zJ;
                    View view2 = view;
                    G g10 = this.f43750a;
                    try {
                        if (g10.isAdded()) {
                            view2.post(new RunnableC1611n(g10, 2, g10.f1(z10)));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, "LibraryEditSections-load");
            this.f43756b = thread;
            thread.start();
        }
    }

    @Override // p077d9.h
    public final void v0() {
    }
}
