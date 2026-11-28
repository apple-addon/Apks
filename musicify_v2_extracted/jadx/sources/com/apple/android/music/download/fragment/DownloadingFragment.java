package com.apple.android.music.download.fragment;

import C3.C0993k;
import G3.f;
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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.K;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.fragments.X;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.w0;
import com.apple.android.music.download.DownloadingViewModel;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingFragment extends BaseActivityFragment {
    private Z6.d adapter;
    private ViewDataBinding binding;
    private DialogFlowViewModel dialogFlowViewModel;
    private DownloadingViewModel downloadingViewModel;
    private Handler handler;
    private LinearLayoutManager layoutManager;
    private Loader loader;
    private RecyclerView recyclerView;
    private p119f8.a structureController;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ColorDrawable f43050d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Drawable f43051e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f43052f;

        public a(ColorDrawable colorDrawable, Drawable drawable, int i10) {
            this.f43050d = colorDrawable;
            this.f43051e = drawable;
            this.f43052f = i10;
        }

        @Override // androidx.recyclerview.widget.p.d
        public final int g(RecyclerView recyclerView, RecyclerView.D d10) {
            return d10.c() != 0 ? 3072 : 0;
        }

        @Override // androidx.recyclerview.widget.p.d
        public final void o(Canvas canvas, RecyclerView recyclerView, RecyclerView.D d10, float f10, float f11, int i10, boolean z10) {
            int left;
            int left2;
            View view = d10.f33215a;
            if (i10 == 1) {
                int bottom = view.getBottom() - view.getTop();
                ColorDrawable colorDrawable = this.f43050d;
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
                Drawable drawable = this.f43051e;
                if (z10) {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicWidth2 = drawable.getIntrinsicWidth();
                    int iA = f.a(bottom, intrinsicWidth2, 2, view.getTop());
                    int i11 = intrinsicWidth2 + iA;
                    int i12 = this.f43052f;
                    if (f10 < 0.0f) {
                        left = (view.getRight() - i12) - intrinsicWidth;
                        left2 = view.getRight() - i12;
                    } else {
                        left = view.getLeft() + i12;
                        left2 = view.getLeft() + i12 + intrinsicWidth;
                    }
                    drawable.setBounds(left, iA, left2, i11);
                } else {
                    drawable.setBounds(0, 0, 0, 0);
                }
                drawable.draw(canvas);
            }
            super.o(canvas, recyclerView, d10, f10, f11, i10, z10);
        }

        @Override // androidx.recyclerview.widget.p.d
        public final boolean q(RecyclerView recyclerView, RecyclerView.D d10, RecyclerView.D d11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.p.d
        public final void t(RecyclerView.D d10, int i10) {
            int iC = d10.c();
            if (iC > 0) {
                DownloadingFragment.this.downloadingViewModel.onSwiped(iC, d10.f33219e);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Z6.d {
        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final long e(int i10) {
            CollectionItemView itemAtIndex;
            Z6.f fVar = this.f28203d;
            if (fVar == null || (itemAtIndex = fVar.getItemAtIndex(i10)) == null) {
                return -1L;
            }
            return itemAtIndex.getPersistentId();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends W2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f43054b;

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final R0 f(Context context, Z6.f fVar) {
            return this.f43054b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final w0 f43055T;

        public d(w0 w0Var) {
            super(DownloadingFragment.this.getContext(), null);
            this.f43055T = w0Var;
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final boolean s(int i10, View view, CollectionItemView collectionItemView) {
            return false;
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int i10, View view, CollectionItemView collectionItemView) {
            if (this.f43055T.f(i10) != 2) {
                return;
            }
            if (com.apple.android.music.download.controller.a.m() || !com.apple.android.music.download.controller.a.l()) {
                com.apple.android.music.download.controller.a.r();
            } else {
                com.apple.android.music.download.controller.a.p();
            }
            DownloadingFragment downloadingFragment = DownloadingFragment.this;
            if (downloadingFragment.adapter.d() > 0) {
                downloadingFragment.adapter.h(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void backToApp() {
        this.handler.removeCallbacksAndMessages(null);
        if (com.apple.android.music.download.controller.a.f() != null) {
            p080dc.c.d("DF", "DF:Finish:" + com.apple.android.music.download.controller.a.f().name(), true);
        }
        finish();
    }

    private void loadDownloadingData() {
        final com.apple.android.music.download.f fVar = new com.apple.android.music.download.f();
        fVar.f43049c = null;
        b bVar = new b(getContext(), null, fVar, null);
        this.adapter = bVar;
        bVar.u(true);
        this.recyclerView.setAdapter(this.adapter);
        this.structureController = new p119f8.a(this.adapter, this.recyclerView.getLayoutManager(), null);
        this.downloadingViewModel.showLoader.observe(getViewLifecycleOwner(), new K<Boolean>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.3
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    DownloadingFragment.this.loader.e(true);
                } else {
                    DownloadingFragment.this.loader.b();
                }
            }
        });
        this.downloadingViewModel.goBack.observe(getViewLifecycleOwner(), new K<Boolean>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    DownloadingFragment.this.backToApp();
                }
            }
        });
        this.downloadingViewModel.dataSourceMutableLiveData.observe(getViewLifecycleOwner(), new K<w0>() { // from class: com.apple.android.music.download.fragment.DownloadingFragment.5
            @Override // androidx.lifecycle.K
            public void onChanged(w0 w0Var) {
                Z6.d dVar = DownloadingFragment.this.adapter;
                DownloadingFragment downloadingFragment = DownloadingFragment.this;
                c cVar = new c();
                cVar.f43054b = downloadingFragment.new d(w0Var);
                dVar.l = cVar;
                fVar.f43049c = w0Var;
                DownloadingFragment.this.structureController.g(w0Var, true);
            }
        });
        this.downloadingViewModel.loadDownloadingData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
        this.handler.removeCallbacksAndMessages(null);
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.x();
            RecyclerView.n layoutManager = this.recyclerView.getLayoutManager();
            this.recyclerView.setLayoutManager(null);
            this.recyclerView.getRecycledViewPool().a();
            this.recyclerView.setLayoutManager(layoutManager);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler();
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        l.g(store, "store");
        l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(DownloadingViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.downloadingViewModel = (DownloadingViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        ActivityC2871t owner = requireActivity();
        l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(DialogFlowViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.dialogFlowViewModel = (DialogFlowViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingD = g.d(layoutInflater, R.layout.fragment_downloading, viewGroup, false, g.f30585b);
        this.binding = viewDataBindingD;
        View view = viewDataBindingD.f30564d;
        this.recyclerView = (RecyclerView) view.findViewById(R.id.downloading_recyclerview);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        this.layoutManager = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        new p(new a(new ColorDrawable(), requireContext().getDrawable(R.drawable.actionitem_delete), (int) getResources().getDimension(R.dimen.default_padding))).i(this.recyclerView);
        this.loader = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        loadDownloadingData();
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        super.onDestroyView();
        this.handler.removeCallbacksAndMessages(null);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return;
        }
        this.dialogFlowViewModel.notifyPromptMessage(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_positive_option) {
            ActivityC2871t activity = getActivity();
            com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
            if (activity != null) {
                ArrayList arrayList = new ArrayList();
                Resources resources = activity.getResources();
                if (resources != null) {
                    arrayList.add(new C3368b.d(resources.getString(R.string.cancel_all__btn_title), new X(1)));
                    arrayList.add(new C3368b.d(resources.getString(R.string.cancel_dismiss_btn_title), null));
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        baseActivity.n0(resources.getString(R.string.download_cancel_all_dialog_title), arrayList, resources.getString(R.string.download_cancel_all_dialog_message));
                    }
                }
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
        super.onStart();
        this.downloadingViewModel.tryRegisterDownloadListener();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return;
        }
        this.dialogFlowViewModel.notifyPromptMessage(getString(R.string.downloading));
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment instanceof DialogHostFragment) {
            DialogHostFragment dialogHostFragment = (DialogHostFragment) parentFragment;
            dialogHostFragment.d1().notifyNegativeOptionDrawable(requireContext().getDrawable(R.drawable.ic_arrow_back));
            dialogHostFragment.d1().notifyPositiveOptionDrawable(requireContext().getDrawable(R.drawable.ic_close));
        }
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b bVar, Object obj) {
    }
}
