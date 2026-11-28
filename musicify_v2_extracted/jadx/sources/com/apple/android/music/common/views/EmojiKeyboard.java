package com.apple.android.music.common.views;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.K1;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.utils.f1;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p024b0.Q1;
import p033b9.C3099m;
import p338q8.AbstractC6140u3;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/EmojiKeyboard;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboard extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EmojiBar f42288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.player.fragment.A0 f42289c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EmojiBar f42290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EmojiBar f42291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Y f42292c;

        public a(EmojiBar emojiBar, EmojiBar emojiBar2, EmojiKeyboard emojiKeyboard, Y y10) {
            this.f42290a = emojiBar;
            this.f42291b = emojiBar2;
            this.f42292c = y10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float x10;
            Y y10 = this.f42292c;
            View view = y10.f42544b;
            int width = this.f42290a.getWidth();
            int i10 = width / 2;
            float f10 = i10;
            if (view.getX() < f10) {
                x10 = 0.0f;
            } else {
                x10 = view.getX() > ((float) (f1.g().widthPixels - i10)) ? f1.g().widthPixels - width : view.getX() - f10;
            }
            EmojiBar emojiBar = this.f42291b;
            emojiBar.setX(x10);
            View view2 = y10.f42544b;
            emojiBar.setY(view2.getBottom() + (view2.getHeight() / 2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O4.B f42293a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(O4.B b10) {
            super(0);
            this.f42293a = b10;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f42293a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42294a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f42294a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f42294a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42295a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f42295a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42295a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42297b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f42297b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42297b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = EmojiKeyboard.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public EmojiKeyboard() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new O4.B(this, 7)));
        this.f42287a = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(EmojiKeyboardViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public final EmojiKeyboardViewModel d1() {
        return (EmojiKeyboardViewModel) this.f42287a.getValue();
    }

    public final void e1(AbstractC6140u3 abstractC6140u3) {
        new EmojiSearchFragment().show(getChildFragmentManager(), "emojiSearch");
        if (this.f42288b != null) {
            View view = abstractC6140u3.f30564d;
            kotlin.jvm.internal.l.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).removeView(this.f42288b);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        super.onCancel(dialog);
        com.apple.android.music.player.fragment.A0 a10 = this.f42289c;
        if (a10 != null) {
            a10.onCancel(dialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        kotlin.jvm.internal.l.d(context);
        DialogC3430v dialogC3430v = new DialogC3430v(context, R.style.BottomSheetDialogTheme);
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        return dialogC3430v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 1;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        d1().getEmojiCategories();
        int i11 = AbstractC6140u3.f73603b0;
        final AbstractC6140u3 abstractC6140u3 = (AbstractC6140u3) ViewDataBinding.w(inflater, R.layout.emojikeyboard_layout, viewGroup, true, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(abstractC6140u3, "inflate(...)");
        ViewPager2 viewpager = abstractC6140u3.f73607a0;
        kotlin.jvm.internal.l.f(viewpager, "viewpager");
        TabLayout tabLayout = abstractC6140u3.f73606Z;
        kotlin.jvm.internal.l.f(tabLayout, "tabLayout");
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
        AbstractC2922u lifecycle = getLifecycle();
        kotlin.jvm.internal.l.f(lifecycle, "<get-lifecycle>(...)");
        viewpager.setAdapter(new C3529a0(childFragmentManager, lifecycle, d1()));
        viewpager.d(1, false);
        d1().getEmojiMainCategoriesLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C3099m(new com.google.android.material.tabs.c(tabLayout, viewpager, true, new A6.g(this, 5)), i10)));
        CustomSearchView customSearchView = abstractC6140u3.f73605Y;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        editText.setTextColor(getResources().getColor(R.color.label_color));
        editText.setHintTextColor(getResources().getColor(R.color.label_color));
        customSearchView.setEditTextFocusChangeListener(new K1(this, i10, abstractC6140u3));
        customSearchView.setOnClickListener(new S(this, 0, abstractC6140u3));
        d1().getOnEmojiKeySelectedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new F7.r(this, 7)));
        d1().getOnEmojiLongPressedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.views.T
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Y y10 = (Y) obj;
                EmojiKeyboard emojiKeyboard = this.f42473a;
                EmojiBar emojiBar = emojiKeyboard.f42288b;
                AbstractC6140u3 abstractC6140u4 = abstractC6140u3;
                View view = abstractC6140u4.f30564d;
                if (emojiBar != null) {
                    kotlin.jvm.internal.l.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) view).removeView(emojiKeyboard.f42288b);
                }
                Context context = emojiKeyboard.getContext();
                kotlin.jvm.internal.l.d(context);
                EmojiBar emojiBar2 = new EmojiBar(context);
                emojiBar2.f47112g = false;
                emojiKeyboard.f42288b = emojiBar2;
                List<Emoji> variationList = y10.f42543a.getVariationList();
                ArrayList arrayList = new ArrayList(p042bi.p.A(variationList, 10));
                Iterator<T> it = variationList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Emoji) it.next()).getEmojiInUnicode());
                }
                emojiBar2.setEmojis((String[]) arrayList.toArray(new String[0]));
                emojiBar2.getOnEmojiBarEmojiSelectedLiveData().observe(emojiKeyboard.getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new Q1(emojiKeyboard, abstractC6140u4, emojiBar2, 1)));
                kotlin.jvm.internal.l.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).addView(emojiBar2);
                ViewTreeObserverOnPreDrawListenerC6775t.a(emojiBar2, new EmojiKeyboard.a(emojiBar2, emojiBar2, emojiKeyboard, y10));
                return Unit.f62964a;
            }
        }));
        View view = abstractC6140u3.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.d(dialog);
        Window window = dialog.getWindow();
        kotlin.jvm.internal.l.d(window);
        window.setLayout(window.getAttributes().width, (f1.g().heightPixels * 2) / 5);
        window.setGravity(80);
        super.onResume();
    }
}
