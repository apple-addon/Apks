package com.apple.android.music.icloud2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment;
import com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.storeapi.model.responses.icloud.Question;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p089E1.C0953M;
import p151H0.C1853i;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p548a9.C8452i;
import p548a9.C8456m;
import p548a9.C8464u;
import p567b9.AbstractC9876b;
import p567b9.C9899t;
import p567b9.C9902w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;", "Lb9/b;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationQuestionsFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f44565f = 0;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f44566e;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$ScreenContent$1$1", m24904f = "ChildAccountCreationQuestionsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12468a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C12468a(Continuation<? super C12468a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAccountCreationQuestionsFragment.this.new C12468a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12468a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = ChildAccountCreationQuestionsFragment.f44565f;
            ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = ChildAccountCreationQuestionsFragment.this;
            childAccountCreationQuestionsFragment.m16374z1().loadQuestions(childAccountCreationQuestionsFragment.m14175t1());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12469b extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            int i10;
            ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = (ChildAccountCreationQuestionsFragment) this.receiver;
            int i11 = ChildAccountCreationQuestionsFragment.f44565f;
            ChildAccountQuestionsViewModel.EnumC12538c enumC12538cValidate = childAccountCreationQuestionsFragment.m16374z1().validate();
            if (enumC12538cValidate == null) {
                childAccountCreationQuestionsFragment.m16374z1().applyTo(childAccountCreationQuestionsFragment.m14175t1());
                C3671p.m5699p(C0953M.m1666g(childAccountCreationQuestionsFragment), R.id.family_child_account_icloud_terms_fragment, null, null, null, 14);
            } else {
                String string = childAccountCreationQuestionsFragment.getString(R.string.error_sec_qn_same_answer_title);
                int i12 = C12471d.f44570a[enumC12538cValidate.ordinal()];
                if (i12 == 1 || i12 == 2) {
                    i10 = R.string.error_sec_qn_short_answer_body;
                } else {
                    if (i12 != 3) {
                        throw new C8537n();
                    }
                    i10 = R.string.error_sec_qn_same_answer_body;
                }
                childAccountCreationQuestionsFragment.m14178w1(string, childAccountCreationQuestionsFragment.getString(i10), new C0324k0(1));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12470c implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f44569b;

        public C12470c(InterfaceC25623t0 interfaceC25623t0) {
            this.f44569b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            Object next;
            InterfaceC21222a interfaceC21222a;
            InterfaceC5512A FlowScaffold = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8464u.m10972a(0, null, C4303q.m6520s(interfaceC25604n2, R.string.add_child_security_questions_description), interfaceC25604n2);
                for (final int i10 = 0; i10 < 3; i10++) {
                    int i11 = ChildAccountCreationQuestionsFragment.f44565f;
                    InterfaceC25623t0 interfaceC25623t0 = this.f44569b;
                    final List list = (List) C10083v.m14449e0(i10, ((ChildAccountQuestionsViewModel.C12537b) interfaceC25623t0.getValue()).f44705a);
                    if (list == null) {
                        list = C10085x.f36819a;
                    }
                    Integer num2 = (Integer) C10083v.m14449e0(i10, ((ChildAccountQuestionsViewModel.C12537b) interfaceC25623t0.getValue()).f44706b);
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        int id2 = ((Question) next).getId();
                        if (num2 != null && id2 == num2.intValue()) {
                            break;
                        }
                    }
                    Question question = (Question) next;
                    String value = question != null ? question.getValue() : null;
                    String str = (String) C10083v.m14449e0(i10, ((ChildAccountQuestionsViewModel.C12537b) interfaceC25623t0.getValue()).f44707c);
                    if (str == null) {
                        str = "";
                    }
                    interfaceC25604n2.mo31810P(-315559714);
                    final ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = ChildAccountCreationQuestionsFragment.this;
                    boolean zMo31797C = interfaceC25604n2.mo31797C(childAccountCreationQuestionsFragment) | interfaceC25604n2.mo31815e(i10);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31797C || objMo31795A == c26305a) {
                        objMo31795A = new C9899t(childAccountCreationQuestionsFragment, i10);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31810P(-334552636);
                    if (list.isEmpty()) {
                        interfaceC21222a = null;
                    } else {
                        interfaceC25604n2.mo31810P(-315550814);
                        boolean zMo31797C2 = interfaceC25604n2.mo31797C(childAccountCreationQuestionsFragment) | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31797C(list);
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (zMo31797C2 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new InterfaceC21222a() { // from class: b9.u
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    int i12 = ChildAccountCreationQuestionsFragment.f44565f;
                                    final ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment2 = childAccountCreationQuestionsFragment;
                                    String string = childAccountCreationQuestionsFragment2.getString(R.string.security_question_choose_hint);
                                    List<Question> list2 = list;
                                    ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                                    for (final Question question2 : list2) {
                                        String value2 = question2.getValue();
                                        if (value2 == null) {
                                            value2 = "";
                                        }
                                        final int i13 = i10;
                                        arrayList.add(new C15402V.b(value2, new InterfaceC21222a() { // from class: b9.s
                                            @Override // p803oi.InterfaceC21222a
                                            public final Object invoke() {
                                                int i14 = ChildAccountCreationQuestionsFragment.f44565f;
                                                childAccountCreationQuestionsFragment2.m16374z1().selectQuestion(i13, question2.getId());
                                                return Unit.f64582a;
                                            }
                                        }, 2));
                                    }
                                    childAccountCreationQuestionsFragment2.showAlertDialog(new C15402V(string, null, arrayList, C15402V.a.VERTICAL, 34));
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                    }
                    interfaceC25604n2.mo31804J();
                    C9902w.m14183a(value, str, interfaceC21233l, interfaceC21222a, interfaceC25604n2, 0);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12471d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44570a;

        static {
            int[] iArr = new int[ChildAccountQuestionsViewModel.EnumC12538c.values().length];
            try {
                iArr[ChildAccountQuestionsViewModel.EnumC12538c.QUESTION_NOT_CHOSEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChildAccountQuestionsViewModel.EnumC12538c.ANSWER_TOO_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChildAccountQuestionsViewModel.EnumC12538c.DUPLICATE_ANSWERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44570a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12472e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12472e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ChildAccountCreationQuestionsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12473f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12472e f44572a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12473f(C12472e c12472e) {
            super(0);
            this.f44572a = c12472e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44572a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12474g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44573a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12474g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44573a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44573a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12475h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44574a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12475h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44574a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44574a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12476i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44576b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12476i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44576b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44576b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ChildAccountCreationQuestionsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ChildAccountCreationQuestionsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12473f(new C12472e()));
        this.f44566e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ChildAccountQuestionsViewModel.class), new C12474g(interfaceC8534kM11030a), new C12475h(interfaceC8534kM11030a), new C12476i(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-2051237104);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16374z1().getState(), interfaceC25604n);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(17068619);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == c26305a) {
            objMo31795A = new C12468a(null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, interfaceC25604n);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_child_security_questions_actionbar);
        boolean z10 = ((ChildAccountQuestionsViewModel.C12537b) interfaceC25623t0M28510c.getValue()).f44708d;
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.next);
        interfaceC25604n.mo31810P(17076647);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A2 == c26305a) {
            C12469b c12469b = new C12469b(0, this, ChildAccountCreationQuestionsFragment.class, "onNext", "onNext()V", 0);
            interfaceC25604n.mo31830t(c12469b);
            objMo31795A2 = c12469b;
        }
        interfaceC25604n.mo31804J();
        C8456m.m10967a(strM6520s, null, z10, new C8452i(strM6520s2, true, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A2)), C1853i.m3073c(1767054634, true, new C12470c(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 196608, 18);
        interfaceC25604n.mo31804J();
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: u1 */
    public final void mo14176u1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16374z1().onLoadFailed();
        super.mo14176u1(error);
    }

    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: v1 */
    public final void mo14177v1(AbstractC12039a error) {
        C19981l.m26525g(error, "error");
        m16374z1().onLoadFailed();
        error.toString();
    }

    /* JADX INFO: renamed from: z1 */
    public final ChildAccountQuestionsViewModel m16374z1() {
        return (ChildAccountQuestionsViewModel) this.f44566e.getValue();
    }
}
