package com.apple.android.music.library.fragments;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15557f1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p150H.C1787a;
import p216K3.RunnableC3189n;
import p600d9.InterfaceC18073h;
import p638f9.C18422a;
import p712ja.C19412Y;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C12622G extends C11883a implements InterfaceC18073h {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f44980k = 0;

    /* JADX INFO: renamed from: a */
    public List<Pair<Integer, Boolean>> f44981a;

    /* JADX INFO: renamed from: b */
    public Thread f44982b;

    /* JADX INFO: renamed from: c */
    public ArrayList f44983c;

    /* JADX INFO: renamed from: d */
    public C18422a f44984d;

    /* JADX INFO: renamed from: e */
    public volatile BagConfig f44985e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f44986f = true;

    /* JADX INFO: renamed from: g */
    public RecyclerView f44987g;

    /* JADX INFO: renamed from: h */
    public C9447p f44988h;

    /* JADX INFO: renamed from: j */
    public C11909g f44989j;

    @Override // p600d9.InterfaceC18073h
    /* JADX INFO: renamed from: L0 */
    public final void mo16461L0(RecyclerView.AbstractC9399D abstractC9399D) {
        this.f44988h.m13762t(abstractC9399D);
    }

    /* JADX INFO: renamed from: f1 */
    public final Pair<List<Pair<LibrarySections, Boolean>>, List<Pair<Integer, Boolean>>> m16462f1(boolean z10) {
        List<Pair<Integer, Boolean>> listM25743l = C19412Y.m25743l();
        if (this.f44985e == null) {
            this.f44985e = C1787a.m3016b();
        }
        if (this.f44985e != null) {
            this.f44986f = this.f44985e.getIsVideoSupported();
        }
        Set<LibrarySections> defaultEnabledSections = LibrarySections.getDefaultEnabledSections(z10);
        if (listM25743l != null) {
            ArrayList arrayList = new ArrayList(LibrarySections.values().length);
            for (Pair<Integer, Boolean> pair : listM25743l) {
                LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(((Integer) pair.first).intValue());
                if (itemAtPosition != null && itemAtPosition != LibrarySections.DOWNLOADED && (this.f44986f || (itemAtPosition != LibrarySections.MUSICVIDEOS && itemAtPosition != LibrarySections.SHOWS))) {
                    arrayList.add(new Pair(itemAtPosition, (Boolean) pair.second));
                }
            }
            return new Pair<>(arrayList, listM25743l);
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
            if ((this.f44986f || (librarySections != LibrarySections.MUSICVIDEOS && librarySections != LibrarySections.SHOWS)) && (!z10 || librarySections != LibrarySections.DOWNLOADED)) {
                arrayList2.add(new Pair(librarySections, (!defaultEnabledSections.contains(librarySections) || librarySections == LibrarySections.MADEFORYOU) ? Boolean.FALSE : null));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m16463g1() {
        ArrayList arrayListM24575n = this.f44984d.m24575n();
        this.f44981a = arrayListM24575n;
        C19412Y.m25755y(arrayListM24575n);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f44984d.m24576o()).iterator();
        while (it.hasNext()) {
            arrayList.add(LibrarySections.getItemAtPosition(((Integer) it.next()).intValue()));
        }
        C19412Y.m25748r(arrayList, LibraryState.NORMAL);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        ViewGroup viewGroup3 = (ViewGroup) layoutInflater.inflate(R.layout.library_edit_sections_fragment, viewGroup, false);
        this.rootView = viewGroup3;
        this.f44987g = (RecyclerView) viewGroup3.findViewById(R.id.edit_sections_list);
        setHasOptionsMenu(true);
        setRetainInstance(true);
        return this.rootView;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        Thread thread = this.f44982b;
        if (thread != null) {
            thread.interrupt();
            this.f44982b = null;
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        menu.clear();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(final View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            final boolean zM19406j = C15557f1.m19406j(getContext());
            Thread thread = new Thread(new Runnable() { // from class: com.apple.android.music.library.fragments.E
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z10 = zM19406j;
                    View view2 = view;
                    C12622G c12622g = this.f44976a;
                    try {
                        if (c12622g.isAdded()) {
                            view2.post(new RunnableC3189n(c12622g, 2, c12622g.m16462f1(z10)));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, "LibraryEditSections-load");
            this.f44982b = thread;
            thread.start();
        }
    }

    @Override // p600d9.InterfaceC18073h
    /* JADX INFO: renamed from: v0 */
    public final void mo16464v0() {
    }
}
