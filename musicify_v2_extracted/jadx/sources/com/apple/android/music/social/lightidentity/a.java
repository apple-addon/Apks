package com.apple.android.music.social.lightidentity;

import A.b;
import F7.C1127f;
import Gj.A;
import I.A0;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import S1.N;
import Sb.C2266q1;
import Sb.C2279s1;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.databinding.g;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.C2925x;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.social.lightidentity.a;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p020ai.r;
import p035bb.h;
import p150gi.i;
import p202ja.T0;
import p308oi.p;
import p338q8.AbstractC5855d5;
import p338q8.AbstractC5942i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/social/lightidentity/a;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a extends DialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f50287g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5855d5 f50288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC5942i7 f50289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f50290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2279s1 f50291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Toast f50292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f50293f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$3$1", f = "JoinSocialSessionFragment.kt", l = {BR.isPageHeader, BR.isPlaying}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50302b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ B f50304d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(B b10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f50304d = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = a.this.new b(this.f50304d, continuation);
            bVar.f50302b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
        
            if (r9 == r0) goto L27;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.lightidentity.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements JoinSocialSessionModel.a {
        public c() {
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a
        public final void a() {
            a aVar = a.this;
            ActivityC2871t activity = aVar.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new h(aVar, 0));
            }
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a
        public final void b() {
            a aVar = a.this;
            ActivityC2871t activity = aVar.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new N(aVar, 1));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return a.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f50307a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f50307a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50307a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50308a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(0);
            this.f50308a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50308a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50309a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f50309a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50309a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public a() {
        C1127f c1127f = new C1127f(this, 4);
        k kVarA = l.a(m.NONE, new e(new d()));
        this.f50293f = a0.a(this, kotlin.jvm.internal.G.f62970a.b(JoinSocialSessionModel.class), new f(kVarA), new g(kVarA), c1127f);
    }

    public static boolean g1(PersonalSocialProfile personalSocialProfile) {
        String[] acceptedTerms;
        String[] acceptedTerms2;
        Attributes attributes = personalSocialProfile.getAttributes();
        if ((attributes == null || (acceptedTerms2 = attributes.getAcceptedTerms()) == null) ? false : p042bi.n.N(acceptedTerms2, PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME)) {
            Attributes attributes2 = personalSocialProfile.getAttributes();
            if ((attributes2 == null || (acceptedTerms = attributes2.getAcceptedTerms()) == null) ? false : p042bi.n.N(acceptedTerms, PersonalSocialProfile.ACCEPTED_TERMS_COLLABORATION)) {
                return true;
            }
        }
        return false;
    }

    public void d1(View view, SocialProfile socialProfile) {
        String string;
        f1().getUserName();
        if (socialProfile != null) {
            socialProfile.getTitle();
        }
        AbstractC5855d5 abstractC5855d5E1 = e1();
        String userName = f1().getUserName();
        boolean z10 = false;
        if (userName != null && (string = A.k0(userName).toString()) != null && string.length() > 0) {
            z10 = true;
        }
        abstractC5855d5E1.f72122a0.setEnabled(z10);
    }

    public final AbstractC5855d5 e1() {
        AbstractC5855d5 abstractC5855d5 = this.f50288a;
        if (abstractC5855d5 != null) {
            return abstractC5855d5;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    public final JoinSocialSessionModel f1() {
        return (JoinSocialSessionModel) this.f50293f.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    public final void h1() {
        Context context;
        if (!isAdded() || (context = getContext()) == null) {
            return;
        }
        Toast toast = this.f50292e;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context, R.string.shareplay_temp_connection_error, 0);
        toastMakeText.show();
        this.f50292e = toastMakeText;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f50291d = C2266q1.a(this, "temp_photo_upload.png", null, new p035bb.a(this, 0), new A0(this, 3), new p035bb.b(this, 0), 2);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Map<String, Object> arguments = f1().parseArguments(getArguments());
        AbstractC5855d5 abstractC5855d5 = (AbstractC5855d5) androidx.databinding.g.d(inflater, R.layout.fragment_popup_dynamic_content_layout, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.g(abstractC5855d5, "<set-?>");
        this.f50288a = abstractC5855d5;
        e1().r0(f1().getUpsellTitle(arguments));
        e1().q0(f1().getUpsellMessage());
        e1().o0(f1().getUpsellButtonLabel());
        e1().s0(Integer.valueOf(f1().getUpsellTopImage()));
        e1().p0(f1().getLoaderDisplayText());
        AbstractC5855d5 abstractC5855d5E1 = e1();
        abstractC5855d5E1.f72119X.setOnClickListener(new p035bb.c(this, i10));
        f1().setCallbacks(new c());
        if (f1().checkForSelfIdentity()) {
            C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C2925x c2925xG = E.a.g(viewLifecycleOwner);
            Xj.c cVar = Y.f13596a;
            C1699g.c(c2925xG, Xj.b.f26480b, null, new C0606a(null), 2);
            AbstractC5855d5 abstractC5855d5E2 = e1();
            abstractC5855d5E2.f72122a0.setOnClickListener(new p035bb.d(this, i10));
        }
        CustomTextView subtitle = e1().f72126e0;
        kotlin.jvm.internal.l.f(subtitle, "subtitle");
        i1.q(subtitle, null, null, false, 12);
        View view = e1().f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(f1.j(getActivity()) ? -2 : -1, -1);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.x = 0;
                attributes.y = 0;
                window.setAttributes(attributes);
            }
        }
    }

    public final void showLoader(boolean z10) {
        e1().f72122a0.setVisibility(z10 ? 8 : 0);
        e1().f72120Y.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$2", f = "JoinSocialSessionFragment.kt", l = {BR.footnote, BR.gradientColorOverride, BR.hasArtistLink}, m = "invokeSuspend")
    public static final class C0606a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f50294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PersonalSocialProfile f50295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SocialProfile f50296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50298e;

        public C0606a(Continuation<? super C0606a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0606a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0606a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0098  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00bd A[PHI: r2 r3 r8 r9
          0x00bd: PHI (r2v8 int) = (r2v6 int), (r2v10 int) binds: [B:28:0x0096, B:35:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00bd: PHI (r3v4 com.apple.android.music.mediaapi.models.SocialProfile) = 
          (r3v2 com.apple.android.music.mediaapi.models.SocialProfile)
          (r3v6 com.apple.android.music.mediaapi.models.SocialProfile)
         binds: [B:28:0x0096, B:35:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00bd: PHI (r8v7 com.apple.android.music.social.lightidentity.a) = (r8v4 com.apple.android.music.social.lightidentity.a), (r8v8 com.apple.android.music.social.lightidentity.a) binds: [B:28:0x0096, B:35:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00bd: PHI (r9v10 com.apple.android.music.mediaapi.models.PersonalSocialProfile) = 
          (r9v8 com.apple.android.music.mediaapi.models.PersonalSocialProfile)
          (r9v11 com.apple.android.music.mediaapi.models.PersonalSocialProfile)
         binds: [B:28:0x0096, B:35:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:41:0x00c8 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objCheckSocialProfile;
            Object objF;
            PersonalSocialProfile personalSocialProfile;
            int i10;
            a aVar;
            SocialProfile socialProfile;
            Object objG;
            int i11;
            SocialProfile socialProfile2;
            PersonalSocialProfile personalSocialProfile2;
            final SocialProfile socialProfile3;
            final boolean z10;
            final PersonalSocialProfile personalSocialProfile3;
            final a aVar2;
            ActivityC2871t activity;
            final boolean z11;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i12 = this.f50298e;
            a aVar4 = a.this;
            if (i12 == 0) {
                r.b(obj);
                JoinSocialSessionModel joinSocialSessionModelF1 = aVar4.f1();
                this.f50298e = 1;
                objCheckSocialProfile = joinSocialSessionModelF1.checkSocialProfile(this);
                if (objCheckSocialProfile != aVar3) {
                }
                return aVar3;
            }
            if (i12 == 1) {
                r.b(obj);
                objCheckSocialProfile = obj;
            } else {
                if (i12 == 2) {
                    i10 = this.f50297d;
                    socialProfile = this.f50296c;
                    PersonalSocialProfile personalSocialProfile4 = this.f50295b;
                    aVar = this.f50294a;
                    r.b(obj);
                    personalSocialProfile = personalSocialProfile4;
                    objF = obj;
                    if (!((Boolean) objF).booleanValue()) {
                        this.f50294a = aVar;
                        this.f50295b = personalSocialProfile;
                        this.f50296c = socialProfile;
                        this.f50297d = i10;
                        this.f50298e = 3;
                        objG = T0.g(this);
                        if (objG != aVar3) {
                            i11 = i10;
                            socialProfile2 = socialProfile;
                            personalSocialProfile2 = personalSocialProfile;
                        }
                        return aVar3;
                    }
                    i11 = i10;
                    socialProfile3 = socialProfile;
                    z10 = true;
                    personalSocialProfile3 = personalSocialProfile;
                    aVar2 = aVar;
                    activity = aVar2.getActivity();
                    if (activity != null) {
                        if (i11 != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        activity.runOnUiThread(new Runnable() { // from class: bb.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strJ;
                                final a aVar5 = aVar2;
                                aVar5.e1();
                                PersonalSocialProfile personalSocialProfile5 = personalSocialProfile3;
                                kotlin.jvm.internal.l.g(personalSocialProfile5, "personalSocialProfile");
                                boolean zG1 = a.g1(personalSocialProfile5);
                                final boolean z12 = z11;
                                boolean z13 = z10;
                                final SocialProfile socialProfile4 = socialProfile3;
                                if (z13 && zG1) {
                                    if (socialProfile4 != null) {
                                        socialProfile4.getTitle();
                                    }
                                    C4153i.j();
                                    JoinSocialSessionModel joinSocialSessionModelF2 = aVar5.f1();
                                    if (z12) {
                                        strJ = socialProfile4 != null ? socialProfile4.getTitle() : null;
                                    } else {
                                        strJ = C4153i.j();
                                    }
                                    joinSocialSessionModelF2.setUserName(strJ);
                                    aVar5.d1(null, socialProfile4);
                                    return;
                                }
                                androidx.databinding.p insertDynamicInteractiveView = aVar5.e1().f72123b0;
                                kotlin.jvm.internal.l.f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                                aVar5.e1().t0(aVar5.f1().getUpsellWarningMessage());
                                ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub, View view) {
                                        String strJ2;
                                        CustomTextView customTextView;
                                        Monogram monogram;
                                        AbstractC5942i7 abstractC5942i7;
                                        CustomEditText customEditText;
                                        AbstractC5942i7 abstractC5942i8 = (AbstractC5942i7) g.a(view);
                                        a aVar6 = aVar5;
                                        aVar6.f50289b = abstractC5942i8;
                                        if (abstractC5942i8 != null && (customEditText = abstractC5942i8.f72597d0) != null) {
                                            customEditText.addTextChangedListener(new a.C0606a.C0607a(aVar6));
                                        }
                                        boolean zG = b.g();
                                        SocialProfile socialProfile5 = socialProfile4;
                                        if (socialProfile5 != null) {
                                            socialProfile5.getTitle();
                                        }
                                        C4153i.j();
                                        if (zG) {
                                            JoinSocialSessionModel joinSocialSessionModelF3 = aVar6.f1();
                                            boolean z14 = z12;
                                            if (z14) {
                                                strJ2 = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                            } else {
                                                strJ2 = C4153i.j();
                                            }
                                            joinSocialSessionModelF3.setUserName(strJ2);
                                            if (z14 && (abstractC5942i7 = aVar6.f50289b) != null) {
                                                abstractC5942i7.o0(socialProfile5 != null ? socialProfile5.getImageUrl() : null);
                                            }
                                            if (aVar6.f1().getUserName() != null) {
                                                AbstractC5942i7 abstractC5942i9 = aVar6.f50289b;
                                                if (abstractC5942i9 != null) {
                                                    abstractC5942i9.p0(aVar6.f1().getUserName());
                                                }
                                                AbstractC5942i7 abstractC5942i10 = aVar6.f50289b;
                                                if (abstractC5942i10 != null && (monogram = abstractC5942i10.f72594a0) != null) {
                                                    monogram.a(aVar6.f1().getUserName());
                                                }
                                            }
                                            AbstractC5942i7 abstractC5942i11 = aVar6.f50289b;
                                            if (abstractC5942i11 != null) {
                                                abstractC5942i11.setTitle(aVar6.f1().getUpsellHeader());
                                            }
                                            AbstractC5942i7 abstractC5942i12 = aVar6.f50289b;
                                            if (abstractC5942i12 != null && (customTextView = abstractC5942i12.f72591X) != null) {
                                                customTextView.setOnClickListener(new g(aVar6, 0));
                                            }
                                        }
                                        aVar6.d1(view, socialProfile5);
                                    }
                                };
                                if (insertDynamicInteractiveView.f30594a != null) {
                                    insertDynamicInteractiveView.f30597d = onInflateListener;
                                }
                                if (insertDynamicInteractiveView.a()) {
                                    return;
                                }
                                ViewStub viewStub = insertDynamicInteractiveView.f30594a;
                                if (viewStub != null) {
                                    viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                                }
                                ViewStub viewStub2 = insertDynamicInteractiveView.f30594a;
                                if (viewStub2 != null) {
                                    viewStub2.inflate();
                                }
                            }
                        });
                    }
                    return Unit.f62964a;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f50297d;
                socialProfile2 = this.f50296c;
                personalSocialProfile2 = this.f50295b;
                a aVar5 = this.f50294a;
                r.b(obj);
                aVar = aVar5;
                objG = obj;
            }
            if (((Boolean) objG).booleanValue()) {
                personalSocialProfile = personalSocialProfile2;
                socialProfile = socialProfile2;
                i10 = i11;
                i11 = i10;
                socialProfile3 = socialProfile;
                z10 = true;
                personalSocialProfile3 = personalSocialProfile;
            } else {
                socialProfile3 = socialProfile2;
                personalSocialProfile3 = personalSocialProfile2;
                z10 = false;
            }
            aVar2 = aVar;
            activity = aVar2.getActivity();
            if (activity != null) {
                if (i11 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                activity.runOnUiThread(new Runnable() { // from class: bb.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strJ;
                        final a aVar6 = aVar2;
                        aVar6.e1();
                        PersonalSocialProfile personalSocialProfile5 = personalSocialProfile3;
                        kotlin.jvm.internal.l.g(personalSocialProfile5, "personalSocialProfile");
                        boolean zG1 = a.g1(personalSocialProfile5);
                        final boolean z12 = z11;
                        boolean z13 = z10;
                        final SocialProfile socialProfile4 = socialProfile3;
                        if (z13 && zG1) {
                            if (socialProfile4 != null) {
                                socialProfile4.getTitle();
                            }
                            C4153i.j();
                            JoinSocialSessionModel joinSocialSessionModelF2 = aVar6.f1();
                            if (z12) {
                                strJ = socialProfile4 != null ? socialProfile4.getTitle() : null;
                            } else {
                                strJ = C4153i.j();
                            }
                            joinSocialSessionModelF2.setUserName(strJ);
                            aVar6.d1(null, socialProfile4);
                            return;
                        }
                        androidx.databinding.p insertDynamicInteractiveView = aVar6.e1().f72123b0;
                        kotlin.jvm.internal.l.f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                        aVar6.e1().t0(aVar6.f1().getUpsellWarningMessage());
                        ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub, View view) {
                                String strJ2;
                                CustomTextView customTextView;
                                Monogram monogram;
                                AbstractC5942i7 abstractC5942i7;
                                CustomEditText customEditText;
                                AbstractC5942i7 abstractC5942i8 = (AbstractC5942i7) g.a(view);
                                a aVar7 = aVar6;
                                aVar7.f50289b = abstractC5942i8;
                                if (abstractC5942i8 != null && (customEditText = abstractC5942i8.f72597d0) != null) {
                                    customEditText.addTextChangedListener(new a.C0606a.C0607a(aVar7));
                                }
                                boolean zG = b.g();
                                SocialProfile socialProfile5 = socialProfile4;
                                if (socialProfile5 != null) {
                                    socialProfile5.getTitle();
                                }
                                C4153i.j();
                                if (zG) {
                                    JoinSocialSessionModel joinSocialSessionModelF3 = aVar7.f1();
                                    boolean z14 = z12;
                                    if (z14) {
                                        strJ2 = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                    } else {
                                        strJ2 = C4153i.j();
                                    }
                                    joinSocialSessionModelF3.setUserName(strJ2);
                                    if (z14 && (abstractC5942i7 = aVar7.f50289b) != null) {
                                        abstractC5942i7.o0(socialProfile5 != null ? socialProfile5.getImageUrl() : null);
                                    }
                                    if (aVar7.f1().getUserName() != null) {
                                        AbstractC5942i7 abstractC5942i9 = aVar7.f50289b;
                                        if (abstractC5942i9 != null) {
                                            abstractC5942i9.p0(aVar7.f1().getUserName());
                                        }
                                        AbstractC5942i7 abstractC5942i10 = aVar7.f50289b;
                                        if (abstractC5942i10 != null && (monogram = abstractC5942i10.f72594a0) != null) {
                                            monogram.a(aVar7.f1().getUserName());
                                        }
                                    }
                                    AbstractC5942i7 abstractC5942i11 = aVar7.f50289b;
                                    if (abstractC5942i11 != null) {
                                        abstractC5942i11.setTitle(aVar7.f1().getUpsellHeader());
                                    }
                                    AbstractC5942i7 abstractC5942i12 = aVar7.f50289b;
                                    if (abstractC5942i12 != null && (customTextView = abstractC5942i12.f72591X) != null) {
                                        customTextView.setOnClickListener(new g(aVar7, 0));
                                    }
                                }
                                aVar7.d1(view, socialProfile5);
                            }
                        };
                        if (insertDynamicInteractiveView.f30594a != null) {
                            insertDynamicInteractiveView.f30597d = onInflateListener;
                        }
                        if (insertDynamicInteractiveView.a()) {
                            return;
                        }
                        ViewStub viewStub = insertDynamicInteractiveView.f30594a;
                        if (viewStub != null) {
                            viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                        }
                        ViewStub viewStub2 = insertDynamicInteractiveView.f30594a;
                        if (viewStub2 != null) {
                            viewStub2.inflate();
                        }
                    }
                });
            }
            return Unit.f62964a;
            PersonalSocialProfile personalSocialProfile5 = (PersonalSocialProfile) objCheckSocialProfile;
            if (personalSocialProfile5 != null) {
                aVar4.f1().getHasAcceptedTerms().set(a.g1(personalSocialProfile5));
                SocialProfile socialProfile4 = personalSocialProfile5.getSocialProfile();
                int i13 = (socialProfile4 == null || !aVar4.f1().getHasAcceptedTerms().get()) ? 0 : 1;
                this.f50294a = aVar4;
                this.f50295b = personalSocialProfile5;
                this.f50296c = socialProfile4;
                this.f50297d = i13;
                this.f50298e = 2;
                objF = T0.f(this);
                if (objF != aVar3) {
                    int i14 = i13;
                    personalSocialProfile = personalSocialProfile5;
                    i10 = i14;
                    aVar = aVar4;
                    socialProfile = socialProfile4;
                    if (!((Boolean) objF).booleanValue()) {
                        this.f50294a = aVar;
                        this.f50295b = personalSocialProfile;
                        this.f50296c = socialProfile;
                        this.f50297d = i10;
                        this.f50298e = 3;
                        objG = T0.g(this);
                        if (objG != aVar3) {
                            i11 = i10;
                            socialProfile2 = socialProfile;
                            personalSocialProfile2 = personalSocialProfile;
                            if (((Boolean) objG).booleanValue()) {
                                personalSocialProfile = personalSocialProfile2;
                                socialProfile = socialProfile2;
                                i10 = i11;
                                i11 = i10;
                                socialProfile3 = socialProfile;
                                z10 = true;
                                personalSocialProfile3 = personalSocialProfile;
                            } else {
                                socialProfile3 = socialProfile2;
                                personalSocialProfile3 = personalSocialProfile2;
                                z10 = false;
                            }
                        }
                    } else {
                        i11 = i10;
                        socialProfile3 = socialProfile;
                        z10 = true;
                        personalSocialProfile3 = personalSocialProfile;
                    }
                    aVar2 = aVar;
                    activity = aVar2.getActivity();
                    if (activity != null) {
                        if (i11 != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        activity.runOnUiThread(new Runnable() { // from class: bb.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strJ;
                                final a aVar6 = aVar2;
                                aVar6.e1();
                                PersonalSocialProfile personalSocialProfile6 = personalSocialProfile3;
                                kotlin.jvm.internal.l.g(personalSocialProfile6, "personalSocialProfile");
                                boolean zG1 = a.g1(personalSocialProfile6);
                                final boolean z12 = z11;
                                boolean z13 = z10;
                                final SocialProfile socialProfile5 = socialProfile3;
                                if (z13 && zG1) {
                                    if (socialProfile5 != null) {
                                        socialProfile5.getTitle();
                                    }
                                    C4153i.j();
                                    JoinSocialSessionModel joinSocialSessionModelF2 = aVar6.f1();
                                    if (z12) {
                                        strJ = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                    } else {
                                        strJ = C4153i.j();
                                    }
                                    joinSocialSessionModelF2.setUserName(strJ);
                                    aVar6.d1(null, socialProfile5);
                                    return;
                                }
                                androidx.databinding.p insertDynamicInteractiveView = aVar6.e1().f72123b0;
                                kotlin.jvm.internal.l.f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                                aVar6.e1().t0(aVar6.f1().getUpsellWarningMessage());
                                ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub, View view) {
                                        String strJ2;
                                        CustomTextView customTextView;
                                        Monogram monogram;
                                        AbstractC5942i7 abstractC5942i7;
                                        CustomEditText customEditText;
                                        AbstractC5942i7 abstractC5942i8 = (AbstractC5942i7) g.a(view);
                                        a aVar7 = aVar6;
                                        aVar7.f50289b = abstractC5942i8;
                                        if (abstractC5942i8 != null && (customEditText = abstractC5942i8.f72597d0) != null) {
                                            customEditText.addTextChangedListener(new a.C0606a.C0607a(aVar7));
                                        }
                                        boolean zG = b.g();
                                        SocialProfile socialProfile6 = socialProfile5;
                                        if (socialProfile6 != null) {
                                            socialProfile6.getTitle();
                                        }
                                        C4153i.j();
                                        if (zG) {
                                            JoinSocialSessionModel joinSocialSessionModelF3 = aVar7.f1();
                                            boolean z14 = z12;
                                            if (z14) {
                                                strJ2 = socialProfile6 != null ? socialProfile6.getTitle() : null;
                                            } else {
                                                strJ2 = C4153i.j();
                                            }
                                            joinSocialSessionModelF3.setUserName(strJ2);
                                            if (z14 && (abstractC5942i7 = aVar7.f50289b) != null) {
                                                abstractC5942i7.o0(socialProfile6 != null ? socialProfile6.getImageUrl() : null);
                                            }
                                            if (aVar7.f1().getUserName() != null) {
                                                AbstractC5942i7 abstractC5942i9 = aVar7.f50289b;
                                                if (abstractC5942i9 != null) {
                                                    abstractC5942i9.p0(aVar7.f1().getUserName());
                                                }
                                                AbstractC5942i7 abstractC5942i10 = aVar7.f50289b;
                                                if (abstractC5942i10 != null && (monogram = abstractC5942i10.f72594a0) != null) {
                                                    monogram.a(aVar7.f1().getUserName());
                                                }
                                            }
                                            AbstractC5942i7 abstractC5942i11 = aVar7.f50289b;
                                            if (abstractC5942i11 != null) {
                                                abstractC5942i11.setTitle(aVar7.f1().getUpsellHeader());
                                            }
                                            AbstractC5942i7 abstractC5942i12 = aVar7.f50289b;
                                            if (abstractC5942i12 != null && (customTextView = abstractC5942i12.f72591X) != null) {
                                                customTextView.setOnClickListener(new g(aVar7, 0));
                                            }
                                        }
                                        aVar7.d1(view, socialProfile6);
                                    }
                                };
                                if (insertDynamicInteractiveView.f30594a != null) {
                                    insertDynamicInteractiveView.f30597d = onInflateListener;
                                }
                                if (insertDynamicInteractiveView.a()) {
                                    return;
                                }
                                ViewStub viewStub = insertDynamicInteractiveView.f30594a;
                                if (viewStub != null) {
                                    viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                                }
                                ViewStub viewStub2 = insertDynamicInteractiveView.f30594a;
                                if (viewStub2 != null) {
                                    viewStub2.inflate();
                                }
                            }
                        });
                    }
                }
                return aVar3;
            }
            return Unit.f62964a;
        }

        /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0607a implements TextWatcher {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a f50300a;

            public C0607a(a aVar) {
                this.f50300a = aVar;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null) {
                    String string = A.k0(editable).toString();
                    this.f50300a.e1().f72122a0.setEnabled(string.length() > 0);
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }
    }
}
