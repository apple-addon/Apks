package com.apple.android.music.icloud2.model;

import F9.i;
import Nj.C1699g;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.library3.X0;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.Question;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p042bi.x;
import p150gi.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "loadQuestions", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "onLoadFailed", "()V", "", "slot", "questionId", "selectQuestion", "(II)V", "", "answer", "setAnswer", "(ILjava/lang/String;)V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "validate", "()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "applyTo", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "", "hasLoaded", "Z", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountQuestionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int MIN_ANSWER_LENGTH = 3;
    public static final int QUESTION_COUNT = 3;
    private static final String TAG = "ChildAccountQuestionsViewModel";
    private final j0<b> _state;
    private boolean hasLoaded;
    private final x0<b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<List<Question>> f43487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<Integer> f43488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f43489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f43490d;

        public b() {
            this(0);
        }

        public static b a(b bVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i10) {
            List<List<Question>> questionChoices = arrayList;
            if ((i10 & 1) != 0) {
                questionChoices = bVar.f43487a;
            }
            List<Integer> selectedQuestionIds = arrayList2;
            if ((i10 & 2) != 0) {
                selectedQuestionIds = bVar.f43488b;
            }
            List<String> answers = arrayList3;
            if ((i10 & 4) != 0) {
                answers = bVar.f43489c;
            }
            boolean z10 = (i10 & 8) != 0 ? bVar.f43490d : false;
            bVar.getClass();
            l.g(questionChoices, "questionChoices");
            l.g(selectedQuestionIds, "selectedQuestionIds");
            l.g(answers, "answers");
            return new b(questionChoices, selectedQuestionIds, answers, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f43487a, bVar.f43487a) && l.c(this.f43488b, bVar.f43488b) && l.c(this.f43489c, bVar.f43489c) && this.f43490d == bVar.f43490d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f43490d) + i.d(i.d(this.f43487a.hashCode() * 31, 31, this.f43488b), 31, this.f43489c);
        }

        public final String toString() {
            return "QuestionsUiState(questionChoices=" + this.f43487a + ", selectedQuestionIds=" + this.f43488b + ", answers=" + this.f43489c + ", isLoading=" + this.f43490d + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends List<Question>> list, List<Integer> list2, List<String> list3, boolean z10) {
            this.f43487a = list;
            this.f43488b = list2;
            this.f43489c = list3;
            this.f43490d = z10;
        }

        public /* synthetic */ b(int i10) {
            x xVar = x.f36258a;
            ArrayList arrayList = new ArrayList(3);
            for (int i11 = 0; i11 < 3; i11++) {
                arrayList.add(null);
            }
            ArrayList arrayList2 = new ArrayList(3);
            for (int i12 = 0; i12 < 3; i12++) {
                arrayList2.add("");
            }
            this(xVar, arrayList, arrayList2, true);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c ANSWER_TOO_SHORT;
        public static final c DUPLICATE_ANSWERS;
        public static final c QUESTION_NOT_CHOSEN;

        static {
            c cVar = new c("QUESTION_NOT_CHOSEN", 0);
            QUESTION_NOT_CHOSEN = cVar;
            c cVar2 = new c("ANSWER_TOO_SHORT", 1);
            ANSWER_TOO_SHORT = cVar2;
            c cVar3 = new c("DUPLICATE_ANSWERS", 2);
            DUPLICATE_ANSWERS = cVar3;
            c[] cVarArr = {cVar, cVar2, cVar3};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$loadQuestions$1", f = "ChildAccountQuestionsViewModel.kt", l = {54}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ChildAccountQuestionsViewModel f43493c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ChildAccountQuestionsViewModel f43494a;

            public a(ChildAccountQuestionsViewModel childAccountQuestionsViewModel) {
                this.f43494a = childAccountQuestionsViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                b bVar;
                ArrayList arrayList;
                SecurityQuestionsResponse securityQuestionsResponse = (SecurityQuestionsResponse) obj;
                List<Question> questions = securityQuestionsResponse != null ? securityQuestionsResponse.getQuestions() : null;
                x xVar = x.f36258a;
                if (questions == null) {
                    questions = xVar;
                }
                ArrayList arrayListZ = v.Z(questions);
                String unused = ChildAccountQuestionsViewModel.TAG;
                arrayListZ.size();
                j0 j0Var = this.f43494a._state;
                do {
                    value = j0Var.getValue();
                    bVar = (b) value;
                    int i10 = 0;
                    if (arrayListZ.isEmpty()) {
                        arrayList = new ArrayList(3);
                        while (i10 < 3) {
                            arrayList.add(xVar);
                            i10++;
                        }
                    } else {
                        int size = arrayListZ.size() / 3;
                        if (size == 0) {
                            arrayList = new ArrayList(3);
                            while (i10 < 3) {
                                arrayList.add(arrayListZ);
                                i10++;
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList(3);
                            while (i10 < 3) {
                                int i11 = i10 * size;
                                arrayList2.add(arrayListZ.subList(i11, i10 == 2 ? arrayListZ.size() : i11 + size));
                                i10++;
                            }
                            arrayList = arrayList2;
                        }
                    }
                } while (!j0Var.compareAndSet(value, b.a(bVar, arrayList, null, null, 6)));
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FamilyViewModel familyViewModel, ChildAccountQuestionsViewModel childAccountQuestionsViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43492b = familyViewModel;
            this.f43493c = childAccountQuestionsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f43492b, this.f43493c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43491a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g<SecurityQuestionsResponse> childSecurityQuestions = this.f43492b.getChildSecurityQuestions();
                a aVar2 = new a(this.f43493c);
                this.f43491a = 1;
                if (childSecurityQuestions.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChildAccountQuestionsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        y0 y0VarA = z0.a(new b(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
    }

    public final void applyTo(FamilyViewModel familyViewModel) {
        l.g(familyViewModel, "familyViewModel");
        b value = this._state.getValue();
        ChildAccount childAccountToCreate = familyViewModel.getChildAccountToCreate();
        if (childAccountToCreate != null) {
            Integer num = (Integer) v.e0(0, value.f43488b);
            childAccountToCreate.securityQuestionSelector1 = num != null ? num.toString() : null;
            List<Integer> list = value.f43488b;
            Integer num2 = (Integer) v.e0(1, list);
            childAccountToCreate.securityQuestionSelector2 = num2 != null ? num2.toString() : null;
            Integer num3 = (Integer) v.e0(2, list);
            childAccountToCreate.securityQuestionSelector3 = num3 != null ? num3.toString() : null;
            List<String> list2 = value.f43489c;
            childAccountToCreate.securityAnswerField1 = (String) v.e0(0, list2);
            childAccountToCreate.securityAnswerField2 = (String) v.e0(1, list2);
            childAccountToCreate.securityAnswerField3 = (String) v.e0(2, list2);
        }
    }

    public final x0<b> getState() {
        return this.state;
    }

    public final void loadQuestions(FamilyViewModel familyViewModel) {
        l.g(familyViewModel, "familyViewModel");
        if (this.hasLoaded) {
            return;
        }
        this.hasLoaded = true;
        C1699g.c(c0.a(this), null, null, new d(familyViewModel, this, null), 3);
    }

    public final void onLoadFailed() {
        b value;
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, b.a(value, null, null, null, 7)));
    }

    public final void selectQuestion(int slot, int questionId) {
        b value;
        b bVar;
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, b.a(bVar, null, X0.b(bVar.f43488b, slot, Integer.valueOf(questionId)), null, 13)));
    }

    public final void setAnswer(int slot, String answer) {
        b value;
        b bVar;
        l.g(answer, "answer");
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, b.a(bVar, null, null, X0.b(bVar.f43489c, slot, answer), 11)));
    }

    public final c validate() {
        b value = this._state.getValue();
        List<Integer> list = value.f43488b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    return c.QUESTION_NOT_CHOSEN;
                }
            }
        }
        List<String> list2 = value.f43489c;
        List<String> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).length() < 3) {
                    return c.ANSWER_TOO_SHORT;
                }
            }
        }
        if (v.U(list2).size() != list2.size()) {
            return c.DUPLICATE_ANSWERS;
        }
        return null;
    }
}
