package com.apple.android.music.common.views;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.bottomsheet.C17563c;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0099e;
import p075D9.ViewOnClickListenerC0825b;
import p298O4.C4347D;
import p377S.C5546M0;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22699w3;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/views/EmojiSearchFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiSearchFragment extends C17563c {

    /* JADX INFO: renamed from: a */
    public AbstractC22699w3 f43496a;

    /* JADX INFO: renamed from: b */
    public C12118X f43497b;

    /* JADX INFO: renamed from: c */
    public final String f43498c = EmojiSearchFragment.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public final C9163d0 f43499d;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC12067a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CustomSearchView f43500a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EmojiSearchFragment f43501b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f43502c;

        public ViewTreeObserverOnGlobalLayoutListenerC12067a(CustomSearchView customSearchView, EmojiSearchFragment emojiSearchFragment, View view) {
            this.f43500a = customSearchView;
            this.f43501b = emojiSearchFragment;
            this.f43502c = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            CustomSearchView customSearchView = this.f43500a;
            customSearchView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            final EmojiSearchFragment emojiSearchFragment = this.f43501b;
            ActivityC9033t activity = emojiSearchFragment.getActivity();
            C19981l.m26522d(activity);
            Object systemService = activity.getSystemService("input_method");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(customSearchView, 1);
            customSearchView.requestFocus();
            customSearchView.setEditTextFocusChangeListener(new ViewOnFocusChangeListenerC12104U(emojiSearchFragment, 0));
            this.f43502c.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.apple.android.music.common.views.V
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    View view2;
                    View view3;
                    C19981l.m26525g(view, "<unused var>");
                    C19981l.m26525g(windowInsets, "windowInsets");
                    boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
                    EmojiSearchFragment emojiSearchFragment2 = emojiSearchFragment;
                    if (zIsVisible) {
                        int i10 = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
                        AbstractC22699w3 abstractC22699w3 = emojiSearchFragment2.f43496a;
                        if (abstractC22699w3 != null && (view3 = abstractC22699w3.f31017d) != null) {
                            view3.setPadding(0, 0, 0, i10);
                            return windowInsets;
                        }
                    } else {
                        int i11 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
                        AbstractC22699w3 abstractC22699w4 = emojiSearchFragment2.f43496a;
                        if (abstractC22699w4 != null && (view2 = abstractC22699w4.f31017d) != null) {
                            view2.setPadding(0, 0, 0, i11);
                        }
                    }
                    return windowInsets;
                }
            });
            Dialog dialog = emojiSearchFragment.getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            C19981l.m26522d(window);
            window.setDecorFitsSystemWindows(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12068b implements SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.InterfaceC8641m {
        public C12068b() {
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.InterfaceC8641m
        public final boolean onQueryTextChange(String str) {
            EmojiSearchFragment emojiSearchFragment = EmojiSearchFragment.this;
            if (str != null && str.length() != 0) {
                ((EmojiKeyboardViewModel) emojiSearchFragment.f43499d.getValue()).getEmojisByText(str);
                return false;
            }
            C12118X c12118x = emojiSearchFragment.f43497b;
            if (c12118x == null) {
                C19981l.m26531m("adapter");
                throw null;
            }
            c12118x.f43745e = null;
            c12118x.m13533g();
            return false;
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.InterfaceC8641m
        public final boolean onQueryTextSubmit(String str) {
            String str2 = EmojiSearchFragment.this.f43498c;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12069c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0099e f43504a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12069c(C0099e c0099e) {
            super(0);
            this.f43504a = c0099e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43504a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12070d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43505a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12070d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43505a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43505a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12071e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43506a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12071e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43506a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43506a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiSearchFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12072f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f43508b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12072f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43508b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43508b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = EmojiSearchFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public EmojiSearchFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12069c(new C0099e(this, 5)));
        this.f43499d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(EmojiKeyboardViewModel.class), new C12070d(interfaceC8534kM11030a), new C12071e(interfaceC8534kM11030a), new C12072f(interfaceC8534kM11030a));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogResizeTheme;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        C19981l.m26522d(context);
        DialogC11724v dialogC11724v = new DialogC11724v(context, R.style.BottomSheetDialogResizeTheme);
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        setStyle(0, R.style.BottomSheetDialogResizeTheme);
        return dialogC11724v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        C19981l.m26525g(inflater, "inflater");
        int i10 = AbstractC22699w3.f75443Y;
        this.f43496a = (AbstractC22699w3) ViewDataBinding.m11680w(inflater, R.layout.emojikeyboard_search, viewGroup, true, C8878g.f31039b);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C9163d0 c9163d0 = this.f43499d;
        ((EmojiKeyboardViewModel) c9163d0.getValue()).getEmojiKeysLiveData().observe(getViewLifecycleOwner(), new EmojiSearchFragment$sam$androidx_lifecycle_Observer$0(new C5546M0(new EmojiKeyboardEpoxyController(contextRequireContext, (EmojiKeyboardViewModel) c9163d0.getValue()), 9)));
        ((EmojiKeyboardViewModel) c9163d0.getValue()).getOnEmojiKeySearchLiveData().observe(getViewLifecycleOwner(), new EmojiSearchFragment$sam$androidx_lifecycle_Observer$0(new C4347D(this, 5)));
        AbstractC22699w3 abstractC22699w3 = this.f43496a;
        if (abstractC22699w3 != null && (view = abstractC22699w3.f31017d) != null) {
            view.setOnClickListener(new ViewOnClickListenerC0825b(this, 2));
        }
        AbstractC22699w3 abstractC22699w4 = this.f43496a;
        C19981l.m26522d(abstractC22699w4);
        View view2 = abstractC22699w4.f31017d;
        C19981l.m26524f(view2, "getRoot(...)");
        return view2;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        ExtensionsKt.m19317w(this);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.emoji_search_result);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        C12118X c12118x = new C12118X((EmojiKeyboardViewModel) this.f43499d.getValue());
        this.f43497b = c12118x;
        recyclerView.setAdapter(c12118x);
        View viewFindViewById = view.findViewById(R.id.searchview);
        C19981l.m26524f(viewFindViewById, "findViewById(...)");
        CustomSearchView customSearchView = (CustomSearchView) viewFindViewById;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        editText.setTextColor(getResources().getColor(R.color.label_color));
        editText.setHintTextColor(getResources().getColor(R.color.label_color));
        customSearchView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC12067a(customSearchView, this, view));
        customSearchView.setOnQueryTextListener(new C12068b());
    }
}
