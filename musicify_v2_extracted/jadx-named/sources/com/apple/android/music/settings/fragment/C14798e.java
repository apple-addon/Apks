package com.apple.android.music.settings.fragment;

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
import androidx.appcompat.view.menu.C8606f;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.ManageDownloadedContentViewModel;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.activity.ManageDownloadedContentActivity;
import com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p047C3.C0532k;
import p075D9.C0838o;
import p105Eh.EnumC1101b;
import p108F.C1199a;
import p118F9.C1369o;
import p122Fd.C1415b;
import p167Hh.C1973f;
import p174I3.C2202W;
import p196J4.C2565F0;
import p196J4.C2570G0;
import p196J4.C2575H0;
import p196J4.C2756o3;
import p202Ja.C2855a;
import p223Ka.C3256c;
import p367Ra.C5045a;
import p371Re.RunnableC5337p4;
import p371Re.RunnableC5349r4;
import p753lh.C20390b;
import p784o.AbstractC20923b;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C14798e extends BaseActivityFragment implements AbstractC20923b.a {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f50542Q = 0;

    /* JADX INFO: renamed from: H */
    public ManageDownloadedContentViewModel f50543H;

    /* JADX INFO: renamed from: L */
    public ManageDownloadedContentSessionViewModel f50544L;

    /* JADX INFO: renamed from: c */
    public String f50548c;

    /* JADX INFO: renamed from: d */
    public LibraryQueryHelper f50549d;

    /* JADX INFO: renamed from: e */
    public RecyclerView f50550e;

    /* JADX INFO: renamed from: f */
    public C2855a f50551f;

    /* JADX INFO: renamed from: g */
    public C3256c f50552g;

    /* JADX INFO: renamed from: h */
    public Loader f50553h;

    /* JADX INFO: renamed from: j */
    public AbstractC20923b f50554j;

    /* JADX INFO: renamed from: k */
    public boolean f50555k;

    /* JADX INFO: renamed from: l */
    public HandlerThread f50556l;

    /* JADX INFO: renamed from: x */
    public Handler f50557x;

    /* JADX INFO: renamed from: y */
    public ArrayList<Integer> f50558y;

    /* JADX INFO: renamed from: a */
    public int f50546a = 0;

    /* JADX INFO: renamed from: b */
    public long f50547b = 0;

    /* JADX INFO: renamed from: M */
    public C1973f f50545M = null;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C14798e c14798e = C14798e.this;
            c14798e.m18970r1();
            c14798e.getActivity().invalidateOptionsMenu();
            c14798e.f50551f.mo10767B(c14798e.f50543H.isEditMode());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14798e.this.f50551f.m13533g();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends C11931r {

        /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.e$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f50562a;

            public a(int i10) {
                this.f50562a = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C14798e.this.f50551f.m13534h(this.f50562a);
            }
        }

        public c(Context context) {
            super(context, null);
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: e */
        public final void mo2727e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
            C14798e c14798e = C14798e.this;
            if (c14798e.f50543H.isEditMode()) {
                if (c14798e.f50546a != 0 || collectionItemView.getContentType() != 0 || i10 != 1) {
                    if (z10) {
                        if (c14798e.f50551f.f9408s.contains(Integer.valueOf(i10))) {
                            return;
                        }
                        c14798e.f50551f.f9408s.add(Integer.valueOf(i10));
                        c14798e.m18975w1(c14798e.m18971s1(i10) + c14798e.f50543H.getSelectedItemCount());
                        return;
                    }
                    if (c14798e.f50551f.f9408s.contains(Integer.valueOf(i10))) {
                        c14798e.f50551f.f9408s.remove(Integer.valueOf(i10));
                        c14798e.m18975w1(c14798e.f50543H.getSelectedItemCount() - c14798e.m18971s1(i10));
                        c14798e.f50543H.setSelectAll(false);
                        if (c14798e.f50546a == 0 && c14798e.f50551f.f9408s.contains(1)) {
                            c14798e.f50551f.f9408s.remove(1);
                            c14798e.f50551f.m13534h(1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!z10 || c14798e.f50543H.isSelectAll()) {
                    if (z10 || !c14798e.f50543H.isSelectAll()) {
                        return;
                    }
                    c14798e.f50543H.setSelectAll(false);
                    AbstractC20923b abstractC20923b = c14798e.f50554j;
                    if (abstractC20923b != null) {
                        abstractC20923b.mo26180c();
                    }
                    c14798e.f50551f.f9408s.clear();
                    return;
                }
                for (int i11 = 0; i11 < c14798e.f50552g.getItemCount(); i11++) {
                    c14798e.f50551f.f9408s.add(Integer.valueOf(i11));
                }
                c14798e.f50543H.setSelectAll(true);
                c14798e.f50543H.setSelectedItemCount(c14798e.m18972t1());
                if (c14798e.f50554j == null) {
                    c14798e.f50554j = ((BaseActivity) c14798e.getActivity()).m26101O().mo26120s(c14798e);
                }
                c14798e.m18975w1(c14798e.f50543H.getSelectedItemCount());
                c14798e.f50550e.post(new RunnableC5349r4(c14798e));
            }
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: z */
        public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
            if (collectionItemView.getContentType() == 17) {
                return;
            }
            C14798e c14798e = C14798e.this;
            if (c14798e.f50543H.isEditMode()) {
                mo2727e(null, !c14798e.f50551f.f9408s.contains(Integer.valueOf(i10)), collectionItemView, i10);
                c14798e.f50550e.post(new a(i10));
                return;
            }
            if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 27 || collectionItemView.getContentType() == 30 || collectionItemView.getContentType() == 2 || collectionItemView.getContentType() == 31 || collectionItemView.getContentType() == 0) {
                return;
            }
            Intent intent = new Intent(m16067K(), (Class<?>) ManageDownloadedContentActivity.class);
            intent.putExtra("parent_pid", c14798e.f50547b);
            intent.putExtra("intent_key_content_type", collectionItemView.getContentType());
            intent.putExtra("medialibrary_pid", collectionItemView.getPersistentId());
            intent.putExtra("titleOfPage", collectionItemView.getTitle());
            intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
            intent.putExtra("startExitTransition", R.anim.activity_hold);
            intent.putExtra("finishEnterTransition", R.anim.activity_hold);
            intent.putExtra("finishExitTransition", R.anim.activity_fade_out);
            c14798e.startActivityForResult(intent, 1);
        }
    }

    @Override // p784o.AbstractC20923b.a
    /* JADX INFO: renamed from: G */
    public final boolean mo18968G(AbstractC20923b abstractC20923b, C8606f c8606f) {
        abstractC20923b.mo26183f().inflate(R.menu.activity_user_playlist_selected, c8606f);
        return true;
    }

    @Override // p784o.AbstractC20923b.a
    /* JADX INFO: renamed from: M */
    public final void mo18969M(AbstractC20923b abstractC20923b) {
        this.f50554j = null;
        this.f50543H.setSelectedItemCount(0);
        this.f50551f.f9408s.clear();
        this.f50550e.post(new b());
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: getLoader */
    public final Loader getF39480e() {
        return this.f50553h;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return this.f50543H.isEditMode() ? R.menu.save_menu_option_without_search : R.menu.edit_menu_option_without_search;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1 && i11 == -1) {
            boolean booleanExtra = intent.getBooleanExtra("result", false);
            this.f50555k = booleanExtra;
            if (booleanExtra) {
                this.f50552g.release();
                this.f50552g = new C3256c(getContext(), this.f50546a);
                m18974v1();
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        if (this.f50543H.isEditMode()) {
            this.f50543H.setEditMode(false);
            this.f50551f.mo10767B(this.f50543H.isEditMode());
            this.f50551f.m13533g();
            getActivity().invalidateOptionsMenu();
            return true;
        }
        if (this.f50553h.isShown()) {
            return true;
        }
        if (this.f50546a != 0 && this.f50555k) {
            this.f50544L.addItemNeedRequery(this.f50543H.parentContentId);
        }
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ManageDownloadedContentViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f50543H = (ManageDownloadedContentViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(ManageDownloadedContentSessionViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ManageDownloadedContentSessionViewModel manageDownloadedContentSessionViewModel = (ManageDownloadedContentSessionViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        this.f50544L = manageDownloadedContentSessionViewModel;
        manageDownloadedContentSessionViewModel.tryStartSession(this.f50543H);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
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

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_manage_download_content, viewGroup, false);
        this.f50550e = (RecyclerView) viewInflate.findViewById(R.id.content_list);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.m13420v1(1);
        this.f50550e.setLayoutManager(linearLayoutManager);
        if (bundle == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.f50543H.parentContentId = arguments.getLong("parent_pid");
                this.f50547b = arguments.getLong("medialibrary_pid", 0L);
                this.f50546a = arguments.getInt("intent_key_content_type", 0);
                this.f50548c = arguments.getString("titleOfPage");
            }
        } else {
            this.f50543H.parentContentId = bundle.getLong("parent_pid");
            this.f50547b = bundle.getLong("medialibrary_pid", 0L);
            this.f50546a = bundle.getInt("intent_key_content_type", 0);
            this.f50548c = bundle.getString("titleOfPage");
            this.f50558y = bundle.getIntegerArrayList("CHECKED_POSITIONS");
        }
        if (!C1369o.m2323t()) {
            finish();
            return viewInflate;
        }
        Loader loader = (Loader) viewInflate.findViewById(R.id.fuse_progress_indicator);
        this.f50553h = loader;
        loader.setBackgroundColor(0);
        this.f50549d = new LibraryQueryHelper(true, false);
        this.f50552g = new C3256c(getContext(), this.f50546a);
        HandlerThread handlerThread = new HandlerThread("deleteLocalFiles");
        this.f50556l = handlerThread;
        handlerThread.start();
        this.f50557x = new Handler(this.f50556l.getLooper());
        m18974v1();
        return viewInflate;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C1973f c1973f = this.f50545M;
        if (c1973f != null && !c1973f.mo318e()) {
            C1973f c1973f2 = this.f50545M;
            c1973f2.getClass();
            EnumC1101b.m1809a(c1973f2);
        }
        C3256c c3256c = this.f50552g;
        if (c3256c != null) {
            c3256c.release();
        }
        HandlerThread handlerThread = this.f50556l;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f50544L.tryEndSession(this.f50543H);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        boolean zItemNeedRequery = this.f50544L.itemNeedRequery(this.f50547b);
        this.f50555k = zItemNeedRequery;
        if (zItemNeedRequery) {
            this.f50544L.removeItemNeedRequery(this.f50547b);
            this.f50552g.release();
            this.f50552g = new C3256c(getContext(), this.f50546a);
            m18974v1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_edit) {
            m18970r1();
        } else if (menuItem.getItemId() == R.id.menu_item_save) {
            this.f50543H.setEditMode(false);
            if (getActivity() instanceof ManageDownloadedContentActivity) {
                ((BaseActivity) getActivity()).m26102P().mo26088r(getResources().getString(R.string.navigate_up));
            }
            if (this.f50554j != null) {
                this.f50543H.setSelectAll(false);
                this.f50554j.mo26180c();
                this.f50554j = null;
            }
        }
        getActivity().invalidateOptionsMenu();
        C2855a c2855a = this.f50551f;
        if (c2855a != null) {
            c2855a.mo10767B(this.f50543H.isEditMode());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_item_edit);
        if (menuItemFindItem == null || menuItemFindItem.getActionView() == null) {
            return;
        }
        ((CustomTextView) menuItemFindItem.getActionView()).setText(menuItemFindItem.getTitle());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putLong("medialibrary_pid", this.f50547b);
        bundle.putInt("intent_key_content_type", this.f50546a);
        bundle.putString("titleOfPage", this.f50548c);
        C2855a c2855a = this.f50551f;
        if (c2855a != null && c2855a.f9408s != null) {
            bundle.putIntegerArrayList("CHECKED_POSITIONS", new ArrayList<>(this.f50551f.f9408s));
        }
        bundle.putLong("parent_pid", this.f50543H.parentContentId);
    }

    /* JADX INFO: renamed from: r1 */
    public final void m18970r1() {
        this.f50543H.setEditMode(true);
        if (getActivity() instanceof ManageDownloadedContentActivity) {
            ((BaseActivity) getActivity()).m26102P().mo26088r(getResources().getString(R.string.cancel));
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final int m18971s1(int i10) {
        CollectionItemView itemAtIndex = this.f50552g.getItemAtIndex(i10);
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

    /* JADX INFO: renamed from: t1 */
    public final int m18972t1() {
        int iM18971s1 = 0;
        for (int i10 = 0; i10 < this.f50552g.getItemCount(); i10++) {
            if (this.f50551f.f9408s.contains(Integer.valueOf(i10))) {
                iM18971s1 = m18971s1(i10) + iM18971s1;
            }
        }
        return iM18971s1;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m18973u1() {
        C3256c c3256c = this.f50552g;
        C1199a<Integer, C12174w0> c1199a = c3256c.f10870f;
        int i10 = c3256c.f10869e;
        if (i10 == 3 || i10 == 5) {
            if (c1199a.isEmpty() || c1199a.f3600c != 1 || !c3256c.m5111r()) {
                return;
            }
        } else if (i10 != 6) {
            if (c1199a.isEmpty() || c1199a.f3600c != 4 || !c3256c.m5111r()) {
                return;
            }
        } else if (c1199a.isEmpty() || c1199a.f3600c != 2 || !c3256c.m5111r()) {
            return;
        }
        showLoader(false);
        C3256c c3256c2 = this.f50552g;
        c3256c2.getClass();
        ArrayList arrayList = new ArrayList(4);
        C1199a<Integer, C12174w0> c1199a2 = c3256c2.f10870f;
        int i11 = c3256c2.f10869e;
        if (i11 == 0) {
            arrayList.add(c1199a2.get(0));
            arrayList.add(c1199a2.get(27));
            arrayList.add(c1199a2.get(30));
            arrayList.add(c1199a2.get(6));
        } else if (i11 == 3 || i11 == 5) {
            arrayList.add(c1199a2.get(1));
        } else if (i11 == 6) {
            arrayList.add(c1199a2.get(3));
            arrayList.add(c1199a2.get(2));
        }
        c3256c2.f42813c = arrayList;
        if (this.f50552g.getItemCount() == 0) {
            this.f50543H.setEditMode(false);
            if (this.f50547b != 0 || this.f50546a != 0) {
                ActivityC9033t activity = getActivity();
                if (activity == null || activity.m12337M().m12166Q()) {
                    return;
                }
                Intent intent = new Intent();
                if (this.f50546a == 0 || !this.f50555k) {
                    activity.setResult(0, intent);
                } else {
                    intent.putExtra("result", true);
                    activity.setResult(-1, intent);
                }
                getActivity().onBackPressed();
                return;
            }
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new C11378b.d(getString(R.string.ok), new ViewOnClickListenerC14803j(this)));
            ((BaseActivity) getActivity()).m15648n0(getString(R.string.empty_downloads_error_title), arrayList2, getString(R.string.empty_downloads_error_desc));
        }
        C2855a c2855a = this.f50551f;
        if (c2855a == null) {
            C2855a c2855a2 = new C2855a(getContext(), this.f50552g, new C5045a(), null);
            c2855a2.f9408s = new HashSet<>(10);
            c2855a2.f9409t = new C22245W2();
            this.f50551f = c2855a2;
            this.f50551f.m10771z(new c(getContext()));
            this.f50550e.setAdapter(this.f50551f);
            this.f50551f.mo10766A(this.f50552g);
            ArrayList<Integer> arrayList3 = this.f50558y;
            if (arrayList3 != null) {
                this.f50551f.f9408s.addAll(arrayList3);
                if (!this.f50558y.isEmpty()) {
                    m18975w1(m18972t1());
                }
                this.f50558y = null;
            }
        } else {
            c2855a.mo10766A(this.f50552g);
            this.f50551f.m13533g();
        }
        this.f50551f.mo10767B(this.f50543H.isEditMode());
    }

    /* JADX INFO: renamed from: v1 */
    public final void m18974v1() {
        int i10;
        long j10 = this.f50547b;
        if (j10 == 0 || (i10 = this.f50546a) == 0) {
            this.f50549d.getAllDownloadedEpisodes().m32294i(C25431a.m31570a()).m32295j(new C2202W(this, 5), new C11497D0().m15767a());
            this.f50549d.getAllDownloadedMovies().m32294i(C25431a.m31570a()).m32295j(new C1415b(this, 7), new C11497D0().m15767a());
            this.f50545M = this.f50549d.getAllDownloadedSongsFileSize().m32294i(C25431a.m31570a()).m32295j(new C2565F0(this), new C11497D0().m15767a());
            this.f50549d.getAllDownloadedArtists().m32294i(C25431a.m31570a()).m32295j(new C2575H0(this), new C11497D0().m15767a());
            return;
        }
        if (i10 == 6) {
            this.f50549d.getArtistAlbums(j10).m32294i(C25431a.m31570a()).m32295j(new C2756o3(this, 4), new C11497D0().m15767a());
            this.f50549d.getMusicVideosForArtist(this.f50547b, false).m32294i(C25431a.m31570a()).m32295j(new C0838o(this, 5), new C11497D0().m15767a());
        } else if (i10 == 3 || i10 == 5) {
            this.f50549d.getDownloadedSongsForAlbum(j10).m32294i(C25431a.m31570a()).m32295j(new C2570G0(this, 5), new C11497D0().m15767a());
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final void m18975w1(int i10) {
        String string;
        if (this.f50554j == null) {
            this.f50554j = ((BaseActivity) getActivity()).m26101O().mo26120s(this);
        }
        this.f50543H.setSelectedItemCount(i10);
        if (i10 == 0) {
            this.f50543H.setSelectAll(false);
            this.f50554j.mo26180c();
        } else {
            if (i10 == 1) {
                string = getResources().getString(R.string.playlist_selected_song_feedback_one);
            } else {
                string = i10 == 2 ? getResources().getString(R.string.playlist_selected_song_feedback_two) : getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, i10, Integer.valueOf(i10));
            }
            this.f50554j.mo26192o(string);
        }
    }

    @Override // p784o.AbstractC20923b.a
    /* JADX INFO: renamed from: x */
    public final boolean mo18976x(AbstractC20923b abstractC20923b, C8606f c8606f) {
        c8606f.findItem(R.id.menu_item_playlist_delete).setEnabled(true);
        return true;
    }

    @Override // p784o.AbstractC20923b.a
    /* JADX INFO: renamed from: z0 */
    public final boolean mo18977z0(AbstractC20923b abstractC20923b, MenuItem menuItem) {
        Runnable runnableC14802i;
        String string;
        if (menuItem.getItemId() != R.id.menu_item_playlist_delete) {
            return false;
        }
        this.f50555k = true;
        HashSet<Integer> hashSet = this.f50551f.f9408s;
        boolean zIsSelectAll = this.f50543H.isSelectAll();
        showLoader(true);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            showLoader(false);
        } else {
            if (zIsSelectAll) {
                bindToUIAndSubscribeSingle(((C10503a) mediaLibraryM15114d0).m15118W(), new C14800g(this), new C11497D0().m15767a());
                runnableC14802i = new RunnableC5337p4(this);
            } else {
                ArrayList arrayList = new ArrayList(hashSet.toArray().length);
                Iterator<Integer> it = hashSet.iterator();
                while (it.hasNext()) {
                    CollectionItemView itemAtIndex = this.f50552g.getItemAtIndex(it.next().intValue());
                    if (itemAtIndex.getContentType() != 0 && itemAtIndex.getContentType() != 17) {
                        arrayList.add(itemAtIndex);
                    }
                }
                bindToUIAndSubscribeSingle(((C10503a) mediaLibraryM15114d0).m15119X(arrayList), new C14801h(this), new C11497D0().m15767a());
                runnableC14802i = new RunnableC14802i(this, arrayList);
            }
            this.f50557x.post(runnableC14802i);
            int selectedItemCount = this.f50543H.getSelectedItemCount();
            if (selectedItemCount == 1) {
                string = getString(R.string.snackbar_removed_from_device_one);
            } else {
                string = selectedItemCount == 2 ? getString(R.string.snackbar_removed_from_device_two) : getContext().getResources().getQuantityString(R.plurals.snackbar_removed_from_device_plural, this.f50543H.getSelectedItemCount(), Integer.valueOf(this.f50543H.getSelectedItemCount()));
            }
            C20390b.m26863b().m26867f(new SnackBarEvent(string));
        }
        abstractC20923b.mo26180c();
        return true;
    }
}
