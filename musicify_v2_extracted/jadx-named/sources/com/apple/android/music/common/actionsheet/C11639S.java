package com.apple.android.music.common.actionsheet;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11167u;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/S;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11639S extends DialogFragment {

    /* JADX INFO: renamed from: j */
    public static final String f42043j = C11639S.class.getName().concat(".BUNDLE_KEY_SHARE_ITEM");

    /* JADX INFO: renamed from: k */
    public static final String f42044k = C11639S.class.getName().concat(".BUNDLE_KEY_SHARE_DESTINATION");

    /* JADX INFO: renamed from: l */
    public static final String f42045l = C11639S.class.getName().concat(".BUNDLE_KEY_SHARE_LYRICS");

    /* JADX INFO: renamed from: x */
    public static final String f42046x = C11639S.class.getName().concat(".BUNDLE_KEY_SHARE_LYRICS_URL");

    /* JADX INFO: renamed from: a */
    public InterfaceC0136b f42047a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f42048b;

    /* JADX INFO: renamed from: c */
    public CollectionItemView f42049c;

    /* JADX INFO: renamed from: d */
    public CollectionItemView f42050d;

    /* JADX INFO: renamed from: e */
    public String[] f42051e;

    /* JADX INFO: renamed from: f */
    public String f42052f;

    /* JADX INFO: renamed from: g */
    public boolean f42053g;

    /* JADX INFO: renamed from: h */
    public final MutableLiveData<Boolean> f42054h;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C11639S.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a f42056a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f42056a = aVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42056a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42057a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42057a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42057a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42058a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42058a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42058a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.S$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42060b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42060b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42060b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = C11639S.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public C11639S() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new b(new a()));
        this.f42048b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ShareSheetViewModel.class), new c(interfaceC8534kM11030a), new d(interfaceC8534kM11030a), new e(interfaceC8534kM11030a));
        this.f42054h = new MutableLiveData<>();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(f42043j);
            CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
            if (collectionItemView == null) {
                throw new IllegalArgumentException("You MUST pass in a CollectionItemView to share through this fragment's arguments Bundle! Use BUNDLE_KEY_SHARE_ITEM");
            }
            this.f42049c = collectionItemView;
            Serializable serializable2 = arguments.getSerializable(f42044k);
            CollectionItemView collectionItemView2 = serializable2 instanceof CollectionItemView ? (CollectionItemView) serializable2 : null;
            if (collectionItemView2 == null) {
                throw new IllegalArgumentException("You MUST pass in a CollectionItemView representing the sharing destination through this fragment's arguments Bundle! Use BUNDLE_KEY_SHARE_DESTINATION");
            }
            this.f42050d = collectionItemView2;
            this.f42051e = arguments.getStringArray(f42045l);
            this.f42052f = arguments.getString(f42046x);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(14);
        }
        View viewInflate = inflater.inflate(R.layout.dialog_share_story_loader, viewGroup, false);
        CollectionItemView collectionItemView = this.f42049c;
        C9163d0 c9163d0 = this.f42048b;
        if (collectionItemView != null) {
            ShareSheetViewModel shareSheetViewModel = (ShareSheetViewModel) c9163d0.getValue();
            CollectionItemView collectionItemView2 = this.f42049c;
            if (collectionItemView2 == null) {
                C19981l.m26531m("itemToShare");
                throw null;
            }
            CollectionItemView collectionItemView3 = this.f42050d;
            if (collectionItemView3 == null) {
                C19981l.m26531m("shareOptionItem");
                throw null;
            }
            shareSheetViewModel.setShareItemDetails(collectionItemView2, collectionItemView3, this.f42051e, this.f42052f);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        ((ShareSheetViewModel) c9163d0.getValue()).getIntentObservable().observe(getViewLifecycleOwner(), new C11167u(this, 2));
        this.f42047a = ((ShareSheetViewModel) c9163d0.getValue()).subscribeToSharePlatformIntent();
        CustomTextView customTextView = (CustomTextView) viewInflate.findViewById(R.id.btn_cancel);
        if (customTextView != null) {
            customTextView.setOnClickListener(new ViewOnClickListenerC11633Q(this, 0));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        super.onDismiss(dialog);
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        this.f42054h.setValue(Boolean.valueOf(!this.f42053g));
    }
}
