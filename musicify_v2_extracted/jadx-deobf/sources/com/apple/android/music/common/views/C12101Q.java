package com.apple.android.music.common.views;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.GridLayoutManager;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p067D1.C0753h;
import p424U5.C6623G;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22631s3;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/views/Q;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C12101Q extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43652a;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0319i f43653a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0319i c0319i) {
            super(0);
            this.f43653a = c0319i;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43653a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43654a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43654a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43654a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43655a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43655a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43655a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f43657b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43657b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43657b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = C12101Q.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public C12101Q() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new a(new C0319i(this, 3)));
        this.f43652a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(EmojiKeyboardViewModel.class), new b(interfaceC8534kM11030a), new c(interfaceC8534kM11030a), new d(interfaceC8534kM11030a));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 3;
        C19981l.m26525g(inflater, "inflater");
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("groupId")) : null;
        C9163d0 c9163d0 = this.f43652a;
        EmojiKeyboardViewModel emojiKeyboardViewModel = (EmojiKeyboardViewModel) c9163d0.getValue();
        C19981l.m26522d(numValueOf);
        emojiKeyboardViewModel.getEmojisByGroupId(numValueOf.intValue());
        int i11 = AbstractC22631s3.f75124Y;
        AbstractC22631s3 abstractC22631s3 = (AbstractC22631s3) ViewDataBinding.m11680w(inflater, R.layout.emojicategories_fragment, viewGroup, true, C8878g.f31039b);
        C19981l.m26524f(abstractC22631s3, "inflate(...)");
        View view = abstractC22631s3.f31017d;
        CustomTextView customTextView = (CustomTextView) view.findViewById(R.id.empty_view);
        if (numValueOf.intValue() == 0) {
            customTextView.setText(R.string.no_recent_emojis);
        } else {
            customTextView.setText(R.string.no_emojis);
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        EmojiKeyboardEpoxyController emojiKeyboardEpoxyController = new EmojiKeyboardEpoxyController(contextRequireContext, (EmojiKeyboardViewModel) c9163d0.getValue());
        ((EmojiKeyboardViewModel) c9163d0.getValue()).getEmojiKeysLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C0753h(customTextView, i10, emojiKeyboardEpoxyController)));
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(8);
        EpoxyRecyclerView epoxyRecyclerView = abstractC22631s3.f75125X;
        epoxyRecyclerView.setLayoutManager(gridLayoutManager);
        epoxyRecyclerView.setController(emojiKeyboardEpoxyController);
        ((EmojiKeyboardViewModel) c9163d0.getValue()).getOnEmojiKeyVariationSelectedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new C6623G(this, 3)));
        return view;
    }
}
