package com.apple.android.music.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import kotlin.Metadata;
import p338q8.S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/I;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f40467c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S3 f40468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40469b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N5.B f40470a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(N5.B b10) {
            super(0);
            this.f40470a = b10;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f40470a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40471a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p020ai.k kVar) {
            super(0);
            this.f40471a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f40471a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40472a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f40472a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40472a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40474b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40474b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40474b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = I.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public I() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new a(new N5.B(this, 5)));
        this.f40469b = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ReactionsViewModel.class), new b(kVarA), new c(kVarA), new d(kVarA));
    }

    public final ReactionsViewModel d1() {
        return (ReactionsViewModel) this.f40469b.getValue();
    }

    public final void e1(int i10, CollabReactionsEpoxyController collabReactionsEpoxyController) {
        if (i10 == 0) {
            collabReactionsEpoxyController.setData(d1().getAllReactions());
            return;
        }
        String str = (String) p042bi.v.e0(i10 - 1, d1().getReactionList());
        if (str == null || !d1().getReactionToListMap().containsKey(str)) {
            return;
        }
        collabReactionsEpoxyController.setData(d1().getReactionToListMap().get(str));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        int i10 = S3.f71068Y;
        this.f40468a = (S3) ViewDataBinding.w(inflater, R.layout.epoxy_recyclerview_layout, viewGroup, true, androidx.databinding.g.f30585b);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        CollabReactionsEpoxyController collabReactionsEpoxyController = new CollabReactionsEpoxyController(activityC2871tRequireActivity, d1());
        S3 s10 = this.f40468a;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        s10.f71069X.setController(collabReactionsEpoxyController);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("position")) : null;
        if (numValueOf != null) {
            e1(numValueOf.intValue(), collabReactionsEpoxyController);
        }
        d1().getCollabPageLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new Y9.g(this, 2, collabReactionsEpoxyController)));
        S3 s11 = this.f40468a;
        if (s11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = s11.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }
}
