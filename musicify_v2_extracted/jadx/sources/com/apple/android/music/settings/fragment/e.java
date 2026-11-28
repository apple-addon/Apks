package com.apple.android.music.settings.fragment;

import C3.C0993k;
import F.C1093a;
import I3.W;
import J4.C1443o3;
import J4.F0;
import J4.G0;
import J4.H0;
import Re.p4;
import Re.r4;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.ManageDownloadedContentViewModel;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.w0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.activity.ManageDownloadedContentActivity;
import com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class e extends BaseActivityFragment implements o.b.a {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f49175Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ManageDownloadedContentViewModel f49176H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ManageDownloadedContentSessionViewModel f49177L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LibraryQueryHelper f49182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f49183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ja.a f49184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ka.c f49185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Loader f49186h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p289o.b f49187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f49188k;
    public HandlerThread l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Handler f49189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<Integer> f49190y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49179a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49180b = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Hh.f f49178M = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e eVar = e.this;
            eVar.r1();
            eVar.getActivity().invalidateOptionsMenu();
            eVar.f49184f.B(eVar.f49176H.isEditMode());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.this.f49184f.g();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.r {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f49194a;

            public a(int i10) {
                this.f49194a = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e.this.f49184f.h(this.f49194a);
            }
        }

        public c(Context context) {
            super(context, null);
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
            e eVar = e.this;
            if (eVar.f49176H.isEditMode()) {
                if (eVar.f49179a != 0 || collectionItemView.getContentType() != 0 || i10 != 1) {
                    if (z10) {
                        if (eVar.f49184f.f9296s.contains(Integer.valueOf(i10))) {
                            return;
                        }
                        eVar.f49184f.f9296s.add(Integer.valueOf(i10));
                        eVar.w1(eVar.s1(i10) + eVar.f49176H.getSelectedItemCount());
                        return;
                    }
                    if (eVar.f49184f.f9296s.contains(Integer.valueOf(i10))) {
                        eVar.f49184f.f9296s.remove(Integer.valueOf(i10));
                        eVar.w1(eVar.f49176H.getSelectedItemCount() - eVar.s1(i10));
                        eVar.f49176H.setSelectAll(false);
                        if (eVar.f49179a == 0 && eVar.f49184f.f9296s.contains(1)) {
                            eVar.f49184f.f9296s.remove(1);
                            eVar.f49184f.h(1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!z10 || eVar.f49176H.isSelectAll()) {
                    if (z10 || !eVar.f49176H.isSelectAll()) {
                        return;
                    }
                    eVar.f49176H.setSelectAll(false);
                    p289o.b bVar = eVar.f49187j;
                    if (bVar != null) {
                        bVar.c();
                    }
                    eVar.f49184f.f9296s.clear();
                    return;
                }
                for (int i11 = 0; i11 < eVar.f49185g.getItemCount(); i11++) {
                    eVar.f49184f.f9296s.add(Integer.valueOf(i11));
                }
                eVar.f49176H.setSelectAll(true);
                eVar.f49176H.setSelectedItemCount(eVar.t1());
                if (eVar.f49187j == null) {
                    eVar.f49187j = ((BaseActivity) eVar.getActivity()).O().s(eVar);
                }
                eVar.w1(eVar.f49176H.getSelectedItemCount());
                eVar.f49183e.post(new r4(eVar));
            }
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int i10, View view, CollectionItemView collectionItemView) {
            if (collectionItemView.getContentType() == 17) {
                return;
            }
            e eVar = e.this;
            if (eVar.f49176H.isEditMode()) {
                e(null, !eVar.f49184f.f9296s.contains(Integer.valueOf(i10)), collectionItemView, i10);
                eVar.f49183e.post(new a(i10));
                return;
            }
            if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 27 || collectionItemView.getContentType() == 30 || collectionItemView.getContentType() == 2 || collectionItemView.getContentType() == 31 || collectionItemView.getContentType() == 0) {
                return;
            }
            Intent intent = new Intent(K(), (Class<?>) ManageDownloadedContentActivity.class);
            intent.putExtra("parent_pid", eVar.f49180b);
            intent.putExtra("intent_key_content_type", collectionItemView.getContentType());
            intent.putExtra("medialibrary_pid", collectionItemView.getPersistentId());
            intent.putExtra("titleOfPage", collectionItemView.getTitle());
            intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
            intent.putExtra("startExitTransition", R.anim.activity_hold);
            intent.putExtra("finishEnterTransition", R.anim.activity_hold);
            intent.putExtra("finishExitTransition", R.anim.activity_fade_out);
            eVar.startActivityForResult(intent, 1);
        }
    }

    @Override // o.b.a
    public final boolean G(p289o.b bVar, androidx.appcompat.view.menu.f fVar) {
        bVar.f().inflate(R.menu.activity_user_playlist_selected, fVar);
        return true;
    }

    @Override // o.b.a
    public final void M(p289o.b bVar) {
        this.f49187j = null;
        this.f49176H.setSelectedItemCount(0);
        this.f49184f.f9296s.clear();
        this.f49183e.post(new b());
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    /* JADX INFO: renamed from: getLoader */
    public final Loader getF38316e() {
        return this.f49186h;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return this.f49176H.isEditMode() ? R.menu.save_menu_option_without_search : R.menu.edit_menu_option_without_search;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1 && i11 == -1) {
            boolean booleanExtra = intent.getBooleanExtra("result", false);
            this.f49188k = booleanExtra;
            if (booleanExtra) {
                this.f49185g.release();
                this.f49185g = new Ka.c(getContext(), this.f49179a);
                v1();
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        if (this.f49176H.isEditMode()) {
            this.f49176H.setEditMode(false);
            this.f49184f.B(this.f49176H.isEditMode());
            this.f49184f.g();
            getActivity().invalidateOptionsMenu();
            return true;
        }
        if (this.f49186h.isShown()) {
            return true;
        }
        if (this.f49179a != 0 && this.f49188k) {
            this.f49177L.addItemNeedRequery(this.f49176H.parentContentId);
        }
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(ManageDownloadedContentViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f49176H = (ManageDownloadedContentViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(ManageDownloadedContentSessionViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ManageDownloadedContentSessionViewModel manageDownloadedContentSessionViewModel = (ManageDownloadedContentSessionViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        this.f49177L = manageDownloadedContentSessionViewModel;
        manageDownloadedContentSessionViewModel.tryStartSession(this.f49176H);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (getActivity() instanceof ManageDownloadedContentActivity) {
            super.onCreateOptionsMenu(menu, menuInflater);
        }
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_item_edit);
        if (menuItemFindItem == null || menuItemFindItem.getActionView() == null) {
            return;
        }
        menuItemFindItem.getActionView().setOnClickListener(new a());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_manage_download_content, viewGroup, false);
        this.f49183e = (RecyclerView) viewInflate.findViewById(R.id.content_list);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.v1(1);
        this.f49183e.setLayoutManager(linearLayoutManager);
        if (bundle == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.f49176H.parentContentId = arguments.getLong("parent_pid");
                this.f49180b = arguments.getLong("medialibrary_pid", 0L);
                this.f49179a = arguments.getInt("intent_key_content_type", 0);
                this.f49181c = arguments.getString("titleOfPage");
            }
        } else {
            this.f49176H.parentContentId = bundle.getLong("parent_pid");
            this.f49180b = bundle.getLong("medialibrary_pid", 0L);
            this.f49179a = bundle.getInt("intent_key_content_type", 0);
            this.f49181c = bundle.getString("titleOfPage");
            this.f49190y = bundle.getIntegerArrayList("CHECKED_POSITIONS");
        }
        if (!F9.o.t()) {
            finish();
            return viewInflate;
        }
        Loader loader = (Loader) viewInflate.findViewById(R.id.fuse_progress_indicator);
        this.f49186h = loader;
        loader.setBackgroundColor(0);
        this.f49182d = new LibraryQueryHelper(true, false);
        this.f49185g = new Ka.c(getContext(), this.f49179a);
        HandlerThread handlerThread = new HandlerThread("deleteLocalFiles");
        this.l = handlerThread;
        handlerThread.start();
        this.f49189x = new Handler(this.l.getLooper());
        v1();
        return viewInflate;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        Hh.f fVar = this.f49178M;
        if (fVar != null && !fVar.e()) {
            Hh.f fVar2 = this.f49178M;
            fVar2.getClass();
            Eh.b.a(fVar2);
        }
        Ka.c cVar = this.f49185g;
        if (cVar != null) {
            cVar.release();
        }
        HandlerThread handlerThread = this.l;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f49177L.tryEndSession(this.f49176H);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        boolean zItemNeedRequery = this.f49177L.itemNeedRequery(this.f49180b);
        this.f49188k = zItemNeedRequery;
        if (zItemNeedRequery) {
            this.f49177L.removeItemNeedRequery(this.f49180b);
            this.f49185g.release();
            this.f49185g = new Ka.c(getContext(), this.f49179a);
            v1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_edit) {
            r1();
        } else if (menuItem.getItemId() == R.id.menu_item_save) {
            this.f49176H.setEditMode(false);
            if (getActivity() instanceof ManageDownloadedContentActivity) {
                ((BaseActivity) getActivity()).P().r(getResources().getString(R.string.navigate_up));
            }
            if (this.f49187j != null) {
                this.f49176H.setSelectAll(false);
                this.f49187j.c();
                this.f49187j = null;
            }
        }
        getActivity().invalidateOptionsMenu();
        Ja.a aVar = this.f49184f;
        if (aVar != null) {
            aVar.B(this.f49176H.isEditMode());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_item_edit);
        if (menuItemFindItem == null || menuItemFindItem.getActionView() == null) {
            return;
        }
        ((CustomTextView) menuItemFindItem.getActionView()).setText(menuItemFindItem.getTitle());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putLong("medialibrary_pid", this.f49180b);
        bundle.putInt("intent_key_content_type", this.f49179a);
        bundle.putString("titleOfPage", this.f49181c);
        Ja.a aVar = this.f49184f;
        if (aVar != null && aVar.f9296s != null) {
            bundle.putIntegerArrayList("CHECKED_POSITIONS", new ArrayList<>(this.f49184f.f9296s));
        }
        bundle.putLong("parent_pid", this.f49176H.parentContentId);
    }

    public final void r1() {
        this.f49176H.setEditMode(true);
        if (getActivity() instanceof ManageDownloadedContentActivity) {
            ((BaseActivity) getActivity()).P().r(getResources().getString(R.string.cancel));
        }
    }

    public final int s1(int i10) {
        CollectionItemView itemAtIndex = this.f49185g.getItemAtIndex(i10);
        if (itemAtIndex.getContentType() == 0 || itemAtIndex.getContentType() == 17) {
            return 0;
        }
        if (itemAtIndex.getContentType() == 1 || itemAtIndex.getContentType() == 2 || itemAtIndex.getContentType() == 30 || itemAtIndex.getContentType() == 27) {
            return 1;
        }
        return itemAtIndex.getContentType() == 6 ? ((BaseContentItem) itemAtIndex).getItemCount() : ((BaseContentItem) itemAtIndex).getDownloadedItemCount();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean shouldNotify() {
        return true;
    }

    public final int t1() {
        int iS1 = 0;
        for (int i10 = 0; i10 < this.f49185g.getItemCount(); i10++) {
            if (this.f49184f.f9296s.contains(Integer.valueOf(i10))) {
                iS1 = s1(i10) + iS1;
            }
        }
        return iS1;
    }

    public final void u1() {
        Ka.c cVar = this.f49185g;
        C1093a<Integer, w0> c1093a = cVar.f10748f;
        int i10 = cVar.f10747e;
        if (i10 == 3 || i10 == 5) {
            if (c1093a.isEmpty() || c1093a.f3590c != 1 || !cVar.r()) {
                return;
            }
        } else if (i10 != 6) {
            if (c1093a.isEmpty() || c1093a.f3590c != 4 || !cVar.r()) {
                return;
            }
        } else if (c1093a.isEmpty() || c1093a.f3590c != 2 || !cVar.r()) {
            return;
        }
        showLoader(false);
        Ka.c cVar2 = this.f49185g;
        cVar2.getClass();
        ArrayList arrayList = new ArrayList(4);
        C1093a<Integer, w0> c1093a2 = cVar2.f10748f;
        int i11 = cVar2.f10747e;
        if (i11 == 0) {
            arrayList.add(c1093a2.get(0));
            arrayList.add(c1093a2.get(27));
            arrayList.add(c1093a2.get(30));
            arrayList.add(c1093a2.get(6));
        } else if (i11 == 3 || i11 == 5) {
            arrayList.add(c1093a2.get(1));
        } else if (i11 == 6) {
            arrayList.add(c1093a2.get(3));
            arrayList.add(c1093a2.get(2));
        }
        cVar2.f41620c = arrayList;
        if (this.f49185g.getItemCount() == 0) {
            this.f49176H.setEditMode(false);
            if (this.f49180b != 0 || this.f49179a != 0) {
                ActivityC2871t activity = getActivity();
                if (activity == null || activity.M().Q()) {
                    return;
                }
                Intent intent = new Intent();
                if (this.f49179a == 0 || !this.f49188k) {
                    activity.setResult(0, intent);
                } else {
                    intent.putExtra("result", true);
                    activity.setResult(-1, intent);
                }
                getActivity().onBackPressed();
                return;
            }
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new C3368b.d(getString(R.string.ok), new j(this)));
            ((BaseActivity) getActivity()).n0(getString(R.string.empty_downloads_error_title), arrayList2, getString(R.string.empty_downloads_error_desc));
        }
        Ja.a aVar = this.f49184f;
        if (aVar == null) {
            Ja.a aVar2 = new Ja.a(getContext(), this.f49185g, new Ra.a(), null);
            aVar2.f9296s = new HashSet<>(10);
            aVar2.f9297t = new W2();
            this.f49184f = aVar2;
            this.f49184f.z(new c(getContext()));
            this.f49183e.setAdapter(this.f49184f);
            this.f49184f.A(this.f49185g);
            ArrayList<Integer> arrayList3 = this.f49190y;
            if (arrayList3 != null) {
                this.f49184f.f9296s.addAll(arrayList3);
                if (!this.f49190y.isEmpty()) {
                    w1(t1());
                }
                this.f49190y = null;
            }
        } else {
            aVar.A(this.f49185g);
            this.f49184f.g();
        }
        this.f49184f.B(this.f49176H.isEditMode());
    }

    public final void v1() {
        int i10;
        long j10 = this.f49180b;
        if (j10 == 0 || (i10 = this.f49179a) == 0) {
            this.f49182d.getAllDownloadedEpisodes().i(p502yh.a.a()).j(new W(this, 5), new D0().a());
            this.f49182d.getAllDownloadedMovies().i(p502yh.a.a()).j(new Fd.b(this, 7), new D0().a());
            this.f49178M = this.f49182d.getAllDownloadedSongsFileSize().i(p502yh.a.a()).j(new F0(this), new D0().a());
            this.f49182d.getAllDownloadedArtists().i(p502yh.a.a()).j(new H0(this), new D0().a());
            return;
        }
        if (i10 == 6) {
            this.f49182d.getArtistAlbums(j10).i(p502yh.a.a()).j(new C1443o3(this, 4), new D0().a());
            this.f49182d.getMusicVideosForArtist(this.f49180b, false).i(p502yh.a.a()).j(new D9.o(this, 5), new D0().a());
        } else if (i10 == 3 || i10 == 5) {
            this.f49182d.getDownloadedSongsForAlbum(j10).i(p502yh.a.a()).j(new G0(this, 5), new D0().a());
        }
    }

    public final void w1(int i10) {
        String string;
        if (this.f49187j == null) {
            this.f49187j = ((BaseActivity) getActivity()).O().s(this);
        }
        this.f49176H.setSelectedItemCount(i10);
        if (i10 == 0) {
            this.f49176H.setSelectAll(false);
            this.f49187j.c();
        } else {
            if (i10 == 1) {
                string = getResources().getString(R.string.playlist_selected_song_feedback_one);
            } else {
                string = i10 == 2 ? getResources().getString(R.string.playlist_selected_song_feedback_two) : getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, i10, Integer.valueOf(i10));
            }
            this.f49187j.o(string);
        }
    }

    @Override // o.b.a
    public final boolean x(p289o.b bVar, androidx.appcompat.view.menu.f fVar) {
        fVar.findItem(R.id.menu_item_playlist_delete).setEnabled(true);
        return true;
    }

    @Override // o.b.a
    public final boolean z0(p289o.b bVar, MenuItem menuItem) {
        Runnable iVar;
        String string;
        if (menuItem.getItemId() != R.id.menu_item_playlist_delete) {
            return false;
        }
        this.f49188k = true;
        HashSet<Integer> hashSet = this.f49184f.f9296s;
        boolean zIsSelectAll = this.f49176H.isSelectAll();
        showLoader(true);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            showLoader(false);
        } else {
            if (zIsSelectAll) {
                bindToUIAndSubscribeSingle(((com.apple.android.medialibrary.library.a) mediaLibraryD0).W(), new g(this), new D0().a());
                iVar = new p4(this);
            } else {
                ArrayList arrayList = new ArrayList(hashSet.toArray().length);
                Iterator<Integer> it = hashSet.iterator();
                while (it.hasNext()) {
                    CollectionItemView itemAtIndex = this.f49185g.getItemAtIndex(it.next().intValue());
                    if (itemAtIndex.getContentType() != 0 && itemAtIndex.getContentType() != 17) {
                        arrayList.add(itemAtIndex);
                    }
                }
                bindToUIAndSubscribeSingle(((com.apple.android.medialibrary.library.a) mediaLibraryD0).X(arrayList), new h(this), new D0().a());
                iVar = new i(this, arrayList);
            }
            this.f49189x.post(iVar);
            int selectedItemCount = this.f49176H.getSelectedItemCount();
            if (selectedItemCount == 1) {
                string = getString(R.string.snackbar_removed_from_device_one);
            } else {
                string = selectedItemCount == 2 ? getString(R.string.snackbar_removed_from_device_two) : getContext().getResources().getQuantityString(R.plurals.snackbar_removed_from_device_plural, this.f49176H.getSelectedItemCount(), Integer.valueOf(this.f49176H.getSelectedItemCount()));
            }
            p248lh.b.b().f(new SnackBarEvent(string));
        }
        bVar.c();
        return true;
    }
}
