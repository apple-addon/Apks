package com.apple.android.music.social.lightidentity;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.databinding.C8889p;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bb.C9907a;
import bb.C9908b;
import bb.RunnableC9914h;
import bb.ViewOnClickListenerC9909c;
import bb.ViewOnClickListenerC9910d;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p087E.C0911a;
import p116F7.C1323f;
import p149Gj.C1708A;
import p170I.C2042A0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p379S1.RunnableC5690N;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19403T0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22370d5;
import p829q8.AbstractC22462i7;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/social/lightidentity/a;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class C15221a extends DialogFragment {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f51658g = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22370d5 f51659a;

    /* JADX INFO: renamed from: b */
    public AbstractC22462i7 f51660b;

    /* JADX INFO: renamed from: c */
    public boolean f51661c;

    /* JADX INFO: renamed from: d */
    public C6138s1 f51662d;

    /* JADX INFO: renamed from: e */
    public Toast f51663e;

    /* JADX INFO: renamed from: f */
    public final C9163d0 f51664f;

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$3$1", m24904f = "JoinSocialSessionFragment.kt", m24905l = {C13449BR.isPageHeader, C13449BR.isPlaying}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51672a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51673b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19960B f51675d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19960B c19960b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f51675d = c19960b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C15221a.this.new b(this.f51675d, continuation);
            bVar.f51673b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
        
            if (r9 == r0) goto L27;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51672a;
            C19960B c19960b = this.f51675d;
            C15221a c15221a = C15221a.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f51673b;
                this.f51673b = interfaceC4052G;
                this.f51672a = 1;
                obj = C19403T0.m25718f(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f51673b;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
            if (personalSocialProfile != null) {
                SocialProfile socialProfile = personalSocialProfile.getSocialProfile();
                boolean z10 = socialProfile != null;
                c15221a.m19160f1().getHasAcceptedTerms().set(C15221a.m19158g1(personalSocialProfile));
                C19403T0.m25724l(z10);
                if (!c19960b.f64583a && z10 && c15221a.m19160f1().getHasAcceptedTerms().get()) {
                    JoinSocialSessionModel joinSocialSessionModelM19160f1 = c15221a.m19160f1();
                    Attributes attributes = personalSocialProfile.getAttributes();
                    joinSocialSessionModelM19160f1.proceedWithSession(attributes != null ? attributes.getName() : null, socialProfile != null ? socialProfile.getId() : null);
                } else {
                    c15221a.m19160f1().createLiteProfile();
                }
            } else {
                c15221a.m19160f1().createLiteProfile();
            }
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            c15221a.m19160f1().getHasAcceptedTerms().get();
            if (!zBooleanValue || !c15221a.m19160f1().getHasAcceptedTerms().get()) {
                JoinSocialSessionModel joinSocialSessionModelM19160f2 = c15221a.m19160f1();
                this.f51673b = interfaceC4052G;
                this.f51672a = 2;
                obj = joinSocialSessionModelM19160f2.checkSocialProfile(this);
            } else if (c19960b.f64583a) {
                c15221a.m19160f1().createLiteProfile();
            } else {
                JoinSocialSessionModel joinSocialSessionModelM19160f3 = c15221a.m19160f1();
                String userName = c15221a.m19160f1().getUserName();
                SocialProfile socialProfile2 = c15221a.m19160f1().getSocialProfile();
                joinSocialSessionModelM19160f3.proceedWithSession(userName, socialProfile2 != null ? socialProfile2.getId() : null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements JoinSocialSessionModel.InterfaceC15214a {
        public c() {
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.InterfaceC15214a
        /* JADX INFO: renamed from: a */
        public final void mo19156a() {
            C15221a c15221a = C15221a.this;
            ActivityC9033t activity = c15221a.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new RunnableC9914h(c15221a, 0));
            }
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.InterfaceC15214a
        /* JADX INFO: renamed from: b */
        public final void mo19157b() {
            C15221a c15221a = C15221a.this;
            ActivityC9033t activity = c15221a.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new RunnableC5690N(c15221a, 1));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C15221a.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f51678a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f51678a = dVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51678a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51679a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51679a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51679a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51680a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51680a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51680a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public C15221a() {
        C1323f c1323f = new C1323f(this, 4);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new e(new d()));
        this.f51664f = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(JoinSocialSessionModel.class), new f(interfaceC8534kM11030a), new g(interfaceC8534kM11030a), c1323f);
    }

    /* JADX INFO: renamed from: g1 */
    public static boolean m19158g1(PersonalSocialProfile personalSocialProfile) {
        String[] acceptedTerms;
        String[] acceptedTerms2;
        Attributes attributes = personalSocialProfile.getAttributes();
        if ((attributes == null || (acceptedTerms2 = attributes.getAcceptedTerms()) == null) ? false : C10075n.m14354N(acceptedTerms2, PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME)) {
            Attributes attributes2 = personalSocialProfile.getAttributes();
            if ((attributes2 == null || (acceptedTerms = attributes2.getAcceptedTerms()) == null) ? false : C10075n.m14354N(acceptedTerms, PersonalSocialProfile.ACCEPTED_TERMS_COLLABORATION)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d1 */
    public void mo15478d1(View view, SocialProfile socialProfile) {
        String string;
        m19160f1().getUserName();
        if (socialProfile != null) {
            socialProfile.getTitle();
        }
        AbstractC22370d5 abstractC22370d5M19159e1 = m19159e1();
        String userName = m19160f1().getUserName();
        boolean z10 = false;
        if (userName != null && (string = C1708A.m2880k0(userName).toString()) != null && string.length() > 0) {
            z10 = true;
        }
        abstractC22370d5M19159e1.f73830a0.setEnabled(z10);
    }

    /* JADX INFO: renamed from: e1 */
    public final AbstractC22370d5 m19159e1() {
        AbstractC22370d5 abstractC22370d5 = this.f51659a;
        if (abstractC22370d5 != null) {
            return abstractC22370d5;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    /* JADX INFO: renamed from: f1 */
    public final JoinSocialSessionModel m19160f1() {
        return (JoinSocialSessionModel) this.f51664f.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    /* JADX INFO: renamed from: h1 */
    public final void m19161h1() {
        Context context;
        if (!isAdded() || (context = getContext()) == null) {
            return;
        }
        Toast toast = this.f51663e;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context, R.string.shareplay_temp_connection_error, 0);
        toastMakeText.show();
        this.f51663e = toastMakeText;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51662d = C6124q1.m8437a(this, "temp_photo_upload.png", null, new C9907a(this, 0), new C2042A0(this, 3), new C9908b(this, 0), 2);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        C19981l.m26525g(inflater, "inflater");
        Map<String, Object> arguments = m19160f1().parseArguments(getArguments());
        AbstractC22370d5 abstractC22370d5 = (AbstractC22370d5) C8878g.m11715d(inflater, R.layout.fragment_popup_dynamic_content_layout, viewGroup, false, C8878g.f31039b);
        C19981l.m26525g(abstractC22370d5, "<set-?>");
        this.f51659a = abstractC22370d5;
        m19159e1().mo28868r0(m19160f1().getUpsellTitle(arguments));
        m19159e1().mo28867q0(m19160f1().getUpsellMessage());
        m19159e1().mo28865o0(m19160f1().getUpsellButtonLabel());
        m19159e1().mo28869s0(Integer.valueOf(m19160f1().getUpsellTopImage()));
        m19159e1().mo28866p0(m19160f1().getLoaderDisplayText());
        AbstractC22370d5 abstractC22370d5M19159e1 = m19159e1();
        abstractC22370d5M19159e1.f73827X.setOnClickListener(new ViewOnClickListenerC9909c(this, i10));
        m19160f1().setCallbacks(new c());
        if (m19160f1().checkForSelfIdentity()) {
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C9190x c9190xM1575g = C0911a.m1575g(viewLifecycleOwner);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b, null, new a(null), 2);
            AbstractC22370d5 abstractC22370d5M19159e2 = m19159e1();
            abstractC22370d5M19159e2.f73830a0.setOnClickListener(new ViewOnClickListenerC9910d(this, i10));
        }
        CustomTextView subtitle = m19159e1().f73834e0;
        C19981l.m26524f(subtitle, "subtitle");
        C15566i1.m19449q(subtitle, null, null, false, 12);
        View view = m19159e1().f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(C15557f1.m19406j(getActivity()) ? -2 : -1, -1);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.x = 0;
                attributes.y = 0;
                window.setAttributes(attributes);
            }
        }
    }

    public final void showLoader(boolean z10) {
        m19159e1().f73830a0.setVisibility(z10 ? 8 : 0);
        m19159e1().f73828Y.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$2", m24904f = "JoinSocialSessionFragment.kt", m24905l = {C13449BR.footnote, C13449BR.gradientColorOverride, C13449BR.hasArtistLink}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C15221a f51665a;

        /* JADX INFO: renamed from: b */
        public PersonalSocialProfile f51666b;

        /* JADX INFO: renamed from: c */
        public SocialProfile f51667c;

        /* JADX INFO: renamed from: d */
        public int f51668d;

        /* JADX INFO: renamed from: e */
        public int f51669e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C15221a.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objCheckSocialProfile;
            Object objM25718f;
            PersonalSocialProfile personalSocialProfile;
            int i10;
            C15221a c15221a;
            SocialProfile socialProfile;
            Object objM25719g;
            int i11;
            SocialProfile socialProfile2;
            PersonalSocialProfile personalSocialProfile2;
            final SocialProfile socialProfile3;
            final boolean z10;
            final PersonalSocialProfile personalSocialProfile3;
            final C15221a c15221a2;
            ActivityC9033t activity;
            final boolean z11;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.f51669e;
            C15221a c15221a3 = C15221a.this;
            if (i12 == 0) {
                C8541r.m11034b(obj);
                JoinSocialSessionModel joinSocialSessionModelM19160f1 = c15221a3.m19160f1();
                this.f51669e = 1;
                objCheckSocialProfile = joinSocialSessionModelM19160f1.checkSocialProfile(this);
                if (objCheckSocialProfile != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C8541r.m11034b(obj);
                objCheckSocialProfile = obj;
            } else {
                if (i12 == 2) {
                    i10 = this.f51668d;
                    socialProfile = this.f51667c;
                    PersonalSocialProfile personalSocialProfile4 = this.f51666b;
                    c15221a = this.f51665a;
                    C8541r.m11034b(obj);
                    personalSocialProfile = personalSocialProfile4;
                    objM25718f = obj;
                    if (!((Boolean) objM25718f).booleanValue()) {
                        this.f51665a = c15221a;
                        this.f51666b = personalSocialProfile;
                        this.f51667c = socialProfile;
                        this.f51668d = i10;
                        this.f51669e = 3;
                        objM25719g = C19403T0.m25719g(this);
                        if (objM25719g != enumC18475a) {
                            i11 = i10;
                            socialProfile2 = socialProfile;
                            personalSocialProfile2 = personalSocialProfile;
                        }
                        return enumC18475a;
                    }
                    i11 = i10;
                    socialProfile3 = socialProfile;
                    z10 = true;
                    personalSocialProfile3 = personalSocialProfile;
                    c15221a2 = c15221a;
                    activity = c15221a2.getActivity();
                    if (activity != null) {
                        if (i11 != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        activity.runOnUiThread(new Runnable() { // from class: bb.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strM19427j;
                                final C15221a c15221a4 = c15221a2;
                                c15221a4.m19159e1();
                                PersonalSocialProfile personalSocialProfile5 = personalSocialProfile3;
                                C19981l.m26525g(personalSocialProfile5, "personalSocialProfile");
                                boolean zM19158g1 = C15221a.m19158g1(personalSocialProfile5);
                                final boolean z12 = z11;
                                boolean z13 = z10;
                                final SocialProfile socialProfile4 = socialProfile3;
                                if (z13 && zM19158g1) {
                                    if (socialProfile4 != null) {
                                        socialProfile4.getTitle();
                                    }
                                    C15564i.m19427j();
                                    JoinSocialSessionModel joinSocialSessionModelM19160f2 = c15221a4.m19160f1();
                                    if (z12) {
                                        strM19427j = socialProfile4 != null ? socialProfile4.getTitle() : null;
                                    } else {
                                        strM19427j = C15564i.m19427j();
                                    }
                                    joinSocialSessionModelM19160f2.setUserName(strM19427j);
                                    c15221a4.mo15478d1(null, socialProfile4);
                                    return;
                                }
                                C8889p insertDynamicInteractiveView = c15221a4.m19159e1().f73831b0;
                                C19981l.m26524f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                                c15221a4.m19159e1().mo28870t0(c15221a4.m19160f1().getUpsellWarningMessage());
                                ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub, View view) {
                                        String strM19427j2;
                                        CustomTextView customTextView;
                                        Monogram monogram;
                                        AbstractC22462i7 abstractC22462i7;
                                        CustomEditText customEditText;
                                        AbstractC22462i7 abstractC22462i8 = (AbstractC22462i7) C8878g.m11712a(view);
                                        C15221a c15221a5 = c15221a4;
                                        c15221a5.f51660b = abstractC22462i8;
                                        if (abstractC22462i8 != null && (customEditText = abstractC22462i8.f74305d0) != null) {
                                            customEditText.addTextChangedListener(new C15221a.a.C26192a(c15221a5));
                                        }
                                        boolean zM7g = C0001b.m7g();
                                        SocialProfile socialProfile5 = socialProfile4;
                                        if (socialProfile5 != null) {
                                            socialProfile5.getTitle();
                                        }
                                        C15564i.m19427j();
                                        if (zM7g) {
                                            JoinSocialSessionModel joinSocialSessionModelM19160f3 = c15221a5.m19160f1();
                                            boolean z14 = z12;
                                            if (z14) {
                                                strM19427j2 = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                            } else {
                                                strM19427j2 = C15564i.m19427j();
                                            }
                                            joinSocialSessionModelM19160f3.setUserName(strM19427j2);
                                            if (z14 && (abstractC22462i7 = c15221a5.f51660b) != null) {
                                                abstractC22462i7.mo28930o0(socialProfile5 != null ? socialProfile5.getImageUrl() : null);
                                            }
                                            if (c15221a5.m19160f1().getUserName() != null) {
                                                AbstractC22462i7 abstractC22462i9 = c15221a5.f51660b;
                                                if (abstractC22462i9 != null) {
                                                    abstractC22462i9.mo28931p0(c15221a5.m19160f1().getUserName());
                                                }
                                                AbstractC22462i7 abstractC22462i10 = c15221a5.f51660b;
                                                if (abstractC22462i10 != null && (monogram = abstractC22462i10.f74302a0) != null) {
                                                    monogram.m16167a(c15221a5.m19160f1().getUserName());
                                                }
                                            }
                                            AbstractC22462i7 abstractC22462i11 = c15221a5.f51660b;
                                            if (abstractC22462i11 != null) {
                                                abstractC22462i11.setTitle(c15221a5.m19160f1().getUpsellHeader());
                                            }
                                            AbstractC22462i7 abstractC22462i12 = c15221a5.f51660b;
                                            if (abstractC22462i12 != null && (customTextView = abstractC22462i12.f74299X) != null) {
                                                customTextView.setOnClickListener(new ViewOnClickListenerC9913g(c15221a5, 0));
                                            }
                                        }
                                        c15221a5.mo15478d1(view, socialProfile5);
                                    }
                                };
                                if (insertDynamicInteractiveView.f31048a != null) {
                                    insertDynamicInteractiveView.f31051d = onInflateListener;
                                }
                                if (insertDynamicInteractiveView.m11719a()) {
                                    return;
                                }
                                ViewStub viewStub = insertDynamicInteractiveView.f31048a;
                                if (viewStub != null) {
                                    viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                                }
                                ViewStub viewStub2 = insertDynamicInteractiveView.f31048a;
                                if (viewStub2 != null) {
                                    viewStub2.inflate();
                                }
                            }
                        });
                    }
                    return Unit.f64582a;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f51668d;
                socialProfile2 = this.f51667c;
                personalSocialProfile2 = this.f51666b;
                C15221a c15221a4 = this.f51665a;
                C8541r.m11034b(obj);
                c15221a = c15221a4;
                objM25719g = obj;
            }
            if (((Boolean) objM25719g).booleanValue()) {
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
            c15221a2 = c15221a;
            activity = c15221a2.getActivity();
            if (activity != null) {
                if (i11 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                activity.runOnUiThread(new Runnable() { // from class: bb.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strM19427j;
                        final C15221a c15221a5 = c15221a2;
                        c15221a5.m19159e1();
                        PersonalSocialProfile personalSocialProfile5 = personalSocialProfile3;
                        C19981l.m26525g(personalSocialProfile5, "personalSocialProfile");
                        boolean zM19158g1 = C15221a.m19158g1(personalSocialProfile5);
                        final boolean z12 = z11;
                        boolean z13 = z10;
                        final SocialProfile socialProfile4 = socialProfile3;
                        if (z13 && zM19158g1) {
                            if (socialProfile4 != null) {
                                socialProfile4.getTitle();
                            }
                            C15564i.m19427j();
                            JoinSocialSessionModel joinSocialSessionModelM19160f2 = c15221a5.m19160f1();
                            if (z12) {
                                strM19427j = socialProfile4 != null ? socialProfile4.getTitle() : null;
                            } else {
                                strM19427j = C15564i.m19427j();
                            }
                            joinSocialSessionModelM19160f2.setUserName(strM19427j);
                            c15221a5.mo15478d1(null, socialProfile4);
                            return;
                        }
                        C8889p insertDynamicInteractiveView = c15221a5.m19159e1().f73831b0;
                        C19981l.m26524f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                        c15221a5.m19159e1().mo28870t0(c15221a5.m19160f1().getUpsellWarningMessage());
                        ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub, View view) {
                                String strM19427j2;
                                CustomTextView customTextView;
                                Monogram monogram;
                                AbstractC22462i7 abstractC22462i7;
                                CustomEditText customEditText;
                                AbstractC22462i7 abstractC22462i8 = (AbstractC22462i7) C8878g.m11712a(view);
                                C15221a c15221a6 = c15221a5;
                                c15221a6.f51660b = abstractC22462i8;
                                if (abstractC22462i8 != null && (customEditText = abstractC22462i8.f74305d0) != null) {
                                    customEditText.addTextChangedListener(new C15221a.a.C26192a(c15221a6));
                                }
                                boolean zM7g = C0001b.m7g();
                                SocialProfile socialProfile5 = socialProfile4;
                                if (socialProfile5 != null) {
                                    socialProfile5.getTitle();
                                }
                                C15564i.m19427j();
                                if (zM7g) {
                                    JoinSocialSessionModel joinSocialSessionModelM19160f3 = c15221a6.m19160f1();
                                    boolean z14 = z12;
                                    if (z14) {
                                        strM19427j2 = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                    } else {
                                        strM19427j2 = C15564i.m19427j();
                                    }
                                    joinSocialSessionModelM19160f3.setUserName(strM19427j2);
                                    if (z14 && (abstractC22462i7 = c15221a6.f51660b) != null) {
                                        abstractC22462i7.mo28930o0(socialProfile5 != null ? socialProfile5.getImageUrl() : null);
                                    }
                                    if (c15221a6.m19160f1().getUserName() != null) {
                                        AbstractC22462i7 abstractC22462i9 = c15221a6.f51660b;
                                        if (abstractC22462i9 != null) {
                                            abstractC22462i9.mo28931p0(c15221a6.m19160f1().getUserName());
                                        }
                                        AbstractC22462i7 abstractC22462i10 = c15221a6.f51660b;
                                        if (abstractC22462i10 != null && (monogram = abstractC22462i10.f74302a0) != null) {
                                            monogram.m16167a(c15221a6.m19160f1().getUserName());
                                        }
                                    }
                                    AbstractC22462i7 abstractC22462i11 = c15221a6.f51660b;
                                    if (abstractC22462i11 != null) {
                                        abstractC22462i11.setTitle(c15221a6.m19160f1().getUpsellHeader());
                                    }
                                    AbstractC22462i7 abstractC22462i12 = c15221a6.f51660b;
                                    if (abstractC22462i12 != null && (customTextView = abstractC22462i12.f74299X) != null) {
                                        customTextView.setOnClickListener(new ViewOnClickListenerC9913g(c15221a6, 0));
                                    }
                                }
                                c15221a6.mo15478d1(view, socialProfile5);
                            }
                        };
                        if (insertDynamicInteractiveView.f31048a != null) {
                            insertDynamicInteractiveView.f31051d = onInflateListener;
                        }
                        if (insertDynamicInteractiveView.m11719a()) {
                            return;
                        }
                        ViewStub viewStub = insertDynamicInteractiveView.f31048a;
                        if (viewStub != null) {
                            viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                        }
                        ViewStub viewStub2 = insertDynamicInteractiveView.f31048a;
                        if (viewStub2 != null) {
                            viewStub2.inflate();
                        }
                    }
                });
            }
            return Unit.f64582a;
            PersonalSocialProfile personalSocialProfile5 = (PersonalSocialProfile) objCheckSocialProfile;
            if (personalSocialProfile5 != null) {
                c15221a3.m19160f1().getHasAcceptedTerms().set(C15221a.m19158g1(personalSocialProfile5));
                SocialProfile socialProfile4 = personalSocialProfile5.getSocialProfile();
                int i13 = (socialProfile4 == null || !c15221a3.m19160f1().getHasAcceptedTerms().get()) ? 0 : 1;
                this.f51665a = c15221a3;
                this.f51666b = personalSocialProfile5;
                this.f51667c = socialProfile4;
                this.f51668d = i13;
                this.f51669e = 2;
                objM25718f = C19403T0.m25718f(this);
                if (objM25718f != enumC18475a) {
                    int i14 = i13;
                    personalSocialProfile = personalSocialProfile5;
                    i10 = i14;
                    c15221a = c15221a3;
                    socialProfile = socialProfile4;
                    if (!((Boolean) objM25718f).booleanValue()) {
                        this.f51665a = c15221a;
                        this.f51666b = personalSocialProfile;
                        this.f51667c = socialProfile;
                        this.f51668d = i10;
                        this.f51669e = 3;
                        objM25719g = C19403T0.m25719g(this);
                        if (objM25719g != enumC18475a) {
                            i11 = i10;
                            socialProfile2 = socialProfile;
                            personalSocialProfile2 = personalSocialProfile;
                            if (((Boolean) objM25719g).booleanValue()) {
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
                    c15221a2 = c15221a;
                    activity = c15221a2.getActivity();
                    if (activity != null) {
                        if (i11 != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        activity.runOnUiThread(new Runnable() { // from class: bb.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strM19427j;
                                final C15221a c15221a5 = c15221a2;
                                c15221a5.m19159e1();
                                PersonalSocialProfile personalSocialProfile6 = personalSocialProfile3;
                                C19981l.m26525g(personalSocialProfile6, "personalSocialProfile");
                                boolean zM19158g1 = C15221a.m19158g1(personalSocialProfile6);
                                final boolean z12 = z11;
                                boolean z13 = z10;
                                final SocialProfile socialProfile5 = socialProfile3;
                                if (z13 && zM19158g1) {
                                    if (socialProfile5 != null) {
                                        socialProfile5.getTitle();
                                    }
                                    C15564i.m19427j();
                                    JoinSocialSessionModel joinSocialSessionModelM19160f2 = c15221a5.m19160f1();
                                    if (z12) {
                                        strM19427j = socialProfile5 != null ? socialProfile5.getTitle() : null;
                                    } else {
                                        strM19427j = C15564i.m19427j();
                                    }
                                    joinSocialSessionModelM19160f2.setUserName(strM19427j);
                                    c15221a5.mo15478d1(null, socialProfile5);
                                    return;
                                }
                                C8889p insertDynamicInteractiveView = c15221a5.m19159e1().f73831b0;
                                C19981l.m26524f(insertDynamicInteractiveView, "insertDynamicInteractiveView");
                                c15221a5.m19159e1().mo28870t0(c15221a5.m19160f1().getUpsellWarningMessage());
                                ViewStub.OnInflateListener onInflateListener = new ViewStub.OnInflateListener() { // from class: bb.f
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub, View view) {
                                        String strM19427j2;
                                        CustomTextView customTextView;
                                        Monogram monogram;
                                        AbstractC22462i7 abstractC22462i7;
                                        CustomEditText customEditText;
                                        AbstractC22462i7 abstractC22462i8 = (AbstractC22462i7) C8878g.m11712a(view);
                                        C15221a c15221a6 = c15221a5;
                                        c15221a6.f51660b = abstractC22462i8;
                                        if (abstractC22462i8 != null && (customEditText = abstractC22462i8.f74305d0) != null) {
                                            customEditText.addTextChangedListener(new C15221a.a.C26192a(c15221a6));
                                        }
                                        boolean zM7g = C0001b.m7g();
                                        SocialProfile socialProfile6 = socialProfile5;
                                        if (socialProfile6 != null) {
                                            socialProfile6.getTitle();
                                        }
                                        C15564i.m19427j();
                                        if (zM7g) {
                                            JoinSocialSessionModel joinSocialSessionModelM19160f3 = c15221a6.m19160f1();
                                            boolean z14 = z12;
                                            if (z14) {
                                                strM19427j2 = socialProfile6 != null ? socialProfile6.getTitle() : null;
                                            } else {
                                                strM19427j2 = C15564i.m19427j();
                                            }
                                            joinSocialSessionModelM19160f3.setUserName(strM19427j2);
                                            if (z14 && (abstractC22462i7 = c15221a6.f51660b) != null) {
                                                abstractC22462i7.mo28930o0(socialProfile6 != null ? socialProfile6.getImageUrl() : null);
                                            }
                                            if (c15221a6.m19160f1().getUserName() != null) {
                                                AbstractC22462i7 abstractC22462i9 = c15221a6.f51660b;
                                                if (abstractC22462i9 != null) {
                                                    abstractC22462i9.mo28931p0(c15221a6.m19160f1().getUserName());
                                                }
                                                AbstractC22462i7 abstractC22462i10 = c15221a6.f51660b;
                                                if (abstractC22462i10 != null && (monogram = abstractC22462i10.f74302a0) != null) {
                                                    monogram.m16167a(c15221a6.m19160f1().getUserName());
                                                }
                                            }
                                            AbstractC22462i7 abstractC22462i11 = c15221a6.f51660b;
                                            if (abstractC22462i11 != null) {
                                                abstractC22462i11.setTitle(c15221a6.m19160f1().getUpsellHeader());
                                            }
                                            AbstractC22462i7 abstractC22462i12 = c15221a6.f51660b;
                                            if (abstractC22462i12 != null && (customTextView = abstractC22462i12.f74299X) != null) {
                                                customTextView.setOnClickListener(new ViewOnClickListenerC9913g(c15221a6, 0));
                                            }
                                        }
                                        c15221a6.mo15478d1(view, socialProfile6);
                                    }
                                };
                                if (insertDynamicInteractiveView.f31048a != null) {
                                    insertDynamicInteractiveView.f31051d = onInflateListener;
                                }
                                if (insertDynamicInteractiveView.m11719a()) {
                                    return;
                                }
                                ViewStub viewStub = insertDynamicInteractiveView.f31048a;
                                if (viewStub != null) {
                                    viewStub.setLayoutResource(R.layout.insert_light_identity_layout);
                                }
                                ViewStub viewStub2 = insertDynamicInteractiveView.f31048a;
                                if (viewStub2 != null) {
                                    viewStub2.inflate();
                                }
                            }
                        });
                    }
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }

        /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26192a implements TextWatcher {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15221a f51671a;

            public C26192a(C15221a c15221a) {
                this.f51671a = c15221a;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null) {
                    String string = C1708A.m2880k0(editable).toString();
                    this.f51671a.m19159e1().f73830a0.setEnabled(string.length() > 0);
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
