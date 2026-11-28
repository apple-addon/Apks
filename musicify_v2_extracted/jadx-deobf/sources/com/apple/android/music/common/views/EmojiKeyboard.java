package com.apple.android.music.common.views;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnFocusChangeListenerC10832K1;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.player.fragment.DialogInterfaceOnCancelListenerC13660A0;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.bottomsheet.C17563c;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p006A6.C0081g;
import p116F7.C1335r;
import p298O4.C4345B;
import p558b0.C9631Q1;
import p567b9.C9892m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22665u3;
import p865s3.AbstractC23015a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/views/EmojiKeyboard;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiKeyboard extends C17563c {

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43485a;

    /* JADX INFO: renamed from: b */
    public EmojiBar f43486b;

    /* JADX INFO: renamed from: c */
    public DialogInterfaceOnCancelListenerC13660A0 f43487c;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiKeyboard$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC12062a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EmojiBar f43488a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EmojiBar f43489b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C12119Y f43490c;

        public RunnableC12062a(EmojiBar emojiBar, EmojiBar emojiBar2, EmojiKeyboard emojiKeyboard, C12119Y c12119y) {
            this.f43488a = emojiBar;
            this.f43489b = emojiBar2;
            this.f43490c = c12119y;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float x10;
            C12119Y c12119y = this.f43490c;
            View view = c12119y.f43748b;
            int width = this.f43488a.getWidth();
            int i10 = width / 2;
            float f10 = i10;
            if (view.getX() < f10) {
                x10 = 0.0f;
            } else {
                x10 = view.getX() > ((float) (C15557f1.m19403g().widthPixels - i10)) ? C15557f1.m19403g().widthPixels - width : view.getX() - f10;
            }
            EmojiBar emojiBar = this.f43489b;
            emojiBar.setX(x10);
            View view2 = c12119y.f43748b;
            emojiBar.setY(view2.getBottom() + (view2.getHeight() / 2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiKeyboard$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12063b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4345B f43491a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12063b(C4345B c4345b) {
            super(0);
            this.f43491a = c4345b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43491a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiKeyboard$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12064c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43492a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12064c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43492a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43492a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiKeyboard$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12065d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43493a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12065d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43493a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43493a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EmojiKeyboard$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12066e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f43495b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12066e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43495b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43495b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = EmojiKeyboard.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public EmojiKeyboard() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12063b(new C4345B(this, 7)));
        this.f43485a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(EmojiKeyboardViewModel.class), new C12064c(interfaceC8534kM11030a), new C12065d(interfaceC8534kM11030a), new C12066e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final EmojiKeyboardViewModel m16126d1() {
        return (EmojiKeyboardViewModel) this.f43485a.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m16127e1(AbstractC22665u3 abstractC22665u3) {
        new EmojiSearchFragment().show(getChildFragmentManager(), "emojiSearch");
        if (this.f43486b != null) {
            View view = abstractC22665u3.f31017d;
            C19981l.m26523e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).removeView(this.f43486b);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        super.onCancel(dialog);
        DialogInterfaceOnCancelListenerC13660A0 dialogInterfaceOnCancelListenerC13660A0 = this.f43487c;
        if (dialogInterfaceOnCancelListenerC13660A0 != null) {
            dialogInterfaceOnCancelListenerC13660A0.onCancel(dialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        C19981l.m26522d(context);
        DialogC11724v dialogC11724v = new DialogC11724v(context, R.style.BottomSheetDialogTheme);
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        return dialogC11724v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 1;
        C19981l.m26525g(inflater, "inflater");
        m16126d1().getEmojiCategories();
        int i11 = AbstractC22665u3.f75311b0;
        final AbstractC22665u3 abstractC22665u3 = (AbstractC22665u3) ViewDataBinding.m11680w(inflater, R.layout.emojikeyboard_layout, viewGroup, true, C8878g.f31039b);
        C19981l.m26524f(abstractC22665u3, "inflate(...)");
        ViewPager2 viewpager = abstractC22665u3.f75315a0;
        C19981l.m26524f(viewpager, "viewpager");
        TabLayout tabLayout = abstractC22665u3.f75314Z;
        C19981l.m26524f(tabLayout, "tabLayout");
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
        AbstractC9187u lifecycle = getLifecycle();
        C19981l.m26524f(lifecycle, "<get-lifecycle>(...)");
        viewpager.setAdapter(new C12122a0(childFragmentManager, lifecycle, m16126d1()));
        viewpager.m13906d(1, false);
        m16126d1().getEmojiMainCategoriesLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C9892m(new C17681c(tabLayout, viewpager, true, new C0081g(this, 5)), i10)));
        CustomSearchView customSearchView = abstractC22665u3.f75313Y;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        editText.setTextColor(getResources().getColor(R.color.label_color));
        editText.setHintTextColor(getResources().getColor(R.color.label_color));
        customSearchView.setEditTextFocusChangeListener(new ViewOnFocusChangeListenerC10832K1(this, i10, abstractC22665u3));
        customSearchView.setOnClickListener(new ViewOnClickListenerC12102S(this, 0, abstractC22665u3));
        m16126d1().getOnEmojiKeySelectedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C1335r(this, 7)));
        m16126d1().getOnEmojiLongPressedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.views.T
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C12119Y c12119y = (C12119Y) obj;
                EmojiKeyboard emojiKeyboard = this.f43675a;
                EmojiBar emojiBar = emojiKeyboard.f43486b;
                AbstractC22665u3 abstractC22665u4 = abstractC22665u3;
                View view = abstractC22665u4.f31017d;
                if (emojiBar != null) {
                    C19981l.m26523e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) view).removeView(emojiKeyboard.f43486b);
                }
                Context context = emojiKeyboard.getContext();
                C19981l.m26522d(context);
                EmojiBar emojiBar2 = new EmojiBar(context);
                emojiBar2.f48390g = false;
                emojiKeyboard.f43486b = emojiBar2;
                List<Emoji> variationList = c12119y.f43747a.getVariationList();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(variationList, 10));
                Iterator<T> it = variationList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Emoji) it.next()).getEmojiInUnicode());
                }
                emojiBar2.setEmojis((String[]) arrayList.toArray(new String[0]));
                emojiBar2.getOnEmojiBarEmojiSelectedLiveData().observe(emojiKeyboard.getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C9631Q1(emojiKeyboard, abstractC22665u4, emojiBar2, 1)));
                C19981l.m26523e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).addView(emojiBar2);
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(emojiBar2, new EmojiKeyboard.RunnableC12062a(emojiBar2, emojiBar2, emojiKeyboard, c12119y));
                return Unit.f64582a;
            }
        }));
        View view = abstractC22665u3.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        Dialog dialog = getDialog();
        C19981l.m26522d(dialog);
        Window window = dialog.getWindow();
        C19981l.m26522d(window);
        window.setLayout(window.getAttributes().width, (C15557f1.m19403g().heightPixels * 2) / 5);
        window.setGravity(80);
        super.onResume();
    }
}
