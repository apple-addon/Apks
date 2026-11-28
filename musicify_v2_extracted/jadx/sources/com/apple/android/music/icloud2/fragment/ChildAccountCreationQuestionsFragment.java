package com.apple.android.music.icloud2.fragment;

import Ba.k0;
import E1.M;
import Nj.G;
import S.A;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment;
import com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.Question;
import com.apple.android.music.ui.modal.V;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p011a9.u;
import p020ai.m;
import p020ai.n;
import p020ai.r;
import p033b9.AbstractC3088b;
import p033b9.C3105t;
import p033b9.C3108w;
import p042bi.v;
import p042bi.x;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;", "Lb9/b;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationQuestionsFragment extends AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43347f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f43348e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$ScreenContent$1$1", f = "ChildAccountCreationQuestionsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAccountCreationQuestionsFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = ChildAccountCreationQuestionsFragment.f43347f;
            ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = ChildAccountCreationQuestionsFragment.this;
            childAccountCreationQuestionsFragment.z1().loadQuestions(childAccountCreationQuestionsFragment.t1());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            int i10;
            ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = (ChildAccountCreationQuestionsFragment) this.receiver;
            int i11 = ChildAccountCreationQuestionsFragment.f43347f;
            ChildAccountQuestionsViewModel.c cVarValidate = childAccountCreationQuestionsFragment.z1().validate();
            if (cVarValidate == null) {
                childAccountCreationQuestionsFragment.z1().applyTo(childAccountCreationQuestionsFragment.t1());
                M9.p.p(M.g(childAccountCreationQuestionsFragment), R.id.family_child_account_icloud_terms_fragment, null, null, null, 14);
            } else {
                String string = childAccountCreationQuestionsFragment.getString(R.string.error_sec_qn_same_answer_title);
                int i12 = d.f43352a[cVarValidate.ordinal()];
                if (i12 == 1 || i12 == 2) {
                    i10 = R.string.error_sec_qn_short_answer_body;
                } else {
                    if (i12 != 3) {
                        throw new n();
                    }
                    i10 = R.string.error_sec_qn_same_answer_body;
                }
                childAccountCreationQuestionsFragment.w1(string, childAccountCreationQuestionsFragment.getString(i10), new k0(1));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43351b;

        public c(InterfaceC7000t0 interfaceC7000t0) {
            this.f43351b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            Object next;
            p308oi.a aVar;
            A FlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                u.a(0, null, O1.q.s(interfaceC6988n2, R.string.add_child_security_questions_description), interfaceC6988n2);
                for (final int i10 = 0; i10 < 3; i10++) {
                    int i11 = ChildAccountCreationQuestionsFragment.f43347f;
                    InterfaceC7000t0 interfaceC7000t0 = this.f43351b;
                    final List list = (List) v.e0(i10, ((ChildAccountQuestionsViewModel.b) interfaceC7000t0.getValue()).f43487a);
                    if (list == null) {
                        list = x.f36258a;
                    }
                    Integer num2 = (Integer) v.e0(i10, ((ChildAccountQuestionsViewModel.b) interfaceC7000t0.getValue()).f43488b);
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
                    String str = (String) v.e0(i10, ((ChildAccountQuestionsViewModel.b) interfaceC7000t0.getValue()).f43489c);
                    if (str == null) {
                        str = "";
                    }
                    interfaceC6988n2.P(-315559714);
                    final ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment = ChildAccountCreationQuestionsFragment.this;
                    boolean zC = interfaceC6988n2.C(childAccountCreationQuestionsFragment) | interfaceC6988n2.e(i10);
                    Object objA = interfaceC6988n2.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (zC || objA == c0912a) {
                        objA = new C3105t(childAccountCreationQuestionsFragment, i10);
                        interfaceC6988n2.t(objA);
                    }
                    p308oi.l lVar = (p308oi.l) objA;
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(-334552636);
                    if (list.isEmpty()) {
                        aVar = null;
                    } else {
                        interfaceC6988n2.P(-315550814);
                        boolean zC2 = interfaceC6988n2.C(childAccountCreationQuestionsFragment) | interfaceC6988n2.e(i10) | interfaceC6988n2.C(list);
                        Object objA2 = interfaceC6988n2.A();
                        if (zC2 || objA2 == c0912a) {
                            objA2 = new p308oi.a() { // from class: b9.u
                                @Override // p308oi.a
                                public final Object invoke() {
                                    int i12 = ChildAccountCreationQuestionsFragment.f43347f;
                                    final ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment2 = childAccountCreationQuestionsFragment;
                                    String string = childAccountCreationQuestionsFragment2.getString(R.string.security_question_choose_hint);
                                    List<Question> list2 = list;
                                    ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                                    for (final Question question2 : list2) {
                                        String value2 = question2.getValue();
                                        if (value2 == null) {
                                            value2 = "";
                                        }
                                        final int i13 = i10;
                                        arrayList.add(new V.b(value2, new a() { // from class: b9.s
                                            @Override // p308oi.a
                                            public final Object invoke() {
                                                int i14 = ChildAccountCreationQuestionsFragment.f43347f;
                                                childAccountCreationQuestionsFragment2.z1().selectQuestion(i13, question2.getId());
                                                return Unit.f62964a;
                                            }
                                        }, 2));
                                    }
                                    childAccountCreationQuestionsFragment2.showAlertDialog(new V(string, null, arrayList, V.a.VERTICAL, 34));
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA2);
                        }
                        interfaceC6988n2.J();
                        aVar = (p308oi.a) objA2;
                    }
                    interfaceC6988n2.J();
                    C3108w.a(value, str, lVar, aVar, interfaceC6988n2, 0);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43352a;

        static {
            int[] iArr = new int[ChildAccountQuestionsViewModel.c.values().length];
            try {
                iArr[ChildAccountQuestionsViewModel.c.QUESTION_NOT_CHOSEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChildAccountQuestionsViewModel.c.ANSWER_TOO_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChildAccountQuestionsViewModel.c.DUPLICATE_ANSWERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43352a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ChildAccountCreationQuestionsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f43354a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f43354a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43354a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43355a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f43355a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43355a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43356a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f43356a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43356a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43358b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f43358b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43358b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ChildAccountCreationQuestionsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ChildAccountCreationQuestionsFragment() {
        p020ai.k kVarA = p020ai.l.a(m.NONE, new f(new e()));
        this.f43348e = a0.a(this, kotlin.jvm.internal.G.f62970a.b(ChildAccountQuestionsViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-2051237104);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(z1().getState(), interfaceC6988n);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(17068619);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zC || objA == c0912a) {
            objA = new a(null);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        p506z0.V.g(unit, (p) objA, interfaceC6988n);
        String strS = O1.q.s(interfaceC6988n, R.string.add_child_security_questions_actionbar);
        boolean z10 = ((ChildAccountQuestionsViewModel.b) interfaceC7000t0C.getValue()).f43490d;
        String strS2 = O1.q.s(interfaceC6988n, R.string.next);
        interfaceC6988n.P(17076647);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC2 || objA2 == c0912a) {
            b bVar = new b(0, this, ChildAccountCreationQuestionsFragment.class, "onNext", "onNext()V", 0);
            interfaceC6988n.t(bVar);
            objA2 = bVar;
        }
        interfaceC6988n.J();
        p011a9.m.a(strS, null, z10, new p011a9.i(strS2, true, (p308oi.a) ((p445vi.g) objA2)), H0.i.c(1767054634, true, new c(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 196608, 18);
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        z1().onLoadFailed();
        super.u1(error);
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        z1().onLoadFailed();
        error.toString();
    }

    public final ChildAccountQuestionsViewModel z1() {
        return (ChildAccountQuestionsViewModel) this.f43348e.getValue();
    }
}
