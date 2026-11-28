package com.apple.android.music.common.views;

import Ba.C0966i;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.GridLayoutManager;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import kotlin.Metadata;
import p338q8.AbstractC6106s3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/Q;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42451a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0966i f42452a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0966i c0966i) {
            super(0);
            this.f42452a = c0966i;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f42452a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42453a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p020ai.k kVar) {
            super(0);
            this.f42453a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f42453a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42454a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f42454a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42454a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42456b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f42456b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f42456b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = Q.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public Q() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new a(new C0966i(this, 3)));
        this.f42451a = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(EmojiKeyboardViewModel.class), new b(kVarA), new c(kVarA), new d(kVarA));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 3;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("groupId")) : null;
        androidx.lifecycle.d0 d0Var = this.f42451a;
        EmojiKeyboardViewModel emojiKeyboardViewModel = (EmojiKeyboardViewModel) d0Var.getValue();
        kotlin.jvm.internal.l.d(numValueOf);
        emojiKeyboardViewModel.getEmojisByGroupId(numValueOf.intValue());
        int i11 = AbstractC6106s3.f73416Y;
        AbstractC6106s3 abstractC6106s3 = (AbstractC6106s3) ViewDataBinding.w(inflater, R.layout.emojicategories_fragment, viewGroup, true, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(abstractC6106s3, "inflate(...)");
        View view = abstractC6106s3.f30564d;
        CustomTextView customTextView = (CustomTextView) view.findViewById(R.id.empty_view);
        if (numValueOf.intValue() == 0) {
            customTextView.setText(R.string.no_recent_emojis);
        } else {
            customTextView.setText(R.string.no_emojis);
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        EmojiKeyboardEpoxyController emojiKeyboardEpoxyController = new EmojiKeyboardEpoxyController(contextRequireContext, (EmojiKeyboardViewModel) d0Var.getValue());
        ((EmojiKeyboardViewModel) d0Var.getValue()).getEmojiKeysLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new D1.h(customTextView, i10, emojiKeyboardEpoxyController)));
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(8);
        EpoxyRecyclerView epoxyRecyclerView = abstractC6106s3.f73417X;
        epoxyRecyclerView.setLayoutManager(gridLayoutManager);
        epoxyRecyclerView.setController(emojiKeyboardEpoxyController);
        ((EmojiKeyboardViewModel) d0Var.getValue()).getOnEmojiKeyVariationSelectedLiveData().observe(getViewLifecycleOwner(), new EmojiKeyboard$sam$androidx_lifecycle_Observer$0(new U5.G(this, 3)));
        return view;
    }
}
