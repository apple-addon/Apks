package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.a;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.AbstractC5855d5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StartCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f39027h;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$onCreateView$3$1", f = "StartCollabUpsellFragment.kt", l = {87}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39028a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StartCollabUpsellFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39028a;
            StartCollabUpsellFragment startCollabUpsellFragment = StartCollabUpsellFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String str = StartCollabUpsellFragment.f39027h;
                AbstractC5855d5 abstractC5855d5E1 = startCollabUpsellFragment.e1();
                this.f39028a = 1;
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
            startCollabUpsellFragment.showLoader(mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() : false);
            return Unit.f62964a;
        }
    }

    static {
        kotlin.jvm.internal.G.f62970a.b(StartCollabUpsellFragment.class).i();
        f39027h = StartCollabUpsellFragment.class.getName().concat(".IS_ORIENTATION_CHANGE");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.l.f(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.j2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent event) {
                String str = StartCollabUpsellFragment.f39027h;
                kotlin.jvm.internal.l.g(event, "event");
                if (i10 != 4 || event.getAction() != 1) {
                    return false;
                }
                StartCollabUpsellFragment startCollabUpsellFragment = this.f39202a;
                startCollabUpsellFragment.e1().f72119X.isEnabled();
                return !startCollabUpsellFragment.e1().f72119X.isEnabled();
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // com.apple.android.music.social.lightidentity.a, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.lifecycle.H<Boolean> inProgressLiveData;
        androidx.lifecycle.H<p359r9.j> startCollabLiveData;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        JoinSocialSessionModel joinSocialSessionModelF1 = f1();
        final CollabJoinSessionViewModel collabJoinSessionViewModel = joinSocialSessionModelF1 instanceof CollabJoinSessionViewModel ? (CollabJoinSessionViewModel) joinSocialSessionModelF1 : null;
        if (collabJoinSessionViewModel != null) {
            collabJoinSessionViewModel.checkUsersAge();
        }
        if (collabJoinSessionViewModel != null && (startCollabLiveData = collabJoinSessionViewModel.getStartCollabLiveData()) != null) {
            startCollabLiveData.observe(getViewLifecycleOwner(), new StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new U5.V(this, 4)));
        }
        final boolean z10 = false;
        e1().f72122a0.setEnabled(false);
        androidx.databinding.p optionalViewstub = e1().f72125d0;
        kotlin.jvm.internal.l.f(optionalViewstub, "optionalViewstub");
        ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.h2
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                MutableLiveData<Boolean> mutableLiveDataIsUserUnder18;
                Boolean value;
                String str = StartCollabUpsellFragment.f39027h;
                SwitchCompat switchCompat = view != null ? (SwitchCompat) view.findViewById(R.id.switch_approve_collab) : null;
                if (switchCompat != null) {
                    CollabJoinSessionViewModel collabJoinSessionViewModel2 = collabJoinSessionViewModel;
                    switchCompat.setChecked((collabJoinSessionViewModel2 == null || (mutableLiveDataIsUserUnder18 = collabJoinSessionViewModel2.isUserUnder18()) == null || (value = mutableLiveDataIsUserUnder18.getValue()) == null) ? false : value.booleanValue());
                }
                final StartCollabUpsellFragment startCollabUpsellFragment = this;
                JoinSocialSessionModel joinSocialSessionModelF2 = startCollabUpsellFragment.f1();
                kotlin.jvm.internal.l.e(joinSocialSessionModelF2, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel");
                ((CollabJoinSessionViewModel) joinSocialSessionModelF2).setApproveCollabChecked(switchCompat != null ? switchCompat.isChecked() : false);
                if (switchCompat != null) {
                    switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.k2
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton btn, boolean z11) {
                            String str2 = StartCollabUpsellFragment.f39027h;
                            kotlin.jvm.internal.l.g(btn, "btn");
                            StartCollabUpsellFragment startCollabUpsellFragment2 = startCollabUpsellFragment;
                            JoinSocialSessionModel joinSocialSessionModelF3 = startCollabUpsellFragment2.f1();
                            kotlin.jvm.internal.l.e(joinSocialSessionModelF3, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel");
                            ((CollabJoinSessionViewModel) joinSocialSessionModelF3).setApproveCollabChecked(z11);
                            startCollabUpsellFragment2.e1().t0(startCollabUpsellFragment2.f1().getUpsellWarningMessage());
                        }
                    });
                }
            }
        };
        if (optionalViewstub.f30594a != null) {
            optionalViewstub.f30597d = onInflateListener;
        }
        if (!optionalViewstub.a()) {
            ViewStub viewStub = optionalViewstub.f30594a;
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.collab_upsell_insert_approve_switch);
            }
            ViewStub viewStub2 = optionalViewstub.f30594a;
            if (viewStub2 != null) {
                viewStub2.inflate();
            }
            e1().t0(f1().getUpsellWarningMessage());
        }
        viewOnCreateView.findViewById(R.id.connecting_loader).setVisibility(8);
        if (bundle != null && bundle.getBoolean(f39027h)) {
            z10 = true;
        }
        if (collabJoinSessionViewModel != null && (inProgressLiveData = collabJoinSessionViewModel.getInProgressLiveData()) != null) {
            inProgressLiveData.observe(getViewLifecycleOwner(), new StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.fragment.i2
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    String str = StartCollabUpsellFragment.f39027h;
                    boolean zBooleanValue = bool.booleanValue();
                    StartCollabUpsellFragment startCollabUpsellFragment = this;
                    if (zBooleanValue && z10) {
                        androidx.lifecycle.C viewLifecycleOwner = startCollabUpsellFragment.getViewLifecycleOwner();
                        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C1699g.c(E.a.g(viewLifecycleOwner), null, null, startCollabUpsellFragment.new a(null), 3);
                    }
                    startCollabUpsellFragment.e1().f72119X.setEnabled(!bool.booleanValue());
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
        outState.putBoolean(f39027h, z10);
    }
}
