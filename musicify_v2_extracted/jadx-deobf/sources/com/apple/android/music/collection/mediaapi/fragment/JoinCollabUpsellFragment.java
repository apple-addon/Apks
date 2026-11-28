package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.C10829a;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p377S.C5616o1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22370d5;
import p850r9.C22936f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class JoinCollabUpsellFragment extends C15221a {

    /* JADX INFO: renamed from: h */
    public static final String f39929h = JoinCollabUpsellFragment.class.getName().concat(".IS_ORIENTATION_CHANGE");

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$onCreateView$2$1", m24904f = "JoinCollabUpsellFragment.kt", m24905l = {65}, m24906m = "invokeSuspend")
    public static final class C10829a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39930a;

        public C10829a(Continuation<? super C10829a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JoinCollabUpsellFragment.this.new C10829a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10829a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39930a;
            JoinCollabUpsellFragment joinCollabUpsellFragment = JoinCollabUpsellFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = JoinCollabUpsellFragment.f39929h;
                AbstractC22370d5 abstractC22370d5M19159e1 = joinCollabUpsellFragment.m19159e1();
                this.f39930a = 1;
                if (C12079G.m16145e(abstractC22370d5M19159e1, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            joinCollabUpsellFragment.showLoader(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).isReady() : false);
            return Unit.f64582a;
        }
    }

    @Override // com.apple.android.music.social.lightidentity.C15221a
    /* JADX INFO: renamed from: d1 */
    public final void mo15478d1(View view, SocialProfile socialProfile) {
        super.mo15478d1(view, socialProfile);
        View view2 = getView();
        if (view2 != null) {
            if (socialProfile != null) {
                socialProfile.getTitle();
            }
            AbstractC22370d5 abstractC22370d5 = (AbstractC22370d5) C8878g.m11714c(view2);
            if (abstractC22370d5 != null) {
                abstractC22370d5.mo28867q0(m19160f1().getUpsellMessage());
            }
        }
    }

    @Override // com.apple.android.music.social.lightidentity.C15221a, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC9138H<Boolean> inProgressLiveData;
        AbstractC9138H<C22936f> joinCollabLiveData;
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        JoinSocialSessionModel joinSocialSessionModelM19160f1 = m19160f1();
        CollabJoinSessionViewModel collabJoinSessionViewModel = joinSocialSessionModelM19160f1 instanceof CollabJoinSessionViewModel ? (CollabJoinSessionViewModel) joinSocialSessionModelM19160f1 : null;
        if (collabJoinSessionViewModel != null && (joinCollabLiveData = collabJoinSessionViewModel.getJoinCollabLiveData()) != null) {
            joinCollabLiveData.observe(getViewLifecycleOwner(), new JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new C5616o1(this, 5)));
        }
        final boolean z10 = false;
        if (bundle != null && bundle.getBoolean(f39929h)) {
            z10 = true;
        }
        if (collabJoinSessionViewModel != null && (inProgressLiveData = collabJoinSessionViewModel.getInProgressLiveData()) != null) {
            inProgressLiveData.observe(getViewLifecycleOwner(), new JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.fragment.J
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    String str = JoinCollabUpsellFragment.f39929h;
                    boolean zBooleanValue = bool.booleanValue();
                    JoinCollabUpsellFragment joinCollabUpsellFragment = this;
                    if (zBooleanValue && z10) {
                        InterfaceC9131C viewLifecycleOwner = joinCollabUpsellFragment.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, joinCollabUpsellFragment.new C10829a(null), 3);
                    }
                    joinCollabUpsellFragment.m19159e1().f73827X.setEnabled(!bool.booleanValue());
                    return Unit.f64582a;
                }
            }));
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC9033t activity = getActivity();
        boolean z10 = false;
        if (activity != null && activity.isChangingConfigurations()) {
            z10 = true;
        }
        outState.putBoolean(f39929h, z10);
    }
}
