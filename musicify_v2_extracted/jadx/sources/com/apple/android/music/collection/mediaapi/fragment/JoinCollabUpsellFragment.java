package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.a;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.AbstractC5855d5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JoinCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f38758h = JoinCollabUpsellFragment.class.getName().concat(".IS_ORIENTATION_CHANGE");

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$onCreateView$2$1", f = "JoinCollabUpsellFragment.kt", l = {65}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38759a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JoinCollabUpsellFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38759a;
            JoinCollabUpsellFragment joinCollabUpsellFragment = JoinCollabUpsellFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String str = JoinCollabUpsellFragment.f38758h;
                AbstractC5855d5 abstractC5855d5E1 = joinCollabUpsellFragment.e1();
                this.f38759a = 1;
                if (com.apple.android.music.common.views.G.e(abstractC5855d5E1, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            joinCollabUpsellFragment.showLoader(mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() : false);
            return Unit.f62964a;
        }
    }

    @Override // com.apple.android.music.social.lightidentity.a
    public final void d1(View view, SocialProfile socialProfile) {
        super.d1(view, socialProfile);
        View view2 = getView();
        if (view2 != null) {
            if (socialProfile != null) {
                socialProfile.getTitle();
            }
            AbstractC5855d5 abstractC5855d5 = (AbstractC5855d5) androidx.databinding.g.c(view2);
            if (abstractC5855d5 != null) {
                abstractC5855d5.q0(f1().getUpsellMessage());
            }
        }
    }

    @Override // com.apple.android.music.social.lightidentity.a, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.lifecycle.H<Boolean> inProgressLiveData;
        androidx.lifecycle.H<p359r9.f> joinCollabLiveData;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        JoinSocialSessionModel joinSocialSessionModelF1 = f1();
        CollabJoinSessionViewModel collabJoinSessionViewModel = joinSocialSessionModelF1 instanceof CollabJoinSessionViewModel ? (CollabJoinSessionViewModel) joinSocialSessionModelF1 : null;
        if (collabJoinSessionViewModel != null && (joinCollabLiveData = collabJoinSessionViewModel.getJoinCollabLiveData()) != null) {
            joinCollabLiveData.observe(getViewLifecycleOwner(), new JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new S.o1(this, 5)));
        }
        final boolean z10 = false;
        if (bundle != null && bundle.getBoolean(f38758h)) {
            z10 = true;
        }
        if (collabJoinSessionViewModel != null && (inProgressLiveData = collabJoinSessionViewModel.getInProgressLiveData()) != null) {
            inProgressLiveData.observe(getViewLifecycleOwner(), new JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.fragment.J
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    String str = JoinCollabUpsellFragment.f38758h;
                    boolean zBooleanValue = bool.booleanValue();
                    JoinCollabUpsellFragment joinCollabUpsellFragment = this;
                    if (zBooleanValue && z10) {
                        androidx.lifecycle.C viewLifecycleOwner = joinCollabUpsellFragment.getViewLifecycleOwner();
                        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C1699g.c(E.a.g(viewLifecycleOwner), null, null, joinCollabUpsellFragment.new a(null), 3);
                    }
                    joinCollabUpsellFragment.e1().f72119X.setEnabled(!bool.booleanValue());
                    return Unit.f62964a;
                }
            }));
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC2871t activity = getActivity();
        boolean z10 = false;
        if (activity != null && activity.isChangingConfigurations()) {
            z10 = true;
        }
        outState.putBoolean(f38758h, z10);
    }
}
