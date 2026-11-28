package p077d9;

import J9.a;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.fragment.app.P;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.w0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment;
import com.apple.android.music.library.fragments.Y;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends P {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w0 f56679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3464a f56680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LibraryState f56681k;
    public a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f56682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseArray<ComponentCallbacksC2867o> f56683n;

    @Override // p491y5.a
    public final void a(int i10, Object obj) {
        ArrayList<ComponentCallbacksC2867o.n> arrayList;
        this.f56683n.remove(i10);
        ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) obj;
        C2853a c2853a = this.f30970d;
        G g10 = this.f30969c;
        if (c2853a == null) {
            g10.getClass();
            this.f30970d = new C2853a(g10);
        }
        while (true) {
            arrayList = this.f30971e;
            if (arrayList.size() > i10) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i10, componentCallbacksC2867o.isAdded() ? g10.d0(componentCallbacksC2867o) : null);
        this.f30972f.set(i10, null);
        this.f30970d.m(componentCallbacksC2867o);
        if (componentCallbacksC2867o.equals(this.f30973g)) {
            this.f30973g = null;
        }
    }

    @Override // p491y5.a
    public final int c() {
        w0 w0Var = this.f56679i;
        if (w0Var == null || w0Var.getItemCount() <= 0) {
            return 0;
        }
        return this.f56679i.getItemCount();
    }

    @Override // p491y5.a
    public final int d(Object obj) {
        String pageTitle;
        int adapterPosition;
        if (obj instanceof LibraryDetailsPageFragment) {
            LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
            pageTitle = libraryDetailsPageFragment.f43810e0.getPageTitle();
            adapterPosition = libraryDetailsPageFragment.f43810e0.getAdapterPosition();
        } else if (obj instanceof Y) {
            Y y10 = (Y) obj;
            pageTitle = y10.f43976x;
            adapterPosition = y10.f43977y;
        } else {
            if (obj instanceof LibraryRecentlyAddedFragment) {
                return -1;
            }
            pageTitle = "";
            adapterPosition = -1;
        }
        int itemCount = this.f56679i.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = this.f56679i.getItemAtIndex(i10);
            if ((itemAtIndex instanceof CommonHeaderCollectionItem) && itemAtIndex.getTitle().equals(pageTitle) && i10 == adapterPosition) {
                return -1;
            }
        }
        return -2;
    }

    @Override // p491y5.a
    public final String e(int i10) {
        return this.f56679i.getItemAtIndex(i10).getTitle();
    }

    @Override // p491y5.a
    public final ComponentCallbacksC2867o f(ViewPager viewPager, int i10) {
        ComponentCallbacksC2867o libraryDetailsPageFragment;
        ComponentCallbacksC2867o componentCallbacksC2867o;
        ComponentCallbacksC2867o.n nVar;
        ArrayList<ComponentCallbacksC2867o> arrayList = this.f30972f;
        if (arrayList.size() <= i10 || (componentCallbacksC2867o = arrayList.get(i10)) == null) {
            if (this.f30970d == null) {
                G g10 = this.f30969c;
                g10.getClass();
                this.f30970d = new C2853a(g10);
            }
            Bundle bundle = new Bundle();
            LibraryState libraryState = this.f56681k;
            if (libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                bundle.putBoolean("intent_key_library_add_music", true);
            }
            LibraryState libraryState2 = this.f56681k;
            if (libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                bundle.putBoolean("intent_key_library_downloaded_music", true);
            } else {
                bundle.putBoolean("intent_key_library_downloaded_music", false);
            }
            if (this.l != null) {
                bundle.putBoolean("intent_key_library_add_music", true);
                bundle.putInt("intent_key_playlist_track_count", this.f56682m);
            }
            bundle.putInt("num", i10);
            if (i10 == 0) {
                libraryDetailsPageFragment = new LibraryRecentlyAddedFragment();
                libraryDetailsPageFragment.setArguments(bundle);
            } else {
                CollectionItemView itemAtIndex = this.f56679i.getItemAtIndex(i10);
                int position = itemAtIndex.getPosition();
                bundle.putString("intent_key_library_detail_title", itemAtIndex.getTitle());
                bundle.putInt("intent_key_library_detail_pagetype_position", position);
                if (position == LibrarySections.SHOWS.getPosition()) {
                    libraryDetailsPageFragment = new Y();
                    libraryDetailsPageFragment.setArguments(bundle);
                } else {
                    libraryDetailsPageFragment = new LibraryDetailsPageFragment();
                    libraryDetailsPageFragment.setArguments(bundle);
                }
            }
            componentCallbacksC2867o = libraryDetailsPageFragment;
            ArrayList<ComponentCallbacksC2867o.n> arrayList2 = this.f30971e;
            if (arrayList2.size() > i10 && (nVar = arrayList2.get(i10)) != null) {
                componentCallbacksC2867o.setInitialSavedState(nVar);
            }
            while (arrayList.size() <= i10) {
                arrayList.add(null);
            }
            componentCallbacksC2867o.setMenuVisibility(false);
            componentCallbacksC2867o.setUserVisibleHint(false);
            arrayList.set(i10, componentCallbacksC2867o);
            this.f30970d.d(viewPager.getId(), componentCallbacksC2867o, null, 1);
        }
        this.f56683n.put(i10, componentCallbacksC2867o);
        Bundle arguments = componentCallbacksC2867o.getArguments();
        LibraryState libraryState3 = this.f56681k;
        if (libraryState3 == LibraryState.DOWNLOADED_MUSIC || libraryState3 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            arguments.putBoolean("intent_key_library_downloaded_music", true);
            return componentCallbacksC2867o;
        }
        arguments.putBoolean("intent_key_library_downloaded_music", false);
        return componentCallbacksC2867o;
    }

    @Override // p491y5.a
    public final void j(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) obj;
        ComponentCallbacksC2867o componentCallbacksC2867o2 = this.f30973g;
        if (componentCallbacksC2867o != componentCallbacksC2867o2) {
            if (componentCallbacksC2867o2 != null) {
                componentCallbacksC2867o2.setMenuVisibility(false);
                this.f30973g.setUserVisibleHint(false);
            }
            componentCallbacksC2867o.setMenuVisibility(true);
            componentCallbacksC2867o.setUserVisibleHint(true);
            this.f30973g = componentCallbacksC2867o;
        }
        if (obj instanceof C3464a) {
            this.f56680j = (C3464a) obj;
        } else {
            this.f56680j = null;
        }
    }

    public final void l(LibraryState libraryState) {
        this.f56681k = libraryState;
        for (int i10 = 0; i10 < c(); i10++) {
            ComponentCallbacksC2867o componentCallbacksC2867o = this.f56683n.get(i10);
            if (componentCallbacksC2867o != null) {
                Bundle arguments = componentCallbacksC2867o.getArguments();
                LibraryState libraryState2 = this.f56681k;
                arguments.putBoolean("intent_key_library_downloaded_music", libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                componentCallbacksC2867o.setArguments(arguments);
            }
        }
    }
}
