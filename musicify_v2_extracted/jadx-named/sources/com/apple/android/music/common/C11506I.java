package com.apple.android.music.common;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p279N5.C3847B;
import p507Y9.C7956g;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22178S3;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/I;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11506I extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f41652c = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22178S3 f41653a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f41654b;

    /* JADX INFO: renamed from: com.apple.android.music.common.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3847B f41655a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3847B c3847b) {
            super(0);
            this.f41655a = c3847b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41655a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41656a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41656a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41656a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41657a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41657a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41657a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.I$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41659b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41659b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41659b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = C11506I.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public C11506I() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new a(new C3847B(this, 5)));
        this.f41654b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ReactionsViewModel.class), new b(interfaceC8534kM11030a), new c(interfaceC8534kM11030a), new d(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final ReactionsViewModel m15781d1() {
        return (ReactionsViewModel) this.f41654b.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m15782e1(int i10, CollabReactionsEpoxyController collabReactionsEpoxyController) {
        if (i10 == 0) {
            collabReactionsEpoxyController.setData(m15781d1().getAllReactions());
            return;
        }
        String str = (String) C10083v.m14449e0(i10 - 1, m15781d1().getReactionList());
        if (str == null || !m15781d1().getReactionToListMap().containsKey(str)) {
            return;
        }
        collabReactionsEpoxyController.setData(m15781d1().getReactionToListMap().get(str));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        int i10 = AbstractC22178S3.f72776Y;
        this.f41653a = (AbstractC22178S3) ViewDataBinding.m11680w(inflater, R.layout.epoxy_recyclerview_layout, viewGroup, true, C8878g.f31039b);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        CollabReactionsEpoxyController collabReactionsEpoxyController = new CollabReactionsEpoxyController(activityC9033tRequireActivity, m15781d1());
        AbstractC22178S3 abstractC22178S3 = this.f41653a;
        if (abstractC22178S3 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22178S3.f72777X.setController(collabReactionsEpoxyController);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("position")) : null;
        if (numValueOf != null) {
            m15782e1(numValueOf.intValue(), collabReactionsEpoxyController);
        }
        m15781d1().getCollabPageLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new C7956g(this, 2, collabReactionsEpoxyController)));
        AbstractC22178S3 abstractC22178S4 = this.f41653a;
        if (abstractC22178S4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC22178S4.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }
}
