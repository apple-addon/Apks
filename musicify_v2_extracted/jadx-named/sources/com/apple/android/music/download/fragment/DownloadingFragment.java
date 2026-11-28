package com.apple.android.music.download.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11373X;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.C12360f;
import com.apple.android.music.download.DownloadingViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p047C3.C0532k;
import p133G3.C1491f;
import p524Z6.C8237d;
import p524Z6.InterfaceC8239f;
import p603dc.C18088c;
import p637f8.C18415a;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;
import p881t8.C23301b;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingFragment extends BaseActivityFragment {
    private C8237d adapter;
    private ViewDataBinding binding;
    private DialogFlowViewModel dialogFlowViewModel;
    private DownloadingViewModel downloadingViewModel;
    private Handler handler;
    private LinearLayoutManager layoutManager;
    private Loader loader;
    private RecyclerView recyclerView;
    private C18415a structureController;

    /* JADX INFO: renamed from: com.apple.android.music.download.fragment.DownloadingFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12364a extends C9447p.d {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ColorDrawable f44261d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Drawable f44262e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f44263f;

        public C12364a(ColorDrawable colorDrawable, Drawable drawable, int i10) {
            this.f44261d = colorDrawable;
            this.f44262e = drawable;
            this.f44263f = i10;
        }

        @Override // androidx.recyclerview.widget.C9447p.d
        /* JADX INFO: renamed from: g */
        public final int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D) {
            return abstractC9399D.m13514c() != 0 ? 3072 : 0;
        }

        @Override // androidx.recyclerview.widget.C9447p.d
        /* JADX INFO: renamed from: o */
        public final void mo3724o(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, float f10, float f11, int i10, boolean z10) {
            int left;
            int left2;
            View view = abstractC9399D.f33718a;
            if (i10 == 1) {
                int bottom = view.getBottom() - view.getTop();
                ColorDrawable colorDrawable = this.f44261d;
                if (z10) {
                    colorDrawable.setColor(recyclerView.getContext().getResources().getColor(R.color.color_primary));
                    if (f10 < 0.0f) {
                        colorDrawable.setBounds(view.getRight() + ((int) f10), view.getTop(), view.getRight(), view.getBottom());
                    } else {
                        colorDrawable.setBounds(view.getLeft(), view.getTop(), view.getLeft() + ((int) f10), view.getBottom());
                    }
                } else {
                    colorDrawable.setBounds(0, 0, 0, 0);
                }
                colorDrawable.draw(canvas);
                Drawable drawable = this.f44262e;
                if (z10) {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicWidth2 = drawable.getIntrinsicWidth();
                    int iM2560a = C1491f.m2560a(bottom, intrinsicWidth2, 2, view.getTop());
                    int i11 = intrinsicWidth2 + iM2560a;
                    int i12 = this.f44263f;
                    if (f10 < 0.0f) {
                        left = (view.getRight() - i12) - intrinsicWidth;
                        left2 = view.getRight() - i12;
                    } else {
                        left = view.getLeft() + i12;
                        left2 = view.getLeft() + i12 + intrinsicWidth;
                    }
                    drawable.setBounds(left, iM2560a, left2, i11);
                } else {
                    drawable.setBounds(0, 0, 0, 0);
                }
                drawable.draw(canvas);
            }
            super.mo3724o(canvas, recyclerView, abstractC9399D, f10, f11, i10, z10);
        }

        @Override // androidx.recyclerview.widget.C9447p.d
        /* JADX INFO: renamed from: q */
        public final boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.C9447p.d
        /* JADX INFO: renamed from: t */
        public final void mo3726t(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            int iM13514c = abstractC9399D.m13514c();
            if (iM13514c > 0) {
                DownloadingFragment.this.downloadingViewModel.onSwiped(iM13514c, abstractC9399D.f33722e);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.fragment.DownloadingFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12365b extends C8237d {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: e */
        public final long mo194e(int i10) {
            CollectionItemView itemAtIndex;
            InterfaceC8239f interfaceC8239f = this.f28603d;
            if (interfaceC8239f == null || (itemAtIndex = interfaceC8239f.getItemAtIndex(i10)) == null) {
                return -1L;
            }
            return itemAtIndex.getPersistentId();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.fragment.DownloadingFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12366c extends C22245W2 {

        /* JADX INFO: renamed from: b */
        public C12367d f44265b;

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: f */
        public final InterfaceC11571R0 mo15248f(Context context, InterfaceC8239f interfaceC8239f) {
            return this.f44265b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.fragment.DownloadingFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C12367d extends C11931r {

        /* JADX INFO: renamed from: T */
        public final C12174w0 f44266T;

        public C12367d(C12174w0 c12174w0) {
            super(DownloadingFragment.this.getContext(), null);
            this.f44266T = c12174w0;
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: s */
        public final boolean mo15846s(int i10, View view, CollectionItemView collectionItemView) {
            return false;
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: z */
        public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
            if (this.f44266T.mo7344f(i10) != 2) {
                return;
            }
            if (C12357a.m16317m() || !C12357a.m16316l()) {
                C12357a.m16322r();
            } else {
                C12357a.m16320p();
            }
            DownloadingFragment downloadingFragment = DownloadingFragment.this;
            if (downloadingFragment.adapter.mo8627d() > 0) {
                downloadingFragment.adapter.m13534h(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void backToApp() {
        this.handler.removeCallbacksAndMessages(null);
        if (C12357a.m16310f() != null) {
            C18088c.m24077d("DF", "DF:Finish:" + C12357a.m16310f().name(), true);
        }
        finish();
    }

    private void loadDownloadingData() {
        final C12360f c12360f = new C12360f();
        c12360f.f44260c = null;
        C12365b c12365b = new C12365b(getContext(), null, c12360f, null);
        this.adapter = c12365b;
        c12365b.m13539u(true);
        this.recyclerView.setAdapter(this.adapter);
        this.structureController = new C18415a(this.adapter, this.recyclerView.getLayoutManager(), null);
        this.downloadingViewModel.showLoader.observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    DownloadingFragment.this.loader.m16163e(true);
                } else {
                    DownloadingFragment.this.loader.m16160b();
                }
            }
        });
        this.downloadingViewModel.goBack.observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    DownloadingFragment.this.backToApp();
                }
            }
        });
        this.downloadingViewModel.dataSourceMutableLiveData.observe(getViewLifecycleOwner(), new InterfaceC9141K<C12174w0>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C12174w0 c12174w0) {
                C8237d c8237d = DownloadingFragment.this.adapter;
                DownloadingFragment downloadingFragment = DownloadingFragment.this;
                C12366c c12366c = new C12366c();
                c12366c.f44265b = downloadingFragment.new C12367d(c12174w0);
                c8237d.f28611l = c12366c;
                c12360f.f44260c = c12174w0;
                DownloadingFragment.this.structureController.mo24572g(c12174w0, true);
            }
        });
        this.downloadingViewModel.loadDownloadingData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public boolean onBackPressed() {
        this.handler.removeCallbacksAndMessages(null);
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11697x();
            RecyclerView.AbstractC9413n layoutManager = this.recyclerView.getLayoutManager();
            this.recyclerView.setLayoutManager(null);
            this.recyclerView.getRecycledViewPool().mo13608a();
            this.recyclerView.setLayoutManager(layoutManager);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler();
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(DownloadingViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.downloadingViewModel = (DownloadingViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC9033t owner = requireActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(DialogFlowViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.dialogFlowViewModel = (DialogFlowViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.fragment_downloading, viewGroup, false, C8878g.f31039b);
        this.binding = viewDataBindingM11715d;
        View view = viewDataBindingM11715d.f31017d;
        this.recyclerView = (RecyclerView) view.findViewById(R.id.downloading_recyclerview);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        this.layoutManager = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        new C9447p(new C12364a(new ColorDrawable(), requireContext().getDrawable(R.drawable.actionitem_delete), (int) getResources().getDimension(R.dimen.default_padding))).m13752i(this.recyclerView);
        this.loader = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        loadDownloadingData();
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        this.handler.removeCallbacksAndMessages(null);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return;
        }
        this.dialogFlowViewModel.notifyPromptMessage(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_positive_option) {
            ActivityC9033t activity = getActivity();
            C12357a c12357a = C12357a.f44236a;
            if (activity != null) {
                ArrayList arrayList = new ArrayList();
                Resources resources = activity.getResources();
                if (resources != null) {
                    arrayList.add(new C11378b.d(resources.getString(R.string.cancel_all__btn_title), new ViewOnClickListenerC11373X(1)));
                    arrayList.add(new C11378b.d(resources.getString(R.string.cancel_dismiss_btn_title), null));
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        baseActivity.m15648n0(resources.getString(R.string.download_cancel_all_dialog_title), arrayList, resources.getString(R.string.download_cancel_all_dialog_message));
                    }
                }
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStart() {
        super.onStart();
        this.downloadingViewModel.tryRegisterDownloadListener();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return;
        }
        this.dialogFlowViewModel.notifyPromptMessage(getString(R.string.downloading));
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment instanceof DialogHostFragment) {
            DialogHostFragment dialogHostFragment = (DialogHostFragment) parentFragment;
            dialogHostFragment.m15256d1().notifyNegativeOptionDrawable(requireContext().getDrawable(R.drawable.ic_arrow_back));
            dialogHostFragment.m15256d1().notifyPositiveOptionDrawable(requireContext().getDrawable(R.drawable.ic_close));
        }
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
