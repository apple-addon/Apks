package com.apple.android.music.common.actionsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/actionsheet/S;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S extends DialogFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f40853j = S.class.getName().concat(".BUNDLE_KEY_SHARE_ITEM");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f40854k = S.class.getName().concat(".BUNDLE_KEY_SHARE_DESTINATION");
    public static final String l = S.class.getName().concat(".BUNDLE_KEY_SHARE_LYRICS");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f40855x = S.class.getName().concat(".BUNDLE_KEY_SHARE_LYRICS_URL");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ah.b f40856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CollectionItemView f40858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CollectionItemView f40859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f40860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f40861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f40862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData<Boolean> f40863h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return S.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f40865a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f40865a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40865a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40866a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f40866a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40866a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40867a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40867a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40867a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40869b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f40869b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40869b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = S.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public S() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f40857b = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ShareSheetViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
        this.f40863h = new MutableLiveData<>();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(f40853j);
            CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
            if (collectionItemView == null) {
                throw new IllegalArgumentException("You MUST pass in a CollectionItemView to share through this fragment's arguments Bundle! Use BUNDLE_KEY_SHARE_ITEM");
            }
            this.f40858c = collectionItemView;
            Serializable serializable2 = arguments.getSerializable(f40854k);
            CollectionItemView collectionItemView2 = serializable2 instanceof CollectionItemView ? (CollectionItemView) serializable2 : null;
            if (collectionItemView2 == null) {
                throw new IllegalArgumentException("You MUST pass in a CollectionItemView representing the sharing destination through this fragment's arguments Bundle! Use BUNDLE_KEY_SHARE_DESTINATION");
            }
            this.f40859d = collectionItemView2;
            this.f40860e = arguments.getStringArray(l);
            this.f40861f = arguments.getString(f40855x);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(14);
        }
        View viewInflate = inflater.inflate(R.layout.dialog_share_story_loader, viewGroup, false);
        CollectionItemView collectionItemView = this.f40858c;
        androidx.lifecycle.d0 d0Var = this.f40857b;
        if (collectionItemView != null) {
            ShareSheetViewModel shareSheetViewModel = (ShareSheetViewModel) d0Var.getValue();
            CollectionItemView collectionItemView2 = this.f40858c;
            if (collectionItemView2 == null) {
                kotlin.jvm.internal.l.m("itemToShare");
                throw null;
            }
            CollectionItemView collectionItemView3 = this.f40859d;
            if (collectionItemView3 == null) {
                kotlin.jvm.internal.l.m("shareOptionItem");
                throw null;
            }
            shareSheetViewModel.setShareItemDetails(collectionItemView2, collectionItemView3, this.f40860e, this.f40861f);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        ((ShareSheetViewModel) d0Var.getValue()).getIntentObservable().observe(getViewLifecycleOwner(), new com.apple.android.music.collection.mediaapi.viewmodel.u(this, 2));
        this.f40856a = ((ShareSheetViewModel) d0Var.getValue()).subscribeToSharePlatformIntent();
        CustomTextView customTextView = (CustomTextView) viewInflate.findViewById(R.id.btn_cancel);
        if (customTextView != null) {
            customTextView.setOnClickListener(new Q(this, 0));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        super.onDismiss(dialog);
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        this.f40863h.setValue(Boolean.valueOf(!this.f40862g));
    }
}
