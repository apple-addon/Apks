package com.apple.android.music.common.views;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Metadata;
import p338q8.AbstractC6174w3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/EmojiSearchFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiSearchFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC6174w3 f42298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X f42299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42300c = EmojiSearchFragment.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42301d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CustomSearchView f42302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EmojiSearchFragment f42303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f42304c;

        public a(CustomSearchView customSearchView, EmojiSearchFragment emojiSearchFragment, View view) {
            this.f42302a = customSearchView;
            this.f42303b = emojiSearchFragment;
            this.f42304c = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            CustomSearchView customSearchView = this.f42302a;
            customSearchView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            final EmojiSearchFragment emojiSearchFragment = this.f42303b;
            ActivityC2871t activity = emojiSearchFragment.getActivity();
            kotlin.jvm.internal.l.d(activity);
            Object systemService = activity.getSystemService("input_method");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(customSearchView, 1);
            customSearchView.requestFocus();
            customSearchView.setEditTextFocusChangeListener(new U(emojiSearchFragment, 0));
            this.f42304c.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.apple.android.music.common.views.V
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    View view2;
                    View view3;
                    kotlin.jvm.internal.l.g(view, "<unused var>");
                    kotlin.jvm.internal.l.g(windowInsets, "windowInsets");
                    boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
                    EmojiSearchFragment emojiSearchFragment2 = emojiSearchFragment;
                    if (zIsVisible) {
                        int i10 = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
                        AbstractC6174w3 abstractC6174w3 = emojiSearchFragment2.f42298a;
                        if (abstractC6174w3 != null && (view3 = abstractC6174w3.f30564d) != null) {
                            view3.setPadding(0, 0, 0, i10);
                            return windowInsets;
                        }
                    } else {
                        int i11 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
                        AbstractC6174w3 abstractC6174w4 = emojiSearchFragment2.f42298a;
                        if (abstractC6174w4 != null && (view2 = abstractC6174w4.f30564d) != null) {
                            view2.setPadding(0, 0, 0, i11);
                        }
                    }
                    return windowInsets;
                }
            });
            Dialog dialog = emojiSearchFragment.getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            kotlin.jvm.internal.l.d(window);
            window.setDecorFitsSystemWindows(false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m {
        public b() {
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m
        public final boolean onQueryTextChange(String str) {
            EmojiSearchFragment emojiSearchFragment = EmojiSearchFragment.this;
            if (str != null && str.length() != 0) {
                ((EmojiKeyboardViewModel) emojiSearchFragment.f42301d.getValue()).getEmojisByText(str);
                return false;
            }
            X x10 = emojiSearchFragment.f42299b;
            if (x10 == null) {
                kotlin.jvm.internal.l.m("adapter");
                throw null;
            }
            x10.f42541e = null;
            x10.g();
            return false;
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m
        public final boolean onQueryTextSubmit(String str) {
            String str2 = EmojiSearchFragment.this.f42300c;
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Aa.e f42306a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Aa.e eVar) {
            super(0);
            this.f42306a = eVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f42306a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42307a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f42307a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f42307a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42308a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f42308a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42308a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42310b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f42310b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42310b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = EmojiSearchFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public EmojiSearchFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new Aa.e(this, 5)));
        this.f42301d = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(EmojiKeyboardViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogResizeTheme;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        kotlin.jvm.internal.l.d(context);
        DialogC3430v dialogC3430v = new DialogC3430v(context, R.style.BottomSheetDialogResizeTheme);
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        setStyle(0, R.style.BottomSheetDialogResizeTheme);
        return dialogC3430v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        int i10 = AbstractC6174w3.f73735Y;
        this.f42298a = (AbstractC6174w3) ViewDataBinding.w(inflater, R.layout.emojikeyboard_search, viewGroup, true, androidx.databinding.g.f30585b);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        androidx.lifecycle.d0 d0Var = this.f42301d;
        ((EmojiKeyboardViewModel) d0Var.getValue()).getEmojiKeysLiveData().observe(getViewLifecycleOwner(), new EmojiSearchFragment$sam$androidx_lifecycle_Observer$0(new S.M0(new EmojiKeyboardEpoxyController(contextRequireContext, (EmojiKeyboardViewModel) d0Var.getValue()), 9)));
        ((EmojiKeyboardViewModel) d0Var.getValue()).getOnEmojiKeySearchLiveData().observe(getViewLifecycleOwner(), new EmojiSearchFragment$sam$androidx_lifecycle_Observer$0(new O4.D(this, 5)));
        AbstractC6174w3 abstractC6174w3 = this.f42298a;
        if (abstractC6174w3 != null && (view = abstractC6174w3.f30564d) != null) {
            view.setOnClickListener(new D9.b(this, 2));
        }
        AbstractC6174w3 abstractC6174w4 = this.f42298a;
        kotlin.jvm.internal.l.d(abstractC6174w4);
        View view2 = abstractC6174w4.f30564d;
        kotlin.jvm.internal.l.f(view2, "getRoot(...)");
        return view2;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        ExtensionsKt.w(this);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.emoji_search_result);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        X x10 = new X((EmojiKeyboardViewModel) this.f42301d.getValue());
        this.f42299b = x10;
        recyclerView.setAdapter(x10);
        View viewFindViewById = view.findViewById(R.id.searchview);
        kotlin.jvm.internal.l.f(viewFindViewById, "findViewById(...)");
        CustomSearchView customSearchView = (CustomSearchView) viewFindViewById;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        editText.setTextColor(getResources().getColor(R.color.label_color));
        editText.setHintTextColor(getResources().getColor(R.color.label_color));
        customSearchView.getViewTreeObserver().addOnGlobalLayoutListener(new a(customSearchView, this, view));
        customSearchView.setOnQueryTextListener(new b());
    }
}
