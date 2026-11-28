package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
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
import androidx.databinding.C8889p;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.C10933a;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p424U5.C6637V;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22370d5;
import p850r9.C22940j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StartCollabUpsellFragment extends C15221a {

    /* JADX INFO: renamed from: h */
    public static final String f40203h;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$onCreateView$3$1", m24904f = "StartCollabUpsellFragment.kt", m24905l = {87}, m24906m = "invokeSuspend")
    public static final class C10933a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40204a;

        public C10933a(Continuation<? super C10933a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StartCollabUpsellFragment.this.new C10933a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10933a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40204a;
            StartCollabUpsellFragment startCollabUpsellFragment = StartCollabUpsellFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = StartCollabUpsellFragment.f40203h;
                AbstractC22370d5 abstractC22370d5M19159e1 = startCollabUpsellFragment.m19159e1();
                this.f40204a = 1;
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
            startCollabUpsellFragment.showLoader(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).isReady() : false);
            return Unit.f64582a;
        }
    }

    static {
        C19965G.f64588a.mo26494b(StartCollabUpsellFragment.class).mo26515i();
        f40203h = StartCollabUpsellFragment.class.getName().concat(".IS_ORIENTATION_CHANGE");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        C19981l.m26524f(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.j2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent event) {
                String str = StartCollabUpsellFragment.f40203h;
                C19981l.m26525g(event, "event");
                if (i10 != 4 || event.getAction() != 1) {
                    return false;
                }
                StartCollabUpsellFragment startCollabUpsellFragment = this.f40380a;
                startCollabUpsellFragment.m19159e1().f73827X.isEnabled();
                return !startCollabUpsellFragment.m19159e1().f73827X.isEnabled();
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // com.apple.android.music.social.lightidentity.C15221a, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC9138H<Boolean> inProgressLiveData;
        AbstractC9138H<C22940j> startCollabLiveData;
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        JoinSocialSessionModel joinSocialSessionModelM19160f1 = m19160f1();
        final CollabJoinSessionViewModel collabJoinSessionViewModel = joinSocialSessionModelM19160f1 instanceof CollabJoinSessionViewModel ? (CollabJoinSessionViewModel) joinSocialSessionModelM19160f1 : null;
        if (collabJoinSessionViewModel != null) {
            collabJoinSessionViewModel.checkUsersAge();
        }
        if (collabJoinSessionViewModel != null && (startCollabLiveData = collabJoinSessionViewModel.getStartCollabLiveData()) != null) {
            startCollabLiveData.observe(getViewLifecycleOwner(), new StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new C6637V(this, 4)));
        }
        final boolean z10 = false;
        m19159e1().f73830a0.setEnabled(false);
        C8889p optionalViewstub = m19159e1().f73833d0;
        C19981l.m26524f(optionalViewstub, "optionalViewstub");
        ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.h2
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                MutableLiveData<Boolean> mutableLiveDataIsUserUnder18;
                Boolean value;
                String str = StartCollabUpsellFragment.f40203h;
                SwitchCompat switchCompat = view != null ? (SwitchCompat) view.findViewById(R.id.switch_approve_collab) : null;
                if (switchCompat != null) {
                    CollabJoinSessionViewModel collabJoinSessionViewModel2 = collabJoinSessionViewModel;
                    switchCompat.setChecked((collabJoinSessionViewModel2 == null || (mutableLiveDataIsUserUnder18 = collabJoinSessionViewModel2.isUserUnder18()) == null || (value = mutableLiveDataIsUserUnder18.getValue()) == null) ? false : value.booleanValue());
                }
                final StartCollabUpsellFragment startCollabUpsellFragment = this;
                JoinSocialSessionModel joinSocialSessionModelM19160f2 = startCollabUpsellFragment.m19160f1();
                C19981l.m26523e(joinSocialSessionModelM19160f2, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel");
                ((CollabJoinSessionViewModel) joinSocialSessionModelM19160f2).setApproveCollabChecked(switchCompat != null ? switchCompat.isChecked() : false);
                if (switchCompat != null) {
                    switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.k2
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton btn, boolean z11) {
                            String str2 = StartCollabUpsellFragment.f40203h;
                            C19981l.m26525g(btn, "btn");
                            StartCollabUpsellFragment startCollabUpsellFragment2 = startCollabUpsellFragment;
                            JoinSocialSessionModel joinSocialSessionModelM19160f3 = startCollabUpsellFragment2.m19160f1();
                            C19981l.m26523e(joinSocialSessionModelM19160f3, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel");
                            ((CollabJoinSessionViewModel) joinSocialSessionModelM19160f3).setApproveCollabChecked(z11);
                            startCollabUpsellFragment2.m19159e1().mo28870t0(startCollabUpsellFragment2.m19160f1().getUpsellWarningMessage());
                        }
                    });
                }
            }
        };
        if (optionalViewstub.f31048a != null) {
            optionalViewstub.f31051d = onInflateListener;
        }
        if (!optionalViewstub.m11719a()) {
            ViewStub viewStub = optionalViewstub.f31048a;
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.collab_upsell_insert_approve_switch);
            }
            ViewStub viewStub2 = optionalViewstub.f31048a;
            if (viewStub2 != null) {
                viewStub2.inflate();
            }
            m19159e1().mo28870t0(m19160f1().getUpsellWarningMessage());
        }
        viewOnCreateView.findViewById(R.id.connecting_loader).setVisibility(8);
        if (bundle != null && bundle.getBoolean(f40203h)) {
            z10 = true;
        }
        if (collabJoinSessionViewModel != null && (inProgressLiveData = collabJoinSessionViewModel.getInProgressLiveData()) != null) {
            inProgressLiveData.observe(getViewLifecycleOwner(), new StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.fragment.i2
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    String str = StartCollabUpsellFragment.f40203h;
                    boolean zBooleanValue = bool.booleanValue();
                    StartCollabUpsellFragment startCollabUpsellFragment = this;
                    if (zBooleanValue && z10) {
                        InterfaceC9131C viewLifecycleOwner = startCollabUpsellFragment.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, startCollabUpsellFragment.new C10933a(null), 3);
                    }
                    startCollabUpsellFragment.m19159e1().f73827X.setEnabled(!bool.booleanValue());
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
        outState.putBoolean(f40203h, z10);
    }
}
