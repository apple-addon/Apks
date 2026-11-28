package p600d9;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC8998P;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.library.fragments.C12735Y;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import p201J9.InterfaceC2854a;

/* JADX INFO: renamed from: d9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18071f extends AbstractC8998P {

    /* JADX INFO: renamed from: i */
    public C12174w0 f58184i;

    /* JADX INFO: renamed from: j */
    public C11883a f58185j;

    /* JADX INFO: renamed from: k */
    public LibraryState f58186k;

    /* JADX INFO: renamed from: l */
    public InterfaceC2854a f58187l;

    /* JADX INFO: renamed from: m */
    public int f58188m;

    /* JADX INFO: renamed from: n */
    public SparseArray<ComponentCallbacksC9028o> f58189n;

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: a */
    public final void mo12235a(int i10, Object obj) {
        ArrayList<ComponentCallbacksC9028o.n> arrayList;
        this.f58189n.remove(i10);
        ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) obj;
        C9008a c9008a = this.f31430d;
        AbstractC8989G abstractC8989G = this.f31429c;
        if (c9008a == null) {
            abstractC8989G.getClass();
            this.f31430d = new C9008a(abstractC8989G);
        }
        while (true) {
            arrayList = this.f31431e;
            if (arrayList.size() > i10) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i10, componentCallbacksC9028o.isAdded() ? abstractC8989G.m12183d0(componentCallbacksC9028o) : null);
        this.f31432f.set(i10, null);
        this.f31430d.m12302m(componentCallbacksC9028o);
        if (componentCallbacksC9028o.equals(this.f31433g)) {
            this.f31433g = null;
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: c */
    public final int mo16520c() {
        C12174w0 c12174w0 = this.f58184i;
        if (c12174w0 == null || c12174w0.getItemCount() <= 0) {
            return 0;
        }
        return this.f58184i.getItemCount();
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: d */
    public final int mo24072d(Object obj) {
        String pageTitle;
        int adapterPosition;
        if (obj instanceof LibraryDetailsPageFragment) {
            LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
            pageTitle = libraryDetailsPageFragment.f45036e0.getPageTitle();
            adapterPosition = libraryDetailsPageFragment.f45036e0.getAdapterPosition();
        } else if (obj instanceof C12735Y) {
            C12735Y c12735y = (C12735Y) obj;
            pageTitle = c12735y.f45202x;
            adapterPosition = c12735y.f45203y;
        } else {
            if (obj instanceof LibraryRecentlyAddedFragment) {
                return -1;
            }
            pageTitle = "";
            adapterPosition = -1;
        }
        int itemCount = this.f58184i.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = this.f58184i.getItemAtIndex(i10);
            if ((itemAtIndex instanceof CommonHeaderCollectionItem) && itemAtIndex.getTitle().equals(pageTitle) && i10 == adapterPosition) {
                return -1;
            }
        }
        return -2;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: e */
    public final String mo16521e(int i10) {
        return this.f58184i.getItemAtIndex(i10).getTitle();
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: f */
    public final ComponentCallbacksC9028o mo12237f(ViewPager viewPager, int i10) {
        ComponentCallbacksC9028o libraryDetailsPageFragment;
        ComponentCallbacksC9028o componentCallbacksC9028o;
        ComponentCallbacksC9028o.n nVar;
        ArrayList<ComponentCallbacksC9028o> arrayList = this.f31432f;
        if (arrayList.size() <= i10 || (componentCallbacksC9028o = arrayList.get(i10)) == null) {
            if (this.f31430d == null) {
                AbstractC8989G abstractC8989G = this.f31429c;
                abstractC8989G.getClass();
                this.f31430d = new C9008a(abstractC8989G);
            }
            Bundle bundle = new Bundle();
            LibraryState libraryState = this.f58186k;
            if (libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                bundle.putBoolean("intent_key_library_add_music", true);
            }
            LibraryState libraryState2 = this.f58186k;
            if (libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                bundle.putBoolean("intent_key_library_downloaded_music", true);
            } else {
                bundle.putBoolean("intent_key_library_downloaded_music", false);
            }
            if (this.f58187l != null) {
                bundle.putBoolean("intent_key_library_add_music", true);
                bundle.putInt("intent_key_playlist_track_count", this.f58188m);
            }
            bundle.putInt("num", i10);
            if (i10 == 0) {
                libraryDetailsPageFragment = new LibraryRecentlyAddedFragment();
                libraryDetailsPageFragment.setArguments(bundle);
            } else {
                CollectionItemView itemAtIndex = this.f58184i.getItemAtIndex(i10);
                int position = itemAtIndex.getPosition();
                bundle.putString("intent_key_library_detail_title", itemAtIndex.getTitle());
                bundle.putInt("intent_key_library_detail_pagetype_position", position);
                if (position == LibrarySections.SHOWS.getPosition()) {
                    libraryDetailsPageFragment = new C12735Y();
                    libraryDetailsPageFragment.setArguments(bundle);
                } else {
                    libraryDetailsPageFragment = new LibraryDetailsPageFragment();
                    libraryDetailsPageFragment.setArguments(bundle);
                }
            }
            componentCallbacksC9028o = libraryDetailsPageFragment;
            ArrayList<ComponentCallbacksC9028o.n> arrayList2 = this.f31431e;
            if (arrayList2.size() > i10 && (nVar = arrayList2.get(i10)) != null) {
                componentCallbacksC9028o.setInitialSavedState(nVar);
            }
            while (arrayList.size() <= i10) {
                arrayList.add(null);
            }
            componentCallbacksC9028o.setMenuVisibility(false);
            componentCallbacksC9028o.setUserVisibleHint(false);
            arrayList.set(i10, componentCallbacksC9028o);
            this.f31430d.mo12268d(viewPager.getId(), componentCallbacksC9028o, null, 1);
        }
        this.f58189n.put(i10, componentCallbacksC9028o);
        Bundle arguments = componentCallbacksC9028o.getArguments();
        LibraryState libraryState3 = this.f58186k;
        if (libraryState3 == LibraryState.DOWNLOADED_MUSIC || libraryState3 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            arguments.putBoolean("intent_key_library_downloaded_music", true);
            return componentCallbacksC9028o;
        }
        arguments.putBoolean("intent_key_library_downloaded_music", false);
        return componentCallbacksC9028o;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: j */
    public final void mo12241j(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) obj;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31433g;
        if (componentCallbacksC9028o != componentCallbacksC9028o2) {
            if (componentCallbacksC9028o2 != null) {
                componentCallbacksC9028o2.setMenuVisibility(false);
                this.f31433g.setUserVisibleHint(false);
            }
            componentCallbacksC9028o.setMenuVisibility(true);
            componentCallbacksC9028o.setUserVisibleHint(true);
            this.f31433g = componentCallbacksC9028o;
        }
        if (obj instanceof C11883a) {
            this.f58185j = (C11883a) obj;
        } else {
            this.f58185j = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m24073l(LibraryState libraryState) {
        this.f58186k = libraryState;
        for (int i10 = 0; i10 < mo16520c(); i10++) {
            ComponentCallbacksC9028o componentCallbacksC9028o = this.f58189n.get(i10);
            if (componentCallbacksC9028o != null) {
                Bundle arguments = componentCallbacksC9028o.getArguments();
                LibraryState libraryState2 = this.f58186k;
                arguments.putBoolean("intent_key_library_downloaded_music", libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                componentCallbacksC9028o.setArguments(arguments);
            }
        }
    }
}
